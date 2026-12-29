# Matriz de preparación para la certificación del sistema contable-financiero

> Matriz de trazabilidad entre las disposiciones cubanas identificadas y los artefactos que ContaMovil ++ deberá preparar. No constituye una solicitud de certificación, un dictamen jurídico ni una declaración de cumplimiento.

**Estado:** preparación documental y técnica; producto no certificado.  
**Ámbito:** sistemas contable-financieros soportados sobre TIC utilizados por personas jurídicas en Cuba, sujeto a verificación de vigencia y alcance de cada norma.

## 1. Marco identificado y alcance

La Resolución 166/2017 del MINCOM aprueba el procedimiento para obtener el certificado de correspondencia de sistemas contable-financieros soportados sobre TIC con los requisitos informáticos de seguridad y calidad. Su texto dispone que los sistemas utilizados por personas jurídicas cuenten con certificado y prevé dictámenes de seguridad, calidad y grado de adaptación a las Normas Contables Cubanas.

La Resolución 351/2021 del MFP establece exigencias para MIPYMES, pero la obligación general no se limita a estas: la Resolución 166/2017 se refiere a sistemas contable-financieros utilizados por personas jurídicas. La aplicabilidad a una modalidad concreta de distribución, soporte o uso gratuito debe analizarse jurídicamente y no se resolverá por suposición.

La Resolución 124/2019 del MINCOM regula la producción de software y la evaluación de calidad de procesos/productos. La Resolución 125/2019 regula la inscripción de programas y aplicaciones y exige inscripción previa a su comercialización. La inscripción, la evaluación de calidad y la certificación contable-financiera son procedimientos diferentes y no se sustituyen entre sí.

## 2. Separación de procedimientos

| Procedimiento | Objeto | Evidencia principal | Lo que no sustituye |
|---|---|---|---|
| Certificación contable-financiera (Res. 166/2017 y marco relacionado) | Correspondencia del sistema con requisitos de seguridad, calidad y normas contables cubanas | Dictámenes favorables y certificado emitido por autoridad competente | Registro de software o evaluación general del proceso |
| Evaluación de calidad (Res. 124/2019) | Proceso de producción y características de calidad del software | Evidencia del proceso y dictamen de evaluación de calidad | Dictamen de seguridad ni adaptación contable |
| Inscripción de software (Res. 125/2019) | Registro del programa/aplicación según el régimen aplicable, previo a comercialización | Constancia de inscripción | Certificación contable-financiera |
| Control interno de la entidad (Res. 268/2018, PCI No. 4) | Procedimientos y controles que la entidad debe establecer en sus subsistemas | Manual/procedimiento, responsables y evidencias operativas | Certificación del producto |

Las autoridades y canales administrativos actuales, así como la vigencia consolidada de cada disposición, deberán confirmarse antes de iniciar trámites. La Resolución 166/2017 identifica a la DGI y OSRI en el procedimiento, y prevé la transferencia de determinadas funciones a UPTCER una vez culminado su proceso de perfeccionamiento; no se asumirá que la distribución de competencias histórica sigue idéntica en la fecha de solicitud.

## 3. Requisitos de seguridad del Anexo No. 1 de la Resolución 166/2017

| Req. | Requisito | Respuesta de diseño en ContaMovil ++ | Evidencia que deberá prepararse |
|---|---|---|---|
| A.1 | Implementación segura y activación de trazas | Auditoría de negocio y seguridad, registro de cambios, protección de persistencia y procedimientos de seguridad | Arquitectura, configuración de logs, pruebas de integridad, muestras de auditoría y análisis de amenazas |
| A.2 | Control de acceso y cifrado de información primaria | Usuarios individuales, permisos por acción/alcance, cifrado local y protección del tráfico/respaldos según modalidad | Modelo de permisos, gestión de claves, pruebas negativas, configuración criptográfica y resultados de revisión |
| A.3 | Alertas ante intentos de violación/alteración y trazabilidad de operaciones/manipulación de BD | Eventos de seguridad, alertas, auditoría protegida y acceso a datos exclusivamente por servicios autorizados | Casos de ataque controlados, alertas, trazas, evidencia de detección y respuesta |
| A.4 | Trabajo en red y multiusuario | Servicio autoritativo, API, concurrencia, idempotencia y transacciones | Arquitectura LAN, pruebas concurrentes, desconexión/recuperación y pruebas multiusuario |
| A.5 | Credenciales propias por usuario | Cuenta individual, autenticación, sesión, revocación y cambio de credenciales | Pruebas de ciclo de vida de usuario, sesión y dispositivo |
| A.6 | Usabilidad, información clara y navegación intuitiva/segura | Material You, flujos claros, mensajes, accesibilidad y confirmación de acciones críticas | Prototipos, pruebas de usabilidad y resultados en dispositivos objetivo |
| A.7 | Actualización a versiones superiores, documentación y ficheros de código fuente | Versionado reproducible, changelog, migraciones, manuales y conservación de código fuente | Repositorio, historial de versiones, guía de actualización, código fuente y pruebas de migración |
| A.8 | Interoperabilidad entre módulos y accesos personalizados | Núcleo común, contratos de dominio, integración y permisos por módulo | Diagramas, contratos, matriz de propiedad de datos y pruebas extremo a extremo |
| A.9 | Impedir exportación de datos susceptibles de modificación fuera del sistema | Exportaciones controladas, formatos de solo lectura cuando proceda, firmas/huellas, auditoría y restricciones de importación | Pruebas de exportación, integridad, permisos, cifrado y análisis de canales de fuga |
| A.10 | Administrador para tramitar permisos y roles | Administración funcional de usuarios/roles, separada de las facultades de aprobar o contabilizar | Manual de administración, matriz de permisos y pruebas de segregación |

