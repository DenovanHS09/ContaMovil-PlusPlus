# Especificación funcional de informes y estados financieros

> Especificación complementaria del núcleo de Contabilidad General. Define el comportamiento común de los informes contables y la relación entre apuntes, saldos, dimensiones y proformas. No reproduce ni sustituye modelos oficiales cuya vigencia y aplicación dependan del perfil normativo de la entidad.

**Estado:** diseño funcional preliminar.  
**Dependencias:** Diseño del núcleo de Contabilidad General, nomenclador de cuentas, calendario contable, matriz de flujos y perfil normativo aprobado.

## 1. Objetivo

Proporcionar informes fiables, reproducibles y trazables a partir de los registros contabilizados, con capacidad de consultar el detalle desde cualquier saldo hasta su apunte, comprobante y documento de origen.

El motor de informes no será una fuente independiente de datos ni permitirá modificar saldos. Los informes se calcularán a partir del libro contable y de proyecciones reconstruibles, aplicando la versión de catálogo, correspondencias, reglas y proformas correspondiente al período.

## 2. Principios

1. Los informes oficiales se generan únicamente con registros contabilizados y con el estado de cierre claramente indicado.
2. Cada cifra debe ser trazable a las líneas que la componen.
3. Los informes históricos no se reinterpretan automáticamente con el nomenclador o mapeo actual.
4. Se distingue período mensual, acumulado del ejercicio y ejercicio anual.
5. Las comparaciones entre períodos deben respetar cambios de políticas, reorganizaciones y monedas.
6. Los filtros y dimensiones se aplican sin alterar la integridad del total contable.
7. Los datos se limitan por organización, unidad, período y permisos del usuario.
8. Los cálculos usan decimales exactos y reglas de redondeo documentadas.
9. Los informes exportados conservan identidad, fecha de generación, versión y criterios usados.
10. La proforma oficial aplicable prevalece sobre cualquier formato interno diseñado por conveniencia de interfaz.

## 3. Catálogo de informes funcionales

El catálogo inicial deberá incluir, según el perfil de la entidad:

| Informe | Propósito | Datos base |
|---|---|---|
| Diario de comprobantes | Relación cronológica de comprobantes contabilizados | Cabeceras, asientos, fechas, numeración, origen |
| Mayor general | Movimientos y saldo por cuenta | Apuntes contabilizados y saldos iniciales |
| Mayor auxiliar/submayor | Detalle por tercero, documento u otra dimensión | Apuntes y auxiliares propietarios |
| Balance de comprobación | Verificar saldos Debe/Haber por cuenta | Saldos y movimientos por período |
| Balance de saldos | Mostrar saldo inicial, débitos, créditos y saldo final | Mayor y período |
| Análisis de gastos | Analizar gastos por elementos, centros y otras dimensiones | Cuentas, dimensiones y auxiliares |
| Estado de situación | Presentar activos, pasivos y patrimonio | Correspondencia de cuentas a proforma |
| Estado de resultados | Presentar ingresos, gastos y resultado | Correspondencia de cuentas a proforma |
| Flujo de efectivo | Presentar movimientos por actividad cuando sea exigible | Movimientos financieros y clasificación aprobada |
| Notas y anexos | Desglosar saldos y revelaciones exigidas | Cuentas, documentos y datos adicionales |
| Reporte de conciliación | Comparar cuentas de control y auxiliares | Mayor, submayores y conciliaciones |
| Informe de cierre | Evidenciar validaciones, incidencias y aprobaciones | Período, dominios, cierres y auditoría |

La disponibilidad y el formato de cada informe dependen del perfil jurídico-contable, las proformas vigentes y el alcance de la primera versión. No se presume que todos los estados o anexos sean obligatorios para todos los sujetos.

## 4. Parámetros y filtros

Cada informe podrá definir parámetros según su finalidad:

- Organización jurídica y unidad autorizada.
- Período, ejercicio, fecha desde/hasta y fecha de corte.
- Estado del período: abierto, cierre provisional o cerrado.
- Cuenta, rango de cuentas, grupo o naturaleza.
- Moneda de registro, moneda de operación y moneda de presentación cuando corresponda.
- Tercero, documento, producto, almacén, centro de costo, proyecto u otras dimensiones.
- Tipo de comprobante, usuario, estado y origen.
- Nivel de detalle y agrupación.
- Comparación con período anterior o ejercicio precedente.

Los filtros por organización/unidad y permisos se aplicarán en el servidor, no solo en la interfaz. El usuario no podrá consultar datos de otra organización mediante cambios de parámetros o llamadas directas.

## 5. Correspondencia de cuentas y proformas

