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


## 20. Modelo de transacciones e integridad concurrente

La persistencia y el servicio deberán proteger las operaciones aunque varios usuarios actúen simultáneamente. La interfaz no será la autoridad final de integridad.

### 20.1 Unidad de operación

Cada comando de negocio tendrá una unidad transaccional definida. Cuando una acción produzca efectos que deban ser coherentes entre dominios, estos efectos se confirmarán dentro de la misma transacción local del servidor o mediante un mecanismo de coordinación explícito que garantice recuperación completa.

Ejemplo: confirmar una venta podrá implicar el documento de venta, sus detalles, la salida de inventario, la cuenta por cobrar y el asiento contable correspondiente. El alcance exacto dependerá de las reglas del dominio, pero nunca se confirmará solo una parte de los efectos obligatorios.

No se mantendrán transacciones abiertas mientras el usuario completa formularios, confirma diálogos o espera la red. La validación interactiva ocurre antes; la comprobación definitiva y la escritura ocurren dentro de una transacción breve en el servidor.

### 20.2 Aislamiento y concurrencia

Se evaluarán los niveles de aislamiento disponibles en el motor seleccionado. En PostgreSQL, `READ COMMITTED` es el nivel predeterminado; `REPEATABLE READ` ofrece una vista estable durante la transacción y `SERIALIZABLE` impide anomalías de serialización, pero puede abortar transacciones concurrentes que deban repetirse desde el inicio.

No se impondrá `SERIALIZABLE` indiscriminadamente a todas las operaciones. La elección será por caso de uso y se justificará mediante pruebas de concurrencia, rendimiento y corrección.

Se combinarán, según corresponda:
- Restricciones de base de datos para invariantes que no deben violarse.
- Actualización condicional por versión para evitar sobrescrituras.
- Bloqueos de fila para recursos compartidos que requieran exclusión.
- Transacciones serializables para operaciones cuyo conjunto de lecturas/escrituras lo justifique.
- Reintento controlado de la transacción completa ante fallos transitorios reconocidos.

Los bloqueos se adquirirán en un orden estable y se mantendrán el menor tiempo posible. Nunca se esperará una interacción humana con bloqueos abiertos.

### 20.3 Control optimista de edición

Los documentos editables tendrán un número de versión o validador equivalente. El cliente enviará la versión que leyó. El servidor solo aplicará la modificación si sigue siendo la versión vigente.

Si otro usuario modificó el documento, el servidor rechazará la actualización y devolverá información suficiente para recargar y comparar. La aplicación no reemplazará automáticamente el documento ni mezclará campos sin reglas explícitas.

En una API HTTP se podrá utilizar ETag/If-Match o un mecanismo equivalente del contrato. Un fallo de precondición deberá diferenciarse de un error de validación y de un bloqueo temporal.

### 20.4 Idempotencia de comandos

Cada comando de escritura incluirá un identificador de solicitud generado por el cliente y estable durante todos los reintentos de esa misma intención.

El servidor registrará la clave dentro del ámbito adecuado (instalación/entidad/usuario o cliente, según el diseño final), junto con una huella del contenido, estado de procesamiento y resultado definitivo.

Reglas:
- Misma clave y mismo contenido ya completado: devolver el resultado original sin repetir efectos.
- Misma clave y contenido diferente: rechazar como uso incorrecto de la clave.
- Misma clave todavía en procesamiento: informar que la solicitud sigue pendiente o en conflicto; no iniciar otra ejecución.
- Nueva intención del usuario: generar una clave nueva.
- La clave y el resultado deben persistir de forma coordinada con la operación para sobrevivir reinicios.

La duración de conservación de claves, resultados y registros se definirá atendiendo a auditoría, respaldo y volumen de datos. La idempotencia no sustituye las restricciones de unicidad del dominio.

### 20.5 Restricciones y numeración

Los números de documentos, códigos únicos y relaciones críticas se asignarán y validarán en el servidor dentro de una operación segura. No se utilizará el patrón inseguro de leer el máximo número existente y sumarle uno sin protección frente a concurrencia.

Las restricciones únicas de base de datos serán la última barrera frente a duplicados. La aplicación convertirá sus fallos en respuestas de dominio comprensibles, sin ocultarlos ni repetir indiscriminadamente operaciones que puedan tener errores permanentes.

Los números consumidos por una operación fallida podrán dejar huecos si el mecanismo de numeración del motor lo requiere; no se prometerá una secuencia sin huecos hasta definir y validar el requisito normativo y operativo.

### 20.6 Reintentos y errores recuperables

Ante fallos de serialización o interbloqueo, el servidor podrá repetir la transacción completa un número limitado de veces, con espera progresiva y registro técnico. No repetirá solo la última sentencia ni reutilizará decisiones tomadas sobre una lectura obsoleta.

Los errores permanentes —permisos, período cerrado, saldo insuficiente, documento inválido, clave duplicada con contenido diferente— no se reintentarán automáticamente.

Si el cliente pierde la respuesta después de que el servidor haya confirmado la operación, consultará el estado mediante el identificador original o repetirá exactamente la solicitud idempotente. Nunca creará otra operación para resolver la incertidumbre.

### 20.7 Trazabilidad y correcciones

Cada operación confirmada conservará un identificador único, usuario, dispositivo, fecha/hora del servidor, origen, estado, referencias y efectos producidos. Las correcciones posteriores se registrarán como nuevas operaciones vinculadas a la original, de acuerdo con las reglas del dominio; no se borrará silenciosamente el historial de operaciones confirmadas.

### 20.8 Escenarios mínimos de prueba

- Dos usuarios editan el mismo documento y uno intenta guardar una versión obsoleta.
- Dos usuarios consumen simultáneamente existencias limitadas.
- Dos usuarios solicitan el mismo número o código.
- El cliente reintenta una venta tras perder la respuesta del servidor.
- Se repite una clave idempotente con contenido distinto.
- Se produce un interbloqueo entre operaciones que afectan varios registros.
- Una transacción falla después de escribir algunos efectos, antes de confirmar.
- El servidor se detiene durante una operación y se reinicia.
- Una operación compuesta se confirma y el cliente se desconecta antes de recibir la respuesta.

## 21. Contrato de API para comandos y consultas

La API deberá separar consultas de comandos de escritura, aunque ambos utilicen el mismo servicio autenticado.

### 21.1 Comandos

Un comando representa una intención de negocio, no una orden directa de modificar tablas. Ejemplos: registrar venta, confirmar recepción, contabilizar comprobante, registrar cobro, anular documento mediante el flujo permitido.

Cada comando incluirá:
- Identificador de solicitud/idempotencia.
- Versión del contrato.
- Identidad autenticada derivada de la sesión; el cliente no podrá declarar libremente otro usuario.
- Identificador del dispositivo o sesión registrada.
- Identificador de la entidad/instalación y ámbito organizativo autorizado.
- Datos del comando y referencias de origen.
- Versión esperada de los documentos que se modifican, cuando corresponda.

La respuesta incluirá el estado definitivo, identificador de operación, referencias creadas o actualizadas, nuevas versiones y avisos relevantes. El cliente no interpretará la recepción HTTP como confirmación si el resultado de negocio indica pendiente o rechazado.

### 21.2 Consultas

Las consultas no producirán efectos contables. Deberán aplicar permisos y ámbito organizativo en el servidor, permitir paginación y filtros controlados, y devolver metadatos suficientes para indicar cuándo se generaron los datos y si representan una vista actual o una caché.

Las consultas grandes e informes se diseñarán para no bloquear innecesariamente las operaciones de escritura.

### 21.3 Versionado y compatibilidad

La API tendrá versionado explícito y política de compatibilidad. Los cambios incompatibles requerirán una nueva versión o una transición documentada. El servidor deberá identificar versiones de cliente compatibles y rechazar de forma clara clientes demasiado antiguos cuando no sea seguro procesar sus comandos.

Los contratos serán independientes de la interfaz Android o Windows. Se evitará exponer directamente entidades internas de persistencia como formato público de API.

### 21.4 Respuestas de conflicto y error

Se distinguirán al menos:
- Error de autenticación o sesión vencida.
- Falta de autorización.
- Validación de negocio.
- Recurso inexistente o no visible para el usuario.
- Conflicto por versión obsoleta.
- Solicitud duplicada ya procesada.
- Solicitud con clave idempotente reutilizada con otro contenido.
- Solicitud en procesamiento.
- Conflicto de concurrencia o bloqueo temporal.
- Error interno y servicio no disponible.

Las respuestas tendrán códigos estables, identificador de correlación y mensaje seguro para el usuario. No expondrán consultas SQL, rutas internas, secretos ni datos de otros usuarios.

### 21.5 Notificaciones

Las notificaciones en tiempo real podrán informar que existen cambios, pero no serán la fuente de verdad. Si un cliente pierde una notificación, podrá recuperar el estado mediante consultas autenticadas. WebSocket u otro canal persistente será complementario a los comandos transaccionales y no podrá confirmar operaciones por sí solo.



## 22. Evaluación específica de Android como nodo servidor

Android servidor seguirá siendo una modalidad experimental hasta superar pruebas físicas prolongadas. Un servicio en primer plano mejora la visibilidad y continuidad de una tarea iniciada por el usuario, pero no convierte el teléfono en un servidor administrado con disponibilidad garantizada.

Condiciones conocidas que deben reflejarse en el diseño:
- Desde Android 12, las aplicaciones que apuntan a API 31 o superior tienen restricciones para iniciar servicios en primer plano cuando están en segundo plano, salvo excepciones definidas por el sistema.
- Desde Android 14, los servicios en primer plano deben declarar el tipo apropiado y los permisos específicos correspondientes.
- El servicio deberá iniciarse mediante una acción explícita y visible del usuario/administrador, mantener notificación persistente cuando corresponda y ofrecer controles claros de estado y detención.
- El sistema deberá recuperarse de reinicio, cierre del proceso, pérdida de Wi-Fi, ahorro de batería y restricciones del fabricante; no se asumirá que todos esos eventos permiten recuperación automática.
- La aplicación deberá advertir que detener el servicio, apagar el dispositivo o perder conectividad interrumpe el acceso de los demás clientes.
- No se recomendará esta modalidad para una instalación que requiera disponibilidad continua, salvo que el dispositivo, su alimentación y las pruebas operativas justifiquen esa decisión.

Para clientes Android que se conecten a un servidor LAN, el acceso a la red local deberá adaptarse al nivel de SDK objetivo. Android 17 (API 37) requiere declarar y solicitar el permiso de tiempo de ejecución `ACCESS_LOCAL_NETWORK` para aplicaciones que apunten a API 37 o superior y accedan a dispositivos de la LAN. La denegación o revocación deberá producir un estado explicativo y permitir reintentar después de conceder el permiso.

El descubrimiento automático (por ejemplo, mDNS) también está sujeto a las restricciones de acceso LAN. Por ello, la conexión manual mediante dirección/nombre del servidor seguirá siendo una alternativa, aunque no elimina la necesidad del permiso cuando la aplicación accede directamente a la LAN.

Estas restricciones se verificarán con el SDK objetivo real y en dispositivos físicos. No se diseñará la función suponiendo que el comportamiento de una versión Android antigua será idéntico al de Android 17.

## 23. Cifrado en reposo y protección de respaldos

El cifrado de comunicaciones y el cifrado de datos almacenados son controles diferentes y ambos deberán cubrirse.

### 23.1 Datos almacenados en el servidor

Si se selecciona PostgreSQL, TLS protegerá la comunicación entre clientes y servidor, pero no cifrará por sí solo los archivos de la base de datos cuando están almacenados. Se evaluará cifrado de volumen o disco completo en el sistema operativo del servidor, con protección y recuperación de claves.

En Windows se estudiará BitLocker cuando esté disponible en la edición y hardware elegidos. En Linux se evaluarán mecanismos de cifrado de bloque/volumen como LUKS. La selección final dependerá de la plataforma mínima del servidor, administración, arranque, recuperación y facilidad de soporte.

El cifrado de volumen protege principalmente ante pérdida o robo del equipo o de sus unidades cuando están apagadas. No sustituye permisos estrictos, seguridad del sistema operativo, autenticación de base de datos ni protección frente a un administrador o proceso comprometido mientras el volumen está desbloqueado.

### 23.2 Tráfico y autenticación

Las conexiones de clientes deberán exigir TLS. Se estudiará autenticación SCRAM para credenciales PostgreSQL y, si el modelo de emparejamiento lo justifica, certificados de cliente además de la verificación del certificado del servidor.

No se enviarán contraseñas ni tokens en texto claro. Los secretos no se registrarán en logs ni se incluirán en respaldos de configuración sin protección.

### 23.3 Respaldos cifrados

Todo respaldo que salga del volumen protegido deberá cifrarse antes de almacenarse o transportarse. La clave de cifrado del respaldo deberá gestionarse separadamente del archivo respaldado, con procedimiento de recuperación y rotación documentados.

La restauración deberá poder realizarse sin depender de la cuenta personal de un desarrollador ni de un servicio de nube. La pérdida de la clave de recuperación debe considerarse un riesgo de pérdida irreversible de datos y probarse el procedimiento de custodia.

### 23.4 Estrategias de respaldo PostgreSQL

Se distinguirán:
- Exportaciones lógicas (por ejemplo, pg_dump), útiles para exportar una base de datos y coherentes aunque existan usuarios trabajando; no son por sí solas la estrategia completa de respaldo continuo de un servidor de producción.
- Copias base del clúster mediante pg_basebackup, que pueden realizarse mientras el servidor está en uso.
- Archivado continuo de WAL junto con una copia base, cuando los objetivos RPO/RTO justifiquen recuperación a un punto en el tiempo.

No se impondrá desde el primer piloto una arquitectura de archivado continuo si el tamaño y el nivel de servicio no la justifican. Sí se exigirá un respaldo automatizable, cifrado, verificable y con restauración ensayada. La política deberá definir frecuencia, retención, destino externo, espacio necesario y tiempo de recuperación.

### 23.5 Pruebas obligatorias

- Restaurar un respaldo cifrado en un equipo distinto.
- Verificar que una copia robada o extraída del medio no pueda abrirse sin la clave.
- Comprobar recuperación si se pierde el equipo servidor.
- Comprobar custodia y recuperación de las claves sin almacenarlas junto al respaldo.
- Verificar que los respaldos no contengan sesiones, tokens o secretos operativos innecesarios.
- Medir duración y espacio de copia/restauración con volúmenes representativos.



## 24. Persistencia común y diferencias entre SQLite y PostgreSQL

La lógica de negocio podrá compartirse, pero no se asumirá que un único esquema SQL o un único conjunto de consultas será idéntico en SQLite y PostgreSQL.

### 24.1 Separación por capas

Se estudiará una arquitectura con:
- Modelo de dominio y reglas de negocio comunes.
- Casos de uso independientes de la base de datos y de la interfaz.
- Contratos de repositorio definidos por el dominio de aplicación.
- Adaptador de persistencia local para SQLite/Room.
- Adaptador de persistencia del servidor para PostgreSQL, si esta alternativa se selecciona.
- Contratos de API que transporten comandos y resultados, no entidades Room ni objetos internos de PostgreSQL.

La capa de dominio no deberá depender de anotaciones Room, SQL específico, tipos propios de PostgreSQL ni detalles de Android. Las implementaciones de persistencia podrán diferir internamente, pero deberán superar las mismas pruebas de comportamiento del dominio.

### 24.2 Esquemas y migraciones independientes

Cada motor tendrá su propio esquema físico y secuencia de migraciones. No se intentará forzar una migración SQL idéntica entre SQLite y PostgreSQL cuando sus capacidades o tipos difieran.

Las versiones de esquema deberán estar registradas y controladas. Las migraciones serán incrementales, reproducibles y probadas con datos de versiones anteriores. Room permite exportar esquemas y probar migraciones; esa práctica se mantendrá para la base local. El servidor tendrá su propio historial de migraciones versionadas y pruebas de actualización.

### 24.3 Importes y precisión decimal

Los importes, precios, cantidades y tasas no se representarán mediante coma flotante binaria para cálculos contables.

PostgreSQL dispone de `NUMERIC/DECIMAL` de precisión exacta, recomendado para importes y cantidades que requieren exactitud. SQLite utiliza afinidades de almacenamiento y no ofrece un tipo decimal fijo equivalente; por tanto, la implementación local deberá utilizar una representación exacta y explícita, como texto decimal canónico o coeficiente entero más escala, según el dominio.

Las reglas de redondeo, escala, precisión, comparación y conversión se definirán en el dominio y se probarán con los mismos casos para ambos adaptadores. No se delegará una regla contable crítica a comportamientos implícitos distintos de cada motor.

### 24.4 Pruebas de equivalencia

Las mismas pruebas de contrato se ejecutarán contra ambos adaptadores cuando existan. Incluirán:
- Importes y cantidades con distintas escalas.
- Límites de precisión y redondeo.
- Ordenación, filtros y búsquedas.
- Unicidad y relaciones.
- Transacciones y reversos.
- Migraciones con conservación de datos.
- Comportamiento ante errores y concurrencia.

Si una operación requiere semántica distinta entre motores, deberá quedar encapsulada y documentada; no se permitirá una divergencia silenciosa del resultado de negocio.

### 24.5 Decisión pendiente

Mantener SQLite local y PostgreSQL en red es técnicamente posible, pero implica dos adaptadores, dos esquemas y dos cadenas de migración. Su costo de mantenimiento se comparará con la alternativa de utilizar el mismo motor cliente-servidor también en modo individual, si esta opción resulta viable para Android y el dispositivo de referencia.

No se selecciona todavía una estrategia única de motores.

## 25. Migración de una instalación individual a una instalación multiusuario

La conversión de una instalación individual a una instalación con servidor será una migración controlada, no una sincronización automática ni una copia directa del archivo de base de datos.

El procedimiento deberá contemplar:

1. Verificar versión de la aplicación y del esquema local.
2. Crear y validar un respaldo recuperable de la instalación de origen.
3. Identificar entidad, períodos, usuarios, nomencladores y datos que se migrarán.
4. Comprobar integridad referencial, documentos incompletos, duplicados y saldos antes de transferir.
5. Preparar la instalación de destino y validar que su configuración organizativa sea compatible.
6. Generar un paquete de migración con identificador único, versión de formato, origen, fecha y manifiesto de contenido.
7. Transferirlo por un canal autenticado y cifrado.
8. Importar en una operación controlada, con registro de progreso y capacidad de reanudar sin duplicar registros.
9. Mantener correspondencia entre identificadores de origen y destino y conservar referencias históricas.
10. Comparar cantidades de registros, saldos, documentos, movimientos y totales de control.
11. Obtener confirmación autorizada de la validación antes de habilitar la nueva instalación.
12. Conservar el origen en modo protegido/solo lectura hasta que el responsable acepte la migración y se defina su archivo o retiro.

La migración deberá ser idempotente: repetir la carga del mismo paquete no duplicará datos. Una carga con el mismo identificador y contenido diferente deberá rechazarse.

No se fusionarán automáticamente dos bases locales independientes con operaciones potencialmente incompatibles. Ese escenario requiere un proceso específico de conciliación, resolución de identidades, documentos duplicados y saldos.

La migración deberá preservar auditoría, fechas, usuarios de origen cuando puedan identificarse, referencias documentales y vínculos entre operaciones. Si un dato no puede conservarse exactamente, se registrará como incidencia y no se descartará silenciosamente.

## 26. Validación de compatibilidad entre motores

Antes de aprobar dos motores distintos se construirá una prueba de concepto acotada que implemente los mismos casos de uso sobre SQLite/Room y PostgreSQL.

La evaluación incluirá:
- Equivalencia de cálculos y reglas de negocio.
- Compatibilidad de identificadores, fechas, horas, decimales y valores nulos.
- Diferencias en restricciones, índices, transacciones y bloqueos.
- Migraciones de esquema independientes.
- Rendimiento en dispositivo Android ARM32 y equipo servidor previsto.
- Complejidad de pruebas, mantenimiento y diagnóstico.
- Exportación/importación entre motores y recuperación ante interrupciones.

La prueba no autoriza todavía integrar un motor nuevo en la aplicación. Su resultado servirá para decidir si el costo de dos adaptadores es aceptable o si conviene reducir la cantidad de motores soportados.



## 27. Comparación de topologías y tecnologías para el piloto

La comparación se realizará separando dos decisiones: dónde se aloja el nodo autoritativo y qué tecnología ejecuta el servicio. No se elegirá una tecnología solo porque facilite una topología concreta.

### 27.1 Topologías

| Criterio | Windows como servidor | Equipo dedicado | Android como servidor |
|---|---|---|---|
| Disponibilidad durante la jornada | Buena si el equipo permanece encendido y administrado | Potencialmente la mejor si se dimensiona y mantiene correctamente | Variable; depende del ciclo de vida Android, batería, fabricante y usuario |
| Costo inicial | Bajo si ya existe un ordenador adecuado | Mayor si hay que adquirir equipo | Bajo si ya existe un teléfono compatible |
| Mantenimiento | Requiere instalación, actualizaciones, firewall y respaldo | Requiere administración del equipo y del sistema operativo | Requiere controlar batería, suspensión, permisos, reinicios y restricciones del fabricante |
| Separación entre servidor y puesto de trabajo | Parcial; el mismo equipo puede ser cliente | Alta | Alta respecto a puestos Windows, pero el teléfono puede ser de uso diario |
| Recuperación tras fallo del dispositivo | Depende de respaldos y equipo alternativo | Depende de redundancia o equipo de sustitución | Depende de disponibilidad del teléfono y recuperación del almacenamiento |
| Escalabilidad | Adecuada para piloto y crecimiento moderado, sujeto a pruebas | Adecuada si el hardware se dimensiona | Limitada por recursos y continuidad del dispositivo |
| Prioridad propuesta | Primera opción del piloto si ya hay equipo adecuado | Opción preferida cuando se exige servicio separado y continuo | Alternativa experimental o instalación pequeña no crítica |

Esta tabla es una valoración cualitativa, no una medición de rendimiento. No se fijan requisitos de CPU, RAM o almacenamiento hasta definir el perfil real del piloto y ejecutar pruebas.

### 27.2 Tecnologías de servicio

**Kotlin/JVM con Ktor**
- Ventaja: continuidad con Kotlin y posibilidad de compartir modelos y contratos cuidadosamente seleccionados.
- Despliegue: puede empaquetarse como JAR autocontenido o aplicación JVM ejecutable.
- Motores: Netty, Jetty y Tomcat se documentan para JVM; CIO ofrece otros targets, pero no debe confundirse el soporte multiplataforma del cliente Ktor con el de cada motor servidor.
- Riesgo: compartir Kotlin no garantiza compartir automáticamente toda la lógica si esta depende de APIs Android, Room o bibliotecas exclusivas de una plataforma.
- Evaluación: candidato preferente para una prueba de concepto, no selección definitiva.

**ASP.NET Core con Kestrel**
- Ventaja: servidor multiplataforma con soporte Windows/Linux y HTTPS.
- Riesgo: introduce C#/.NET como segundo ecosistema y obliga a decidir cómo evitar duplicar reglas de dominio.
- Evaluación: alternativa competitiva si el despliegue Windows, la administración o la experiencia disponible justifican ese ecosistema.