El requisito de trabajo en red y multiusuario afecta al diseño desde el inicio. La modalidad individual cifrada no sustituye por sí sola la capacidad multiusuario que el sistema contable-financiero deba demostrar en su perfil certificado.

## 4. Requisitos de calidad y evaluación

La Resolución 166/2017 identifica como características de calidad, evaluadas conforme a las normas cubanas aplicables, al menos:

- Usabilidad.
- Adecuación funcional.
- Eficiencia de desempeño.
- Fiabilidad.
- Portabilidad.
- Seguridad.

La Resolución 124/2019 también contempla la evaluación de calidad por tercero y exige a desarrolladores implementar reglas básicas de producción de software y conservar evidencia por cada proyecto.

### Evidencias de proceso que se deben mantener

- Plan y alcance del proyecto.
- Requisitos y criterios de aceptación versionados.
- Arquitectura y decisiones técnicas.
- Diseño de datos, contratos e interfaces.
- Inventario de componentes, licencias y procedencia.
- Planes, casos y datos sintéticos de prueba.
- Resultados CI, pruebas manuales y dispositivos utilizados.
- Registro de defectos, correcciones y regresiones.
- Revisiones de seguridad, dependencias y vulnerabilidades.
- Manuales de usuario, instalación, configuración, operación y recuperación.
- Registro de cambios, versiones, migraciones y compatibilidad.
- Código fuente completo y reproducible correspondiente a cada versión evaluada.

La existencia de CI verde demuestra únicamente el éxito de las verificaciones automatizadas ejecutadas; no equivale a evaluación externa de calidad ni a dictamen de seguridad.

## 5. Documentación y expediente de evaluación

La Resolución 166/2017 identifica como entregables el programa y paquete de instalación, manual de explotación con tablas de relación de la base de datos, manual de usuario, acreditación del representante y la información adicional solicitada por los evaluadores.

La Resolución 124/2019 detalla un expediente de evaluación de calidad que puede incluir el producto/instalador, especificación de requisitos, pautas gráficas, consultas de base de datos, manuales, entorno, casos de prueba y datos, arquitectura y otros documentos aplicables.

ContaMovil ++ deberá mantener un expediente reproducible por versión certificable, que incluya:
1. Identidad del producto, acrónimo, versión, motor de datos y plataformas.
2. Alcance funcional exacto y perfiles de entidad.
3. Requisitos funcionales y no funcionales.
4. Arquitectura de aplicación, datos, red y seguridad.
5. Modelo y relaciones de base de datos.
6. Manuales de usuario, instalación, administración, respaldo y recuperación.
7. Código fuente y procedimiento reproducible de compilación.
8. Inventario de dependencias, licencias y recursos.
9. Matriz normativa y de requisitos de certificación.
10. Casos de prueba, datos sintéticos y resultados.
11. Dictámenes requeridos y documentos de solicitud.
12. Registro de vulnerabilidades, incidentes y correcciones.

## 6. Versionado y cambios con impacto certificable

El Anexo No. 4 de la Resolución 166/2017 establece un esquema de versión mayor, menor y de corrección, con nivel opcional y versiones no estables. Considera cambio de versión mayor, entre otros, añadir funcionalidades clave, incorporar módulos, producir un cambio visual/funcional notable o cambiar el gestor de base de datos.

Consecuencias para el proyecto:
- No se tratará el versionado como una etiqueta informal; cada release conservará requisitos, código, dependencias, migraciones y pruebas.
- Los cambios de módulos, arquitectura contable, motor de datos o interfaz con impacto significativo se evaluarán antes de publicarse para determinar si requieren nueva certificación.
- Las correcciones menores y actualizaciones de seguridad conservarán su historial y se notificarán por el canal y procedimiento que corresponda.
- Las versiones no estables se identificarán claramente como pruebas y no se presentarán como versiones certificadas.
- No se afirmará que un certificado de una versión cubre automáticamente cualquier versión futura.

