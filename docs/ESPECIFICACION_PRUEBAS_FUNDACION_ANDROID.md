# Especificación de pruebas de la fundación Android y persistencia cifrada

> Documento de pruebas para la base técnica Android. Define qué debe verificarse antes de considerar estable la persistencia cifrada. No afirma que las pruebas estén implementadas ni ejecutadas.

**Estado:** plan de pruebas; pendiente de instrumentación y ejecución en dispositivos/emuladores apropiados.  
**Base revisada:** rama foundation/android-initial.

## 1. Objetivos

- Demostrar que la base se crea y abre cifrada.
- Verificar que los datos sobreviven a cierre y reapertura.
- Asegurar que los fallos durante la creación de clave no destruyen ni sobrescriben datos.
- Detectar estados inconsistentes entre Android Keystore, archivo de clave y archivo de base.
- Comprobar migraciones de Room sin pérdida.
- Preparar pruebas de recuperación y respaldo cuando el mecanismo portable esté implementado.
- Separar lo que CI puede probar automáticamente de lo que requiere un dispositivo real.

## 2. Niveles de prueba

| Nivel | Entorno | Qué valida |
|---|---|---|
| Unitarias JVM | CI | Aritmética decimal, serialización pura, validadores y lógica desacoplada |
| Instrumentadas Android | Emulador | Integración Room, SQLCipher, Keystore, ciclo de vida y migraciones |
| Dispositivo físico | ARM32 y dispositivo de referencia | ABI nativa, Keystore real, rendimiento, estabilidad y restricciones del fabricante |
| Recuperación controlada | Dispositivo/entorno separado | Restauración, clave, integridad y no sobrescritura |
| Revisión estática | Repositorio y artefactos | Configuración, permisos, exclusión de backup, dependencias y ausencia de secretos |

Las pruebas de JVM no sustituyen pruebas Android del Keystore. La compilación y el empaquetado de la biblioteca ARM32 no demuestran que el motor abra una base real en un teléfono ARM32.

## 3. Ciclo normal de base cifrada

| ID | Escenario | Resultado esperado |
|---|---|---|
| DB-01 | Instalación limpia y primera apertura | Se crea clave protegida y base cifrada; la aplicación completa la apertura |
| DB-02 | Insertar, cerrar y reabrir | Los datos siguen disponibles y no se genera otra clave |
| DB-03 | Abrir varias veces en una misma sesión | Se reutiliza la misma clave y no se crean archivos adicionales |
| DB-04 | Dos solicitudes concurrentes de inicialización | Una única clave y una única base coherente; sin archivos parciales |
| DB-05 | Cierre ordenado de sesión | Room cierra y el material de clave en memoria se pone a cero |
| DB-06 | Inspección del archivo de base | No contiene cabecera SQLite en texto claro |
| DB-07 | Reinicio normal del dispositivo | La aplicación recupera la clave desde Keystore y abre la base |
| DB-08 | Permisos del directorio y archivos | Solo el contexto privado de la aplicación puede acceder |
| DB-09 | Existe una base SQLite previa sin cifrar y no hay clave protegida | Bloquear la apertura y no generar una clave nueva hasta ejecutar una migración explícita y verificada |

## 4. Estados de consistencia de clave y base

La prueba debe construir los estados de forma controlada, usando copias descartables:

| Estado | Archivo DB | Archivo clave | Alias Keystore | Comportamiento esperado |
|---|---|---|---|---|
| S-01 | Ausente | Ausente | Ausente | Permitir inicialización limpia |
| S-02 | SQLite sin cifrar válido | Ausente | Ausente | Bloquear la apertura; no generar una clave nueva hasta implementar y autorizar un flujo explícito de conversión |
| S-03 | Cifrada | Presente y válido | Presente | Abrir con clave existente |
| S-04 | Cifrada | Ausente | Ausente | Bloquear; nunca crear clave nueva ni sobrescribir |
| S-05 | Cifrada | Presente | Ausente | Bloquear; no eliminar ni recrear |
| S-06 | Cifrada | Ausente | Presente | Bloquear por estado inconsistente |
| S-07 | Archivo vacío | Ausente | Ausente | Tratar como estado desconocido; no asumir base nueva |
| S-08 | Archivo truncado | Ausente | Ausente | Bloquear; conservar evidencia |
| S-09 | SQLite válido sin cifrar | Temporal válido | Presente | No asumir que es una creación interrumpida: demostrar que no existen datos previos y que la conversión es explícita; de lo contrario, bloquear |
| S-10 | SQLite válido sin cifrar | Temporal corrupto | Presente | Descartar solo el temporal; permitir recuperación segura posterior |
| S-11 | Cifrada | Clave con etiqueta/MAC incorrecta | Presente | Rechazar autenticación; no regenerar |
| S-12 | Cifrada | Archivo de clave alterado | Presente | Rechazar integridad; conservar base y evidencia |
| S-13 | Ausente o SQLite sin cifrar | Ausente | Alias huérfano presente | Verificar el flujo real de recuperación; el camino normal debe bloquear o ejecutar recuperación controlada tras comprobar el estado de la base, nunca borrar una clave sin diagnóstico |

Las condiciones más importantes son S-02, S-04 y S-13: una base SQLite previa sin cifrar requiere migración explícita; perder la clave de una base cifrada no autoriza crear otra; y un alias huérfano debe tratarse mediante recuperación controlada, sin borrar datos ni material de seguridad por un camino no probado.

## 5. Interrupciones durante creación y apertura

Inyectar fallos después de cada fase:

1. Antes de generar la clave maestra.
2. Después de crear el alias en Keystore.
3. Después de generar la clave de base.
4. Después de cifrar el contenedor.
5. Durante la escritura del archivo temporal.
6. Después de sincronizar el archivo temporal.
7. Antes de promover el temporal.
8. Después de renombrar al archivo definitivo.
9. Durante la creación/apertura de Room.
10. Durante la primera transacción de escritura.

En cada punto se debe simular cierre de proceso o excepción, volver a abrir y comprobar que:
- No se crea una segunda clave incompatible.
- No se borra una base que pueda contener datos.
- Un archivo temporal solo se recupera si su autenticidad se valida.
- El estado desconocido se bloquea para diagnóstico, no se interpreta como instalación nueva.
- Los errores quedan registrados sin incluir claves ni datos sensibles.

## 6. Integridad criptográfica y manejo de errores

- Alterar un byte del contenedor de clave debe invalidar la autenticación AES-GCM.
- Cambiar versión, magic bytes, tamaño, IV o etiqueta debe provocar rechazo controlado.
- Simular Keystore sin alias, clave inaccesible o clave invalidada.
- Simular permisos insuficientes, almacenamiento lleno y fallo de escritura/renombrado.
- Verificar que las excepciones no incluyan material secreto en mensajes o logs.
- Verificar que los errores de clave no activen un fallback a SQLite sin cifrar.
- Verificar que una base cifrada nunca se abra con una clave distinta por reintento.
- Verificar que la clave se mantenga viva mientras SQLCipher la utiliza y se ponga a cero al cerrar.

No se considerará una prueba suficiente comprobar únicamente que el archivo tiene bytes aparentemente aleatorios. La apertura, lectura y escritura con la clave correcta, y el rechazo con clave incorrecta, deben verificarse.

## 7. Migraciones Room

Cuando se añadan entidades funcionales:

- Versionar el esquema y conservar el JSON de cada versión.
- Probar migración desde cada versión publicada que deba soportarse.
- Comparar recuentos, claves, relaciones, importes decimales y estados antes/después.
- Probar actualización interrumpida y reanudación.
- Rechazar migraciones destructivas en instalaciones con datos.
- Comprobar que la migración se ejecuta dentro de la base cifrada y no crea una copia temporal sin protección.
- Documentar el procedimiento de recuperación si la migración falla.

No se habilitará la alternativa de migración destructiva automática para datos contables.

## 8. Respaldo y restauración (cuando se implemente)

La base local y la clave del Android Keystore no deben tratarse como un único archivo portable.

Pruebas futuras obligatorias:
- Crear copia cifrada independiente de la clave operativa local.
- Detectar alteración del paquete y del manifiesto.
- Restaurar en el mismo dispositivo.
- Restaurar en otro dispositivo con nueva clave operativa.
- Rechazar paquete con versión o esquema incompatible.
- Confirmar que la restauración no reactiva usuarios, dispositivos ni sesiones revocadas.
- Verificar que un fallo de restauración no sobrescribe la base activa.
- Conciliar recuentos, saldos, documentos y huellas antes de habilitar uso.

Hasta implementar el formato de respaldo, estas pruebas quedan pendientes y no se afirmará que la base puede trasladarse entre teléfonos.

## 9. Matriz de plataformas

| Plataforma | Prueba necesaria | Estado |
|---|---|---|
| API 24 | Apertura, Keystore, SQLCipher y Room en versión mínima | Pendiente |
| Android 13 ARM32 | Apertura, lectura/escritura y rendimiento en dispositivo compatible | Pendiente |
| Redmi A2 Plus, 3 GB/64 GB | Instalación, ciclo de vida, memoria, base y recuperación | Pendiente |
| Emulador x86/x86_64 | Pruebas instrumentadas de integración | Pendiente |
| ABI armeabi-v7a en APK | Presencia de biblioteca nativa | CI verificada en el commit revisado |

El mínimo API 24 debe probarse con un entorno real o emulador adecuado. El test de empaquetado ARM32 de CI no sustituye el test de ejecución ARM32.

## 10. Automatización CI y evidencia

La CI deberá separar tareas:
- Compilación y pruebas JVM en cada PR.
- Pruebas instrumentadas Android en emulador compatible.
- Verificación de APK/AAB y bibliotecas nativas.
- Validación de esquemas Room versionados.
- Análisis de dependencias, licencias y vulnerabilidades.
- Generación de artefactos y reporte de resultados por commit.

Cada ejecución conservará versión del JDK, Gradle, Android SDK, dependencias, emulador/API, ABI y resultados. Las pruebas que no puedan ejecutarse en CI se registrarán como pruebas físicas pendientes, con dispositivo, versión, fecha y responsable.

## 11. Criterios para considerar estable la fundación

La persistencia local no se declarará estable hasta:
1. Superar DB-01 a DB-08.
2. Superar los estados críticos S-03 a S-12.
3. Superar interrupciones en cada fase de creación.
4. Probar que nunca se crea una clave nueva sobre una base cifrada existente.
5. Superar migraciones de esquema sin pérdida.
6. Ejecutar en API 24 y ARM32 físico.
7. Documentar limitaciones, fallos conocidos y procedimiento de recuperación.
8. Tener respaldo/restauración probados antes de habilitar datos contables reales de importancia.

La aprobación de esta etapa no certifica el sistema contable-financiero completo ni valida sus módulos de negocio.

## 12. Fuentes técnicas de referencia

- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Room migrations: https://developer.android.com/training/data-storage/room/migrating-db-versions
- SQLCipher for Android: https://github.com/sqlcipher/android-database-sqlcipher
- Android app backup: https://developer.android.com/identity/data/autobackup