**Persistencia PostgreSQL**
- Ventaja: motor cliente-servidor apropiado para múltiples clientes remotos y control transaccional centralizado.
- Riesgo: requiere instalación, administración, respaldo, actualizaciones y protección de datos almacenados.
- Evaluación: candidato principal para validar el piloto multiusuario frente a SQLite alojado en un único nodo.

### 27.3 Combinaciones a probar

1. Windows + Ktor/JVM + PostgreSQL.
2. Equipo dedicado Linux + Ktor/JVM + PostgreSQL.
3. Windows + ASP.NET Core + PostgreSQL, como comparación de ecosistema.
4. Android servidor + servicio JVM/Ktor + persistencia local, solo como prueba experimental de viabilidad y estabilidad.

No se probarán todas las combinaciones como productos completos. Se construirá una prueba acotada y comparable que mida los riesgos decisivos antes de invertir en implementación.

### 27.4 Criterios de decisión ponderados

La selección deberá utilizar una matriz con puntuación y evidencia:
- Integridad transaccional y recuperación: 25 %.
- Disponibilidad y estabilidad operativa: 20 %.
- Seguridad, identidad y protección de datos: 15 %.
- Mantenimiento, actualización y soporte: 15 %.
- Compatibilidad con Android actual y Windows futuro: 10 %.
- Rendimiento con hardware modesto: 10 %.
- Costo total de instalación y operación: 5 %.

Los pesos son una propuesta para ordenar la evaluación; deberán revisarse si el perfil del piloto revela restricciones económicas, de infraestructura o disponibilidad que cambien las prioridades. Una puntuación alta no podrá compensar el incumplimiento de un requisito obligatorio de seguridad o integridad.

## 28. Perfil del primer piloto y escenarios de validación

El primer piloto debe representar una instalación real, pero acotada. Antes de fijar requisitos mínimos se registrarán estos datos:
- Cantidad de usuarios nominales y simultáneos.
- Número de dispositivos Android y puestos Windows previstos.
- Si el servidor puede permanecer encendido durante toda la jornada.
- Calidad de la red local, tipo de router y zonas con cobertura irregular.
- Volumen inicial de documentos, líneas, movimientos y consultas.
- Duración habitual de la jornada y necesidad de operación fuera de horario.
- Disponibilidad de respaldo eléctrico y medios externos de copia.
- Persona responsable de administración, permisos y recuperación.

Mientras esos datos no estén definidos, no se fijará un número máximo de usuarios ni un hardware mínimo como requisito oficial.

### 28.1 Escenarios funcionales

La prueba de concepto utilizará operaciones representativas, sin implementar todavía módulos completos:
- Dos clientes consultan simultáneamente datos compartidos.
- Dos usuarios intentan modificar el mismo documento.
- Dos usuarios intentan consumir las últimas existencias disponibles.
- Un cliente envía un comando y pierde la conexión antes de recibir respuesta.
- Un cliente repite la misma solicitud tras reconectarse.
- Se revoca el acceso de un dispositivo conectado.
- El servidor se reinicia durante una operación.
- Se restaura un respaldo en un equipo sustituto.
- Un cliente utiliza una versión de contrato anterior compatible y otra no compatible.

### 28.2 Escenarios de rendimiento

Se medirán:
- Latencia de consultas habituales y comandos de escritura.
- Tiempo de confirmación de operaciones compuestas.
- Tiempo de respuesta con varios clientes activos.
- Uso de RAM, CPU y almacenamiento del servidor.
- Consumo de batería y temperatura si se prueba Android como servidor.
- Tiempo de arranque, recuperación y restauración.
- Comportamiento con Wi-Fi débil, pérdida temporal de paquetes y reconexión.

Las pruebas deberán usar conjuntos de datos representativos y registrar condiciones de hardware y red para poder repetirlas.

### 28.3 Criterios de aceptación mínimos

- Ninguna operación confirmada puede quedar duplicada por reintento.
- Ninguna operación compuesta puede quedar parcialmente aplicada.
- Los cambios concurrentes incompatibles deben detectarse y comunicarse.
- La pérdida de conexión no debe presentar una operación pendiente como confirmada.
- Los permisos se verifican en el servidor, incluso si el cliente manipula la solicitud.
- El servidor puede restaurarse desde un respaldo probado.
- Los clientes pueden recuperar el estado después de desconexión o reinicio.
- Los resultados funcionales deben ser equivalentes en clientes Android y Windows para los mismos contratos.
- La instalación y actualización deben poder realizarse sin Internet obligatorio.

### 28.4 Entregables antes de aprobar la arquitectura

1. Perfil del piloto aprobado.
2. Matriz comparativa con puntuaciones y evidencias.
3. Prueba de concepto de API y persistencia.
4. Resultados de concurrencia, idempotencia y recuperación.
5. Informe de seguridad y gestión de certificados.
6. Prueba de respaldo y restauración.
7. Medición de rendimiento en hardware representativo.
8. Recomendación final con riesgos residuales y decisiones que debe aprobar el usuario.

La aprobación de la arquitectura de red se solicitará después de estos entregables. La prueba de concepto no se convertirá automáticamente en código de producción ni modificará la fundación Android sin una decisión expresa.


## 29. Toshiba NB305 como laboratorio experimental

Se estudiará el uso de una Toshiba NB305 disponible como equipo de laboratorio para validar la comunicación LAN y un servicio de aplicación de bajo consumo. Esta posibilidad no modifica los requisitos mínimos del servidor definitivo ni convierte Windows 7 en una plataforma de producción.

### 29.1 Perfil conocido del equipo

- Procesador Intel Atom N455.
- Memoria RAM: 1 GB.
- Disco duro: 250 GB de capacidad total; espacio libre estimado por el usuario: aproximadamente 40 GB, pendiente de comprobación.
- Sistema operativo: Windows 7 SP1 de 32 bits.
- Gráficos Intel GMA 3150.
- Puerto Ethernet disponible.
- Adaptador TP-LINK USB descrito como dispositivo compacto similar a una memoria USB; modelo y compatibilidad pendientes de identificar.

La RAM es la principal limitación conocida. Antes de instalar componentes se comprobarán espacio libre real, estado del disco y disponibilidad de controladores del adaptador de red.

### 29.2 Uso previsto y límites

El equipo podrá utilizarse para pruebas controladas de:
- Arranque y parada del servicio.
- Conexión de uno o varios clientes Android en una red local.
- Consultas y comandos HTTP con respuestas JSON.
- Autenticación y autorización experimentales.
- Idempotencia, reintentos, desconexión y recuperación.
- Consumo de memoria, CPU y latencia bajo carga pequeña.

No se utilizará para alojar datos empresariales reales, para operación continua ni para exponer servicios a Internet. Windows 7 está fuera de soporte de seguridad; el laboratorio deberá mantenerse aislado y sin exposición pública.

### 29.3 Conectividad de laboratorio

Se evaluará una red temporal mediante un punto de acceso Wi-Fi creado por un teléfono Android, si el adaptador TP-LINK resulta compatible con Windows 7 de 32 bits. También podrá utilizarse Ethernet cuando exista un router o punto de acceso adecuado.

La disponibilidad de un punto de acceso no garantiza que los dispositivos puedan comunicarse entre sí: se comprobarán direccionamiento IP, aislamiento de clientes, firewall y conectividad local. La conexión a Internet no será necesaria para las pruebas LAN.

### 29.4 Prototipo de servicio

Como experimento separado de la tecnología definitiva, se estudiará un servicio HTTP mínimo ejecutable en Windows 7 x86. Una opción inicial es Java 8 de 32 bits y la API HTTP incluida en el JDK/JRE, evitando inicialmente frameworks pesados.

La documentación de Oracle incluye Windows 7 SP1 x86 entre las plataformas históricas de Java 8, pero lo clasifica como sistema operativo ya no soportado. Jetty 9.4 también admite Java 8, pero está fuera de soporte comunitario y no se propone como dependencia nueva. Por ello, no se adoptará Jetty 9.4 ni una versión antigua de Ktor como base del producto.

El prototipo deberá:
- limitarse a datos sintéticos;
- exponer solo endpoints de prueba;
- no reutilizar credenciales ni secretos reales;
- no considerarse seguro para producción;
- permitir sustituir el motor HTTP sin cambiar los contratos funcionales que se estén validando.

El uso de HTTP sin TLS, si fuera necesario para una primera prueba de conectividad, quedará restringido a una red de laboratorio aislada, sin credenciales reales ni datos sensibles. Antes de probar autenticación real o datos representativos, deberá existir una configuración TLS adecuada y una plataforma mantenida.

### 29.5 Separación respecto al servidor definitivo

El laboratorio Toshiba no determina el lenguaje, framework, base de datos ni sistema operativo del servidor definitivo. Las pruebas deberán centrarse en los contratos de API, reglas de integridad, comportamiento de los clientes y escenarios de red que puedan reproducirse en otras plataformas.

La arquitectura definitiva seguirá evaluándose entre Windows moderno y equipo dedicado Linux, con Ktor/JVM y ASP.NET Core como candidatos previamente identificados. La compatibilidad con Windows 7 no será un requisito de producto salvo aprobación posterior y análisis específico de seguridad y mantenimiento.

### 29.6 Comprobaciones antes de preparar el equipo

1. Confirmar el espacio libre real de la unidad del sistema.
2. Identificar el modelo exacto del adaptador TP-LINK USB.
3. Comprobar si dispone de controlador para Windows 7 SP1 de 32 bits.
4. Revisar el estado del disco duro y la estabilidad general del equipo.
5. Confirmar la posibilidad de crear una red local con punto de acceso y comunicación entre clientes.
6. Medir memoria libre y consumo base antes de elegir el runtime.
7. Preparar y probar el prototipo en un entorno moderno antes de copiarlo a la Toshiba.

No se instalará ni modificará el equipo hasta completar estas comprobaciones y acordar el procedimiento de prueba.


## 30. Alcance funcional de la primera prueba de concepto LAN

La primera prueba de concepto tendrá como objetivo validar el recorrido básico entre un cliente Android y el servicio experimental alojado en la Toshiba NB305. No implementará módulos contables ni utilizará datos empresariales reales.

### 30.1 Contrato mínimo de prueba

Se utilizará HTTP con mensajes JSON y rutas versionadas bajo un prefijo de prueba. Las rutas iniciales propuestas son:

| Método y ruta | Propósito | Resultado esperado |
|---|---|---|
| GET /api/v1/health | Comprobar que el servicio responde | Estado del servicio y versión del prototipo, sin revelar secretos |
| POST /api/v1/test/session | Crear una sesión experimental | Identificador de sesión de prueba y permisos limitados |
| GET /api/v1/test/info | Consultar información sintética | Respuesta JSON con datos de demostración |
| POST /api/v1/test/operations | Enviar una operación sintética | Resultado definitivo y un identificador de operación |
| GET /api/v1/test/operations/{id} | Consultar el resultado de una operación | Estado y resultado previamente registrados |

Estas rutas son un contrato de laboratorio provisional, no la API pública definitiva. Los nombres, formatos y códigos de respuesta podrán cambiar después de evaluar la prueba.

### 30.2 Idempotencia experimental

Cada solicitud de escritura incluirá una clave de idempotencia estable. El servidor registrará la clave junto con el resultado de la operación en una unidad atómica.

- Repetir la misma clave con el mismo contenido devolverá el resultado original sin ejecutar otra operación.
- Repetir la misma clave con contenido diferente será rechazado como conflicto.
- Si el cliente pierde la respuesta, consultará o repetirá la solicitud usando la misma clave.
- La prueba verificará que solo exista un registro de operación para la misma clave.

La demostración inicial podrá utilizar un almacenamiento de prueba sencillo en el propio proceso o un archivo local controlado, pero no se confundirá con la persistencia transaccional definitiva ni con la futura base contable.

### 30.3 Autenticación y alcance de seguridad

La primera fase de conectividad podrá utilizar únicamente datos sintéticos y una red aislada. No se introducirán contraseñas reales, tokens reutilizados ni información de entidades.

Antes de probar credenciales o información sensible deberá configurarse HTTPS/TLS y validarse la identidad del servidor desde el cliente. La API HTTP integrada de Java ofrece una implementación sencilla de servidor y una variante HTTPS, pero la configuración de TLS, certificados, protocolos y suites criptográficas debe realizarse y probarse explícitamente.

El prototipo no se considerará seguro para producción. La autenticación experimental deberá tener credenciales temporales, permisos mínimos, expiración y posibilidad de revocación.

### 30.4 Secuencia de pruebas

1. Iniciar el servicio en la Toshiba y comprobar que escucha en la interfaz de red LAN prevista.
2. Consultar el endpoint de salud desde la propia Toshiba.
3. Consultar el mismo endpoint desde un Android conectado a la misma red.
4. Consultar información sintética.
5. Crear una sesión de prueba y verificar el rechazo de una sesión inválida.
6. Enviar una operación sintética y comprobar su resultado.
7. Repetir la solicitud con la misma clave y contenido; confirmar que no se duplica.
8. Repetir la clave con contenido distinto; confirmar que se rechaza.
9. Interrumpir la conexión antes de recibir la respuesta y repetir con la misma clave.
10. Reiniciar el servicio y comprobar qué datos de prueba sobreviven según el almacenamiento seleccionado.
11. Repetir con dos clientes y observar consumo, latencia y errores.

### 30.5 Límites de aprobación

La prueba se considerará satisfactoria únicamente para demostrar conectividad y comportamiento básico de solicitudes. No demostrará por sí sola:
- seguridad apta para producción;
- concurrencia contable completa;
- integridad de una base de datos empresarial;
- respaldo y recuperación definitivos;
- capacidad para una cantidad determinada de usuarios;
- disponibilidad continua;
- compatibilidad de Windows 7 como plataforma comercial.

Los resultados y limitaciones se registrarán antes de decidir si se construye una prueba más avanzada en un entorno moderno.


## 31. Estructura interna del prototipo de servidor

La prueba de concepto se organizará como una aplicación pequeña e independiente. Su objetivo será validar responsabilidades y contratos de comunicación, no anticipar toda la arquitectura interna de ContaMovil ++ ni convertirse directamente en el servidor de producción.

### 31.1 Componentes propuestos

| Componente | Responsabilidad |
|---|---|
| `ServerMain` | Punto de entrada; carga configuración, construye servicios, inicia el servidor y coordina el apagado ordenado. |
| `ServerConfig` | Define dirección de escucha, puerto, límites de solicitudes, ubicación de datos y parámetros del laboratorio. |
| `HttpServerBootstrap` | Configura el servidor HTTP/HTTPS y registra las rutas disponibles. |
| `HealthHandler` | Atiende la comprobación de disponibilidad sin revelar información sensible. |
| `TestInfoHandler` | Devuelve únicamente información sintética de demostración. |
| `SessionHandler` y `SessionService` | Crean, validan, expiran y revocan sesiones temporales con permisos mínimos. |
| `OperationHandler` | Recibe solicitudes, valida el formato y traduce el resultado del servicio a una respuesta HTTP. |
| `OperationService` | Aplica las reglas de la prueba, controla idempotencia y coordina el registro del resultado. |
| `OperationRepository` | Define cómo guardar y consultar operaciones sin acoplar las reglas al tipo de almacenamiento. |
| `JsonCodec` | Convierte JSON a modelos de prueba y viceversa, con validación de tipos y campos permitidos. |
| `RequestValidator` | Comprueba tamaño, campos obligatorios, longitudes, valores admitidos y versión del contrato. |
| `AuditLogger` | Registra inicio, parada, errores y resultados técnicos sin escribir contraseñas, tokens ni secretos. |

Los nombres son una propuesta de organización, no una obligación de utilizar exactamente esas clases. Se mantendrá una separación clara entre transporte HTTP, reglas de la prueba y almacenamiento.

### 31.2 Recorrido de una solicitud

1. El cliente Android envía una solicitud a una ruta conocida.
2. El servidor comprueba método, ruta, tamaño y estructura básica.
3. Si la ruta requiere sesión, se valida su vigencia y permiso.
4. El controlador entrega los datos ya validados al servicio correspondiente.
5. Para una escritura, `OperationService` comprueba la clave de idempotencia y el contenido asociado.
6. El repositorio registra el resultado conforme a la modalidad de almacenamiento activa.
7. El servidor devuelve el resultado y el identificador de operación; los errores se expresan con códigos y mensajes controlados.

Los controladores no contendrán reglas de negocio ni escribirán directamente en archivos. El almacenamiento no decidirá permisos ni interpretará solicitudes HTTP.

### 31.3 Organización del proyecto

Se propone una estructura sencilla, adecuada para Java 8 y sin framework web pesado:

```text
server-poc/
  src/
    main/
      java/
        .../
          ServerMain.java
          config/
          http/
            handlers/
          session/
          operation/
          storage/
          json/
          validation/
          logging/
      resources/
  data/                 (datos locales de prueba, fuera del paquete)
  README.md
```

La ubicación exacta de paquetes y archivos se fijará al preparar el proyecto. Los datos de ejecución y registros no se mezclarán con el código fuente ni se incluirán accidentalmente en el paquete distribuible.

### 31.4 Almacenamiento por etapas

Para evitar complejidad prematura, la prueba avanzará en dos fases:

- **Fase de conectividad:** repositorio en memoria para verificar rutas, respuestas, sesiones y comportamiento básico. Los datos se perderán al detener el proceso; esto se indicará claramente.
- **Fase de recuperación:** repositorio local basado en un registro de operaciones de prueba, escrito de forma controlada y sincronizada con el almacenamiento antes de confirmar la respuesta. Al iniciar, el servidor reconstruirá el estado válido y detectará un registro final incompleto o dañado.

La segunda fase permitirá probar reinicios e idempotencia persistente sin compartir archivos por red ni introducir todavía una base de datos empresarial. Se documentarán sus límites; no se considerará equivalente a PostgreSQL, a una base contable ni a un sistema de respaldo de producción.

### 31.5 Límites técnicos y protección

- El servidor escuchará únicamente en la interfaz LAN prevista para el laboratorio, no en interfaces públicas.
- Se limitarán el tamaño del cuerpo, la cantidad de campos y la longitud de textos para evitar solicitudes desproporcionadas.
- Se rechazarán rutas, métodos, tipos de contenido y versiones no admitidos.
- Las sesiones serán temporales, revocables y de alcance mínimo.
- Los registros excluirán credenciales, tokens, claves de idempotencia sensibles y contenido privado.
- No se implementará criptografía propia ni se aceptarán certificados sin validar su identidad.
- HTTP sin TLS solo se permitirá para la etapa aislada de conectividad con datos sintéticos. Las pruebas de autenticación deberán realizarse con TLS configurado y validado.
- La configuración permitirá apagar el servicio limpiamente y cerrar los recursos abiertos.

### 31.6 Pruebas del prototipo

Cada componente tendrá pruebas pequeñas antes de probar la comunicación real. Como mínimo:

1. Inicio, parada y reinicio del servidor.
2. Ruta inexistente, método incorrecto y JSON inválido.
3. Solicitudes demasiado grandes y campos fuera de límites.
4. Sesión válida, expirada, revocada y sin permisos.
5. Primera operación y repetición con la misma clave y contenido.
6. Misma clave con contenido diferente.
7. Interrupción durante escritura y recuperación del registro al reiniciar.
8. Dos solicitudes simultáneas con la misma clave.
9. Error interno sin exponer rutas locales, secretos ni trazas al cliente.
10. Consumo de memoria y CPU en la Toshiba bajo una carga pequeña.

### 31.7 Criterio para pasar a implementación

Primero se preparará y probará el prototipo en un equipo moderno. Solo después de verificar empaquetado, compatibilidad del runtime x86, consumo y conectividad se copiará a la Toshiba. No se instalará software ni se cambiará la configuración del equipo hasta acordar esa prueba.

Esta estructura no selecciona definitivamente Java, HTTP, el formato de almacenamiento ni la arquitectura del servidor de producción. Su finalidad es obtener evidencia práctica con el menor costo y riesgo posibles.


## 32. Contrato de comunicación entre clientes y servidor

El contrato será independiente del sistema operativo y de la tecnología interna del servidor. Android y Windows deberán enviar los mismos comandos lógicos y recibir respuestas equivalentes. El servidor será la autoridad para autenticar, autorizar, validar y confirmar las operaciones.

### 32.1 Convenciones generales

- Transporte inicial de laboratorio: HTTP dentro de una red aislada y únicamente con datos sintéticos. Antes de autenticar usuarios reales o transmitir información sensible, se exigirá HTTPS con validación de identidad del servidor.
- Cuerpo de mensajes: JSON codificado en UTF-8 y tipo de contenido `application/json`.
- Prefijo de rutas: `/api/v1/`. La versión identifica el contrato, no la versión de la aplicación.
- Identificadores de recursos y solicitudes: UUID en formato textual.
- Fechas y horas: ISO 8601; los instantes se expresarán con zona u offset explícito. Las fechas contables sin hora se expresarán como fecha local `YYYY-MM-DD`.
- Importes: cadenas decimales con punto como separador, por ejemplo `"1250.50000"`; no se usarán números JSON de punto flotante para importes.
- El servidor no confiará en el reloj, el rol, el saldo, las existencias ni los permisos declarados por el cliente.
- Los mensajes de error no expondrán trazas, rutas locales, consultas SQL, secretos ni detalles internos.

### 32.2 Estructura común de respuesta

Respuesta correcta:

```json
{
  "contractVersion": "1",
  "requestId": "UUID",
  "serverTime": "2026-12-28T18:30:00Z",
  "data": {}
}
```

Respuesta de error:

```json
{
  "contractVersion": "1",
  "requestId": "UUID",
  "serverTime": "2026-12-28T18:30:00Z",
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "La solicitud no supera la validación.",
    "details": []
  }
}
```

Los ejemplos son ilustrativos. El servidor generará el identificador de solicitud cuando el cliente no aporte uno válido. Los detalles de error serán seguros y no incluirán datos sensibles.

### 32.3 Rutas de la prueba de concepto

| Método y ruta | Finalidad |
|---|---|
| `GET /api/v1/health` | Comprobar que el servicio responde; no requiere sesión y no revela configuración privada. |
| `POST /api/v1/test/session` | Crear una sesión temporal de laboratorio con credenciales sintéticas. |
| `GET /api/v1/test/info` | Obtener información no sensible del entorno de prueba. |
| `POST /api/v1/test/operations` | Enviar una operación sintética con clave de idempotencia. |
| `GET /api/v1/test/operations/{id}` | Consultar el resultado registrado de una operación propia y autorizada. |
| `DELETE /api/v1/test/session` | Revocar la sesión actual. |

Estas rutas pertenecen exclusivamente a la PoC. No constituyen todavía la API funcional ni los nombres definitivos de los servicios de ContaMovil ++.

### 32.4 Sesiones y autenticación

