# Plan de arquitectura para red local multiusuario

> Documento de estudio asociado al Plan Maestro. Registra requisitos, alternativas y criterios de evaluación. No constituye una selección tecnológica definitiva ni autoriza todavía la implementación de la red.

**Estado:** investigación técnica preliminar  
**Plataforma cliente inicial:** Android  
**Compatibilidad futura:** Windows  
**Funcionamiento:** red local, sin Internet ni nube obligatoria

## 1. Objetivo

Definir una arquitectura que permita a varios usuarios trabajar con una misma instalación de ContaMovil ++ dentro de una red local, manteniendo la integridad de las operaciones, la seguridad, la trazabilidad y la continuidad del servicio.

La arquitectura debe admitir clientes Android desde la primera etapa y permitir incorporar Windows posteriormente sin crear un segundo sistema de reglas de negocio ni un protocolo incompatible.

Se conservará también el modo individual local. Este modo no debe confundirse con la modalidad multiusuario ni depender de que exista un servidor disponible.

## 2. Principios definidos

1. **Autoridad de datos:** en una instalación multiusuario habrá un nodo autoritativo responsable de confirmar las operaciones compartidas.
2. **Servicio de aplicación:** los clientes se comunicarán con el nodo mediante una interfaz de servicio documentada; no accederán directamente al archivo de base de datos.
3. **Integridad:** las operaciones relacionadas deberán confirmarse coordinadamente o recuperarse de forma segura.
4. **Sin conflictos silenciosos:** no se utilizará «la última escritura gana» para resolver cambios contables o financieros.
5. **Idempotencia:** los reintentos de una misma solicitud no podrán duplicar facturas, cobros, pagos, movimientos ni asientos.
6. **Seguridad:** cada usuario tendrá credenciales y permisos propios; la red local no se considerará confiable por el simple hecho de ser privada.
7. **Independencia de Internet:** autenticación operativa, procesamiento, consulta y respaldo local deberán funcionar sin servicios externos obligatorios.
8. **Compatibilidad multiplataforma:** las reglas de dominio y los contratos de comunicación no dependerán de Android ni de Windows.
9. **Trazabilidad:** se conservarán usuario, dispositivo, origen, fecha, identificador de operación, resultado y referencias relevantes.
10. **Recuperación:** los fallos de red, energía o proceso no podrán dejar operaciones parcialmente confirmadas.

## 3. Modelo lógico de referencia

La propuesta de estudio separa tres responsabilidades:

- **Nodo servidor:** aloja el servicio de aplicación, aplica las reglas de negocio, controla permisos y concurrencia y administra la persistencia compartida.
- **Clientes:** aplicaciones Android y, en una etapa posterior, Windows. Presentan la interfaz, validan datos de forma auxiliar y solicitan operaciones al servidor.
- **Persistencia:** base de datos gestionada exclusivamente por el nodo servidor. Los clientes no montan ni comparten su archivo mediante SMB, NAS u otro sistema de archivos de red.

El nodo servidor será la autoridad para las operaciones compartidas. Una confirmación local provisional del cliente no debe presentarse como una operación registrada definitivamente en el sistema.

## 4. Topologías que deben compararse

### 4.1 Ordenador Windows como servidor

**Ventajas a estudiar**
- Puede permanecer encendido durante la jornada y disponer de alimentación y conectividad más estables que un teléfono.
- Permite alojar el servicio y la base de datos en el mismo equipo.
- Puede servir simultáneamente como cliente de escritorio cuando se incorpore Windows.

**Riesgos y condiciones**
- Requiere instalar, actualizar y proteger el servicio.
- Deben estudiarse los permisos del usuario de Windows, el firewall, el inicio automático, las actualizaciones y las copias de seguridad.
- La aplicación Windows futura deberá poder funcionar como cliente sin depender de que su interfaz sea el propio servidor.

### 4.2 Equipo dedicado como servidor