La clasificación final de cada cambio corresponde al procedimiento y autoridad competentes, no al criterio unilateral del equipo de desarrollo.

## 7. Ruta de preparación por etapas

| Etapa | Trabajo | Condición de salida |
|---|---|---|
| A. Diseño | Completar requisitos, arquitectura, matriz PCI No. 4, perfiles y especificaciones funcionales | No quedan reglas críticas inventadas ni requisitos de seguridad sin responsable |
| B. Prototipos | Validar LAN, persistencia, concurrencia, recuperación y seguridad con datos sintéticos | Evidencia reproducible y decisiones técnicas documentadas |
| C. Implementación | Construir módulos, controles, auditoría, exportación y documentación | CI verde, pruebas funcionales y migraciones verificadas |
| D. Validación interna | Ejecutar regresión, pruebas de seguridad, rendimiento, portabilidad y flujos contables | Criterios de aceptación cumplidos y defectos críticos resueltos |
| E. Preparación externa | Completar expediente, manuales, código fuente, evidencias y dictámenes previos | Expediente íntegro y autoridades/evaluadores confirmados |
| F. Certificación | Presentar el producto y atender no conformidades | Certificado válido para versión y alcance evaluados |
| G. Distribución/registro | Verificar inscripción y requisitos aplicables al modelo de distribución/comercialización | Autorizaciones y registros correspondientes antes de comercializar/usar según régimen |

Un piloto con datos sintéticos y sin uso como sistema oficial puede servir para validar tecnología y UX. No se utilizará un sistema no certificado como libro contable oficial de una persona jurídica sin confirmar previamente la autorización legal correspondiente.

## 8. Estado real de ContaMovil ++

- La PR de fundación Android cuenta con una ejecución de Android CI exitosa en el commit actualmente revisado, pero permanece abierta y sin fusionar.
- La PR documental mantiene el Plan Maestro y especificaciones; no implementa las funciones de certificación.
- La base Android inicial contiene persistencia local cifrada, pero no constituye el sistema contable-financiero completo ni satisface por sí sola los requisitos de red/multiusuario, informes, controles por subsistema o adaptación normativa.
- No se han realizado dictámenes externos de seguridad, calidad ni adaptación a normas contables cubanas.
- No existe certificado de ContaMovil ++ ni autorización de comercialización declarada en este documento.

## 9. Decisiones y validaciones pendientes

1. Confirmar con MINCOM/OSRI/UPTCER la autoridad y procedimiento vigentes para cada dictamen y certificado.
2. Confirmar si Calisoft u otro evaluador está autorizado actualmente para evaluación de calidad.
3. Confirmar vigencia y aplicación de las Resoluciones 166/2017, 124/2019 y 125/2019, así como disposiciones posteriores.
4. Determinar el tratamiento jurídico de distribución gratuita/open source, soporte, servicios y comercialización.
5. Definir el perfil contable y el alcance de módulos que se presentarán a evaluación.
6. Obtener los requisitos técnicos actuales, métricas y formatos oficiales de entrega.
7. Confirmar los cambios de versión que la autoridad considerará mayores para este producto.
8. Obtener validación de la entidad piloto y especialistas contables antes de fijar reglas oficiales.

## 10. Fuentes normativas

- Resolución 166/2017 MINCOM, GOC-2017-541-EX40, Gaceta Oficial No. 40 Extraordinaria de 21/09/2017. [PDF de la Gaceta](https://www.cibercuba.com/s/gacetaoficial/pdf/goc-2017-ex40.pdf).
- Resolución 124/2019 MINCOM, GOC-2019-551-O45, Reglamento para la producción de programas y aplicaciones informáticas y evaluación de su calidad. [Gaceta Oficial No. 45 Ordinaria](https://www.directoriocubano.com/servicios/gaceta-oficial/2019/ordinaria/45/).
- Resolución 125/2019 MINCOM, Sistema de Inscripción de Programas y Aplicaciones Informáticas. [Texto de referencia](https://cuba.vlex.com/vid/resolucion-no-125-sistema-797122477).
- Resolución 351/2021 MFP, requisitos de sistemas contables para MIPYMES; su alcance específico no limita la obligación general establecida por la Resolución 166/2017 para sistemas utilizados por personas jurídicas.

La matriz sirve para organizar trabajo y evidencia. La interpretación de vigencia, alcance, modelo de distribución y cumplimiento debe ser confirmada por las autoridades y asesores competentes.