- La creación de sesión devolverá un identificador de sesión, un token aleatorio temporal, su vencimiento y los permisos concedidos para la prueba.
- El token se enviará en la cabecera `Authorization: Bearer` y nunca en URL, parámetros de consulta ni registros.
- Las sesiones tendrán expiración, revocación y permisos mínimos; no serán cuentas empresariales ni credenciales reutilizables.
- El servidor validará la sesión en cada ruta protegida. Ocultar botones en el cliente no sustituye la autorización del servidor.
- La revocación invalidará el token desde el servidor.
- La PoC no almacenará contraseñas en texto plano ni inventará un mecanismo criptográfico propio.
- HTTP plano se limitará a la fase aislada de conectividad sin autenticación real. La prueba de sesiones con tokens requerirá HTTPS y validación del certificado del servidor.

### 32.5 Envío de operaciones e idempotencia

Cada comando de escritura incluirá una clave única en la cabecera `Idempotency-Key`. El cuerpo contendrá, como mínimo:

```json
{
  "operationId": "UUID",
  "operationType": "TEST_RECORD",
  "payload": {
    "description": "Dato sintético"
  }
}
```

Reglas:

1. La clave se genera una vez por intención de operación y se conserva durante todos sus reintentos.
2. Clave nueva y solicitud válida: el servidor procesa y registra el resultado antes de responder como confirmado.
3. Misma clave y mismo contenido: devuelve el resultado original sin ejecutar otra vez la operación.
4. Misma clave con contenido diferente: rechaza la solicitud como conflicto.
5. Si el cliente pierde la respuesta, consulta el identificador de operación o reintenta con la misma clave; nunca genera otra clave solo porque hubo un tiempo de espera.
6. La clave, la huella del contenido, el resultado y la operación deberán quedar coordinados en una misma unidad de persistencia atómica en cualquier implementación definitiva.
7. Una clave no podrá reutilizarse para otra intención de operación. El período de conservación deberá cubrir la política de reintentos y recuperación que se defina para producción.

La PoC comprobará estas reglas con datos sintéticos. Si su almacenamiento experimental no puede garantizar atomicidad ante una interrupción, esa limitación se declarará y no se presentará el resultado como garantía de producción.

### 32.6 Códigos HTTP y códigos de error

| HTTP | Uso |
|---|---|
| `200` | Consulta correcta o repetición idempotente que devuelve el resultado original. |
| `201` | Operación nueva creada y confirmada. |
| `400` | JSON mal formado o solicitud estructuralmente inválida. |
| `401` | Sesión ausente, inválida o expirada. |
| `403` | Sesión válida sin permiso para la acción. |
| `404` | Ruta o recurso inexistente, o recurso que el usuario no puede conocer. |
| `409` | Conflicto de idempotencia o de estado. |
| `413` | Solicitud superior al tamaño permitido. |
| `415` | Tipo de contenido no admitido. |
| `422` | Datos bien formados que no superan las reglas de validación. |
| `429` | Límite de solicitudes excedido. |
| `500` | Error interno no previsto, con respuesta segura. |
| `503` | Servicio temporalmente no disponible. |

Códigos de aplicación iniciales: `VALIDATION_ERROR`, `AUTHENTICATION_REQUIRED`, `PERMISSION_DENIED`, `RESOURCE_NOT_FOUND`, `IDEMPOTENCY_CONFLICT`, `STATE_CONFLICT`, `PAYLOAD_TOO_LARGE`, `UNSUPPORTED_MEDIA_TYPE`, `RATE_LIMITED` y `INTERNAL_ERROR`. Los clientes tomarán decisiones por código estable, no interpretando el texto del mensaje.

### 32.7 Límites y comportamiento del cliente

- El servidor impondrá límites explícitos al tamaño de cuerpo, cantidad de campos, longitud de cadenas y frecuencia de solicitudes.
- El cliente tendrá tiempos de espera configurables y distinguirá entre error de conexión, rechazo definitivo y resultado desconocido por pérdida de respuesta.
- Un tiempo de espera no significará que la operación falló: el cliente deberá consultar o reintentar con la misma clave.
- Los clientes no asumirán que una operación está confirmada hasta recibir confirmación del servidor o consultar su resultado.
- Las consultas y notificaciones no reemplazarán el registro autoritativo de operaciones.
- La compatibilidad futura se gestionará mediante versiones del contrato y reglas documentadas de evolución; no se cambiará silenciosamente el significado de campos existentes.

### 32.8 Pruebas de conformidad

Android y, cuando se incorpore, Windows deberán superar los mismos casos de contrato:

1. Interpretar respuestas correctas y errores.
2. Rechazar o manejar versiones no admitidas.
3. Enviar y recibir importes decimales sin pérdida de precisión.
4. Manejar expiración y revocación de sesión.
5. Distinguir falta de autenticación de falta de permisos.
6. Reintentar una operación conservando la misma clave.
7. Reconocer la respuesta original ante duplicado idéntico.
8. Mostrar el conflicto ante reutilización de clave con contenido diferente.
9. Recuperarse de una respuesta perdida consultando el estado.
10. No mostrar como confirmada una operación cuyo resultado sea desconocido.

Se preparará un conjunto compartido de ejemplos JSON y pruebas de conformidad para evitar que cada plataforma implemente interpretaciones distintas del contrato.


## 33. Conexión, descubrimiento y recuperación de la red

Esta sección concreta cómo se localizará el nodo servidor, cómo se establecerá la conexión inicial y cómo se recuperará después de una interrupción. Se aplica tanto a Android como a Windows y no selecciona todavía una topología comercial definitiva.

### 33.1 Topología física del laboratorio

La prueba inicial deberá colocar el servidor experimental Toshiba y el cliente Android dentro de la misma red IP local. No se necesita acceso a Internet: basta con que exista conectividad entre ambos dispositivos.

Alternativas para construir esa red:

1. **Punto de acceso Wi-Fi independiente:** un teléfono o router crea la red; la Toshiba se conecta mediante su adaptador TP-LINK USB y el cliente Android se conecta al mismo punto de acceso.
2. **Router Wi-Fi:** la Toshiba y el cliente Android se conectan a la misma red inalámbrica. Es la alternativa más representativa de una instalación real.
3. **Router con Ethernet:** la Toshiba se conecta por cable al router y Android por Wi-Fi. Se evaluará cuando haya cable y equipo disponibles.
4. **Punto de acceso alojado en el propio cliente Android:** no se asumirá que el mismo teléfono pueda alojar el punto de acceso y, a la vez, actuar como cliente conectado a esa misma red. Para esa prueba se necesitará un segundo dispositivo que proporcione el punto de acceso, o un router independiente.

Antes de realizar la prueba física se identificará el modelo exacto del adaptador TP-LINK y se comprobará que dispone de controlador compatible con Windows 7 SP1 de 32 bits. La compatibilidad no se presumirá por el aspecto del dispositivo.

El punto de acceso debe permitir comunicación entre sus clientes. Algunas configuraciones de aislamiento de clientes impiden que dos dispositivos conectados al mismo Wi-Fi se comuniquen entre sí; si está activo, la prueba de cliente-servidor fallará aunque ambos tengan acceso a Internet. La conectividad entre pares se comprobará expresamente.

### 33.2 Dirección del servidor y cambios de IP

La dirección IP será un dato de conexión, no la identidad permanente del servidor.

Se contemplan estos mecanismos, por orden de preferencia operativa:

- **Reserva DHCP en router:** cuando la infraestructura lo permita, el administrador reservará una dirección para el servidor usando su identificador de red. Evita cambios habituales sin fijar manualmente parámetros en el equipo.
- **Dirección manual configurada:** alternativa para redes pequeñas sin administración DHCP adecuada. Deberá comprobarse que la dirección está dentro del segmento correcto y no entra en conflicto con otro dispositivo.
- **Dirección dinámica:** si el servidor recibe una dirección nueva, el cliente deberá poder actualizar su configuración mediante descubrimiento o una nueva introducción manual.

No se codificará una IP fija dentro de la aplicación ni se supondrá que la dirección entregada por un punto de acceso móvil permanecerá igual después de reinicios o cambios de red.

La pantalla de conexión permitirá registrar dirección o nombre, puerto y una identificación reconocible del servidor. Los datos se podrán editar o eliminar por un usuario autorizado.

### 33.3 Conexión manual como vía de respaldo

La conexión manual por dirección IP o nombre y puerto será obligatoria como mecanismo de respaldo, incluso si se incorpora descubrimiento automático.

El flujo propuesto será:

1. El usuario selecciona «Conectar a un servidor».
2. Introduce o selecciona dirección/nombre y puerto.
3. El cliente consulta el endpoint de salud.
4. El servidor devuelve una identificación pública de instalación y la información mínima de compatibilidad del contrato.
5. El cliente presenta el servidor encontrado para que el usuario confirme que corresponde a la instalación esperada.
6. Antes de iniciar sesión o enviar información protegida, se valida la identidad criptográfica del servidor y se completa el emparejamiento autorizado.

La respuesta de salud no incluirá nombres de usuarios, rutas locales, configuración sensible ni datos empresariales.

### 33.4 Descubrimiento automático opcional

Se estudiará DNS-SD/mDNS mediante las API de descubrimiento de Android (NSD) y mecanismos compatibles en Windows.

El servicio anunciará únicamente datos públicos mínimos, como tipo de servicio, nombre visible, puerto y versión de protocolo. No anunciará credenciales, tokens, nombres de entidades ni información contable.

El descubrimiento automático será una comodidad, no un requisito para operar. No se utilizará como prueba de autenticidad: un servicio falso podría anunciar el mismo tipo de servicio o un nombre parecido. La identidad se comprobará mediante el mecanismo de emparejamiento y la validación del certificado del servidor.

No se dará por garantizada la recepción multicast en todos los puntos de acceso, redes móviles compartidas o configuraciones de router. Si mDNS está bloqueado, el usuario podrá conectarse manualmente.

En Android 17/API 37 y aplicaciones que apunten a ese nivel o superior, el acceso directo a direcciones de la LAN requiere gestionar el permiso de ejecución `ACCESS_LOCAL_NETWORK`. La aplicación deberá explicar por qué lo necesita, solicitarlo en el momento apropiado y manejar su denegación o revocación sin bloquear el modo individual. Se estudiará también el selector de servicios NSD del sistema como alternativa de menor alcance cuando encaje con el flujo de conexión. No se añadirá ni solicitará este permiso para versiones objetivo anteriores a API 37 por anticipación; se aplicará la política correspondiente al nivel objetivo efectivo.

### 33.5 Identidad del servidor y emparejamiento

La IP, el nombre mDNS y el nombre visible no serán suficientes para confiar en un servidor.

El primer emparejamiento deberá verificar una identidad criptográfica del servidor mediante un procedimiento administrado por el responsable de la instalación. Se evaluarán opciones como código de emparejamiento de un solo uso y confirmación de huella/certificado por un canal confiable.

Una vez emparejado, el cliente conservará una referencia segura a la identidad esperada. Si cambia la IP pero la identidad criptográfica sigue siendo válida, podrá reconectarse sin tratarlo como un servidor nuevo. Si cambia el certificado o la identidad sin un procedimiento de renovación reconocido, el cliente mostrará una advertencia y no enviará credenciales ni datos protegidos hasta completar la verificación.

El procedimiento definitivo deberá contemplar renovación de certificados, sustitución del equipo servidor, revocación de clientes perdidos y recuperación administrativa. No se implementará criptografía propia ni se aceptará automáticamente cualquier certificado presentado.

### 33.6 Supervisión y recuperación de conexión

El cliente distinguirá, como mínimo, estos estados:

- Sin servidor configurado.
- Buscando servidor.
- Conectando.
- Conectado y autenticado.
- Conectado, pero sesión expirada o sin autorización.
- Servidor no disponible.
- Red local no disponible.
- Identidad del servidor pendiente de verificación o no válida.
- Operación con resultado desconocido.
- Reconexión en curso.

La comprobación de salud se realizará de forma moderada, con tiempos de espera acotados y sin bloquear la interfaz. Una respuesta fallida no implicará por sí sola que el servidor haya perdido datos o que una operación anterior no se haya confirmado.

Al perder conexión, el cliente podrá intentar reconectar con pausas progresivas y un límite razonable, evitando solicitudes continuas que consuman batería o saturen la red. Cuando cambie la red activa o la dirección del servidor, actualizará el estado y podrá repetir el descubrimiento. El usuario podrá cancelar el intento y volver a seleccionar el servidor.

Después de reconectar, el cliente consultará la identidad del servidor, compatibilidad del contrato, estado de sesión y operaciones cuyo resultado haya quedado pendiente de confirmar. No enviará automáticamente todas las acciones antiguas sin volver a validar permisos y estado.

### 33.7 Reglas para operaciones durante una interrupción

- Una consulta fallida podrá repetirse según su política de caché y actualización.
- Una escritura no confirmada quedará marcada como «resultado desconocido» cuando no se sepa si el servidor la recibió o confirmó.
- El cliente consultará el identificador de operación o repetirá exactamente la solicitud con la misma clave de idempotencia.
- No generará una clave nueva por timeout, cambio de IP, cierre de la aplicación ni reinicio del dispositivo.
- No mostrará una operación como confirmada hasta obtener una respuesta definitiva o consultar su estado autoritativo.
- Una solicitud rechazada definitivamente por validación o autorización no se reintentará automáticamente sin corregir la causa.
- Una cola local, si se aprueba para determinadas operaciones, mostrará claramente qué está pendiente, qué fue rechazado y qué resultado sigue siendo desconocido. La cola no será una segunda autoridad contable.

### 33.8 Pruebas de laboratorio y aceptación

La PoC deberá probar al menos estos escenarios:

1. Toshiba y Android conectados al mismo punto de acceso sin Internet.
2. Dos clientes conectados al mismo Wi-Fi y comunicación entre ellos permitida.
3. Aislamiento de clientes activado: detectar y explicar la falta de conectividad, sin confundirla con una caída del servicio.
4. Conexión manual correcta por IP y puerto.
5. Descubrimiento automático disponible y descubrimiento bloqueado.
6. Cambio de dirección IP del servidor y reconexión mediante descubrimiento o edición manual.
7. Caída y recuperación del punto de acceso.
8. Desconexión y reconexión del Wi-Fi del cliente.
9. Reinicio del servidor mientras el cliente está conectado.
10. Respuesta perdida después de enviar una operación; recuperar el resultado con la misma clave y verificar que no se duplica.
11. Certificado o identidad del servidor cambiado inesperadamente: detener el envío de información protegida y solicitar verificación.
12. Permiso de red local denegado o revocado en Android cuando sea aplicable.
13. Cliente y servidor con versiones de contrato compatibles y no compatibles.

La PoC registrará tiempo de detección, tiempo de reconexión, errores, consumo y resultado de las operaciones sintéticas. No se establecerán objetivos numéricos de disponibilidad hasta definir el perfil del piloto y medir la red y el hardware reales.

### 33.9 Decisiones que permanecen abiertas

- Si el primer piloto utilizará router independiente, punto de acceso móvil dedicado o red Ethernet/Wi-Fi existente.
- Si la primera versión ofrecerá descubrimiento mDNS o comenzará solo con conexión manual.
- El mecanismo definitivo de emparejamiento y confianza del certificado.
- El intervalo y política de supervisión y reconexión.
- Qué consultas podrán utilizar caché y qué operaciones podrán entrar en una cola sin conexión.
- El comportamiento concreto de recuperación de sesión tras reconexión.
- La política de permiso de red local según versiones objetivo Android y requisitos de distribución.

La implementación se decidirá después de completar las pruebas de laboratorio y evaluar la experiencia de conexión, la seguridad y la compatibilidad de los equipos previstos.


## 34. Confianza, emparejamiento y certificados

El descubrimiento de un servidor y la confianza en su identidad son procesos distintos. Encontrar una dirección IP, resolver un nombre mDNS o recibir una respuesta de salud no demuestra que el equipo sea el servidor legítimo de la instalación.

### 34.1 Objetivos de seguridad

El proceso deberá garantizar que:

- El cliente se comunica con el servidor que fue autorizado para esa instalación.
- Las credenciales, tokens y datos viajan cifrados y protegidos contra modificación durante el tránsito.
- Un equipo desconocido no obtiene acceso por estar conectado al mismo Wi-Fi.
- Un servidor falso no puede hacerse pasar silenciosamente por el servidor registrado.
- La sustitución o renovación legítima del certificado puede realizarse sin dejar bloqueados permanentemente a todos los clientes.
- Un dispositivo perdido o retirado puede revocarse sin cambiar las cuentas de los demás usuarios.

### 34.2 Modelo de confianza recomendado para evaluar

Se recomienda estudiar una autoridad de certificación privada por instalación, o un mecanismo equivalente de confianza administrada por el responsable de la entidad:

1. Durante la configuración inicial, el servidor genera o recibe una identidad criptográfica propia.
2. El responsable de la instalación verifica esa identidad mediante un canal local confiable, por ejemplo un código de emparejamiento de un solo uso mostrado físicamente en la consola administrativa del servidor.
3. El cliente valida que el servidor presenta una identidad asociada a esa instalación y registra la confianza mediante un procedimiento autenticado.
4. Las conexiones posteriores validan el certificado y su cadena de confianza antes de transmitir credenciales o información protegida.
5. La renovación de certificado se realiza mediante un procedimiento autenticado y auditado; no se acepta silenciosamente un certificado nuevo.

El código inicial deberá tener entropía suficiente, duración breve, uso único y límites de intentos. No se enviará como parámetro URL ni se registrará en texto claro. Mostrar un código dentro de una página web servida por el mismo servidor no constituye por sí solo un canal independiente de confianza.

La autoridad privada por instalación es una línea de diseño recomendada para evaluación, no una selección tecnológica cerrada. Se comparará con certificados instalados manualmente y con otros mecanismos de aprovisionamiento adecuados a entornos sin Internet.

### 34.3 TLS y validación de identidad

- Toda sesión autenticada y todo intercambio de información empresarial utilizarán HTTPS/TLS.
- El cliente validará la cadena, vigencia, nombre o identidad esperada y uso del certificado.
- No se desactivará la validación para resolver errores de conexión.
- No se aceptará cualquier certificado autofirmado por el simple hecho de pertenecer a la LAN.
- La identidad criptográfica se mantendrá separada de la dirección IP, que puede cambiar por DHCP.
- El protocolo y las versiones criptográficas se elegirán según bibliotecas mantenidas y pruebas de compatibilidad de las plataformas soportadas.

Se evaluará el uso de certificados de servidor emitidos por una autoridad privada de instalación y, si el modelo de amenazas lo justifica, certificados de cliente. El uso de TLS mutuo no se impondrá automáticamente: añade emisión, custodia, renovación y revocación de certificados por dispositivo, por lo que deberá compararse con TLS autenticado por servidor más credenciales y registro individual de dispositivos.

### 34.4 Emparejamiento inicial

Flujo propuesto:

1. El administrador inicia el registro de un nuevo dispositivo desde el servidor.
2. El servidor genera una autorización de emparejamiento temporal, de un solo uso y limitada a una instalación.
3. El usuario inicia la conexión desde el cliente mediante descubrimiento o dirección manual.
4. El cliente valida la identidad del servidor usando el dato de confianza obtenido por el canal administrativo.
5. El usuario introduce o escanea el código de emparejamiento.
6. El servidor verifica vigencia, uso único, límites de intentos y autorización administrativa.
7. El servidor registra el dispositivo con identificador interno, plataforma, nombre descriptivo, fecha, estado y usuario responsable del alta.
8. El cliente recibe una credencial de dispositivo de alcance limitado, protegida por el almacenamiento seguro disponible en su sistema.
9. El servidor registra el evento de alta en auditoría.

El nombre del dispositivo será descriptivo, no una prueba de identidad. La dirección IP y la dirección MAC tampoco se tratarán como credenciales.

### 34.5 Protección de claves en los clientes

- En Android se evaluará Android Keystore para proteger las claves criptográficas del dispositivo y evitar su extracción directa; la disponibilidad de hardware seguro dependerá del equipo.
- En Windows se utilizará un almacén de credenciales o protección criptográfica proporcionada por el sistema operativo, según las versiones mínimas finalmente aprobadas.
- Los tokens no se guardarán en archivos de configuración, preferencias sin protección, registros ni copias de diagnóstico.
- El cliente podrá eliminar las credenciales locales al cerrar sesión, retirar el servidor o desvincular el dispositivo.
- La pérdida de un dispositivo se resolverá mediante revocación desde la administración del servidor, no mediante confianza en que el usuario borre el contenido local.

### 34.6 Renovación, sustitución y recuperación

Se documentarán procedimientos separados para:

- Renovación normal del certificado antes de su vencimiento.
- Cambio de clave criptográfica o autoridad certificadora.
- Sustitución física del equipo servidor.
- Restauración del servidor desde una copia de seguridad.
- Pérdida de la clave privada del servidor.
- Revocación de un dispositivo perdido.
- Recuperación administrativa si todos los administradores pierden acceso.

La restauración de una copia no deberá permitir que un servidor antiguo y uno restaurado operen simultáneamente como autoridades de la misma instalación. Se necesitará un identificador de instalación y un procedimiento de recuperación que preserve la autoridad única.

### 34.7 Riesgos que deben evitarse

- Confianza automática en el primer certificado recibido sin verificarlo por un canal independiente.
- Aceptación permanente de certificados inválidos o caducados.
- Códigos de emparejamiento reutilizables o sin límite de intentos.
- Tokens permanentes compartidos por todos los dispositivos.
- Registrar contraseñas, tokens, códigos de emparejamiento o claves privadas.
- Considerar que una IP conocida o una red Wi-Fi privada autentica al servidor.
- Renovar certificados sin mecanismo de transición y respaldo que pueda bloquear a los clientes legítimos.

### 34.8 Decisiones pendientes

- Autoridad privada por instalación frente a certificados instalados manualmente.
- Canal de verificación inicial disponible en instalaciones sin infraestructura técnica.
- Si se utilizarán certificados de cliente o credenciales de dispositivo protegidas.
- Reglas de renovación, rotación, revocación y recuperación.
- Requisitos criptográficos y compatibilidad con las versiones Android y Windows que finalmente se soporten.

## 35. Administración de usuarios, dispositivos y sesiones

La administración multiusuario será responsabilidad del servidor autoritativo. La interfaz cliente podrá facilitar la selección de acciones, pero no decidirá por sí misma qué usuario puede ejecutarlas.

### 35.1 Separación de identidades

El modelo distinguirá cuatro conceptos:

| Concepto | Representa | Ejemplo |
|---|---|---|
| Usuario | Persona que opera el sistema | Contador o administrador |
| Dispositivo | Equipo autorizado | Teléfono o PC registrado |
| Sesión | Acceso autenticado temporal | Inicio de sesión activo |
| Instalación | Entorno empresarial autoritativo | Sistema de una entidad |

Un usuario podrá tener varios dispositivos autorizados si la política de la entidad lo permite. Un dispositivo podrá ser utilizado por distintos usuarios, pero cada sesión identificará a una sola persona. No se compartirán cuentas personales entre trabajadores para facilitar el acceso.

### 35.2 Ciclo de vida de usuarios

El servidor deberá permitir, según los permisos administrativos:

- Crear y activar usuarios.
- Suspender temporalmente o desactivar cuentas.
- Restablecer credenciales mediante un procedimiento autorizado.
- Asignar y retirar roles.
- Consultar actividad y sesiones.
- Revocar todas las sesiones de un usuario.
- Conservar la identidad histórica de quien realizó operaciones ya registradas.

La desactivación de un usuario no eliminará sus documentos, asientos, movimientos ni eventos históricos. Las operaciones conservarán la referencia al usuario que las ejecutó.

### 35.3 Contraseñas y autenticación

- Las contraseñas nunca se almacenarán en texto claro ni se cifrarán para poder recuperarlas.
- Se almacenarán verificadores derivados mediante una función de hashing de contraseñas moderna, con salt único y parámetros ajustables.
- Argon2id será la primera candidata a evaluar; scrypt o PBKDF2 podrán considerarse por compatibilidad, requisitos normativos o disponibilidad de bibliotecas.
- Los parámetros se medirán en el hardware servidor real para evitar que el inicio de sesión resulte impracticable en equipos modestos.
- Se limitarán intentos fallidos y se registrarán eventos de autenticación relevantes sin guardar secretos.
- El procedimiento de restablecimiento exigirá autorización y quedará auditado.
- No se permitirá que una sesión local del cliente sustituya la autenticación del servidor para operaciones compartidas.

La selección del algoritmo, parámetros y política de contraseñas deberá confirmarse mediante evaluación de seguridad y compatibilidad antes de producción.

### 35.4 Roles y permisos

El modelo de autorización deberá distinguir:

1. **Rol:** conjunto reutilizable de permisos.
2. **Permiso:** acción concreta permitida o denegada.
3. **Alcance:** entidad, unidad organizativa, período, almacén, caja u otro ámbito aplicable.
4. **Asignación:** relación entre usuario, rol y alcance.
5. **Excepción autorizada:** permiso excepcional, temporal y auditado cuando el modelo lo permita.

Los permisos se definirán por módulo y acción, no solo mediante perfiles generales como «administrador» o «usuario». Se estudiarán acciones de consulta, creación, modificación, aprobación, contabilización, anulación, reverso, exportación, administración y cierre.

La autorización se comprobará en el servidor en cada comando. El cliente recibirá solo la información necesaria para presentar las opciones permitidas, pero el servidor volverá a validar los permisos al ejecutar la operación.

Se evitarán privilegios implícitos por pertenecer a un grupo o utilizar un dispositivo concreto. Las tareas administrativas sensibles podrán requerir confirmación adicional o separación de funciones.

### 35.5 Sesiones

Cada sesión tendrá, como mínimo:

- Identificador aleatorio no significativo.
- Usuario autenticado.
- Dispositivo registrado.
- Fecha de creación y último uso.
- Vencimiento por inactividad y vencimiento absoluto.
- Estado activo, revocado o expirado.
- Información mínima para auditoría y control de seguridad.

El servidor será la autoridad del vencimiento. Cerrar sesión invalidará el token en el servidor, no solo lo borrará de la aplicación.

Se estudiarán renovación de tokens, expiración por inactividad, duración máxima, cierre remoto y comportamiento cuando el dispositivo pierde conexión. Un token expirado no se reactivará por el mero hecho de reconectar; el usuario deberá autenticarse de nuevo conforme a la política definida.

Los identificadores y tokens tendrán suficiente aleatoriedad y no contendrán usuario, rol ni datos de negocio. Los registros podrán correlacionar sesiones mediante identificadores de auditoría no secretos, nunca mediante el token en claro.

### 35.6 Administración de dispositivos

Cada dispositivo tendrá estados controlados:

- Pendiente de emparejamiento.
- Activo.
- Suspendido.
- Revocado.
- Sustituido o retirado.

El administrador podrá consultar nombre, plataforma, usuario de alta, fecha de registro, última actividad y estado. La dirección IP se tratará como dato operativo variable, no como identidad estable.

La revocación impedirá nuevas solicitudes autenticadas desde ese dispositivo y podrá invalidar sus sesiones activas. Si el equipo vuelve a conectarse, deberá completar nuevamente el proceso de autorización.

### 35.7 Auditoría de seguridad

Se registrarán, como mínimo:

- Alta, suspensión, desactivación y restablecimiento de usuarios.
- Cambios de roles, permisos y alcances.
- Emparejamiento, suspensión y revocación de dispositivos.
- Inicio, renovación, expiración y cierre de sesiones.
- Intentos de autenticación fallidos y bloqueos.
- Cambios de certificados y eventos de confianza.
- Acciones administrativas y operaciones sensibles.

Los registros no incluirán contraseñas, tokens, claves privadas ni códigos de emparejamiento. La auditoría deberá identificar actor, acción, objetivo, instante, origen, resultado y correlación con la operación correspondiente.

### 35.8 Decisiones pendientes

- Política de múltiples sesiones simultáneas por usuario.
- Duración de sesión y límites de inactividad según riesgo y uso.
- Política de contraseñas y recuperación.
- Catálogo inicial de roles y permisos.
- Separación de funciones y aprobaciones dobles.
- Número y tipo de dispositivos por usuario.
- Requisitos de auditoría, conservación y exportación.

## 36. Modelo de amenazas y controles mínimos de la red local

La red local se considerará un entorno compartido en el que puede existir un equipo no autorizado, un dispositivo comprometido, un usuario con permisos excesivos o una configuración incorrecta. El hecho de no tener Internet reduce algunas vías de exposición, pero no elimina amenazas internas ni ataques desde la propia LAN.

### 36.1 Activos que deben protegerse

- Base de datos y archivos empresariales.
- Claves de cifrado y copias de seguridad.
- Credenciales, tokens y certificados.
- Identidad del servidor y de los dispositivos.
- Operaciones contables, financieras y operativas.
- Registros de auditoría.
- Configuración, permisos y parámetros de la instalación.

### 36.2 Amenazas y controles

| Amenaza | Control mínimo a diseñar |
|---|---|
| Dispositivo desconocido en el Wi-Fi | Emparejamiento autorizado, credenciales individuales y revocación |
| Servidor falso o suplantado | Validación criptográfica de identidad y TLS |
| Interceptación o alteración de tráfico | HTTPS/TLS y rechazo de certificados no confiables |
| Robo de teléfono o PC | Credenciales protegidas, sesiones revocables y bloqueo del dispositivo |
| Contraseña adivinada | Hash robusto, límites de intentos, auditoría y política de credenciales |
| Usuario con privilegios excesivos | Permisos por acción y alcance, mínimo privilegio y separación de funciones |
| Reintento o duplicación de operaciones | Idempotencia persistente y transacciones atómicas |
| Manipulación de fecha u hora del cliente | Tiempo y secuencia autoritativos del servidor |
| Alteración o borrado de auditoría | Protección de registros, acceso restringido y respaldo |
| Pérdida o corrupción del servidor | Copias verificadas, restauración probada y procedimiento de continuidad |
| Malware o sistema operativo obsoleto | Requisitos mínimos de plataforma, actualizaciones y aislamiento |
| Exposición accidental del servicio | Firewall, interfaces de escucha controladas y puertos mínimos |

### 36.3 Límites de seguridad de la LAN

- El servidor no expondrá servicios administrativos innecesarios.
- El firewall permitirá solo los puertos y perfiles de red necesarios.
- No se habilitará acceso desde redes públicas o interfaces no previstas.
- El administrador podrá desactivar la conexión de clientes y detener el servicio de forma controlada.
- Los respaldos estarán protegidos independientemente de la base activa.
- Los registros y diagnósticos tendrán acceso restringido y evitarán datos sensibles.
- La aplicación no dependerá de una conexión externa para autenticar usuarios o validar certificados privados de la instalación.

### 36.4 Riesgos residuales

La arquitectura no podrá garantizar protección absoluta si el propio servidor está comprometido, si un administrador autorizado actúa maliciosamente, si el sistema operativo carece de soporte o si las claves de recuperación se pierden. Estos riesgos deberán reducirse mediante controles administrativos, actualizaciones, separación de funciones, respaldo externo protegido y procedimientos de recuperación.

La Toshiba con Windows 7 SP1 de 32 bits solo servirá para pruebas aisladas con datos sintéticos. No será una plataforma apta para alojar datos empresariales reales ni para validar seguridad de producción.

### 36.5 Plan de validación de seguridad

Antes del piloto se deberán ejecutar pruebas de:

1. Dispositivo no emparejado intentando consultar rutas protegidas.
2. Certificado de servidor inválido, vencido o sustituido.
3. Token ausente, manipulado, vencido y revocado.
4. Usuario válido sin permiso intentando una acción restringida.
5. Dispositivo revocado que intenta reconectarse.
6. Intentos repetidos de autenticación.
7. Cambio de roles durante una sesión activa.
8. Robo simulado de token y cierre remoto de sesión.
9. Acceso al respaldo sin la clave autorizada.
10. Recuperación después de restaurar el servidor y sus certificados.
11. Ausencia de secretos en registros y mensajes de error.
12. Acceso desde una interfaz de red no autorizada.

Los resultados se documentarán con evidencia reproducible, limitaciones y acciones correctivas. La PoC de laboratorio no se considerará una auditoría ni una certificación de seguridad.

### 36.6 Criterio de aprobación

El diseño de seguridad podrá pasar a implementación cuando exista un flujo completo de identidad, emparejamiento, autenticación, autorización, revocación, auditoría y recuperación; cuando los riesgos residuales estén identificados; y cuando las pruebas esenciales tengan criterios de aceptación verificables.


## 37. Contratos de identidad y administración

Esta sección traduce el modelo de confianza y administración de las secciones anteriores en operaciones de servicio que podrán implementarse y probarse. Las rutas son propuestas de diseño para la futura API; no amplían las rutas de la PoC básica ni constituyen todavía un contrato congelado.

### 37.1 Principios del contrato

- Toda operación administrativa se ejecutará en el servidor y requerirá autorización explícita.
- Los identificadores serán UUID opacos; no se utilizarán números secuenciales como credenciales.
- Las rutas de administración no devolverán secretos, hashes de contraseñas, tokens ni claves privadas.
- Las operaciones que cambien estado tendrán identificador de solicitud, resultado auditable e idempotencia cuando proceda.
- Los clientes mostrarán únicamente los datos que el usuario esté autorizado a consultar.
- La revocación será efectiva en el servidor, aunque el dispositivo conserve información local.

### 37.2 Rutas candidatas

| Método y ruta | Propósito | Protección |
|---|---|---|
| POST /api/v1/auth/login | Autenticar un usuario y dispositivo ya registrados | TLS; límites de intentos |
| POST /api/v1/auth/refresh | Renovar una sesión válida | TLS; sesión vigente |
| POST /api/v1/auth/logout | Cerrar la sesión actual | Sesión autenticada |
| GET /api/v1/auth/me | Consultar identidad, sesión y permisos efectivos | Sesión autenticada |
| POST /api/v1/enrollment/requests | Solicitar emparejamiento de dispositivo | TLS; autorización temporal |
| POST /api/v1/enrollment/complete | Completar emparejamiento autorizado | TLS; código de un solo uso |
| GET /api/v1/admin/devices | Consultar dispositivos registrados | Permiso administrativo |
| POST /api/v1/admin/devices/{id}/revoke | Revocar un dispositivo | Permiso administrativo reforzado |
| GET /api/v1/admin/users | Consultar usuarios | Permiso de administración de usuarios |
| POST /api/v1/admin/users | Crear usuario | Permiso de administración de usuarios |
| PATCH /api/v1/admin/users/{id} | Cambiar estado o datos permitidos del usuario | Permiso administrativo |
| GET /api/v1/admin/roles | Consultar roles y permisos | Permiso administrativo |
| PUT /api/v1/admin/users/{id}/assignments | Modificar asignaciones de roles y alcances | Permiso específico y auditoría |
| GET /api/v1/admin/sessions | Consultar sesiones activas | Permiso administrativo |
| POST /api/v1/admin/sessions/{id}/revoke | Revocar una sesión | Permiso administrativo |

Las rutas de administración podrán reorganizarse durante el diseño de API. No se permitirá que un cliente modifique directamente tablas o archivos de persistencia.

### 37.3 Flujo de autenticación

1. El cliente establece HTTPS y valida la identidad del servidor.
2. El cliente presenta la identidad del dispositivo emparejado y las credenciales del usuario.
3. El servidor valida el estado del usuario, dispositivo y política de acceso.
4. El servidor genera un token aleatorio de sesión y registra su asociación con usuario, dispositivo, permisos y vencimientos.
5. El cliente protege el token en el almacén seguro de su plataforma.
6. Cada solicitud posterior presenta el token mediante la cabecera de autorización.
7. El servidor verifica estado, vencimiento, revocación y permisos en cada operación.
8. Al cerrar sesión, expirar o revocar, el servidor invalida el token.

No se enviarán contraseñas en URL ni se conservarán en el cliente después de completar la autenticación. El método de autenticación podrá evolucionar, pero no reducirá las exigencias de TLS ni de autorización del servidor.

### 37.4 Respuestas de autenticación y administración

Las respuestas incluirán el envoltorio común del contrato de la sección 32. Los datos de sesión podrán incluir identificador de sesión, vencimiento y permisos efectivos resumidos. Nunca incluirán el token de otra sesión ni datos secretos de autenticación.

Los listados de usuarios y dispositivos devolverán solo campos administrativos necesarios, con paginación y filtros. Los datos sensibles y los secretos se excluirán de forma predeterminada.

### 37.5 Cambios de privilegios

Cuando cambien roles, permisos, alcances o estado de un usuario:

- El servidor invalidará o actualizará las sesiones afectadas conforme a la política de seguridad.
- Un cambio de privilegio no dependerá de que el cliente cierre y vuelva a abrir la aplicación.
- La operación quedará auditada con actor, objetivo, valores anteriores y nuevos cuando sea seguro registrarlos, instante y resultado.
- Las asignaciones críticas podrán requerir aprobación adicional o separación de funciones.
- El cliente actualizará su vista de permisos y no seguirá mostrando acciones que ya no estén autorizadas.

### 37.6 Idempotencia y control de cambios administrativos

Las altas, revocaciones y cambios de asignación deberán resistir reintentos de red. Se aplicarán claves de idempotencia y control de versión del recurso cuando sea necesario para impedir que dos administradores sobrescriban cambios sin advertencia.

La misma clave con contenido distinto se rechazará. Las operaciones no se marcarán como realizadas mientras su resultado sea desconocido.

## 38. Estados y reglas del ciclo de vida

Se utilizarán estados explícitos para impedir transiciones ambiguas y facilitar auditoría y pruebas.

### 38.1 Dispositivos

| Estado actual | Acción | Estado resultante | Condición |
|---|---|---|---|
| No registrado | Solicitar emparejamiento | Pendiente | Inicio permitido |
| Pendiente | Completar emparejamiento | Activo | Código válido y autorización |
| Pendiente | Vencer o cancelar | Retirado | No se emitió credencial |
| Activo | Suspender | Suspendido | Administrador autorizado |
| Suspendido | Reactivar | Activo | Revisión autorizada |
| Activo o suspendido | Revocar | Revocado | Administrador autorizado |
| Revocado | Intentar reactivar | Sin transición directa | Requiere nuevo emparejamiento |

Un dispositivo revocado no recuperará credenciales antiguas. La reactivación de un dispositivo suspendido podrá conservar su identidad si no existe sospecha de compromiso; la revocación será irreversible para esa credencial.

### 38.2 Usuarios

| Estado actual | Acción | Estado resultante |
|---|---|---|
| Pendiente | Activar | Activo |
| Activo | Suspender | Suspendido |
| Suspendido | Reactivar | Activo |
| Activo o suspendido | Desactivar | Desactivado |
| Desactivado | Reactivar | Solo mediante procedimiento autorizado |

Un usuario suspendido o desactivado no podrá iniciar sesión ni ejecutar nuevas operaciones. Las sesiones existentes se invalidarán según la política definida. Su historial y referencias documentales se conservarán.

### 38.3 Sesiones

| Estado | Causa | Resultado |
|---|---|---|
| Activa | Autenticación correcta | Puede realizar acciones autorizadas |
| Renovada | Renovación válida | Nuevo token o vigencia actualizada |
| Expirada | Inactividad o vencimiento absoluto | Requiere autenticación |
| Revocada | Cierre, administrador o cambio crítico | Rechazo inmediato |
| Bloqueada | Riesgo o política de seguridad | Requiere recuperación autorizada |

El servidor será responsable de las transiciones. La hora del cliente no podrá prolongar una sesión ni revertir su expiración.

### 38.4 Reglas de transición

- Las transiciones no previstas serán rechazadas.
- Las acciones administrativas deberán ser autorizadas por el servidor.
- Cada transición registrará actor, estado anterior, estado nuevo, instante y motivo codificado.
- Las operaciones de transición serán atómicas.
- Los estados revocados y desactivados no se borrarán físicamente si forman parte de la trazabilidad.
- Las transiciones críticas deberán poder consultarse para auditoría y diagnóstico.

## 39. Modelo mínimo de datos de seguridad y auditoría

El modelo lógico se mantendrá independiente del motor de persistencia. Los nombres son ilustrativos y deberán ajustarse al diseño de dominio y a la base seleccionada.

### 39.1 Entidades conceptuales

| Entidad | Información esencial | Observaciones |
|---|---|---|
| Installation | Identificador de instalación, estado y metadatos no secretos | Distingue entornos y restauraciones |
| User | Identificador, nombre de acceso, estado y verificador de credencial | Nunca almacena contraseña en claro |
| Device | Identificador, instalación, plataforma, nombre, estado y fecha de alta | IP no es identidad |
| DeviceCredential | Referencia de clave o credencial, emisión, vencimiento y revocación | Material secreto protegido |
| Enrollment | Solicitud, expiración, intentos, estado y administrador autorizante | Código temporal no se conserva en claro |
| Session | Usuario, dispositivo, emisión, expiración, estado y correlación | Token no se almacena en claro si puede guardarse un verificador |
| Role | Identificador, nombre y descripción | Conjunto reutilizable de permisos |
| Permission | Recurso, acción y condición | Granularidad por acción |
| RoleAssignment | Usuario, rol, alcance, vigencia y actor asignante | Permite alcance organizativo |
| AuditEvent | Actor, acción, objetivo, instante, origen, resultado y correlación | Acceso restringido y conservación definida |

### 39.2 Reglas de integridad

- Los identificadores de usuario, dispositivo, sesión y evento serán únicos.
- Las referencias a usuarios y dispositivos históricos no se eliminarán al desactivar cuentas.
- La revocación de una credencial no borrará el registro de su existencia ni la auditoría.
- Las sesiones deberán referenciar un usuario y dispositivo válidos para la instalación.
- Las asignaciones de roles tendrán alcance y vigencia explícitos cuando corresponda.
- Los cambios de permisos no podrán dejar asignaciones huérfanas o ambiguas.
- Los eventos de auditoría no se modificarán desde las funciones ordinarias de la aplicación.
- Los datos de credenciales y claves tendrán controles de acceso y protección específicos.

### 39.3 Auditoría y conservación

Se distinguirán los eventos técnicos de conexión, los eventos de seguridad y los eventos de negocio. Podrán compartir un identificador de correlación, pero no se mezclarán de modo que los registros técnicos sustituyan la auditoría contable.

La política de conservación, exportación, protección contra alteración y acceso a auditoría deberá ajustarse a los requisitos normativos aplicables y al volumen real de la instalación. No se fijará un plazo arbitrario antes de verificar esos requisitos.

### 39.4 Pruebas de aceptación del modelo

1. Un usuario desactivado no puede iniciar sesión.
2. Un dispositivo revocado no puede autenticarse aunque conserve un token local.
3. Una sesión expirada o revocada es rechazada por el servidor.
4. Un cambio de permisos impide nuevas acciones no autorizadas.
5. Dos administradores que modifican la misma asignación no se sobrescriben silenciosamente.
6. Los registros históricos conservan el actor original después de desactivar al usuario.
7. Un código de emparejamiento solo puede utilizarse una vez y dentro de su vigencia.
8. La restauración mantiene la identidad de instalación y no habilita dos autoridades activas.
9. Ninguna respuesta o registro expone contraseñas, tokens o claves privadas.
10. Las operaciones administrativas reintentadas no producen duplicados.

El diseño de estas entidades y transiciones se validará junto con el modelo general de datos y el sistema de auditoría de ContaMovil ++ antes de implementarlo. La autorización funcional de las operaciones contables se complementa con [Especificación de permisos y segregación de funciones contables](ESPECIFICACION_PERMISOS_CONTABLES.md), que define permisos por acción y alcance, separación de funciones y aprobaciones específicas.


## 40. Objetivos de recuperación y continuidad del servicio

La continuidad se diseñará como una capacidad verificable, no como una promesa genérica de que existen copias de seguridad.

### 40.1 Conceptos y objetivos

Se definirán por instalación y por tipo de operación:

- **RPO (Recovery Point Objective):** cantidad máxima de información reciente que la entidad acepta perder, expresada como intervalo de tiempo o punto recuperable.
- **RTO (Recovery Time Objective):** tiempo máximo aceptable para recuperar el servicio y volver a operar.
- **Punto de recuperación:** instante consistente al que corresponden la base de datos, los archivos asociados y los metadatos incluidos en la copia.
- **Servicio degradado:** modo explícito en el que se permite consultar información local o preparar borradores, sin presentar operaciones no confirmadas como registradas en el servidor.

No se fijarán valores universales de RPO/RTO sin conocer jornada, volumen, criticidad, medios de respaldo, conectividad, disponibilidad eléctrica y capacidad de soporte del piloto.

### 40.2 Confirmación durable de operaciones

- Una operación compartida solo se comunicará como confirmada después de que la transacción y su resultado idempotente hayan quedado persistidos conforme a la política de durabilidad del motor.
- En PostgreSQL se mantendrá la durabilidad síncrona apropiada para operaciones contables; no se desactivarán fsync ni full_page_writes para obtener rendimiento.
- El servidor no responderá «confirmado» antes de completar el punto de persistencia que garantiza el motor.
- Si se pierde la conexión después del commit y antes de recibir la respuesta, el cliente mostrará resultado desconocido y consultará o reintentará con la misma clave idempotente.
- La pérdida de respuesta no autoriza a generar una nueva operación.

PostgreSQL documenta que el commit síncrono espera la persistencia de WAL antes de informar éxito; la modalidad asíncrona puede perder transacciones recientes que ya fueron informadas como completadas. También advierte que desactivar full_page_writes puede producir corrupción o pérdida silenciosa tras fallos del sistema. Por ello, no se adoptarán ajustes de durabilidad reducida como optimización ordinaria del sistema contable. (Referencias: documentación oficial de PostgreSQL sobre WAL y fiabilidad).

### 40.3 Niveles de continuidad que se compararán

| Nivel | Protección prevista | Uso que deberá evaluarse |
|---|---|---|
| Básico | Copias programadas, cifradas, verificadas y exportables a medio externo | Instalación pequeña con interrupciones tolerables |
| Reforzado | Copias base más registro de cambios que permita recuperar puntos intermedios | Instalación con menor RPO y mayor volumen de operaciones |
| Alta continuidad | Servidor sustituto, procedimientos de conmutación y copias independientes; posible réplica | Instalación cuya interrupción prolongada no sea aceptable |