**Ventajas a estudiar**
- Separa la disponibilidad del servicio del uso diario de los ordenadores.
- Puede ofrecer funcionamiento continuo y una ubicación estable para la base de datos.

**Riesgos y condiciones**
- Añade hardware, consumo eléctrico, mantenimiento y un punto adicional de soporte.
- Deben definirse requisitos mínimos, almacenamiento, protección eléctrica y procedimiento de recuperación.

### 4.3 Teléfono Android como servidor

**Ventajas a estudiar**
- Puede reducir el costo de entrada en instalaciones pequeñas.
- Permite iniciar una instalación local sin disponer de un ordenador servidor.

**Limitaciones**
- Android impone restricciones al funcionamiento prolongado en segundo plano.
- Un servicio en primer plano requiere una notificación visible y debe gestionar correctamente su ciclo de vida.
- El ahorro de batería, la suspensión, el reinicio del dispositivo, la pérdida de Wi-Fi y las restricciones del fabricante pueden afectar la disponibilidad.
- No debe prometerse disponibilidad continua equivalente a un servidor dedicado.

**Criterio preliminar:** conservar esta modalidad como alternativa que debe probarse, pero no asumirla como la opción recomendada para instalaciones que necesiten servicio continuo.

### 4.4 Modo individual

El modo individual seguirá siendo una instalación local. No se convertirá automáticamente en servidor de red ni se expondrá la base de datos local a otros dispositivos.

## 5. Comunicación entre clientes y servidor

### 5.1 Alternativas

Se evaluarán principalmente:

- **HTTP con API REST y JSON:** opción inicial por su sencillez de diagnóstico, interoperabilidad y disponibilidad de clientes en Android y Windows.
- **gRPC:** alternativa para contratos tipados y comunicación eficiente, que requiere estudiar compatibilidad, herramientas, diagnóstico y necesidades de clientes Windows.
- **WebSocket o mecanismo equivalente:** posible complemento para notificaciones y actualización de información, no sustituto de las operaciones transaccionales autenticadas.

La selección debe considerar el volumen real de datos, la latencia de una red Wi-Fi modesta, la facilidad de mantenimiento y la posibilidad de evolucionar el protocolo.

### 5.2 Requisitos del contrato

Cada solicitud de escritura deberá contemplar, como mínimo:

- Identificador único de solicitud/operación.
- Identidad autenticada del usuario y del dispositivo.
- Tipo de operación y versión del contrato.
- Referencias a documentos o registros de origen.
- Datos necesarios para validar la operación.
- Clave de idempotencia para reintentos.
- Respuesta con estado definitivo, identificador y referencias de los efectos registrados.

Los errores deberán distinguir entre falta de conexión, autenticación, autorización, validación, conflicto, operación ya procesada y fallo interno recuperable.

## 6. Tecnologías de servidor candidatas

### 6.1 Kotlin/JVM con Ktor

Es una candidata por la base Kotlin existente y por permitir compartir modelos y herramientas entre Android y servicios JVM. Debe verificarse el empaquetado, el motor de servidor, el ciclo de vida en Android y la distribución futura para Windows.

No se considera todavía una elección aprobada.

### 6.2 .NET con ASP.NET Core

Es una alternativa multiplataforma para alojar un servicio en Windows o Linux. Puede ser adecuada para un servidor independiente, pero introduce otro ecosistema respecto a la base Android/Kotlin. Deben medirse el costo de mantener dos implementaciones, los contratos compartidos y la experiencia de desarrollo.

### 6.3 Criterios de decisión

La comparación deberá medir:
- Compatibilidad con Android ARM32 cuando el teléfono actúe como servidor.
- Despliegue y mantenimiento en Windows.
- Consumo de memoria y CPU.
- Seguridad y soporte TLS.
- Facilidad de pruebas automatizadas.
- Madurez de bibliotecas y actualizaciones.
- Reutilización de modelos sin acoplar la lógica de negocio a la interfaz.
- Diagnóstico de errores y recuperación del servicio.