Los estados financieros y anexos no se construirán suponiendo que el código de una cuenta equivale permanentemente a una línea de informe.

Se mantendrá una correspondencia versionada que identifique:

- Perfil normativo y tipo de entidad.
- Norma, proforma, anexo, versión y vigencia.
- Línea/código de presentación y descripción.
- Cuentas, rangos o reglas de inclusión/exclusión.
- Signo de presentación y tratamiento de saldos contrarios.
- Dimensiones o desgloses obligatorios.
- Fórmulas y subtotales.
- Notas y revelaciones requeridas.
- Responsable de configuración y evidencia de aprobación.

Una cuenta podrá alimentar más de una línea de informe con finalidades distintas, siempre que las reglas lo permitan. Una línea podrá combinar varias cuentas. El sistema validará solapamientos no permitidos, cuentas omitidas, doble inclusión y fórmulas circulares.

Los cambios de proforma o correspondencia crearán una nueva versión. Los informes ya emitidos conservarán la versión usada. La reexpresión histórica, cuando proceda, será un proceso explícito, autorizado y documentado; nunca se hará al abrir de nuevo un informe antiguo.

## 6. Cálculos y consistencia

Para cada informe se definirá la fórmula de saldo y su comportamiento para cuentas deudoras, acreedoras y de saldo contrario. La presentación no cambiará el signo ni compensará cuentas de forma implícita.

El balance de comprobación verificará, de acuerdo con el método de presentación aprobado, que los totales Debe y Haber concuerden. El balance de saldos mostrará por cuenta el saldo inicial, movimientos del período y saldo final, con posibilidad de separar saldos deudores y acreedores.

Los informes de resultados deberán distinguir movimiento del período y acumulado del ejercicio. Las cuentas de resultado y las cuentas patrimoniales se tratarán según el cierre y las normas aplicables, sin presumir que el período mensual equivale al ejercicio económico anual.

Las cifras multimoneda deberán indicar moneda de origen, moneda de registro y moneda de presentación. La conversión seguirá la regla aplicable a la operación y fecha. No se sumarán importes de monedas diferentes sin una conversión explícita y reproducible.

## 7. Períodos abiertos, cierres y versiones

Los informes de períodos abiertos se identificarán como preliminares. Los informes de períodos en cierre provisional mostrarán incidencias y pendientes. Los informes de períodos cerrados indicarán fecha y responsable de cierre, versión de políticas y conciliaciones completadas.

Si se autoriza una reapertura, el sistema conservará el informe anterior como evidencia histórica y permitirá generar una nueva versión posterior a los ajustes. No se sobrescribirá un documento emitido como si nunca hubiera existido.

Los informes anuales se construirán sobre el ejercicio contable definido para la organización. Los informes mensuales y acumulados no sustituirán los cierres ni las obligaciones de presentación anual.

## 8. Trazabilidad y navegación al detalle

Desde cada cifra deberá poder consultarse, según permisos:

1. Línea del informe y fórmula aplicada.
2. Cuenta o conjunto de cuentas que contribuyen al importe.
3. Saldo inicial y movimientos que forman el saldo.
4. Apuntes individuales.
5. Comprobante y asiento.
6. Documento fuente y operación del módulo propietario.
7. Regla contable, versión y configuración aplicadas.
8. Eventos de aprobación, contabilización, reverso y ajuste.

El detalle deberá mostrar si una cifra procede de un saldo inicial, movimiento contabilizado, ajuste, reverso, reclasificación o conversión. Las cifras resumidas no ocultarán movimientos anulados o compensados: estos se excluirán o presentarán según la regla del informe, conservando la trazabilidad.

## 9. Exportación y conservación

Los informes podrán exportarse a formatos de documento y datos que se definan para la plataforma. La exportación deberá preservar:

- Nombre de la organización y unidad.
- Nombre del informe y período.
- Moneda y unidad de presentación.
- Fecha/hora de generación.
- Estado de cierre y versión de política/proforma.
- Parámetros y filtros aplicados.
- Responsable y aprobaciones requeridas.
- Paginación, totales, notas y referencias cuando correspondan.

Los archivos oficiales no se modificarán después de su emisión. Una nueva generación producirá una nueva versión con su historial. Los requisitos de firma, sello, formato y conservación se validarán con la entidad y la norma aplicable.

## 10. Rendimiento y experiencia de uso

Los informes deberán admitir paginación, filtros y agrupaciones en el servidor para evitar cargar el libro completo en memoria del dispositivo. En Android ARM32 se priorizará la consulta incremental y el detalle bajo demanda.