Estos niveles son perfiles de diseño, no planes comerciales ni requisitos mínimos ya aprobados. Una réplica no sustituye a un respaldo: puede reproducir también borrados, errores lógicos o alteraciones maliciosas.

### 40.4 Estados del servicio

El servidor y los clientes distinguirán, como mínimo:

- Operativo.
- Operativo con advertencia de respaldo.
- Respaldo en ejecución.
- Respaldo fallido o no verificado.
- Recuperación en curso.
- Recuperado, pendiente de comprobación administrativa.
- Solo lectura por mantenimiento o contingencia.
- No disponible.

La interfaz no confundirá «servidor responde» con «datos protegidos». El estado de último respaldo válido, su antigüedad y el resultado de la última prueba de integridad deberán poder consultarse por personal autorizado.

### 40.5 Criterios de continuidad

- No se informará una copia como válida si su proceso quedó interrumpido.
- No se eliminará la última copia verificada para liberar espacio sin comprobar que existen otras copias recuperables.
- La falta de espacio, fallo de medio o error de cifrado generará alerta visible y registro.
- Las tareas de mantenimiento no se ejecutarán silenciosamente si pueden impedir operaciones críticas.
- La recuperación deberá preservar la trazabilidad y evitar dos servidores activos con autoridad sobre la misma instalación.

## 41. Estrategia de respaldo según el motor de persistencia

La estrategia se adaptará al motor elegido y no se basará en copiar archivos abiertos de forma improvisada.

### 41.1 PostgreSQL en el servidor

Se compararán tres mecanismos complementarios:

1. **Respaldo lógico:** pg_dump permite exportar una base de datos de forma consistente mientras hay actividad concurrente y sin bloquear a los usuarios. No incluye por sí solo todos los objetos globales del clúster y no constituye, en escenarios de producción más exigentes, una estrategia completa de recuperación continua.
2. **Respaldo físico base:** pg_basebackup copia el clúster completo mientras el servidor está en uso y puede servir como base para recuperación y archivado continuo.
3. **Archivado WAL y recuperación a un punto en el tiempo:** permite recuperar el clúster a un instante anterior dentro de la secuencia de registros disponible, siempre que se conserve una cadena continua y válida de WAL desde la copia base.

La documentación oficial de PostgreSQL diferencia expresamente los respaldos lógicos, físicos y el archivado continuo. El archivado PITR requiere una secuencia continua de WAL y ensayos de restauración; no se supondrá que un archivo pg_dump permite reproducir ese historial.

Fuentes oficiales:
- pg_dump: https://www.postgresql.org/docs/current/app-pgdump.html
- pg_basebackup: https://www.postgresql.org/docs/current/app-pgbasebackup.html
- Backup y recuperación PITR: https://www.postgresql.org/docs/current/continuous-archiving.html

### 41.2 Objetos globales y configuración

El plan de recuperación identificará por separado los elementos necesarios para reconstruir el servicio:

- Base de datos y objetos de negocio.
- Roles y permisos propios del motor.
- Configuración necesaria del servidor.
- Historial de migraciones y versión de esquema.
- Archivos adjuntos y documentos almacenados fuera de la base.
- Certificados y material criptográfico, gestionados bajo protección independiente.
- Parámetros de instalación y referencias a la entidad.

No se incluirán contraseñas, tokens de sesión ni secretos operativos en el manifiesto o en los registros del respaldo. La información sensible imprescindible para recuperación tendrá un procedimiento de custodia separado.

### 41.3 Instalación individual con SQLite/SQLCipher

En modo local individual se deberá generar una copia coherente mediante un mecanismo de respaldo expresamente compatible con la versión y configuración de SQLCipher utilizada.

No se copiará sin más el archivo de base de datos mientras la aplicación está abierta. Si se utiliza WAL, los archivos auxiliares y el estado transaccional deben tratarse correctamente; una copia incompleta puede omitir cambios o quedar inconsistente.

No se asumirá que la Online Backup API de SQLite funciona automáticamente sobre una base cifrada SQLCipher. La documentación de SQLCipher advierte que el mecanismo genérico de backup de SQLite no es compatible con bases cifradas en las integraciones donde está deshabilitado. Se evaluará la exportación mediante las funciones propias de SQLCipher, como `sqlcipher_export()`, o el mecanismo específico recomendado para la versión elegida. El resultado deberá conservar el cifrado y probarse con Room y la biblioteca exacta de la fundación Android.

Fuentes:
- SQLite Online Backup API: https://www.sqlite.org/backup.html
- SQLCipher API y `sqlcipher_export()`: https://www.zetetic.net/sqlcipher/sqlcipher-api/index.html
- Documentación de SQLCipher Android: https://github.com/sqlcipher/sqlcipher-android

### 41.4 Copia lógica y portabilidad

Las exportaciones lógicas podrán utilizarse para migración, inspección controlada o recuperación selectiva cuando corresponda. No se utilizarán como sustituto automático de copias físicas y registros WAL cuando se requiera recuperación a un punto temporal.

La restauración entre motores distintos (SQLite y PostgreSQL) será una migración de datos mediante el formato de intercambio definido, validaciones de dominio y conciliación; no una restauración binaria.

### 41.5 Decisiones pendientes

- Motor de persistencia definitivo para cada modalidad.
- Frecuencia y retención de copias.
- Necesidad de WAL/PITR en el piloto.
- Volumen de archivos adjuntos y su estrategia de copia.
- Requisitos de portabilidad entre versiones y plataformas.
- Capacidad de almacenamiento y medios externos disponibles.

## 42. Paquete de respaldo, manifiesto y protección

Cada copia exportable será un paquete identificable, verificable y autocontenido en la medida necesaria para su restauración.

### 42.1 Contenido lógico

El paquete deberá incluir, según modalidad:

- Datos consistentes de la instalación.
- Archivos asociados incluidos en el alcance de copia.
- Identificador de instalación y de respaldo.
- Versiones de aplicación, contrato y esquema.
- Motor y versión de persistencia.
- Fecha y zona horaria de creación.
- Punto temporal o referencia de consistencia.
- Inventario de componentes incluidos y excluidos.
- Resultado de las comprobaciones efectuadas.
- Manifiesto de hashes e integridad.
- Indicaciones de formato y procedimiento de restauración.

El manifiesto no incluirá secretos ni material privado de claves. La autenticidad del paquete deberá protegerse mediante firma o mecanismo criptográfico equivalente, además de cifrado.

### 42.2 Protección criptográfica

- El respaldo exportado se cifrará antes de almacenarlo en un medio externo.
- La clave de cifrado se custodiará separada del archivo de respaldo.
- El sistema permitirá una recuperación autorizada sin depender de la cuenta personal de un desarrollador ni de un servicio en la nube.
- Se estudiará una clave de recuperación administrada por la entidad y un mecanismo de rotación que no invalide copias históricas.
- Las claves privadas de identidad del servidor no se copiarán automáticamente junto con el paquete ordinario de datos.
- La pérdida de claves de recuperación se tratará como riesgo crítico y deberá quedar explicada al administrador antes de habilitar la política de respaldo.

### 42.3 Integridad y autenticidad

Se comprobarán:
- Hash de cada componente.
- Correspondencia entre manifiesto y contenido.
- Autenticidad del manifiesto.
- Integridad del contenedor cifrado.
- Versión de formato admitida.
- Compatibilidad de esquema y motor para la restauración.

Un hash detecta cambios accidentales, pero por sí solo no demuestra quién generó la copia. Se requerirá autenticidad criptográfica del manifiesto o un control equivalente.

### 42.4 Publicación atómica de copias

El sistema generará primero el paquete en una ubicación temporal. Solo lo marcará como completo y disponible después de terminar la escritura, cifrado, cálculo de integridad y validación del manifiesto.

Si el proceso se interrumpe, el archivo parcial no aparecerá como respaldo válido. La copia anterior no se eliminará hasta que la nueva haya sido verificada y se compruebe la política de retención.

### 42.5 Archivos y consistencia temporal

Cuando existan documentos, imágenes, firmas, comprobantes u otros archivos fuera de la base de datos, se deberá asegurar que el conjunto de archivos corresponde al mismo punto de recuperación que la base.

Se evaluarán:
- Almacenamiento de archivos inmutables identificados por contenido.
- Manifiesto que relacione registros y archivos.
- Instantánea coordinada de base y repositorio documental.
- Pausa breve y controlada de escrituras si el diseño de almacenamiento no permite una instantánea coherente.

No se permitirá restaurar una base que referencia archivos que no están incluidos, ni presentar como recuperado un documento cuyo contenido falta.

## 43. Procedimiento de respaldo y política de retención

### 43.1 Flujo de respaldo

1. Verificar que el servidor y el almacenamiento están operativos.
2. Comprobar espacio disponible y destino autorizado.
3. Registrar el inicio y el identificador único del trabajo.
4. Capturar una instantánea consistente de la base según el motor.
5. Capturar los archivos asociados en el mismo punto lógico.
6. Incluir los metadatos y versiones requeridos.
7. Generar el manifiesto.
8. Cifrar el paquete y autenticar su integridad.
9. Escribirlo en una ubicación temporal.
10. Verificar el paquete resultante.
11. Publicarlo como copia completa.
12. Registrar resultado, tamaño, duración, destino y punto de recuperación.
13. Aplicar retención sin eliminar copias necesarias para recuperación.
14. Alertar al administrador si cualquier fase falla.

### 43.2 Destinos y separación de fallos

La copia no se considerará independiente si permanece exclusivamente en el mismo disco físico que la base activa.

Se estudiarán medios externos extraíbles, unidades independientes o almacenamiento local secundario administrado por la entidad. El uso de nube no será obligatorio.

Se recomendará mantener más de una generación y, cuando los recursos lo permitan, una copia desconectada o protegida frente a modificaciones ordinarias. La política concreta deberá equilibrar capacidad, rotación, seguridad física y facilidad de uso.

### 43.3 Retención

La retención deberá contemplar:
- Copias recientes para errores operativos.
- Copias periódicas para recuperar versiones anteriores.
- Copias de cierre o hitos que la entidad deba conservar.
- Copias previas a migraciones y actualizaciones importantes.
- Conservación conforme a requisitos documentales, contables y legales aplicables.

No se fijarán plazos universales hasta verificar las normas de conservación aplicables y las necesidades de la entidad piloto.

### 43.4 Automatización y control administrativo

- La programación será configurable por personal autorizado.
- Las copias manuales estarán disponibles bajo autorización y quedarán auditadas.
- Se podrá comprobar fecha, tamaño, resultado y destino de cada copia.
- El sistema alertará sobre copias vencidas, fallidas, incompletas o nunca verificadas mediante restauración.
- La eliminación manual o automática de copias estará protegida contra errores y permisos excesivos.
- El administrador podrá exportar una copia sin conexión a Internet.

### 43.5 Pruebas del proceso de respaldo

- Interrupción por falta de espacio.
- Pérdida del medio externo durante la escritura.
- Apagado inesperado durante la captura.
- Fallo del cifrado o de la firma.
- Archivo modificado después de la copia.
- Copia incompleta de archivos adjuntos.
- Retención con varias generaciones y recuperación de una versión anterior.
- Respaldo concurrente con usuarios activos.
- Repetición del trabajo tras error sin publicar dos copias con el mismo identificador.

## 44. Restauración, sustitución del servidor y recuperación de identidad

La restauración será un procedimiento administrativo controlado. No se ejecutará automáticamente al detectar un error ni sobrescribirá la instalación activa sin verificación.

### 44.1 Flujo general

1. Declarar la incidencia y determinar si el servidor activo debe aislarse.
2. Seleccionar el punto de recuperación autorizado.
3. Verificar integridad, autenticidad y posibilidad de descifrado del paquete.
4. Comprobar compatibilidad de versiones y dependencias.
5. Restaurar en un entorno aislado o de preparación.
6. Recuperar base de datos, archivos y metadatos.
7. Aplicar únicamente migraciones compatibles y documentadas.
8. Ejecutar comprobaciones técnicas y de dominio.
9. Comparar conteos, saldos de control, períodos, documentos y relaciones.
10. Revisar identidad de instalación, dispositivos, usuarios y revocaciones.
11. Obtener aprobación del responsable autorizado.
12. Habilitar el servidor restaurado como única autoridad de esa instalación.
13. Registrar la recuperación y conservar evidencia del proceso.

### 44.2 Prevención de dos servidores autoritativos

La restauración o sustitución deberá evitar que el servidor original y el restaurado acepten escrituras simultáneamente para la misma instalación.

Se necesitará un procedimiento de aislamiento, transferencia de autoridad y activación. El identificador de instalación no será suficiente por sí solo para impedir una duplicación física del servidor.

### 44.3 Recuperación de certificados y claves

Los certificados de servidor y sus claves privadas tendrán un procedimiento separado de recuperación.

- Si la clave privada original se conserva de forma segura y la transferencia del servidor es autorizada, se podrá evaluar su restauración controlada.
- Si la clave se pierde o se sospecha que fue comprometida, se generará una nueva identidad criptográfica.
- Los clientes deberán validar la nueva identidad mediante un procedimiento autenticado de renovación o reemparejamiento.
- No se aceptará un certificado nuevo solo porque el servidor restaurado responde en la misma IP.
- La clave de cifrado de los respaldos se recuperará por su propio procedimiento de custodia, independiente de los certificados de conexión.

### 44.4 Revocaciones y sesiones después de restaurar

Una restauración puede devolver el estado de usuarios, dispositivos y sesiones a un instante anterior al último respaldo. Para evitar reactivar accesos revocados después de ese punto:

- Todas las sesiones activas se invalidarán al completar una restauración de desastre.
- Los administradores deberán autenticarse de nuevo.
- Se revisará el estado de dispositivos y credenciales antes de habilitar conexiones.
- Se estudiará conservar un registro de revocaciones y cambios críticos fuera del conjunto principal de respaldo, protegido contra alteración y con reconciliación verificable.
- Si no puede comprobarse la vigencia de una credencial, se exigirá revalidación o nuevo emparejamiento.
- El proceso de recuperación dejará constancia del punto de restauración y de las decisiones tomadas sobre credenciales.

La invalidación de sesiones reduce el riesgo, pero no resuelve por sí sola la pérdida de eventos de revocación posteriores al respaldo; esa brecha debe cerrarse mediante el mecanismo de registro externo o revalidación definido.

### 44.5 Validación posterior

Antes de volver a operar se comprobarán:
- Integridad física y lógica de la base.
- Integridad referencial.
- Consistencia de documentos y archivos asociados.
- Correspondencia entre saldos, movimientos y documentos.
- Numeración y unicidad.
- Versiones de esquema y aplicación.
- Roles, permisos y usuarios.
- Identidad criptográfica y certificados.
- Ausencia de sesiones antiguas válidas.
- Estado de copias y programación de respaldo.
- Acceso de clientes y recuperación de su estado.

### 44.6 Criterios de cierre

La recuperación no se considerará terminada hasta que el responsable autorizado acepte los controles, se confirme que solo existe una autoridad activa y se registre cualquier pérdida dentro del RPO aprobado, además de las incidencias pendientes.

## 45. Pruebas de recuperación y criterios de aceptación

Las pruebas deberán demostrar que el sistema puede recuperar información y volver a operar, no limitarse a comprobar que se generó un archivo.

### 45.1 Pruebas técnicas

1. Crear respaldo con usuarios activos y escrituras concurrentes.
2. Interrumpir el respaldo en distintas fases y comprobar que no se publica como válido.
3. Restaurar en un equipo distinto.
4. Restaurar una copia lógica y una copia física según la estrategia elegida.
5. Recuperar un punto temporal mediante WAL si se adopta PITR.
6. Restaurar archivos asociados y verificar sus referencias.
7. Intentar restaurar un paquete alterado.
8. Intentar restaurar sin la clave autorizada.
9. Recuperar claves mediante el procedimiento de custodia.
10. Restaurar tras pérdida total del servidor original.
11. Comprobar que no se activan dos servidores de la misma instalación.
12. Comprobar que sesiones y dispositivos revocados no recuperan acceso.
13. Medir duración y consumo de recursos de copia y restauración.
14. Repetir la prueba con una versión anterior compatible y una incompatible.

### 45.2 Pruebas funcionales y contables

- Comparar saldos y totales de control antes y después de restaurar.
- Verificar documentos, detalles, asientos y relaciones entre módulos.
- Confirmar que no aparecen operaciones duplicadas.
- Confirmar que no faltan operaciones que estaban dentro del punto de recuperación.
- Verificar períodos abiertos/cerrados y numeraciones.
- Comprobar archivos adjuntos, comprobantes y documentos generados.
- Verificar auditoría y referencias a usuarios históricos.

### 45.3 Evidencia obligatoria

Cada ensayo conservará:
- Identificador de prueba.
- Versiones de aplicación, esquema y motor.
- Hardware y almacenamiento.
- Tamaño de datos y archivos.
- Punto de respaldo.
- Duración de cada fase.
- Resultado de validaciones.
- RPO observado y RTO observado.
- Errores, limitaciones y acciones correctivas.

### 45.4 Criterios de aceptación

- Ningún respaldo incompleto se presenta como válido.
- Todo respaldo aceptado supera verificación de integridad y autenticidad.
- La restauración puede realizarse sin depender de Internet ni de una cuenta personal de desarrollador.
- La clave de recuperación está disponible por el procedimiento autorizado y no se almacena junto al paquete sin protección.
- Los datos, archivos y referencias recuperados son coherentes.
- Los resultados contables superan los controles de conciliación definidos.
- Las sesiones antiguas no permanecen activas tras recuperación de desastre.
- La autoridad única de la instalación queda restablecida.
- Se mide el RPO y RTO real y se compara con los objetivos aprobados.
- Se documentan y corrigen los fallos antes de considerar apta la solución para un piloto.

### 45.5 Puerta para avanzar a producción

La estrategia de respaldo y recuperación solo podrá aprobarse cuando se hayan elegido el motor y topología, definido RPO/RTO con la entidad piloto, especificado la custodia de claves y superado restauraciones completas en un entorno representativo. Una PoC exitosa no sustituye estas pruebas ni autoriza el uso de datos reales.


## 46. Copias y restauración de la base local cifrada en Android

La base local de ContaMovil ++ está cifrada mediante SQLCipher y su clave de base de datos se protege con Android Keystore. Esta protección es adecuada para el uso normal en el dispositivo, pero obliga a diseñar expresamente la migración y recuperación de datos.

### 46.1 Límite de Android Keystore

Las claves generadas o importadas en Android Keystore pueden permanecer no exportables y utilizarse para operaciones criptográficas sin revelar el material de clave. Por tanto, no se debe asumir que una clave protegida por Keystore en un teléfono podrá copiarse a otro dispositivo y utilizarse allí.

El sistema Android de copia automática puede trasladar archivos de la aplicación, pero no convierte una clave ligada al Keystore original en una clave utilizable en el dispositivo nuevo. Una copia de la base cifrada sin un procedimiento independiente de recuperación puede ser irrecuperable.

Fuentes oficiales:
- Android Keystore: https://developer.android.com/privacy-and-security/keystore
- Android Auto Backup: https://developer.android.com/identity/data/autobackup

### 46.2 Separación de claves recomendada para evaluar

Se estudiará separar dos funciones:

1. **Clave operativa de base de datos:** clave aleatoria de alta entropía utilizada por SQLCipher y protegida localmente mediante Android Keystore.
2. **Clave de recuperación del respaldo:** secreto distinto, destinado exclusivamente a cifrar o proteger una copia exportable y recuperable en otro dispositivo.

La clave operativa no se exportará en claro. Para crear una copia portátil se utilizará una operación de exportación cifrada compatible con SQLCipher, que escriba una nueva base protegida con la clave de respaldo. La aplicación no creará una copia temporal en texto claro como paso ordinario.

Se compararán dos modalidades de recuperación:

- Contraseña de respaldo elegida por el usuario, derivada mediante una función resistente a ataques de diccionario, con parámetros medidos en dispositivos modestos.
- Clave de recuperación aleatoria de alta entropía, mostrada o exportada una sola vez mediante un procedimiento seguro y custodiada por la entidad.

Podrá estudiarse una combinación de ambas, pero no se reutilizará la contraseña de inicio de sesión como clave de base de datos ni como secreto de respaldo.

### 46.3 Flujo de exportación local

1. Solicitar autorización al usuario y comprobar que no existe una operación crítica en curso.
2. Crear una instantánea coherente mediante el mecanismo de exportación SQLCipher compatible.
3. Generar o solicitar el secreto de respaldo conforme a la política seleccionada.
4. Exportar a una base cifrada con clave independiente de la clave operativa del teléfono.
5. Crear manifiesto con instalación, versión de aplicación, esquema, fecha, identificador y hashes.
6. Cifrar y autenticar el paquete final, si la exportación SQLCipher no cubre por sí sola todos los componentes del contenedor.
7. Verificar que el archivo puede abrirse con la clave de respaldo y que sus datos superan controles.
8. Publicar la copia como completa solo después de validar el resultado.
9. Registrar el resultado sin guardar la contraseña ni la clave.

La exportación no incluirá tokens de sesión, contraseñas de usuarios ni credenciales de red. El usuario deberá volver a autenticarse después de una restauración o migración.

### 46.4 Flujo de restauración en otro dispositivo

1. Verificar el paquete, manifiesto, integridad y versión.
2. Solicitar el secreto de recuperación.
3. Abrir o importar la base cifrada dentro del proceso protegido de la aplicación.
4. Validar esquema, integridad y referencias.
5. Crear una nueva clave operativa aleatoria en el dispositivo de destino.
6. Importar o exportar los datos hacia una nueva base SQLCipher protegida con esa clave.
7. Proteger la nueva clave operativa con el Android Keystore del dispositivo destino.
8. Cerrar y validar la nueva base.
9. Reemplazar la base activa mediante un cambio controlado, conservando una ruta de reversión hasta completar la verificación.
10. Limpiar de memoria los buffers de claves cuando ya no sean necesarios.
11. Solicitar autenticación de usuario y volver a emparejar el dispositivo con el servidor, si la instalación utiliza red local.

La clave del Keystore del dispositivo de origen no se trasladará ni se intentará reutilizar en el dispositivo de destino.

### 46.5 Copia automática del sistema Android

Se definirá explícitamente qué datos pueden incluirse en Auto Backup y en transferencia entre dispositivos.

- No se copiarán tokens de sesión ni secretos protegidos por claves que no puedan existir en el destino.
- La base SQLCipher no se incluirá en una copia automática ordinaria si no forma parte de un procedimiento de recuperación compatible.
- Los archivos que contengan credenciales ligadas al Keystore se excluirán de cloud backup y device transfer cuando no puedan restaurarse de forma segura.
- La copia/restauración propia de ContaMovil ++ será el mecanismo explícito para los datos empresariales cifrados.