## 7. Persistencia compartida

La base de datos debe residir y ejecutarse en el nodo servidor.

No se utilizará SQLite compartido directamente entre dispositivos ni se abrirá el archivo de base de datos a través de una carpeta de red. El modo WAL de SQLite no convierte un archivo en una base de datos cliente-servidor y no es apropiado para que varios equipos accedan al mismo archivo sobre una red.

Se compararán estas líneas:

1. **SQLite/SQLCipher en el nodo servidor:** puede ser suficiente para una instalación pequeña si todas las lecturas y escrituras se ejecutan en el mismo equipo y el servicio serializa/controla correctamente las operaciones. Deben validarse concurrencia, respaldo, recuperación, límites y empaquetado para cada plataforma.
2. **Motor cliente-servidor, por ejemplo PostgreSQL:** alternativa para instalaciones con mayor concurrencia, varios clientes y necesidades de operación continua. Deben estudiarse requisitos de memoria, almacenamiento, administración, instalación y recuperación.

La elección no se hará solo por facilidad de integración con la base Android actual. Debe considerar el tamaño esperado de las instalaciones, el perfil del piloto y la operación real en hardware modesto.

La compatibilidad de SQLCipher, sus bibliotecas nativas y el empaquetado ARM32/Windows deberá verificarse antes de reutilizarlo fuera del caso Android actual.

## 8. Seguridad de la red local

La red Wi-Fi o Ethernet local no se tratará como una frontera de seguridad suficiente.

Requisitos a especificar:

- Cifrado de las comunicaciones mediante TLS, también dentro de la LAN.
- Proceso seguro de incorporación o emparejamiento de un dispositivo cliente.
- Credenciales individuales, revocación de sesiones y cierre de acceso perdido.
- Autorización en el servidor para cada operación; ocultar un botón en la interfaz no equivale a controlar permisos.
- Roles y permisos por módulo, acción y alcance organizativo cuando corresponda.
- Protección de secretos y claves, rotación y recuperación documentadas.
- Limitación de intentos, registro de eventos relevantes y alertas ante accesos anómalos.
- Respaldo cifrado y procedimiento de restauración probado.
- Descubrimiento de servidores sin divulgar información sensible ni permitir que un servidor falso suplante al legítimo.

Debe definirse cómo se confiará inicialmente en el certificado del servidor, cómo se renovará y cómo se recuperará el acceso si cambia el equipo servidor.

## 9. Descubrimiento y conexión

Se estudiarán dos mecanismos complementarios:

- **Conexión configurada:** dirección o nombre del servidor introducido o registrado por un administrador.
- **Descubrimiento local:** mecanismo como mDNS u otro método limitado a la red local, con confirmación explícita de identidad antes de confiar en el servidor.

El descubrimiento no sustituye la autenticación. Los clientes deberán poder conectarse manualmente si el router bloquea multicast o el descubrimiento automático no está disponible.

También se evaluará el impacto de los permisos de red local de Android en las versiones objetivo, incluidos los cambios de permisos previstos para versiones recientes de Android.

## 10. Desconexión y operaciones pendientes

La pérdida de conexión debe tener reglas explícitas:

- Las consultas pueden mostrar datos locales en caché, indicando su fecha y condición de desactualización.
- Una operación que requiera autoridad del servidor no se presentará como confirmada hasta recibir la confirmación definitiva.
- Las solicitudes reintentables conservarán un identificador estable para evitar duplicaciones.
- Las operaciones pendientes podrán quedar en una cola local claramente identificada, pero su ejecución posterior requerirá volver a validar permisos, período, disponibilidad y estado de los registros.
- No se permitirá que dos clientes desconectados confirmen por separado cambios incompatibles sobre el mismo saldo o documento.
- Los conflictos se resolverán mediante reglas explícitas del dominio y revisión autorizada, nunca por sobrescritura silenciosa.