Las proyecciones de saldos podrán acelerar consultas, pero serán reconstruibles desde los apuntes. Cada proyección conservará la versión de corte y podrá compararse con el libro fuente.

Las exportaciones grandes se procesarán de forma controlada, con progreso, cancelación segura y protección ante interrupciones. No se bloqueará la captura operativa por generar un informe pesado.

## 11. Seguridad y auditoría

- El servidor validará el permiso para abrir, exportar y emitir cada informe.
- Se registrarán exportaciones de datos sensibles, informes oficiales, cambios de parámetros normativos y reemisiones.
- Los informes consolidados requerirán facultades explícitas y no mezclarán organizaciones jurídicas sin un proceso autorizado.
- Los filtros de seguridad no podrán desactivarse mediante parámetros manipulados.
- Los archivos exportados y respaldos respetarán las reglas de protección, cifrado y residencia de datos aplicables.
- Las cifras y documentos de una organización no serán visibles a usuarios de otra salvo permiso específico.

## 12. Criterios de aceptación

1. El mayor muestra los mismos movimientos y saldos que el libro de apuntes para una cuenta y período.
2. El balance de comprobación reconcilia con el total del libro según las reglas de presentación.
3. El saldo final equivale a saldo inicial más movimientos del período, respetando naturaleza y signo.
4. Una línea de proforma permite navegar a las cuentas y apuntes que la componen.
5. Una cuenta sin correspondencia requerida genera advertencia o bloqueo según el perfil.
6. Una cuenta no se incluye dos veces en una línea incompatible ni queda omitida silenciosamente.
7. Un cambio de mapeo no modifica un informe histórico emitido.
8. Un período abierto identifica el informe como preliminar.
9. La reapertura y reemisión conservan ambas versiones y su auditoría.
10. Los filtros de organización y unidad se validan en servidor.
11. Las conversiones monetarias muestran tasa, fecha y regla aplicada.
12. Las cifras usan precisión decimal exacta y redondeo reproducible.
13. Los auxiliares concilian con cuentas de control o muestran diferencias identificables.
14. Una exportación contiene parámetros, fecha, versión y estado del período.
15. Un usuario sin permiso no puede ver ni exportar informes restringidos.
16. El informe puede reconstruirse desde el libro tras restaurar una copia.
17. Las consultas y exportaciones no bloquean las operaciones ordinarias en el perfil de rendimiento acordado.
18. Una proforma oficial solo se habilita con norma, vigencia y perfil validados.

## 13. Referencias normativas y asuntos abiertos

El diseño de informes deberá relacionarse, como mínimo, con:

- Resolución 235/2005 y sus modificaciones: marco general de Normas Cubanas de Información Financiera.
- Resolución 498/2016 y sus modificaciones, incluida la Resolución 407/2019 y la Resolución 224/2021: proformas de estados financieros para los sujetos y perfiles alcanzados.
- Resolución 14/2007: datos obligatorios de modelos de registros SC-5-01 a SC-5-05, sujetos a verificación de vigencia.
- Resolución 268/2018 MFP (PCI No. 4): requiere al cierre de cada período balance de comprobación por cuentas/subcuentas, firmado por el responsable contable, y las proformas correspondientes; la evidencia digital aceptable debe validarse con la entidad.
- Resoluciones 120/2021 y 121/2021: normas y proformas de estados financieros consolidados para los supuestos que regulan.
- Normas específicas de revelación y disposiciones posteriores aplicables a cada tipo de entidad.

La correspondencia exacta de cuentas, líneas, anexos y plazos no se fijará hasta verificar la cadena normativa vigente y el perfil del piloto. El sistema deberá permitir incorporar nuevas proformas sin alterar los apuntes históricos.

### 13.1 Consolidación y cambios organizativos posteriores

Las Resoluciones 120/2021 (NCC 11) y 121/2021 (NEC 16) contemplan supuestos específicos de consolidación para empresas estatales, sociedades mercantiles de capital 100 % cubano y OSDE con UEB subordinadas, incluyendo condiciones de contabilidad descentralizada y autorización de las UEB para emitir estados financieros. No constituyen una habilitación general para consolidar cualquier unidad organizativa.

Su aplicación debe revisarse frente al Decreto-Ley 120/2026 y las disposiciones organizativas/financieras de 2026, en particular los movimientos organizativos y las nuevas relaciones entre entidades. Hasta completar esa revisión, el sistema mantendrá la consolidación como capacidad separada y condicionada a la personalidad jurídica, el control, las facultades, la contabilidad descentralizada y la vigencia de la autorización correspondiente.