La configuración final deberá contemplar las reglas de exclusión de Android 12 y posteriores, así como las reglas de versiones anteriores compatibles con el producto.

### 46.6 Errores y recuperación

Se probarán:
- Contraseña de respaldo incorrecta.
- Archivo alterado o incompleto.
- Versión de esquema no compatible.
- Falta de espacio durante la importación.
- Interrupción durante exportación o restauración.
- Fallo al crear la clave en Keystore.
- Pérdida del secreto de recuperación.
- Restauración sobre una instalación que ya contiene datos.
- Reintento de la misma restauración.
- Migración a un dispositivo Android distinto.

Un error no deberá destruir la base activa ni reemplazarla por una copia incompleta. La pérdida del secreto de recuperación se informará como riesgo de pérdida irreversible del respaldo.

### 46.7 Decisiones pendientes

- Modalidad final de secreto de recuperación.
- Función de derivación y parámetros adecuados al dispositivo ARM32 de referencia.
- Compatibilidad exacta de exportación SQLCipher con Room y la versión de la fundación.
- Formato de contenedor y manifiesto.
- Política de copia automática del sistema Android.
- Tratamiento de archivos adjuntos y preferencias empresariales.
- Flujo de restauración de instalación individual y migración a nodo servidor.

No se modifica la implementación de PR #1 en esta etapa. Estas conclusiones deberán convertirse en requisitos y pruebas antes de desarrollar la función de respaldo.

## 47. Compatibilidad de claves y credenciales durante la recuperación

El respaldo de datos y la recuperación de identidad son procesos separados.

### 47.1 Datos frente a credenciales

- Los datos empresariales se recuperan mediante el paquete de respaldo y su secreto de recuperación.
- Las claves operativas locales se vuelven a crear y proteger en el dispositivo o servidor destino.
- Los tokens de sesión se invalidan y no se restauran como sesiones activas.
- Las credenciales de usuario se conservan solo mediante el mecanismo de autenticación del servidor y las reglas aprobadas.
- Los certificados y claves de identidad del servidor se recuperan por un procedimiento administrativo separado.

### 47.2 Cambio de dispositivo cliente

Al sustituir un teléfono:
- Se restaura la información local mediante el procedimiento propio de la aplicación.
- Se crea una nueva clave local protegida por el Keystore del nuevo teléfono.
- El dispositivo nuevo completa un emparejamiento autorizado.
- El dispositivo anterior puede suspenderse o revocarse desde la administración del servidor.
- Las sesiones anteriores no se transfieren.

### 47.3 Cambio de servidor

Al sustituir el servidor:
- Se restaura la base y sus archivos.
- Se verifica la identidad de instalación.
- Se impide que el nodo antiguo siga aceptando escrituras.
- Se recupera la identidad criptográfica solo si la clave privada puede transferirse con seguridad y la sustitución está autorizada.
- En caso de pérdida o sospecha de compromiso, se genera una nueva identidad y se renueva la confianza de los clientes.
- Se revisan revocaciones y se invalidan sesiones anteriores.

### 47.4 Criterio de aceptación

La recuperación deberá poder completarse sin reutilizar claves ligadas al hardware antiguo, sin exponer secretos en el paquete y sin permitir que un dispositivo o servidor sustituido conserve acceso por poseer credenciales históricas.

## 48. Pruebas específicas de respaldo local cifrado

Antes de considerar terminada la función de respaldo local, se ejecutarán pruebas en dispositivos compatibles, incluido el perfil ARM32 de referencia.

1. Crear copia cifrada desde una base activa y verificar que no contiene datos en claro.
2. Restaurar en el mismo dispositivo con la clave de recuperación.
3. Restaurar en un segundo dispositivo con un Keystore distinto.
4. Verificar que el dispositivo destino crea una nueva clave operativa.
5. Confirmar que la clave de Keystore original no es necesaria para abrir la copia.
6. Confirmar que una clave de recuperación incorrecta no altera la base activa.
7. Modificar un byte del paquete y comprobar que se rechaza.
8. Interrumpir exportación y restauración y comprobar que no se publica ni activa una copia parcial.
9. Verificar exclusión de tokens y credenciales de Auto Backup y transferencia.
10. Medir duración, CPU, memoria, batería y espacio temporal en ARM32.
11. Probar versiones anteriores y posteriores del esquema con migraciones controladas.
12. Verificar que archivos asociados y datos empresariales mantienen sus relaciones.

La aprobación de esta función requerirá pruebas reales de restauración en más de un dispositivo y evidencia de integridad. No bastará con que la exportación genere un archivo.


## 49. Implicaciones verificadas en la fundación Android

Se revisó el código de la PR #1, sin modificarla ni fusionarla, para contrastar el diseño de respaldo con la implementación de persistencia cifrada actualmente propuesta.

### 49.1 Mecanismo actual observado

La fundación Android de la PR #1 contiene estos elementos:

- La base de datos se ubica mediante el directorio de bases de datos de la aplicación.
- La clave SQLCipher se genera aleatoriamente con 256 bits.
- Una clave AES del Android Keystore protege la clave SQLCipher mediante AES-GCM.
- El archivo que contiene la clave protegida se guarda en el directorio `noBackupFilesDir`.
- El alias de la clave maestra reside en Android Keystore.
- La sesión de base de datos conserva la referencia al material de clave mientras Room utiliza SQLCipher y lo pone a cero al cerrar la sesión.
- El manifiesto Android declara `android:allowBackup="false"`.

Esto confirma que la clave operativa depende del Keystore del dispositivo y que el mecanismo actual no constituye por sí mismo un formato de respaldo portable.

### 49.2 Consecuencias

1. Copiar únicamente el archivo SQLCipher no permite recuperar la base en otro teléfono.
2. Copiar el archivo de clave protegida tampoco resuelve el traslado, porque depende de la clave maestra del Keystore original.
3. El directorio `noBackupFilesDir` excluye deliberadamente el archivo de clave del mecanismo ordinario de respaldo de la aplicación.
4. La configuración actual de `allowBackup` deshabilita la copia automática como estrategia de respaldo de ContaMovil ++.
5. La aplicación necesita un flujo explícito de exportación cifrada, secreto de recuperación y restauración que cree una nueva clave local en el dispositivo de destino.

### 49.3 Alcance de la revisión

Esta revisión confirma la necesidad arquitectónica de las secciones 46–48. No demuestra que exista una función de respaldo, exportación, importación o restauración implementada.

Tampoco constituye una auditoría de seguridad ni una validación en dispositivo real. No se modificó la PR #1, no se cambió su código y no se ejecutaron pruebas físicas.

### 49.4 Requisitos antes de ampliar la fundación

Antes de implementar respaldo y restauración deberán definirse y probarse:

- Formato de exportación compatible con la versión SQLCipher integrada.
- Separación entre clave operativa y secreto de recuperación.
- Protección y custodia del secreto de recuperación.
- Restauración entre dos dispositivos con Keystore distintos.
- Tratamiento de interrupciones y sustitución atómica de la base.
- Exclusión de sesiones y credenciales de red.
- Pruebas de integridad, migraciones y rendimiento ARM32.

La incorporación de estos requisitos se realizará en una propuesta de implementación independiente, preservando la PR #1 hasta que el usuario autorice cambios sobre la fundación.


## 50. Operación desconectada y cola local segura

El modo multiusuario conservará capacidad de preparación local, pero el servidor seguirá siendo la única autoridad para confirmar operaciones compartidas. La desconexión no convertirá automáticamente a cada cliente en una autoridad contable independiente.

### 50.1 Tres situaciones que no deben confundirse

1. **Borrador local no enviado:** el usuario prepara o edita información mientras no hay conexión. No existe todavía una operación registrada en el servidor.
2. **Solicitud enviada, resultado desconocido:** el cliente transmitió una operación y perdió la respuesta. No puede asumir que falló ni crear una nueva intención; debe consultar o repetir la misma solicitud idempotente.
3. **Operación confirmada:** el servidor confirmó el resultado durable y devolvió su identificador y estado definitivo.

La interfaz, los registros y los reportes deberán distinguir claramente estos estados. Un borrador local nunca aparecerá como asiento, venta, cobro, pago o movimiento confirmado.

### 50.2 Operaciones permitidas sin conexión

Se evaluarán estas capacidades:

- Consultar datos previamente almacenados en caché, si el perfil de seguridad permite conservarlos localmente.
- Mostrar fecha de última actualización y advertir que el contenido puede estar desactualizado.
- Crear borradores locales de documentos y formularios.
- Guardar notas o propuestas de trabajo que no alteren saldos ni existencias.
- Revisar documentos previamente descargados, respetando las restricciones de acceso y conservación.
- Preparar una solicitud que será revisada y enviada al restablecerse la conexión.

No se confirmarán sin servidor operaciones que dependan de recursos compartidos, secuencias, existencias, saldos, períodos, aprobaciones, permisos vigentes o efectos contables coordinados.

### 50.3 Operaciones que exigirán autoridad del servidor

Salvo que un futuro diseño de dominio aprobado establezca una excepción explícita, exigirán conexión y validación en línea:

- Contabilizar, aprobar, anular o revertir operaciones.
- Confirmar ventas, cobros, pagos y movimientos que afecten saldos compartidos.
- Consumir o reservar existencias compartidas.
- Asignar números o códigos oficiales de documentos.
- Cerrar o reabrir períodos.
- Cambiar roles, permisos, usuarios o dispositivos.
- Ejecutar operaciones que impliquen efectos obligatorios en más de un módulo.
- Confirmar una operación cuya vigencia dependa del estado actual del servidor.

La aplicación podrá preparar el borrador correspondiente, pero no simular una confirmación.

### 50.4 Estados del trabajo local

Se propone este ciclo:

| Estado | Significado | Acción permitida |
|---|---|---|
| Borrador local | Contenido guardado solo en el dispositivo | Editar, cancelar o preparar envío |
| Pendiente de revisión | Requiere reconexión o validación del usuario | Revisar antes de enviar |
| Enviado | Solicitud transmitida al servidor | Consultar resultado |
| En procesamiento | El servidor recibió la solicitud y aún no terminó | Esperar o consultar |
| Confirmado | El servidor confirmó y persistió | Consultar; no reenviar como nueva intención |
| Rechazado | El servidor denegó la operación | Corregir o iniciar otra intención |
| Conflicto | La versión o el estado compartido cambió | Comparar y resolver con el usuario |
| Resultado desconocido | Se perdió la respuesta y no se conoce el resultado | Consultar/reintentar con la misma clave |
| Cancelado localmente | El usuario descartó el borrador antes de enviarlo | No se transmite |

El estado local «enviado» no significa que el servidor haya confirmado. La única fuente de confirmación es la respuesta autoritativa del servidor o una consulta posterior que recupere el resultado persistido.

### 50.5 Datos mínimos de un borrador desconectado

Cada borrador conservará, como mínimo:

- Identificador local único.
- Tipo de documento o intención.
- Usuario y dispositivo que lo prepararon, si se conocen.
- Fecha local de creación y última modificación.
- Versión de contrato y de aplicación.
- Referencias y versiones de los datos de origen que el usuario consultó.
- Estado local y motivo de pendiente/conflicto.
- Clave idempotente que se utilizará cuando la intención se envíe por primera vez.

La clave idempotente se mantendrá estable durante los reintentos de una misma solicitud. Si el usuario modifica sustancialmente el contenido después de un rechazo o conflicto, se generará una nueva intención conforme a reglas explícitas, conservando la relación histórica con el borrador anterior.

### 50.6 Reconciliación al reconectar

1. Restablecer y validar la identidad del servidor.
2. Reautenticar al usuario si su sesión expiró o fue revocada.
3. Actualizar permisos y alcances efectivos.
4. Consultar versiones actuales de los registros referenciados.
5. Mostrar al usuario borradores que requieren revisión.
6. Revalidar períodos, numeraciones, saldos, existencias y reglas vigentes.
7. Enviar únicamente las solicitudes que el usuario confirme y que sigan siendo válidas.
8. Resolver conflictos sin sobrescritura automática.
9. Guardar el resultado definitivo y su correlación.
10. Conservar evidencia del rechazo, conflicto o confirmación.

La cola no ejecutará automáticamente operaciones sensibles solo porque la red vuelva a estar disponible.

### 50.7 Caché y privacidad

- La caché local tendrá alcance limitado por usuario, dispositivo y permisos.
- Se definirán categorías de datos que pueden consultarse desconectadas y su vigencia máxima.
- Los datos sensibles almacenados localmente permanecerán cifrados.
- Cerrar sesión, revocar el dispositivo o cambiar de usuario activará la política de limpieza o bloqueo de caché correspondiente.
- La aplicación indicará la fecha de actualización y no presentará datos obsoletos como estado actual.
- El servidor no confiará en la autorización almacenada en caché para confirmar una operación.
- La pérdida de conexión no ampliará privilegios ni habilitará acceso a información que el cliente no tenía permiso de consultar.

### 50.8 Separación del modo individual

El modo individual local y el cliente desconectado de una instalación multiusuario son modalidades diferentes:

- En modo individual, la instalación local es la autoridad de sus propios datos y aplica sus propias reglas.
- En modo multiusuario, el cliente desconectado no se convierte en autoridad de la instalación compartida.
- El cambio entre modalidades requerirá migración y activación explícitas.
- No se fusionarán automáticamente operaciones creadas de forma independiente en dos instalaciones.

### 50.9 Pruebas de aceptación

1. Crear y guardar un borrador sin conexión.
2. Comprobar que el borrador no aparece como documento confirmado en el servidor.
3. Modificar en otro cliente el documento de origen y comprobar el conflicto al reconectar.
4. Cambiar permisos o desactivar al usuario mientras permanece desconectado.
5. Reconectar con sesión expirada y exigir autenticación.
6. Perder la respuesta de una solicitud ya enviada y recuperar su resultado con la misma clave.
7. Confirmar que el reintento no duplica efectos.
8. Volver a conectar con una IP distinta y validar identidad criptográfica del servidor.
9. Revocar un dispositivo y comprobar que la caché y la sesión obedecen la política.
10. Verificar que los datos obsoletos se identifican como tales.
11. Comprobar que operaciones contables y de recursos compartidos no se confirman fuera del servidor.
12. Verificar que la operación en modo individual no se confunde con la cola de un cliente multiusuario.

### 50.10 Decisiones pendientes

- Catálogo de consultas disponibles sin conexión.
- Tipos de borrador permitidos por dominio.
- Vigencia de caché y política de limpieza.
- Si el envío tras reconexión requerirá confirmación por cada borrador o por lotes.
- Tratamiento de borradores de usuarios suspendidos o dispositivos revocados.
- Límites de almacenamiento local y exportación de borradores.
- Excepciones de dominio que puedan requerir reglas offline especiales.

El principio predeterminado será conservador: preparar sin conexión, confirmar en el servidor.



## 51. Decisión de persistencia por modalidad

La persistencia se evaluará según el modo de uso y la ubicación del proceso que ejecuta las consultas. No se impondrá un único motor por uniformidad si ello perjudica la operación local en Android o la integridad multiusuario.

### 51.1 Modalidades que debe cubrir el producto

| Modalidad | Ubicación de los datos | Propuesta a evaluar | Autoridad |
|---|---|---|---|
| Android individual | Almacenamiento privado del teléfono | Room sobre SQLite con SQLCipher | El propio dispositivo |
| Windows individual futuro | Almacenamiento privado del equipo | Adaptador local equivalente, pendiente de plataforma | El propio equipo |
| Red local multiusuario | Equipo servidor central | PostgreSQL detrás del servicio de aplicación | Nodo servidor |
| Laboratorio mínimo | Mismo equipo que ejecuta el servicio | SQLite local detrás del servicio, solo como alternativa experimental | Proceso servidor |

El cliente Android no abrirá conexiones SQL directas a PostgreSQL ni recibirá credenciales del motor. Todas las operaciones compartidas pasarán por la API de aplicación. Esto permite mantener autorización, validación, auditoría, idempotencia y reglas de negocio en un único punto.

### 51.2 SQLite en un servidor de aplicación

SQLite puede ser una opción válida cuando la base y el proceso que la consulta residen en el mismo equipo. Un servicio de aplicación puede recibir comandos de clientes, ejecutar las consultas localmente y controlar la concurrencia.

Esta alternativa no significa compartir el archivo SQLite por SMB, NAS o carpeta de red. El motor y el archivo permanecerán en el nodo servidor. En modo WAL, todos los procesos que utilizan la base deben estar en el mismo host; WAL no funciona sobre filesystem de red y mantiene un solo escritor a la vez.

La opción SQLite servidor solo avanzará si pruebas representativas demuestran que la cola de escrituras, el volumen, la recuperación, el mantenimiento y la disponibilidad cumplen los objetivos del piloto. No se seleccionará únicamente por consumir menos recursos en la Toshiba.

### 51.3 PostgreSQL como base central

PostgreSQL es la alternativa de referencia para el nodo multiusuario porque proporciona un motor cliente-servidor, coordinación central de transacciones y herramientas de respaldo de clúster y recuperación a un punto en el tiempo.

Su adopción implica administrar instalación, versiones, roles técnicos, conexiones, certificados, actualizaciones, almacenamiento, monitoreo y restauración. Estos costos deben formar parte de la evaluación, no ocultarse detrás de la facilidad de desarrollo.

La API de ContaMovil ++ será la única puerta de acceso desde clientes. PostgreSQL no se expondrá directamente a la LAN de usuarios finales salvo que una necesidad técnica excepcional y una evaluación de seguridad lo justifiquen.

### 51.4 Recomendación provisional

La arquitectura de referencia recomendada para seguir diseñando es:

- Android individual: conservar Room/SQLite/SQLCipher como almacenamiento local cifrado.
- Red local: servicio de aplicación en el nodo servidor y PostgreSQL como candidato principal para persistencia central.
- SQLite en servidor: mantenerlo como alternativa de bajo tamaño y concurrencia limitada, accesible únicamente por el servicio local del mismo host.
- Windows individual: no fijar todavía motor ni empaquetado; deberá cumplir los mismos contratos de dominio.
- Clientes: nunca compartir archivos de base de datos ni conectarse directamente al motor central.

Esta recomendación no selecciona definitivamente PostgreSQL ni obliga a dos motores en la versión final. La decisión requiere perfil del piloto, prototipo y mediciones. Se mantiene abierta la comparación de costo de mantener dos adaptadores frente a reutilizar un único motor cuando sea viable. Además, la Resolución 166/2017, Anexo No. 4, incluye el cambio de gestor de base de datos entre los supuestos de cambio de versión mayor. Si una versión ya certificada incorpora posteriormente un nuevo motor central o sustituye el motor de persistencia, deberá evaluarse con la autoridad certificadora si el cambio exige nueva certificación. Por ello conviene resolver la arquitectura de persistencia antes de presentar la primera versión a certificación; no se interpretará que dos adaptadores previstos desde el diseño inicial tengan automáticamente el mismo tratamiento que una sustitución posterior.

## 52. Contratos de persistencia y dominio independientes del motor

La coexistencia potencial de Room/SQLite y PostgreSQL exige impedir que las diferencias físicas de cada motor se filtren a las reglas contables.

### 52.1 Arquitectura por capas

Se utilizarán, como mínimo, estas responsabilidades conceptuales:

1. Dominio: entidades, invariantes y reglas independientes de interfaces y motores.
2. Aplicación: casos de uso, autorización de acciones, coordinación de operaciones y transacciones.
3. Contratos de persistencia: interfaces que expresan las necesidades de cada caso de uso.
4. Adaptadores: implementación Room/SQLite local y, si se aprueba, PostgreSQL del servidor.
5. Transporte: API de comandos y consultas para clientes remotos.

Las entidades de Room, filas SQL, tipos específicos de PostgreSQL y objetos HTTP no serán modelos de dominio compartidos. La API no expondrá nombres de tablas ni permitirá enviar SQL.

### 52.2 Pruebas de contrato

Los adaptadores deberán superar pruebas comunes para los comportamientos que compartan:

- Identificadores y referencias.
- Precisión decimal y reglas de redondeo.
- Fechas, horas y zonas.
- Relaciones y restricciones de unicidad.
- Estados y transiciones.
- Transacciones, reversiones e idempotencia.
- Versionado optimista y conflictos.
- Migraciones y conservación de datos.
- Consultas, filtros, ordenación y paginación.

Las diferencias inevitables se encapsularán en los adaptadores y se documentarán. No se aceptarán resultados contables diferentes según el motor.

### 52.3 Representación de datos exactos

Los importes y tasas se procesarán con representación decimal exacta en el dominio. No se utilizará coma flotante binaria para valores contables.

PostgreSQL dispone de NUMERIC/DECIMAL de precisión exacta. SQLite utiliza afinidades y reglas de almacenamiento diferentes; por ello, su adaptador deberá persistir una representación exacta y canónica, por ejemplo coeficiente entero más escala o texto decimal validado. La representación definitiva se decidirá por tipo de magnitud y límites del dominio.

La conversión entre formatos no se hará mediante Double/Float ni dependerá de la configuración regional del dispositivo. Se probarán importes con cinco decimales, tasas, cantidades fraccionarias, límites y redondeos definidos por las reglas contables.

### 52.4 Migraciones y versiones

Room conservará exportación de esquemas versionados y pruebas de migración. El servidor tendrá migraciones propias, secuenciales, reproducibles y verificadas antes de actualizar instalaciones.

Cada cliente y servidor negociará versiones compatibles de contrato y esquema. Una actualización no podrá degradar datos ni eliminar silenciosamente campos que una versión anterior necesite. Se definirá una política explícita de versiones soportadas, actualización y reversión.

## 53. Cifrado y seguridad de la persistencia según modalidad

No se asumirá que SQLCipher Android cifra automáticamente PostgreSQL ni que TLS cifra los datos almacenados en disco.

### 53.1 Android individual

Se mantiene la propuesta actual de SQLCipher y una clave de base de datos protegida por Android Keystore. La exportación y restauración deberán utilizar un mecanismo explícito de recuperación portable, independiente de la clave local del Keystore.

Las copias no incluirán sesiones de red, tokens ni credenciales de dispositivo. Al restaurar en otro teléfono se generará una nueva clave operativa y se verificará el paquete antes de reemplazar datos locales.

### 53.2 PostgreSQL en servidor

La protección deberá cubrir capas distintas:

- TLS para tráfico entre servicio y PostgreSQL cuando la conexión no sea local al mismo equipo.
- Autenticación técnica del servicio con cuenta de base de datos de privilegios mínimos.
- Autenticación de usuarios de ContaMovil ++ gestionada por la aplicación, sin entregar credenciales SQL a los clientes.
- Cifrado de volumen o disco para proteger el almacenamiento apagado o sustraído.
- Cifrado independiente de copias de seguridad antes de transferirlas o guardarlas fuera del servidor.
- Protección de claves y certificados, permisos del sistema operativo y acceso administrativo restringido.

La documentación oficial de PostgreSQL distingue cifrado de contraseñas, cifrado de conexiones, cifrado de almacenamiento a nivel de sistema de archivos/bloque y cifrado de columnas. TLS no sustituye cifrado en reposo; el cifrado de disco tampoco protege frente a un sistema ya desbloqueado y comprometido.