Queda pendiente definir qué operaciones podrán prepararse sin conexión, cuáles exigirán conexión inmediata y qué datos podrán consultarse en caché según el perfil de seguridad.

## 11. Concurrencia, transacciones y trazabilidad

El servidor deberá controlar las operaciones concurrentes. El diseño técnico evaluará:

- Transacciones atómicas para todos los efectos que deban confirmarse juntos.
- Restricciones de unicidad e idempotencia en persistencia, no solo en la interfaz.
- Bloqueo o control optimista de versiones según el tipo de registro.
- Detección de cambios obsoletos antes de confirmar.
- Registro de auditoría resistente a modificaciones ordinarias.
- Reversos y correcciones vinculados a la operación original.
- Recuperación tras cierre inesperado del proceso o pérdida de alimentación.

Los movimientos contables y financieros no podrán duplicarse por reintentos de red ni quedar separados de sus efectos operativos correspondientes.

## 12. Respaldo y continuidad

El plan deberá contemplar:

1. Copia coherente de la base de datos y de los archivos asociados.
2. Protección de las claves necesarias para restaurar los datos, sin guardar secretos junto al respaldo sin protección.
3. Copias automáticas configurables y copias manuales bajo autorización.
4. Exportación a un medio externo sin depender de Internet.
5. Verificación de integridad y registro del resultado de cada respaldo.
6. Restauración en otro equipo y comprobación de datos, permisos y referencias.
7. Procedimiento de migración al cambiar de servidor.
8. Definición de objetivos de pérdida máxima de datos y tiempo de recuperación (RPO/RTO) según el piloto.

Un respaldo no se considerará válido hasta que se haya probado su restauración.

## 13. Requisitos específicos de Android

Si Android funciona como cliente:
- Gestionar permisos de red local según la versión de Android.
- Mostrar estados claros de conexión, servidor y operaciones pendientes.
- Recuperar sesiones de forma segura sin almacenar contraseñas en texto plano.
- Evitar bloquear la interfaz durante operaciones de red.

Si Android funciona como servidor:
- Evaluar servicio en primer plano, notificación persistente y restricciones de inicio desde segundo plano.
- Gestionar suspensión, ahorro de batería, reinicio, cierre del proceso y reconexión Wi-Fi.
- Mantener el servicio fuera del hilo principal.
- Definir qué ocurre cuando el usuario detiene el servicio o apaga el teléfono.
- Medir consumo y estabilidad durante jornadas prolongadas en el dispositivo de referencia y en otros equipos compatibles.

No se dará por garantizado el funcionamiento continuo en Android sin pruebas físicas representativas.

## 14. Compatibilidad futura con Windows

Windows deberá poder desempeñar dos papeles sin bifurcar las reglas del sistema:

1. **Cliente:** interfaz de escritorio que consume los mismos contratos de servicio que Android.
2. **Servidor:** alojamiento del servicio y de la persistencia compartida cuando esa topología sea seleccionada.

Las reglas de dominio, validaciones, permisos, idempotencia y estados deben mantenerse en el núcleo de aplicación/servicio, no duplicarse en cada interfaz.

Se deberán validar las versiones de Windows que finalmente se soporten, el empaquetado, el inicio del servicio, el firewall, los certificados, las actualizaciones, los registros y el procedimiento de respaldo. La versión mínima de Windows aún no está definida.

## 15. Rendimiento y dimensionamiento

No se fijarán requisitos de hardware sin pruebas. El estudio deberá construir escenarios representativos con:

- Número de usuarios simultáneos.
- Volumen de documentos, líneas, movimientos y registros históricos.
- Consultas e informes habituales.
- Operaciones de cierre y procesos de mayor carga.
- Tamaño de respaldos y tiempo de restauración.
- Calidad y latencia de la red local.