La consolidación no combinará los mayores individuales en un solo libro ni eliminará registros fuente. Operará sobre estados aprobados, políticas homogéneas, correspondencias verificadas y operaciones recíprocas identificables. Las eliminaciones de saldos y transacciones internas quedarán en una capa de consolidación con referencias a los registros originales, ajustes, aprobaciones y versión del proceso.

Decisiones pendientes: perfil de entidad, proformas obligatorias, períodos y fechas de emisión, monedas, dimensiones analíticas, formatos de exportación, firmas/sellos, conservación y facultades para informes por unidad o consolidación.


## 14. SIEN 2026–2027 y catálogo de proformas

La Resolución 24/2026 de la ONEI aprueba el Subsistema de Información Estadística Nacional para el período 2026–2027. Sus anexos incluyen formularios estadísticos y registros administrativos de los organismos, entre ellos proformas del MFP. Los centros informantes deben conservar durante cinco años los formularios que contienen la información reportada para su verificación.

El Anexo II identifica proformas de estados financieros con periodicidad mensual. Entre las relacionadas con el perfil empresarial aparecen:

- 5920-04 Estado de Situación.
- 5921-04 Estado de Rendimiento Financiero.
- 5922-04 Estado de Rendimiento Financiero de la actividad de seguro y reaseguro.
- 5924-04 Estado de Gastos por Elementos.
- 5925-04 Estado de Inversiones.
- 5926-04 Estado de Valor Agregado Bruto.
- 5927-00 Proforma de pagos a personas naturales y otras formas de gestión.

Para la actividad presupuestada aparecen proformas 5910-05 a 5916-05, con estados de situación, rendimiento financiero, inversiones, disponibilidad y gastos por partidas/actividad; además de 5917-00 para pagos a personas naturales y otras formas de gestión. Para contratos de asociación económica internacional se listan proformas 6001-00 a 6005-00 con periodicidad trimestral. El Anexo I también incluye el formulario 5941-01, Indicadores seleccionados de la contabilidad, con periodicidad anual, y el formulario 5909-00, Distribución de las Utilidades, igualmente anual.

Esta relación es un catálogo estadístico vigente para el período 2026–2027, no una instrucción de que todas las entidades deban emitir todas las proformas. El sistema seleccionará formularios por sujeto, actividad, convenio informativo, alcance y período. La configuración conservará código, versión, periodicidad, instrucciones metodológicas, destinatario, fecha de vigencia y evidencia de aplicabilidad.

### 14.1 Conservación y exportación

- Los formularios efectivamente reportados deberán poder conservarse por el plazo de cinco años establecido en la Resolución 24/2026, cuando el sujeto esté alcanzado.
- Se conservarán versión, fecha, parámetros, usuario, aprobación, contenido emitido y evidencia de entrega/recepción.
- El sistema diferenciará la proforma contable, el formulario estadístico y la exportación técnica; pueden compartir datos, pero no son el mismo objeto.
- Los informes se generarán desde registros conciliados y correspondencias aprobadas; no se crearán saldos nuevos por preparar un formulario.
- Las instrucciones metodológicas de ONEI podrán actualizarse y se versionarán sin reescribir formularios ya reportados.

### 14.2 SIGELITE y mecanismo de intercambio

El PCI No. 4 aprobado por la Resolución 268/2018 menciona la exportación al sistema SIGELITE de la ONEI. La Resolución 24/2026 aprueba el SIEN 2026–2027 y sus formularios, pero las fuentes revisadas no permiten confirmar si SIGELITE continúa siendo el mecanismo técnico vigente para todos los sujetos ni cuál es su formato de intercambio actual.

Por tanto, no se implementará un formato, endpoint o integración de SIGELITE por suposición. Se solicitarán a la ONEI y a la entidad piloto el convenio informativo, las instrucciones metodológicas, el software/versión vigente, el formato de datos, el canal de entrega, los controles y las reglas de validación. Mientras tanto, se diseñará una capa de exportación desacoplada y versionada, preparada para los esquemas oficiales que se confirmen.

### 14.3 Criterios de aceptación

1. El catálogo de formularios distingue perfil empresarial, presupuestado y asociación económica internacional.
2. La aplicación no ofrece formularios fuera del alcance del sujeto sin advertencia y validación.
3. La periodicidad mensual, trimestral o anual se configura según el formulario aplicable.
4. Un cambio de formulario o instrucción genera nueva versión sin modificar el historial ya reportado.
5. Los datos exportados concilian con las proformas y cuentas de origen.
6. La conservación de formularios reportados respeta el plazo y evidencia exigidos.
7. La exportación estadística no modifica apuntes ni saldos.
8. La integración con SIGELITE solo se activa después de validar especificación y canal oficiales.