### 53.3 Autenticación técnica y credenciales

La cuenta de PostgreSQL utilizada por el servicio no será una cuenta de superusuario. Se limitará a los esquemas, tablas y operaciones que la aplicación requiera. Las tareas de migración se ejecutarán con una identidad separada y controlada.

Se evaluará SCRAM-SHA-256 para la autenticación técnica de PostgreSQL cuando aplique. No se expondrán credenciales de PostgreSQL en APK, archivos de configuración de clientes, repositorio, logs o paquetes de respaldo.

### 53.4 Separación de amenazas

El diseño deberá distinguir:
- Robo físico de disco o equipo apagado.
- Acceso no autorizado a la red.
- Usuario autenticado sin permisos de dominio.
- Administrador del sistema operativo con acceso al servidor.
- Compromiso del proceso de aplicación.
- Robo o manipulación de copias.

No se prometerá que el cifrado de volumen protege contra administradores con acceso al sistema ya desbloqueado. Si el modelo de amenazas exige protección frente al administrador del servidor, deberá evaluarse cifrado de extremo a extremo o cifrado selectivo en cliente, con sus consecuencias para búsquedas, reportes, respaldos y recuperación.

## 54. Migración y equivalencia entre almacenamiento individual y central

La conversión entre modalidades será un proceso de migración con controles contables, no una sincronización libre de bases independientes.

### 54.1 Principios

- Una instalación individual tiene una autoridad local; una instalación multiusuario tiene una autoridad central.
- No se fusionarán dos bases independientes mediante una copia ciega de tablas.
- Los identificadores de origen se conservarán o mapearán de forma trazable.
- Los documentos, movimientos, relaciones y eventos históricos no se eliminarán silenciosamente.
- La importación será repetible sin duplicar datos.
- Las diferencias y datos no convertibles generarán incidencias explícitas.
- El origen permanecerá protegido hasta validar y aceptar la migración.

### 54.2 Fases de migración

1. Inventariar versión de aplicación, esquema, entidad, períodos, usuarios y módulos.
2. Generar respaldo recuperable y comprobar su integridad.
3. Ejecutar diagnóstico de relaciones, duplicados, documentos incompletos y saldos.
4. Crear paquete versionado, con manifiesto, huellas y origen identificable.
5. Validar compatibilidad del destino y reglas de conversión.
6. Importar mediante lotes controlados y transacciones seguras.
7. Registrar correspondencia entre identificadores de origen y destino.
8. Comparar cantidades, saldos, documentos, movimientos y totales de control.
9. Generar informe de diferencias y resolverlas con autorización.
10. Obtener aceptación del responsable y habilitar la nueva autoridad.
11. Mantener el origen en solo lectura hasta cumplir la política de archivo y cierre.

### 54.3 Reconciliación de datos

La validación no se limitará al número de filas. Incluirá, según el dominio:

- Saldos iniciales y finales por cuenta, período y moneda.
- Debe y Haber por asiento y período.
- Integridad de referencias y documentos de origen.
- Existencias por almacén y producto.
- Cuentas por cobrar y pagar.
- Numeraciones, anulaciones y reversos.
- Identidad del usuario de origen y trazabilidad disponible.
- Totales de control criptográficos del paquete y registros migrados.

La equivalencia deberá comprobarse con reglas contables y de negocio, no únicamente con igualdad de bytes entre bases distintas.

### 54.4 Dos instalaciones locales que deben consolidarse

Este escenario requiere una migración especial. Antes de combinar se resolverán entidades, períodos, usuarios, nomencladores, numeraciones, documentos repetidos, operaciones simultáneas y saldos. No se aplicará «última escritura gana» ni se mezclará automáticamente la secuencia de documentos.

## 55. Puerta de decisión para aprobar la persistencia

La selección de motor y adaptadores deberá esperar a una prueba que responda preguntas medibles.

### 55.1 Pruebas obligatorias

1. Mismos casos de uso y resultados contables en adaptadores candidatos.
2. Transacciones coordinadas entre dominios.
3. Dos o más usuarios con escrituras simultáneas y conflictos.
4. Reintentos idempotentes tras pérdida de respuesta.
5. Cierre inesperado del proceso durante una escritura.
6. Reinicio del equipo y recuperación de la base.
7. Copia de seguridad durante actividad y restauración aislada.
8. Migración de esquema con datos representativos.
9. Cálculos decimales, cinco posiciones y redondeos.
10. Consumo de RAM, CPU, almacenamiento y latencia en hardware previsto.
11. Operación con conectividad limitada y sin Internet.
12. Protección de credenciales, tráfico, almacenamiento y copias.

### 55.2 Métricas que deben registrarse

- Tiempo de inicio y recuperación.
- Latencia de consultas y escrituras representativas.
- Solicitudes por segundo y usuarios simultáneos sostenidos.
- Espera por bloqueos y conflictos.
- Uso máximo y sostenido de RAM.
- CPU en reposo y bajo carga.
- Tamaño de base, WAL y respaldo.
- Duración de respaldo y restauración.
- Tiempo de migración y validación.
- Porcentaje de pruebas aprobadas y errores reproducibles.

No se fijarán umbrales de usuarios, latencia, RAM o tamaño antes de obtener el perfil del piloto y medir una carga realista.

### 55.3 Recomendación para la siguiente fase

Preparar dos prototipos pequeños que ejecuten el mismo contrato de operaciones:

- Servicio de aplicación con SQLite local en el mismo host, controlando escrituras.
- Servicio de aplicación con PostgreSQL como motor cliente-servidor.

Ambos usarán datos sintéticos y pruebas de contrato compartidas. La PoC no se conectará a la base real de ContaMovil ++ ni alterará la PR #1. Se preparará primero en un entorno moderno; la Toshiba será una fase posterior y solo para medir su idoneidad como laboratorio, no como plataforma de producción.

### 55.4 Criterio de cierre

La persistencia podrá aprobarse cuando el perfil del piloto esté definido, los prototipos hayan superado pruebas de integridad, seguridad, respaldo y recuperación, las métricas estén documentadas y el costo de mantenimiento de los adaptadores sea aceptable. Hasta entonces, PostgreSQL seguirá siendo la recomendación principal para la red multiusuario y SQLite/SQLCipher la base local Android, sin declarar cerrada la decisión de producto.

### 55.5 Fuentes técnicas oficiales consultadas

- SQLite, Write-Ahead Logging: https://www.sqlite.org/wal.html
- SQLite, Appropriate Uses: https://www.sqlite.org/whentouse.html
- SQLite, uso sobre redes y alternativas: https://www.sqlite.org/useovernet.html
- PostgreSQL, opciones de cifrado: https://www.postgresql.org/docs/current/encryption-options.html
- PostgreSQL, conexiones TLS: https://www.postgresql.org/docs/current/ssl-tcp.html
- PostgreSQL, autenticación de contraseñas: https://www.postgresql.org/docs/current/auth-password.html
- PostgreSQL, respaldo base y recuperación: https://www.postgresql.org/docs/current/app-pgbasebackup.html
- Android Developers, exportación y prueba de migraciones Room: https://developer.android.com/training/data-storage/room/migrating-db-versions

Fuentes consultadas el 28 de diciembre de 2026. La versión exacta de PostgreSQL y las plataformas soportadas deberán fijarse al seleccionar el entorno de despliegue.



## 56. Modelo organizativo y límites de datos

El modelo organizativo debe representar correctamente la personalidad jurídica y la estructura interna de cada organización, sin convertir una unidad operativa o contable en una persona jurídica ficticia.

### 56.1 Conceptos separados

| Concepto | Función en el sistema | Regla |
|---|---|---|
| Instalación | Entorno de ContaMovil ++ con configuración, autoridad y políticas propias | Puede contener una o más organizaciones si el alcance aprobado lo permite |
| Organización jurídica | Persona jurídica o sujeto económico legalmente identificado | Tiene identidad legal, documentos, responsabilidades y marco normativo propios |
| Grupo/OSDE u organización superior | Estructura de dirección, relación o consolidación cuando corresponda | No se confunde automáticamente con la entidad que registra cada operación |
| Unidad organizativa | División interna, por ejemplo UEB | No adquiere personalidad jurídica por aparecer en el sistema |
| Unidad contable | Ámbito al que se asigna registro o responsabilidad contable descentralizada | Su existencia y facultades deben estar autorizadas |
| Centro de costo/responsabilidad | Dimensión de análisis, control y asignación | No constituye una entidad legal ni necesariamente una unidad contable |
| Almacén | Ubicación y ámbito de control físico de existencias | Pertenece a una organización/unidad según configuración autorizada |
| Caja/cuenta financiera | Recurso financiero bajo responsabilidad y control | Sus responsables y alcance se asignan mediante permisos |
| Período contable | Intervalo de registro y cierre de una entidad o ámbito autorizado | No se comparte implícitamente entre entidades legales |

### 56.2 Instalación, organización y aislamiento

La instalación tendrá un identificador único y un contexto de seguridad propio. Cada organización jurídica tendrá su identidad y configuración normativa, y los registros económicos estarán asociados explícitamente a la organización propietaria.

No se permitirá que un usuario consulte o modifique datos de otra organización solo porque comparte la misma instalación o pertenece a una estructura superior. El acceso cruzado requerirá una asignación explícita, alcance y finalidad autorizada.

La posibilidad de alojar varias organizaciones jurídicas en una instalación se mantendrá en el diseño conceptual, pero su inclusión en el primer piloto sigue pendiente de aprobación. No se implementará aislamiento multiempresa hasta definir sus reglas, administración, licencias, respaldo, numeración y reportes.

### 56.3 UEB y unidades internas

Una UEB se representará como unidad organizativa interna vinculada a la empresa. Podrá tener atributos y capacidades de gestión delegadas, pero no se le asignará automáticamente una identidad de persona jurídica, un RUC propio ni autonomía fiscal o financiera.

El modelo permitirá distinguir:
- Unidad organizativa sin contabilidad descentralizada.
- Unidad con subregistro o responsabilidad contable interna.
- Unidad con contabilidad descentralizada autorizada.
- Unidad autorizada a emitir estados financieros, si la norma y el acto correspondiente lo permiten.
- Unidad con facultades financieras/tributarias específicas y vigencia determinada.
- Unidad que se encuentra en proceso de transformación organizativa conforme al marco vigente.

Cada capacidad se configurará con referencia al acto autorizante, alcance, fecha inicial, fecha final o condición de vigencia, autoridad que aprobó y evidencia documental.

### 56.4 Relaciones y estructura organizativa versionada

La relación entre empresa, grupo, UEB, filial y otras organizaciones se modelará mediante vínculos versionados y con fechas efectivas. Un movimiento organizativo no sobrescribirá la relación anterior.

Cada evento de cambio deberá conservar, según corresponda:
- Organización o unidad de origen y destino.
- Tipo de movimiento: creación, fusión, traspaso, escisión, transformación, cambio de subordinación o extinción.
- Acto administrativo o jurídico que lo aprueba.
- Fecha de aprobación y fecha efectiva.
- Objeto social y facultades antes y después.
- Activos, derechos, obligaciones, saldos y documentos afectados.
- Responsable de ejecutar y validar la transición.
- Estado del expediente y evidencias asociadas.

Los registros históricos conservarán la organización y unidad que eran propietarias al momento del hecho. Una reorganización posterior no cambiará retrospectivamente el autor, período, entidad o alcance de documentos ya confirmados.

### 56.5 Operaciones internas y consolidación

Las operaciones entre unidades de una misma persona jurídica se distinguirán de las operaciones entre personas jurídicas diferentes. El sistema no supondrá que una transferencia entre UEB es una venta a un tercero ni que un traspaso de activos equivale a un movimiento físico simple.

Las operaciones internas conservarán contraparte, unidad de origen, unidad de destino, documento de autorización, fecha efectiva y tratamiento contable. Cuando proceda consolidar estados financieros, se conservarán las referencias recíprocas necesarias para conciliar y eliminar operaciones internas sin borrar sus registros de origen.

La consolidación no se implementará como suma indiscriminada de saldos. Se requerirán reglas uniformes, períodos compatibles, políticas, conversión de moneda si aplica, identificación de operaciones recíprocas y tratamiento de diferencias.

### 56.6 Configuración y permisos por alcance

Los permisos podrán limitarse por organización jurídica, unidad organizativa, unidad contable, período, almacén, caja u otro ámbito definido por el dominio. El servidor verificará que el usuario tenga tanto el permiso de acción como el alcance sobre el registro.

No se utilizará el rol global «administrador» como sustituto de una matriz de responsabilidades. Las facultades extraordinarias deberán quedar asignadas, justificadas, limitadas temporalmente cuando corresponda y auditadas.

### 56.7 Decisiones pendientes

- Si la primera instalación piloto contendrá una organización jurídica o varias.
- Si las UEB del piloto tienen subregistros, contabilidad descentralizada o facultades especiales.
- Qué reportes se emiten por empresa, UEB, unidad contable y nivel superior.
- Qué operaciones internas requieren autorización, conciliación o eliminación en consolidación.
- Qué estructuras no estatales se incorporarán en la primera versión.
- Qué documentación y evidencia legal deberá adjuntarse para cada capacidad organizativa.

## 57. Pruebas de aceptación del modelo organizativo

Antes de aprobar el modelo de datos organizativos deberán probarse estos escenarios con casos representativos y resultados esperados revisados por especialistas:

1. Una empresa registra una operación atribuida a una de sus UEB; el registro pertenece a la empresa y conserva la unidad organizativa responsable.
2. Una UEB sin autorización de contabilidad descentralizada no puede emitir estados financieros propios por el mero hecho de estar configurada.
3. Una unidad con autorización vigente puede ejecutar solo las facultades comprendidas en el acto que la habilita.
4. Al vencer, modificarse o revocarse una autorización, las operaciones posteriores respetan el nuevo alcance y las históricas conservan la regla aplicada.
5. Un usuario con permiso en una UEB no puede consultar automáticamente otra unidad u organización.
6. Una transferencia interna entre UEB se distingue de una venta a un tercero y conserva la trazabilidad de origen y destino.
7. Una reorganización conserva relaciones anteriores, fecha efectiva, acto y referencias documentales.
8. Un traspaso de activos, derechos, obligaciones y saldos permite conciliar origen y destino sin duplicarlos.
9. La consolidación identifica operaciones recíprocas y evita doble conteo sin borrar registros fuente.
10. Una operación entre dos personas jurídicas distintas conserva documentos, obligaciones y efectos propios de cada parte.
11. Un cambio de nombre o subordinación no altera la identidad histórica de documentos ni asientos.
12. Una restauración de respaldo conserva la versión de estructura organizativa vigente para cada fecha y no aplica facultades actuales a períodos históricos.

Las pruebas jurídicas y contables deberán ser validadas por especialistas y por la entidad piloto. El prototipo técnico podrá verificar controles y transiciones, pero no determinar por sí solo la validez legal de una autorización o acto administrativo.


## 58. Residencia territorial, idioma y moneda de los registros

La Resolución 337/2020 modificó el apartado segundo de la Resolución 235/2005. Para los libros de contabilidad, registros y documentación probatoria comprendidos en su ámbito, establece que se lleven en territorio nacional y en idioma español; fija el peso cubano como moneda de presentación de los estados financieros y de registro de las operaciones, con tratamiento de la moneda extranjera conforme a la tasa y norma contable correspondiente. Prevé un régimen particular para usuarios y concesionarios de la Zona Especial de Desarrollo Mariel. La Resolución 337/2020 también sustituyó la NEC 8 y la NCC 6 en el marco del ordenamiento monetario; la Resolución 51/2021 modificó posteriormente apartados de la NEC 8 para sujetos específicos.

### 58.1 Consecuencias para la arquitectura

- Para instalaciones cubanas sujetas a estas disposiciones, la ubicación del nodo autoritativo, la base de datos, los documentos probatorios y las copias de respaldo deberá satisfacer el requisito territorial aplicable.
- No se diseñará respaldo automático de libros, registros o documentos probatorios cubanos hacia nubes, almacenamiento o réplicas fuera del territorio nacional sin validación jurídica expresa.
- El diseño preferente seguirá siendo local: almacenamiento en el nodo autorizado y copias controladas en medios situados en el ámbito territorial permitido.
- El acceso remoto, soporte técnico, telemetría, informes de errores y herramientas de diagnóstico no deberán transmitir datos contables o documentos probatorios fuera del entorno autorizado.
- Los paquetes de actualización del software podrán obtenerse desde Internet cuando proceda, pero no deberán incorporar datos de la instalación ni habilitar telemetría de contenido contable.
- La custodia, exportación y traslado físico de respaldos deberá registrar responsable, fecha, destino, cifrado, integridad y autorización.

### 58.2 Idioma, moneda y perfiles

- Los libros, registros, comprobantes y documentos probatorios oficiales para el perfil cubano deberán poder emitirse y conservarse en español.
- La interfaz podrá admitir otros idiomas en el futuro, pero no cambiará automáticamente el idioma de los registros oficiales ni de las salidas normativas.
- El perfil cubano utilizará CUP como moneda de registro y presentación en los términos de la Resolución 235/2005 modificada por la 337/2020, salvo las excepciones normativas expresas aplicables.
- El modelo conservará moneda original, moneda de registro, moneda de presentación cuando difieran, tasa, fecha, fuente y tratamiento.
- Las operaciones en moneda extranjera se regirán por la NCC 6, NEC 8, NEC 17 u otra norma específica que corresponda al sujeto, segmento y fecha. Ninguna de ellas se tratará como regla universal para toda operación en divisas.
- Las excepciones, incluida la Zona Especial de Desarrollo Mariel, se configurarán como perfiles con evidencia normativa, ámbito y vigencia.

### 58.3 Controles y pruebas

1. Una instalación de perfil cubano puede operar y respaldarse sin servicios externos de almacenamiento.
2. La configuración bloquea destinos de respaldo no autorizados para datos contables.
3. La restauración verifica ubicación y procedencia del paquete antes de habilitar la instalación.
4. Los informes oficiales del perfil cubano se generan en español.
5. La moneda de registro y presentación se valida por perfil y vigencia.
6. Una operación en moneda extranjera requiere tasa, fuente, fecha y regla aplicable.
7. La excepción de Mariel no se habilita por selección libre sin evidencia del perfil.
8. Telemetría y soporte no transmiten contenido de documentos, saldos ni datos personales/contables.
9. Los cambios de ubicación, traslado de servidor o copia externa quedan auditados.

El requisito territorial deberá validarse jurídicamente para el sujeto, la naturaleza de los datos y la modalidad de explotación. No se extrapolará automáticamente a todos los países ni a todos los usuarios de ContaMovil ++.


## 59. Protocolo de validación del equipo de laboratorio Toshiba NB305

El Toshiba NB305 informado por el usuario se considera exclusivamente un equipo de laboratorio experimental, no un servidor de producción ni una referencia para fijar los requisitos mínimos del producto.

### 59.1 Datos conocidos y límites

- Modelo: Toshiba NB305.
- Procesador: Intel Atom N455.
- Gráficos: Intel GMA 3150.
- Memoria: 1 GB RAM.
- Almacenamiento: HDD de 250 GB; espacio libre estimado de aproximadamente 40 GB, pendiente de verificación.
- Sistema: Windows 7 SP1 de 32 bits.
- Conectividad: puerto Ethernet y adaptador TP-LINK USB compacto cuyo modelo y controlador todavía no se conocen.

No se presupone que el adaptador TP-LINK tenga controlador compatible con Windows 7 x86, que el HDD esté en buen estado ni que el equipo pueda sostener un servicio continuo.

### 59.2 Reglas de seguridad antes de cualquier prueba

1. No instalar servicios, runtimes, controladores, bases de datos ni actualizaciones sin autorización y procedimiento acordado.
2. No exponer Windows 7 a Internet ni utilizarlo para almacenar datos reales de la empresa.
3. Utilizar exclusivamente datos sintéticos y una red de laboratorio aislada.
4. Conservar la configuración original y documentar cualquier cambio autorizado.
5. No cambiar particiones, sistema de archivos, firewall ni configuración de arranque durante la fase de inspección.
6. No presentar la Toshiba como equipo apto para producción por el mero hecho de completar una prueba de conectividad.

### 59.3 Inspección previa no invasiva

Antes de instalar o ejecutar un prototipo se deberá registrar:

- Espacio libre real y sistema de archivos.
- Estado SMART del HDD, si existe herramienta compatible y puede consultarse sin modificarlo.
- Memoria disponible tras iniciar Windows y consumo en reposo.
- Procesos y servicios que consumen memoria de forma persistente.
- Estado de la interfaz Ethernet y velocidad negociada.
- Modelo exacto del TP-LINK, identificador de hardware y disponibilidad de controlador Windows 7 x86.
- Estado del firewall y perfiles de red.
- Temperatura, estabilidad y posibles errores del sistema bajo una carga ligera.

Si la comprobación exige instalar una herramienta, se solicitará autorización antes de hacerlo; se preferirán las utilidades ya disponibles en el sistema.

### 59.4 Pruebas de laboratorio propuestas

Con el equipo y la red preparados, y solo tras autorizar las operaciones necesarias, se evaluarán:

- Inicio y parada controlados del prototipo.
- Consumo de RAM/CPU en reposo y bajo solicitudes.
- Comunicación Android ↔ servidor con mensajes JSON sintéticos.
- Autenticación experimental sin credenciales reales.
- Reintentos idempotentes y respuesta tras pérdida de conexión.
- Reconexión, solicitudes pendientes y recuperación del estado.
- Latencia local, concurrencia y estabilidad durante sesiones de prueba.
- Reinicio inesperado y recuperación sin duplicar operaciones.
- Funcionamiento por Ethernet y, si el controlador lo permite, mediante el adaptador TP-LINK.

El protocolo registrará versiones, configuración, carga, métricas y limitaciones. Una prueba satisfactoria en Windows 7 no validará la seguridad ni la compatibilidad de producción.

### 59.5 Límites de interpretación

- La Toshiba no fija la plataforma mínima de Windows para ContaMovil ++.
- Windows 7 está fuera de soporte de seguridad y no será recomendado como servidor de una instalación empresarial real.
- El equipo puede servir para validar contratos HTTP/JSON, recuperación e idempotencia bajo recursos limitados, pero no para aprobar PostgreSQL, Ktor, ASP.NET Core ni otra tecnología como elección definitiva.
- El prototipo ligero de Java 8 x86, si se evalúa, será únicamente una herramienta experimental y no se convertirá en base del producto sin pruebas y decisión arquitectónica.
- HTTP sin cifrado solo se tolerará para pruebas con datos sintéticos en una red aislada; cualquier credencial o dato real requiere un canal seguro y plataforma mantenida.

La inspección física, instalación de software y modificación de configuración quedan fuera de esta etapa documental y requerirán autorización específica antes de ejecutarse.


## 60. Protocolo comparativo de prototipos LAN y persistencia

### 60.1 Objetivo

Validar las decisiones de arquitectura con prototipos pequeños y datos sintéticos antes de incorporar servidor, protocolo o motor de persistencia a la aplicación. El prototipo comprobará riesgos técnicos; no implementará todavía módulos funcionales ni decidirá reglas contables.