Se medirá memoria, CPU, almacenamiento, latencia y tasa de errores. El dispositivo Redmi A2 Plus ARM32 seguirá siendo referencia para el cliente Android, pero no se asumirá que sea un servidor adecuado para toda instalación.

## 16. Matriz preliminar de topologías

| Modalidad | Uso previsto | Evaluación inicial |
|---|---|---|
| Windows como servidor | Instalaciones con ordenador disponible y necesidad de servicio estable | Candidata prioritaria para el primer piloto multiusuario, pendiente de validar |
| Equipo dedicado | Instalaciones con varios puestos y disponibilidad continua | Candidata para despliegues más exigentes; requiere costo y mantenimiento adicionales |
| Android como servidor | Instalaciones pequeñas o provisionales | Alternativa condicionada a pruebas de estabilidad, batería y ciclo de vida |
| Modo individual local | Un usuario y una instalación local | Debe conservarse como modalidad independiente |

Esta matriz expresa prioridades de estudio, no una restricción definitiva de producto.

## 17. Plan de investigación y validación

Antes de implementar la red se deberán completar estas tareas:

1. Definir el perfil del primer piloto: cantidad de usuarios, dispositivos, operaciones y horario de servicio.
2. Comparar las topologías Windows, equipo dedicado y Android servidor.
3. Seleccionar protocolo y definir contratos versionados.
4. Comparar SQLite/SQLCipher alojado en un solo nodo con un motor cliente-servidor.
5. Evaluar Ktor/JVM frente a ASP.NET Core u otra alternativa con pruebas equivalentes.
6. Diseñar autenticación, emparejamiento, TLS, roles y revocación.
7. Definir operaciones permitidas sin conexión y reglas de cola/reintento.
8. Especificar concurrencia, idempotencia, transacciones y recuperación.
9. Definir descubrimiento local y alternativa de conexión manual.
10. Probar respaldo, restauración y migración del nodo.
11. Medir rendimiento en ARM32, Windows y el hardware servidor previsto.
12. Revisar requisitos normativos y de certificación aplicables a la topología elegida.

La validación incluirá pruebas de desconexión durante una operación, reintentos, solicitudes duplicadas, cambios concurrentes, caída del servidor, reinicio, restauración y pérdida de permisos o credenciales.

## 18. Decisiones pendientes

- Ubicación y tipo del nodo autoritativo para el primer piloto.
- Si Windows será la topología recomendada inicial o solo una opción.
- Si se admitirá Android como servidor en la primera versión multiusuario.
- Tecnología definitiva del servicio.
- Protocolo definitivo y política de versionado.
- Motor de base de datos del servidor y estrategia de cifrado.
- Mecanismo de certificados, emparejamiento y descubrimiento.
- Alcance de trabajo sin conexión y política de caché.
- Límites de usuarios simultáneos y requisitos mínimos de hardware.
- RPO/RTO, frecuencia de respaldos y procedimiento de recuperación.
- Versiones de Windows y Android que se soportarán en cada modalidad.
- Requisitos técnicos y normativos que deba satisfacer la instalación multiusuario.

## 19. Criterio para aprobar la arquitectura de red

La arquitectura podrá proponerse para aprobación cuando:

- Las alternativas hayan sido comparadas con pruebas reproducibles y criterios explícitos.
- Exista un modelo claro de autoridad de datos y responsabilidades de cada nodo.
- Android y Windows puedan utilizar los mismos contratos de negocio.
- La seguridad de red, identidad, permisos y certificados esté especificada.
- Las reglas de desconexión, concurrencia e idempotencia estén definidas.
- La persistencia, el respaldo y la restauración hayan sido probados.
- Se hayan medido rendimiento y estabilidad en el hardware del piloto.
- Se hayan identificado las validaciones normativas y de certificación necesarias.

Hasta entonces, este documento registra una dirección de diseño y un plan de investigación; no declara seleccionada una tecnología, una topología ni una implementación.