### 60.2 Alternativas a comparar

| Alternativa | Función en la prueba | Pregunta que debe responder |
|---|---|---|
| Android como nodo servidor | Servicio LAN alojado en un teléfono Android | ¿Mantiene disponibilidad razonable, estabilidad térmica/energética y recuperación bajo las restricciones reales de Android? |
| Windows como nodo servidor | Servicio local alojado en un PC | ¿Puede instalarse, iniciarse, actualizarse, protegerse y recuperarse de forma sencilla en el entorno objetivo? |
| Equipo dedicado | Nodo separado de los clientes | ¿Qué mejora aporta en disponibilidad y administración frente al costo y complejidad adicionales? |
| SQLite detrás de un servicio | Archivo local al proceso servidor | ¿Alcanza el nivel de concurrencia y recuperación esperado sin acceso directo de clientes al archivo? |
| PostgreSQL detrás de un servicio | Motor cliente-servidor | ¿Qué beneficio medible aporta y qué recursos, administración, instalación y respaldo exige? |

No es necesario construir todas las combinaciones completas al inicio. Se comenzará con el contrato HTTP/JSON y el comportamiento de persistencia mínimo común; se ampliará solo donde una prueba anterior demuestre una diferencia relevante.

### 60.3 Contrato mínimo de prototipo

El servicio de prueba expondrá operaciones no contables con identificadores sintéticos:

- Salud y versión del servicio.
- Registro y consulta de una entidad de prueba.
- Creación idempotente de una operación.
- Consulta de resultado por clave idempotente.
- Listado paginado.
- Actualización con control de versión.
- Inicio/cierre de sesión experimental y comprobación de permisos básicos.
- Exportación de diagnóstico sin secretos.

Las solicitudes y respuestas tendrán identificadores de correlación, versión de contrato, código de resultado y marcas temporales. El cliente no accederá directamente a la base de datos ni conocerá credenciales del motor.

### 60.4 Batería de pruebas

1. Conexión inicial y descubrimiento o configuración manual de dirección.
2. Conexión desde uno y varios clientes en la LAN.
3. Autenticación, revocación y expiración de sesión.
4. Repetición de solicitudes con la misma clave idempotente.
5. Dos clientes modificando simultáneamente el mismo registro.
6. Pérdida de Wi-Fi durante envío, confirmación y lectura.
7. Reinicio inesperado del proceso servidor.
8. Reinicio del nodo anfitrión y recuperación de la base.
9. Copia y restauración verificadas en un entorno separado.
10. Prueba de acceso no autorizado desde otra red o cliente.
11. Carga sostenida con tamaños de datos representativos.
12. Medición de RAM, CPU, almacenamiento, latencia, errores y tiempo de recuperación.

Los resultados se registrarán con configuración exacta de hardware, sistema operativo, versión del servicio, motor, datos de prueba y condiciones de red. Una prueba aislada exitosa no se considerará prueba de disponibilidad continua.

### 60.5 Métricas y decisión

Se medirán, como mínimo:
- Latencia mediana y percentiles altos de operaciones de lectura/escritura.
- Operaciones completadas por segundo bajo concurrencia.
- Consumo máximo y estable de RAM.
- CPU en reposo y bajo carga.
- Crecimiento del almacenamiento y tiempo de respaldo/restauración.
- Tiempo para recuperar el servicio y reconciliar solicitudes inciertas.
- Tasa y tipo de errores.
- Complejidad de instalación, actualización y soporte.
- Superficie de exposición y facilidad de mantener TLS, certificados y credenciales.

No se fijan umbrales numéricos sin perfil del piloto. Primero se establecerán cargas representativas y el número esperado de usuarios concurrentes; después se aprobarán umbrales medibles. Una alternativa que no cumpla seguridad o integridad se descarta aunque sea más rápida.

### 60.6 Entregables

- Prototipo descartable y aislado del producto.
- Matriz de resultados reproducibles.
- Registro de defectos y limitaciones.
- Comparación de costo operativo y mantenimiento.
- Recomendación técnica con evidencia, riesgos y condiciones.
- ADR (registro de decisión arquitectónica) para aprobación antes de adoptar tecnología en el producto.

## 61. Perfil de laboratorio: Toshiba NB305

El Toshiba NB305 se contempla únicamente como equipo experimental para estudiar compatibilidad y límites de un nodo servidor muy restringido. No define el hardware mínimo ni la plataforma oficial de ContaMovil ++.

Datos informados para preparar la prueba:
- Intel Atom N455.
- Gráficos Intel GMA 3150.
- 1 GB de RAM.
- Disco duro de 250 GB; espacio libre estimado de unos 40 GB, aún no confirmado.
- Windows 7 SP1 de 32 bits.
- Puerto Ethernet.
- Adaptador TP-LINK USB compacto, modelo todavía desconocido.

### 61.1 Uso permitido dentro del plan

El equipo podrá servir para pruebas aisladas de:
- Inicio y parada de un servicio ligero.
- Comunicación HTTP/JSON desde un cliente Android.
- Autenticación y autorización experimental.
- Reintentos idempotentes y solicitudes concurrentes.
- Desconexión, reconexión y recuperación.
- Consumo de RAM/CPU y latencia bajo carga pequeña.
- Copia/restauración de datos sintéticos.

No se utilizará para:
- Datos reales de empresas, trabajadores, clientes o proveedores.
- Credenciales reales ni secretos de producción.
- Exposición directa a Internet.
- Servidor de producción, almacenamiento empresarial permanente o copias únicas.
- Determinar por sí solo el mínimo de Windows o el motor definitivo.

### 61.2 Comprobaciones previas

Antes de ejecutar pruebas se deberá verificar:
1. Estado físico del disco y existencia de copia de los archivos personales.
2. Espacio libre real, sistema de archivos y arquitectura x86.
3. Edición exacta de Windows 7 SP1 y actualizaciones instaladas.
4. Modelo y revisión del adaptador TP-LINK.
5. Disponibilidad de controlador compatible con Windows 7 de 32 bits y banda Wi-Fi requerida.
6. Funcionamiento del puerto Ethernet y del adaptador de corriente.
7. Temperatura, ventilación y estabilidad del equipo.
8. Disponibilidad de un punto de acceso/router aislado y de un cliente Android de prueba.

No se instalará software, sustituirá el sistema, formateará el disco, alterará particiones ni modificará firmware sin autorización expresa y un procedimiento de respaldo. Las primeras comprobaciones serán de lectura y observación.

### 61.3 Límites de seguridad

Windows 7 está fuera de soporte de seguridad. La Toshiba permanecerá desconectada de Internet y aislada en una LAN de laboratorio. Se usarán datos sintéticos y reglas de firewall restrictivas. HTTP sin cifrado solo podrá emplearse en pruebas iniciales de transporte sin credenciales ni datos sensibles; antes de probar autenticación real o información protegida se requerirá TLS y un entorno mantenido.

## 62. Secuencia de ensayo y criterios de salida del laboratorio

### Fase A: inventario sin cambios

Registrar hardware, edición del sistema, espacio libre, salud del disco, adaptador de red y disponibilidad de respaldo. Si hay indicios de fallo físico o no existe respaldo de los datos personales, se detiene el ensayo sobre ese equipo.

### Fase B: conectividad aislada

Conectar mediante Ethernet o adaptador USB validado a una red local sin salida a Internet. Verificar dirección IP, máscara, puerta de enlace, comunicación entre anfitrión y cliente y reglas de firewall. Si el adaptador no tiene controlador seguro/compatible, no se forzará la instalación de controladores de procedencia dudosa.

### Fase C: servicio mínimo

Ejecutar un prototipo ligero, sin privilegios administrativos innecesarios, con datos de prueba. Medir consumo en reposo y durante operaciones. Registrar logs sin contraseñas, tokens ni datos personales.

### Fase D: integridad y fallos

Ejecutar reintentos, concurrencia, desconexiones y reinicios. Comparar registros confirmados, pendientes y rechazados. Repetir respaldo/restauración en un destino de prueba y verificar integridad antes de permitir nuevas conexiones.

### Fase E: evaluación

Comparar resultados con otras alternativas de anfitrión y persistencia. Si la Toshiba no soporta la carga, se documenta como límite de laboratorio; no se debilitan controles ni se reduce el diseño del producto para forzar compatibilidad con este equipo.

### Criterios de salida

El laboratorio se considera útil cuando:
- La comunicación cliente-servidor se reproduce de forma estable en la LAN aislada.
- La repetición de solicitudes no duplica operaciones.
- Las desconexiones no producen confirmaciones falsas.
- La recuperación no pierde ni duplica datos de prueba.
- Los recursos y limitaciones quedan medidos y documentados.
- Se obtiene una recomendación comparativa y un ADR pendiente de aprobación.

La conclusión de laboratorio no autoriza modificar equipos reales, adoptar una plataforma de producción ni declarar certificada la solución.


## 63. Controles de acceso y separación de funciones derivados del PCI No. 4

La Resolución 268/2018 del MFP, mediante el Procedimiento de Control Interno No. 4, establece controles por subsistema y requisitos generales para sistemas contables soportados en TIC. La arquitectura LAN deberá permitir que cada entidad configure sus propios procedimientos, roles y evidencias.

### 63.1 Acceso funcional frente a acceso a datos

- Los usuarios de Contabilidad, Tesorería, Inventario, Facturación y otras áreas operarán exclusivamente mediante interfaces y servicios autorizados.
- Ningún usuario funcional recibirá credenciales directas del motor de base de datos.
- El servicio de aplicación será el único componente con credenciales de persistencia en la modalidad multiusuario.
- El administrador técnico no tendrá automáticamente permiso para aprobar, contabilizar, modificar reglas económicas o autorizar cierres.
- Los accesos a soporte, mantenimiento y diagnóstico serán temporales, mínimos, auditados y sin exposición innecesaria de contenido contable.
- En modalidad individual Android no se expondrán archivos de base de datos ni claves a usuarios o aplicaciones externas.

### 63.2 Credenciales y segregación

- Cada persona tendrá credenciales individuales; no se permitirán cuentas compartidas de cajero, almacén, facturación o contabilidad.
- Los permisos se definirán por módulo, acción y alcance de organización/unidad/cuenta/período.
- Se podrán separar preparación, custodia, aprobación, contabilización, revisión y conciliación.
- Cuando la plantilla de personal no permita separación completa, la entidad deberá configurar controles compensatorios, revisiones independientes y evidencia.
- Los cambios de rol, sustituciones y delegaciones tendrán vigencia y auditoría.
- Las credenciales revocadas, dispositivos suspendidos y sesiones invalidadas no se reactivarán por restaurar una copia.

### 63.3 Evidencia, respaldo y exportación

- Las acciones de cierre, arqueo, conciliación, diferencias, aprobaciones y exportaciones conservarán responsable, fecha, alcance y resultado.
- El balance de comprobación y las proformas podrán generarse por período, cuentas/subcuentas y versión de política, con evidencia de revisión y firma/autorización según el procedimiento validado.
- Las salvas periódicas tendrán registro de ejecución, integridad, destino autorizado y resultado de restauración cuando se pruebe.
- El PCI No. 4 establece expresamente la exportación hacia SIGELITE de la ONEI como requisito para los sistemas contables TIC dentro de su ámbito. El Decreto-Ley 98/2024 y la Resolución ONEI 24/2026 regulan el marco estadístico y el SIEN 2026–2027; sin embargo, la documentación pública localizada no permite confirmar que SIGELITE siga siendo el canal técnico vigente ni identificar el formato, formularios, validaciones y mecanismo de entrega aplicables a cada sujeto. Se diseñará una capa de exportación estadística desacoplada del libro contable y versionada por el esquema oficial que la ONEI confirme. No se inventarán formatos, endpoints ni conexiones.

### 63.4 Pruebas de aceptación de arquitectura

1. Un usuario funcional no puede conectarse directamente al motor de datos.
2. Las credenciales de persistencia no aparecen en clientes Android ni Windows.
3. Un usuario de Caja no puede aprobar ni contabilizar sus propios movimientos si el procedimiento exige separación.
4. Un usuario de Almacén no puede consultar o modificar directamente los submayores contables.
5. El administrador técnico no puede modificar asientos contabilizados mediante operaciones ordinarias.
6. Cada acción administrativa registra actor, dispositivo, fecha, alcance y motivo.
7. Los cambios de permisos invalidan o actualizan sesiones conforme a la política.
8. Una restauración no reactiva usuarios, dispositivos o sesiones revocados.
9. El sistema genera balance de comprobación por cuentas/subcuentas y conserva evidencia de aprobación.
10. La exportación estadística rechaza esquemas no reconocidos y no transmite datos a destinos no autorizados.

La especificación detallada de controles por subsistema se mantiene en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). La arquitectura no declara certificación ni sustituye los procedimientos internos aprobados por la entidad.


## 64. Compatibilidad de Ktor, JVM y Java 8 x86 en el laboratorio

La revisión de la documentación oficial de Ktor y Netty actualiza la evaluación del prototipo, pero no cierra la selección tecnológica.

### 64.1 Hallazgos documentales

- Ktor 3.6.3 documenta motores de servidor Netty, Jetty, Tomcat y CIO. Netty, Jetty y Tomcat son motores JVM; CIO está disponible en JVM y otros destinos, pero la tabla oficial no le atribuye HTTP/2.
- Ktor permite empaquetar un servidor como fat JAR o aplicación JVM ejecutable.
- Netty 4.2 declara Java 8 como versión mínima. Esto hace plausible probar una combinación de servidor basada en Netty con Java 8, pero no demuestra que toda la cadena de dependencias de Ktor 3.6.3 funcione en Windows 7 x86.
- La documentación de Ktor indica que el motor cliente Java utiliza la API HTTP incorporada en Java 11. Por tanto, no debe seleccionarse ese motor para un cliente Java 8. Los motores Android, OkHttp y CIO tienen matrices de compatibilidad distintas y deberán elegirse por plataforma.
- Eclipse Temurin marca Windows x86 como plataforma no soportada para descargas actuales de Java 8. Azul Zulu sí publica builds gratuitos de OpenJDK 8 para Windows x86 de 32 bits, pero su matriz de plataformas de diciembre de 2026 enumera Windows Server 2016/2019/2022/2025 y Windows 11, no Windows 7. Por tanto, la disponibilidad de un binario x86 no equivale a soporte del sistema operativo Windows 7; cualquier ejecución en la Toshiba será experimental y no una plataforma mantenida de producción. Un Java 8 sin actualizaciones de seguridad tampoco se considerará runtime seguro de producción.

### 64.2 Consecuencias para el prototipo

1. La Toshiba solo puede servir para verificar compatibilidad experimental, consumo y transporte; Windows 7 no será plataforma de producción recomendada.
2. Si el equipo ya dispone de un runtime Java 8 x86, primero se identificará versión, proveedor y estado; no se instalará ni actualizará software sin autorización.
3. La prueba deberá compilar el prototipo en un entorno moderno y ejecutar el artefacto en el runtime de laboratorio, registrando errores de bytecode, dependencias, TLS, memoria y red.
4. Se comparará Netty y CIO únicamente si la primera prueba demuestra que ambas alternativas son técnicamente viables; se medirá el costo de memoria y las funciones de protocolo necesarias.
5. El motor cliente Android se elegirá de forma independiente del motor de servidor Windows. No se impondrá el motor Java 11 al cliente Android ni se limitará el producto al runtime del laboratorio.
6. La compatibilidad con Windows 7 x86 no determina la versión mínima oficial de Windows, que sigue pendiente de decisión.

### 64.3 Criterios de decisión

La prueba Ktor/Java 8 se considera satisfactoria solo si se demuestra, en el equipo y runtime concretos, inicio/parada, HTTP/JSON, autenticación experimental, TLS, idempotencia, reconexión, consumo y recuperación. Una prueba con HTTP plano y datos sintéticos valida únicamente el transporte inicial, no la seguridad.

La elección de Ktor frente a ASP.NET Core y la selección del motor de persistencia seguirán abiertas hasta comparar los prototipos con el perfil del piloto. Las versiones, dependencias y licencias deberán revisarse en el momento de la decisión.

Fuentes técnicas consultadas:
- Ktor, Server Engines: https://ktor.io/docs/server-engines.html
- Ktor, Deployment: https://ktor.io/docs/server-deployment.html
- Ktor, Client Engines: https://ktor.io/docs/client-engines.html
- Netty 4.2 Migration Guide: https://netty.io/wiki/netty-4.2-migration-guide.html
- Eclipse Temurin Windows x86/Java 8: https://adoptium.net/temurin/releases/?arch=x86&os=windows&version=8
- Azul Zulu, descargas Java 8 x86 y disponibilidad gratuita: https://www.azul.com/downloads/
- Azul Zulu, plataformas soportadas diciembre 2026: https://docs.azul.com/core/supported-platforms.html


## 65. Resultado de CI de los prototipos de transporte LAN

**Estado:** validación automatizada completada en GitHub Actions; no equivale a prueba física ni a selección tecnológica definitiva.

La ejecución **Android CI #72**, asociada al prototipo en el commit `a01afc55acb51e10998647851654a16a23efb70b`, finalizó correctamente el 29/12/2026. El trabajo `LAN transport prototypes (JDK 8 runtime)` verificó:

- Compilación de ambos prototipos y ejecución de sus pruebas automatizadas.
- Generación de distribuciones ejecutables.
- Arranque de Ktor/Netty y JDK HttpServer bajo Temurin JDK 8 en el runner Linux de GitHub Actions.
- Respuesta HTTP de salud y recepción de operaciones sintéticas.
- Idempotencia básica: la primera solicitud se registra y la repetición con la misma clave se identifica como repetida.

El trabajo Android de la misma ejecución también compiló, ejecutó las pruebas unitarias y verificó la presencia de la biblioteca SQLCipher `armeabi-v7a` en el APK.

**Alcance y límites:** el smoke test de Java 8 se ejecutó en Linux, no en Windows 7 ni en Windows x86. Los servidores se iniciaron en loopback (`127.0.0.1`); no se probaron clientes físicos, Wi-Fi/Ethernet, TLS, autenticación de producción, persistencia duradera, concurrencia entre procesos, recuperación tras reinicio ni carga sostenida. Los datos fueron sintéticos y los almacenes del prototipo son experimentales. La ejecución no demuestra que Ktor sea superior al servidor JDK ni que cualquiera de ellos esté listo para producción.

**Conclusión:** ambos transportes superan la primera comprobación automatizada y pueden continuar a pruebas comparativas controladas. Se mantienen abiertas la tecnología definitiva, topología, persistencia, seguridad y compatibilidad Windows. La rama experimental `foundation/poc-lan-transport` no se integra ni se convierte en PR de producto por este resultado.


## 66. Revisión estática posterior a la primera CI de transporte

La inspección de los controladores y pruebas de ambos prototipos después de la ejecución CI #72 identifica los siguientes puntos antes de comparar rendimiento:

1. **Contrato JSON no completamente equivalente:** Ktor configura `ignoreUnknownKeys = false`; el servidor JDK extrae `payload` y no rechaza explícitamente propiedades adicionales. Una misma solicitud con campos desconocidos puede tener resultados distintos. Debe alinearse el comportamiento y añadirse una prueba contractual en ambos servidores.
2. **Límite de cuerpo:** el servidor JDK limita el cuerpo HTTP a 64 KiB antes de parsearlo. En el controlador Ktor revisado no aparece un límite equivalente explícito previo a la deserialización. Debe definirse un límite común y probar cuerpos mayores y solicitudes sin `Content-Length` antes de exponer el servicio a una LAN.
3. **Cobertura de concurrencia:** ambos proyectos prueban la atomicidad de `OperationStore` con solicitudes paralelas a la clase de almacenamiento; las pruebas de integración HTTP verifican reintento secuencial. Falta una prueba de concurrencia simultánea a los endpoints.
4. **Persistencia:** los dos almacenes son mapas en memoria; un reinicio elimina todas las operaciones. No permiten evaluar recuperación ni durabilidad.
5. **Seguridad:** no hay autenticación ni TLS. La escucha predeterminada en loopback debe conservarse mientras continúen estas limitaciones.

Estos puntos son hallazgos de inspección estática del código, no fallos observados en producción. La siguiente iteración del prototipo debe priorizar equivalencia del contrato y límites de entrada; las pruebas de rendimiento se posponen hasta que ambos servidores ejecuten el mismo conjunto de casos. No se modifican aún los contratos del producto ni la arquitectura aprobada.

## 67. Equivalencia de entradas y pruebas HTTP ampliadas de los prototipos

**Estado:** CI automatizada superada para el commit `4fd19581799be7a4e8dc01c5d3bbc16a98865eab` de la rama experimental `foundation/poc-lan-transport`. Esta sección complementa y actualiza los pendientes técnicos descritos en la sección 66.

La ejecución **Android CI #80** finalizó correctamente. En el trabajo `LAN transport prototypes (JDK 8 runtime)` se completaron la compilación, las pruebas de ambos prototipos, la generación de distribuciones y el smoke test de ejecución bajo Temurin JDK 8 en el runner Linux de GitHub Actions.

La cobertura automatizada añadida y superada incluye:

- Rechazo de propiedades JSON desconocidas en ambos servidores.
- Límite común de cuerpo HTTP de 64 KiB, con prueba de cuerpo superior al límite y de cuerpo exactamente igual al límite.
- Pruebas de concurrencia HTTP con 32 solicitudes simultáneas que reutilizan la misma clave de idempotencia y el mismo contenido; se verifica una única operación creada y las respuestas de repetición correspondientes.
- Compilación y pruebas unitarias de ambos prototipos.
- Inicio y smoke test de ambos artefactos con Java 8 en el runner Linux.
- En el trabajo Android de la misma ejecución: compilación, pruebas unitarias y comprobación del empaquetado SQLCipher para `armeabi-v7a`.

La corrección Ktor usa el parámetro `max` de `readRemaining` para leer como máximo 64 KiB más un byte y poder detectar solicitudes que exceden el límite. Las pruebas JDK se corrigieron para enviar JSON válido; los fallos de las ejecuciones intermedias #77–#79 no representan el estado del commit final, cuya ejecución #80 terminó con ambos trabajos en éxito.

**Límites que permanecen:** la ejecución Java 8 se realizó en Linux, no en Windows 7/x86 ni en la Toshiba NB305. Las pruebas usan loopback y datos sintéticos. No se han demostrado comunicación LAN entre dispositivos físicos, TLS, autenticación, persistencia duradera, recuperación tras reinicio, aislamiento entre procesos, rendimiento sostenido ni seguridad de producción. Los almacenes continúan siendo temporales y en memoria.

**Conclusión:** los dos prototipos ahora cuentan con una primera cobertura automatizada más equivalente para validación JSON, límite de entrada, idempotencia concurrente y ejecución Java 8 en Linux. Esto permite avanzar a una revisión contractual y de seguridad más profunda, pero no selecciona Ktor ni JDK HttpServer como tecnología definitiva. La rama sigue aislada y no se integra en la aplicación.
