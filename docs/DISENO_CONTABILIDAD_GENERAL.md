## 1. Propósito y límites

Contabilidad General será el registro oficial de los hechos económicos que deban reconocerse contablemente. Será responsable del plan de cuentas adoptado por cada organización, comprobantes, asientos, apuntes, períodos, mayor, balances y saldos contables.

Los módulos operativos conservarán la propiedad de sus documentos y hechos: una factura pertenece a Ventas, una recepción física a Inventario, un cobro a Tesorería y una obligación al dominio de Cuentas por Cobrar o Pagar. Estos módulos solicitarán la contabilización mediante contratos definidos; no insertarán ni modificarán directamente apuntes del mayor.

El núcleo deberá permitir distintas configuraciones normativas y organizativas sin codificar un único plan de cuentas ni asumir que todas las entidades aplican idénticas reglas. El alcance cubano guía la primera etapa; la separación entre dominio, reglas y jurisdicción permitirá futuras adaptaciones.

Quedan fuera de este documento la definición final de todas las cuentas, tasas, tratamientos fiscales, políticas de valoración y modelos oficiales de estados financieros. Esos elementos necesitan la norma aplicable, la configuración aprobada de la entidad y validación profesional.


## 2. Principios contables y de integridad

1. **Registro equilibrado:** todo asiento contabilizado debe tener total Debe igual a total Haber en la moneda de registro contable de la entidad. En operaciones multimoneda, los importes originales y las conversiones se conservan por separado; no se exige que cada moneda de origen se equilibre por sí sola cuando el asiento se expresa en una moneda de registro común.
2. **No edición silenciosa:** un asiento contabilizado no se elimina ni se modifica directamente. Los errores se corrigen mediante reverso, ajuste o asiento sustituto autorizado.
3. **Trazabilidad de origen:** cada asiento generado por un módulo debe identificar la operación, documento y regla que lo originaron.
4. **Idempotencia:** una misma solicitud de contabilización no puede crear dos asientos por reintento, doble toque, reconexión o respuesta perdida.
5. **Reglas versionadas:** la contabilización conserva la versión exacta de la regla y de la configuración utilizada.
6. **Períodos controlados:** no se contabiliza en períodos cerrados salvo procedimiento excepcional autorizado y auditado.
7. **Separación de funciones:** preparación, revisión, aprobación, contabilización, cierre y reapertura podrán asignarse a responsables diferentes según la política de la entidad.
8. **Submayores reconciliables:** los auxiliares y dimensiones deben poder conciliarse con las cuentas de control del mayor.
9. **Precisión exacta:** importes, tasas y cantidades se procesan con tipos decimales exactos; nunca con coma flotante binaria.
10. **Reproducibilidad:** los informes y saldos se derivan de apuntes contabilizados y de reglas identificables, no de cifras editables sin respaldo.


## 3. Modelo de dominio

Las entidades conceptuales mínimas son:

| Entidad | Responsabilidad |
|---|---|
| Organización contable | Persona jurídica propietaria del registro y su marco normativo |
| Unidad/centro de responsabilidad | Dimensión organizativa o analítica; no sustituye a la entidad jurídica |
| Plan de cuentas | Conjunto de cuentas, estructura, vigencia y perfil aplicable |
| Cuenta | Código, nombre, naturaleza, clasificación, uso, estado y reglas de análisis |
| Período contable | Intervalo de fechas, estado y responsables de apertura/cierre |
| Comprobante contable | Cabecera documental que explica y respalda un registro o conjunto de apuntes |
| Asiento | Unidad equilibrada de reconocimiento contable |
| Apunte | Línea Debe o Haber, cuenta y dimensiones asociadas |
| Regla de contabilización | Traduce un hecho operativo a uno o varios asientos |
| Solicitud de contabilización | Petición idempotente procedente de un dominio |
| Referencia de origen | Vínculo estable al documento, operación y módulo propietario |
| Reverso/ajuste | Registro compensatorio relacionado con el asiento original |
| Evento de auditoría | Evidencia de creación, revisión, aprobación, contabilización, reverso y cambios de configuración |

Cada registro contable llevará organización jurídica propietaria y, cuando proceda, unidad organizativa, unidad contable, centro de costo, almacén, proyecto u otras dimensiones autorizadas. Una UEB no se tratará automáticamente como persona jurídica ni como entidad contable independiente.

La identidad del asiento será globalmente única dentro de la instalación; su numeración visible se configurará por organización, tipo de comprobante y período, según las reglas aprobadas. El número reservado, anulado o no utilizado conservará su historial.


## 4. Comprobantes y asientos

El comprobante será la cabecera de control y explicación del registro. Deberá contener como mínimo, sujeto a validación normativa:

- Organización y unidad responsable.
- Tipo, clave, número y fecha del comprobante.
- Fecha económica o efectiva y fecha de registro, cuando sean distintas.
- Período contable al que se imputa.
- Concepto claro y explicación del hecho económico.
- Documento fuente y referencias a la operación de origen.
- Estado, autor, revisor y aprobador, cuando el flujo lo requiera.
- Evidencias o documentos justificativos.
- Totales Debe/Haber y moneda o monedas involucradas.

Un comprobante podrá contener uno o más asientos relacionados cuando la operación lo exija; cada asiento deberá equilibrarse por sí mismo. No se utilizará un comprobante genérico para ocultar hechos económicos distintos ni se confundirá el documento operativo con el comprobante contable.

Cada apunte tendrá cuenta, lado Debe/Haber, importe en moneda funcional, importe original y moneda de origen cuando proceda, tasa y base de conversión, fecha/tipo/fuente de la tasa, concepto, tercero o documento auxiliar si corresponde, y dimensiones analíticas configuradas. Los importes se almacenarán en forma exacta. El diseño permitirá información parcial y análisis de subcuentas sin convertir cada atributo en una cuenta contable.


## 5. Plan de cuentas y nomencladores

El plan de cuentas será configurable por organización y perfil normativo. El sistema podrá proporcionar plantillas de referencia, pero la entidad deberá poder adoptar su propio nomenclador, con subcuentas y análisis permitidos.

Cada cuenta tendrá, como mínimo:

- Código y denominación.
- Cuenta superior y nivel jerárquico.
- Naturaleza y clasificación contable.
- Tipo de cuenta y tratamiento de saldo.
- Indicador de cuenta agrupadora o imputable.
- Requisitos de análisis: tercero, documento, centro de costo, moneda u otros.
- Vigencia desde/hasta y estado.
- Restricciones de uso y correspondencia con estados financieros cuando aplique.

Solo las cuentas imputables y vigentes podrán recibir apuntes. Las cuentas con movimientos históricos no se borrarán ni se cambiará su identidad de forma destructiva; se desactivarán o sustituirán mediante relaciones explícitas. Los cambios de código o denominación conservarán su historial y la correspondencia para informes históricos.

La importación/exportación CSV del nomenclador tendrá validación de estructura, codificación, duplicados, jerarquía, cuentas obligatorias, incompatibilidades y referencias existentes. Antes de aplicar cambios mostrará una vista previa de altas, modificaciones, desactivaciones y conflictos. No sobrescribirá cuentas con movimientos ni alterará saldos. La exportación incluirá versión, perfil y fecha del catálogo.

Las Resoluciones 494/2016 y 407/2019 son referencias identificadas para el clasificador de cuentas de la actividad empresarial y sus modificaciones. Antes de publicar una plantilla oficial deberá verificarse la versión consolidada vigente y cualquier modificación posterior; no se codificará el nomenclador de esas resoluciones como catálogo universal e inmutable.


## 6. Ciclo de vida y contabilización

Flujo propuesto:

1. El dominio propietario confirma que el hecho operativo está completo y autorizado.
2. Envía una solicitud con identificador idempotente, organización, tipo de hecho, fecha efectiva, documento origen y datos necesarios.
3. El motor identifica la regla aplicable según organización, operación, vigencia y perfil contable.
4. Valida cuentas, período, dimensiones, moneda, permisos, documentos y condiciones.
5. Genera borrador de comprobante/asiento y presenta advertencias o errores.
6. Según la política, un responsable revisa y aprueba.
7. La contabilización confirma el asiento, asigna su numeración y registra auditoría.
8. Devuelve al dominio de origen el identificador del asiento y el resultado definitivo.
9. Los informes y submayores se actualizan a partir del registro confirmado.

Estados orientativos del comprobante: borrador, pendiente de revisión, aprobado, contabilizado, anulado antes de contabilizar y rechazado. El asiento contabilizado tendrá estado inmutable; los reversos y ajustes serán nuevos registros relacionados.

No toda operación operativa produce necesariamente un asiento inmediato. Las reglas podrán contabilizar en el momento, por lotes o mediante comprobantes resumen, siempre que se conserve el detalle fuente, la fecha, el período, la regla y la posibilidad de conciliar. Los lotes deberán poder reintentarse sin duplicación.


## 7. Reglas de contabilización y configuración

Las reglas no se dispersarán en pantallas ni en código específico de cada módulo. Se administrarán como configuraciones versionadas con:

- Tipo de operación y condición de aplicación.
- Organización, perfil normativo y período de vigencia.
- Cuentas y lados Debe/Haber.
- Fórmula o base de cálculo, redondeo y moneda.
- Dimensiones obligatorias y criterios de distribución.
- Condiciones de aprobación y límites.
- Referencias al documento y a la regla.
- Responsable que aprueba y evidencia de autorización.

Una regla nueva o modificada no reescribirá asientos históricos. Se aplicará a operaciones cuya fecha efectiva y política de transición correspondan a su vigencia. Si se corrige una regla errónea, se identifican los asientos afectados y se propone un proceso explícito de ajuste; nunca se recalculan silenciosamente registros contabilizados.

Se distinguirán reglas legales obligatorias, políticas contables de la entidad y parámetros operativos. El sistema deberá mostrar la fuente y el responsable de cada configuración. Las reglas fiscales, de moneda extranjera, depreciación, costos y provisiones requieren perfiles normativos específicos y no deben generalizarse sin validar su alcance.


## 8. Períodos, fechas y cierres

El diseño aprovechará el estudio ya documentado en la sección 6E del Plan Maestro. El núcleo contable aplicará sus estados y controles a cada solicitud de contabilización.

Se mantendrán separadas la fecha del documento, fecha del hecho económico, fecha de registro y fecha de contabilización cuando el proceso lo requiera. La asignación del período seguirá la política aprobada y conservará ambas fechas para auditoría.

El período tendrá estados de preparación, abierto, cierre provisional, cerrado y reapertura excepcional, o la nomenclatura final que valide la entidad. El cierre verificará no solo el mayor, sino también los submayores y operaciones pendientes de los dominios conectados. La reapertura requerirá permiso especial, motivo, alcance temporal, aprobación y auditoría. Los cierres no borrarán los registros ni impedirán consultar información histórica.


## 9. Reversos, correcciones y anulaciones

Se diferenciarán estos casos:

- **Anulación previa:** el comprobante todavía no se ha contabilizado; se cancela conservando motivo, autor y número reservado.
- **Reverso total:** asiento nuevo que compensa exactamente el asiento original, con referencia recíproca y motivo.
- **Reverso parcial:** asiento compensatorio limitado a líneas o importes justificados, enlazado al original.
- **Ajuste:** nuevo asiento que corrige una diferencia sin fingir que el original nunca existió.
- **Reclasificación:** movimiento entre cuentas o dimensiones, con soporte y relación con el hecho original.
- **Devolución o nota de crédito:** hecho económico nuevo en su dominio de origen, que solicita los efectos contables correspondientes; no es una edición manual del asiento de venta.

El sistema impedirá reversar dos veces el mismo importe, superar el saldo reversible y ejecutar reversos incompatibles con el estado del período. Una corrección posterior al cierre seguirá el procedimiento y período que autorice la política aplicable.


## 10. Submayores, dimensiones y conciliación

El mayor será la fuente oficial de saldos contables. Los auxiliares de clientes, proveedores, inventarios, activos, caja/bancos y otros dominios mantendrán sus registros propietarios y referencias contables.

Se definirán conciliaciones periódicas entre cuentas de control y sus auxiliares. Las diferencias deberán aparecer como incidencias con importe, período, cuenta, dimensión y documentos pendientes; no se corregirán modificando el saldo del mayor a mano.

Las dimensiones analíticas (centro de costo, actividad, proyecto, unidad, ubicación, tercero, entre otras) se asignarán según reglas y permisos. No todas las dimensiones serán obligatorias para todas las cuentas. La entidad podrá definir análisis específicos, respetando los requisitos normativos aplicables.


## 11. Informes y saldos

El núcleo deberá proporcionar, al menos, balance de comprobación, mayor por cuenta, diario de comprobantes, análisis por subcuenta/dimensión, saldos iniciales, movimientos y saldos finales, y estados financieros configurados para el perfil normativo.

Cada cifra deberá permitir navegar hasta sus apuntes, comprobante, documento de origen y regla de contabilización, respetando permisos. Los informes históricos utilizarán la configuración y correspondencia vigentes para el período, sin reinterpretar el pasado con un catálogo actual.

Los saldos podrán materializarse como proyecciones para rendimiento, pero deberán poder reconstruirse desde los apuntes contabilizados y reconciliarse con ellos. Una proyección nunca será fuente independiente de verdad.


## 12. Seguridad, auditoría y operación multiusuario

El servicio autoritativo validará los permisos y alcances en el momento de contabilizar; la validación del cliente no será suficiente. Se registrarán usuario, dispositivo, fecha/hora, operación, estado anterior/nuevo, motivo, aprobaciones y referencias.

Los controles cubrirán separación de funciones, límites por organización/unidad/período, cuentas restringidas, períodos cerrados, cambios de reglas, importación de nomencladores, reversos y reaperturas. Los registros de auditoría serán protegidos contra modificación ordinaria y estarán incluidos en las políticas de respaldo.

En red local, la operación de contabilización se ejecutará bajo transacciones controladas por el nodo autoritativo. Se aplicarán identificadores idempotentes, control de concurrencia y recuperación ante pérdida de conexión. Un cliente desconectado podrá conservar una solicitud pendiente, pero no presentará como contabilizado un asiento cuya confirmación del servidor no recibió. La política de cola y su resolución se rige por el documento de arquitectura LAN.


## 13. Criterios de aceptación

El núcleo no podrá considerarse listo para implementación funcional hasta que las pruebas de diseño y prototipo cubran como mínimo:

1. Un asiento equilibrado se contabiliza; uno descuadrado se rechaza.
2. Una cuenta agrupadora, inactiva o fuera de vigencia no acepta apuntes.
3. Un asiento contabilizado no puede editarse ni eliminarse.
4. Un reintento de la misma solicitud no duplica comprobantes ni asientos.
5. Un documento origen puede localizar todos sus asientos relacionados.
6. Un asiento manual exige explicación, soporte y permisos definidos.
7. La numeración mantiene su ámbito y conserva anulaciones y huecos justificados.
8. Una operación con fecha de un período cerrado se bloquea o sigue la excepción autorizada.
9. Un reverso total compensa exactamente el asiento original y no se repite.
10. Un reverso parcial no supera importes ni cantidades reversibles.
11. La modificación de una regla conserva los asientos creados con la versión anterior.
12. La importación CSV presenta conflictos y no daña cuentas con movimientos.
13. Los submayores concilian con sus cuentas de control o muestran diferencias rastreables.
14. Los informes permiten llegar desde el saldo hasta el apunte y documento fuente.
15. La precisión decimal y los redondeos producen resultados reproducibles en los adaptadores de persistencia.
16. Dos usuarios concurrentes no pueden contabilizar dos veces el mismo hecho ni asignar numeraciones incompatibles.
17. La pérdida de conexión no hace aparecer como confirmado un asiento no confirmado por el servidor.
18. Una restauración conserva comprobantes, asientos, reglas históricas, auditoría y vínculos de origen.

Los resultados esperados, ejemplos numéricos y reglas concretas deberán ser validados por un especialista contable de la entidad piloto antes de convertir estos criterios en pruebas de aceptación definitivas.


## 14. Referencias normativas y cautelas

Las siguientes referencias orientan el diseño, pero no forman por sí solas un texto consolidado. Antes de codificar reglas deberá comprobarse su vigencia, modificaciones posteriores, sujeto obligado y período de aplicación.

- **Resolución 235/2005 del MFP:** norma base de las Normas Cubanas de Información Financiera. La ficha normativa consultada identifica modificaciones posteriores, entre ellas las Resoluciones 337/2020 y 51/2021. Debe verificarse el texto consolidado aplicable al perfil piloto, especialmente para moneda funcional, registro y presentación. https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2005-1274-o67/
- **Resolución 494/2016 del MFP:** aprueba el Clasificador de Cuentas con Anexo 1 (Nomenclador) y Anexo 2 (Uso y Contenido) para actividad empresarial, unidades presupuestadas de tratamiento especial y sector cooperativo. Autoriza adaptar la codificación de subcuentas de uso obligatorio respecto al cero a la izquierda en sistemas informatizados. https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf
- **Resolución 407/2019 del MFP:** modifica los Anexos 1 y 2 de la Resolución 494/2016; incorpora cuentas y subcuentas, fija análisis por tercero/documento en determinados casos y modifica definiciones metodológicas de la proforma EFE 5920-04. Deroga expresamente la Resolución 371/2019. https://www.cibercuba.com/s/gacetaoficial/resolucion-407-de-2019-de-ministerio-de-finanzas-y-precios
- **Resolución 166/2021 del MFP:** modificó el Anexo 2 de la Resolución 494/2016 en el contenido de las cuentas 865–866 y también el clasificador por objeto del gasto aprobado por la Resolución 497/2016. La Resolución 39/2023 derogó expresamente las Resoluciones 497/2016 y 166/2021 en el contexto del clasificador por objeto del gasto. Como la Resolución 166/2021 contenía modificaciones a dos instrumentos distintos, el efecto jurídico de su derogación sobre la modificación que hizo al Anexo 2 de la Resolución 494/2016 debe aclararse antes de considerar vigente o restituido el texto anterior. https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2021-642-o75/ ; https://www.cibercuba.com/s/gacetaoficial/resolucion-39-de-2023-de-ministerio-de-finanzas-y-precios
- **Resolución 224/2021 del MFP:** modifica la NEC 5 y añade la proforma EFE 5927-00 de pagos a personas naturales y otras formas de gestión. Su aplicabilidad y modificaciones posteriores deben verificarse antes de definir el catálogo de informes. https://www.cibercuba.com/s/gacetaoficial/resolucion-224-de-2021-de-ministerio-de-finanzas-y-precios
- **Resolución 213/2021 del MFP:** contiene indicaciones de seguimiento y control relacionadas con el fortalecimiento de la contabilidad. Su ámbito concreto debe verificarse para cada sujeto. https://www.cibercuba.com/s/gacetaoficial/resolucion-213-de-2021-de-ministerio-de-finanzas-y-precios
- **Resolución 14/2007 del MFP:** establece datos obligatorios para SC-5-01 Mayor, SC-5-02 Submayor, SC-5-03 Análisis de Gastos, SC-5-04 Registro de Operaciones y SC-5-05 Comprobante de Operaciones. El diseño digital debe conservar los datos obligatorios que continúen vigentes y permitir producir registros e informes equivalentes. https://www.cibercuba.com/s/gacetaoficial/resolucion-14-de-2007-de-ministerio-de-finanzas-y-precios
- **Resolución 351/2021 del MFP:** dispone que las MIPYMES apliquen las Normas Cubanas de Información Financiera y utilicen el nomenclador e instrumentos contables aprobados para la actividad empresarial. No se extrapolará su régimen particular a otros sujetos. https://www.cibercuba.com/s/gacetaoficial/resolucion-351-de-2021-de-ministerio-de-finanzas-y-precios

La Resolución 14/2007 aporta campos y controles para los modelos contables, entre ellos identificación de entidad, cuenta/subcuenta, fecha, clave y número de comprobante, explicación, débitos/créditos, análisis, tercero y autorizaciones. El software no tiene que copiar literalmente la interfaz del formulario en papel, pero debe conservar los datos exigibles y producir la evidencia equivalente que resulte aceptada para el sistema informático y el sujeto correspondiente.

La Resolución 494/2016 debe leerse con sus modificaciones: la 407/2019 altera el nomenclador y el uso/contenido de cuentas; además, el estudio ya ha identificado la 166/2021 como modificación de las cuentas 865–866. No se declarará que una plantilla de cuentas está completa hasta revisar todas las modificaciones posteriores y obtener el catálogo consolidado aplicable.

La Resolución 235/2005 tampoco se utilizará como texto inalterado: la Resolución 337/2020 modificó su apartado segundo y aprobó la NEC 8 sobre el proceso de unificación monetaria y cambiaria; la Resolución 51/2021 modificó disposiciones de esa NEC 8. No se interpretará la Resolución 51/2021 como una modificación general de toda la Resolución 235/2005. El tratamiento de moneda, comercio exterior y sujetos bajo la Ley de Inversión Extranjera debe evaluarse por perfil y norma específica.

Antes de fijar plantillas oficiales, cuentas obligatorias, estados financieros, numeraciones y reglas automáticas, se verificará el texto consolidado de las normas, el sujeto económico al que aplican y la documentación interna aprobada por la entidad. Este documento no declara a ContaMovil ++ certificado ni sustituye un dictamen contable o jurídico.




## 15. Monedas, tasas y precisión de los importes

La moneda funcional, la moneda de presentación y la moneda original de una operación son conceptos distintos. El modelo deberá representar explícitamente:

- Moneda funcional de la organización y su vigencia.
- Moneda de presentación de los estados financieros cuando difiera de la funcional.
- Moneda original de cada documento y apunte que proceda.
- Importe original, tasa aplicada, importe convertido y regla de redondeo.
- Fecha efectiva de la operación y fecha de la tasa.
- Tipo de tasa (oficial, autorizada, contractual u otra categoría permitida), fuente y evidencia.
- Diferencias de cambio realizadas y no realizadas, cuando resulten aplicables.
- Política y perfil normativo que determinan el tratamiento.

La tasa no será un número global que el usuario pueda cambiar retroactivamente. Cada contabilización conservará la tasa exacta aplicada y su origen. Una actualización de tasas no recalculará asientos históricos ya contabilizados. Las diferencias posteriores se reconocerán mediante procesos y reglas autorizados.

El motor utilizará aritmética decimal exacta y una política explícita de escala y redondeo por moneda y operación. No se fijará una escala universal de dos decimales: la precisión de almacenamiento y la presentación podrán ser distintas y deberán respetar la moneda, el tipo de dato y la norma aplicable. Los redondeos se realizarán en puntos definidos y documentados (línea, documento, distribución o asiento) para evitar diferencias acumulativas.

En la modalidad inicial cubana, el sistema no supondrá que toda entidad puede operar libremente en cualquier moneda ni que la NEC 8 sea una regla general. La moneda funcional y las operaciones en moneda extranjera se configurarán según el sujeto, las autorizaciones y la normativa vigente. Las conversiones históricas del proceso de ordenamiento monetario no se aplicarán automáticamente a operaciones actuales.

**Pruebas necesarias:** importes con precisión superior a dos decimales, monedas distintas en un mismo documento, tasas con vigencias diferentes, pérdida de precisión en exportación/importación, diferencias por redondeo, reversos con tasa histórica y conciliación entre moneda original y funcional.


## 16. Saldos iniciales, migración y puesta en marcha

El inicio de operaciones del sistema no equivale a crear saldos arbitrarios. La carga inicial deberá ser un proceso controlado y conciliado:

1. Definir fecha de corte y período inicial.
2. Identificar entidad, unidades, cuentas, terceros, documentos abiertos, inventarios y saldos auxiliares.
3. Recibir balances y submayores aprobados por la entidad, con evidencia de origen y responsable.
4. Mapear el nomenclador anterior al plan de cuentas destino, conservando código y descripción originales.
5. Validar que los saldos por cuenta y dimensión coincidan con los auxiliares y documentos pendientes.
6. Registrar diferencias identificadas y resolverlas antes de habilitar la operación ordinaria.
7. Generar comprobante de apertura o carga inicial, con trazabilidad a cada fichero y lote de origen.
8. Bloquear la edición posterior de la carga confirmada; los errores se corregirán mediante ajustes autorizados.
9. Obtener aceptación formal de los responsables de contabilidad y de la entidad piloto.
10. Conservar copia íntegra de la fuente, informe de mapeo, resultados de validación y evidencia de aprobación.

No se mezclarán saldos iniciales de organizaciones jurídicas diferentes ni se supondrá que una reorganización empresarial permite trasladar saldos sin acto y fecha efectiva. Los saldos de UEB, centros de costo y auxiliares se cargarán conforme a su naturaleza y facultades reales.

La migración desde otra aplicación o desde registros manuales no será una simple importación CSV del plan de cuentas. Requiere conciliación de saldos, comprobantes pendientes, terceros, documentos, inventarios, numeraciones y períodos. El sistema conservará la referencia al origen y no declarará que los datos migrados fueron auditados por el mero hecho de superar validaciones técnicas.


## 17. Comprobantes manuales y control de operaciones no integradas

El sistema permitirá comprobantes manuales para hechos que no procedan de un módulo operativo, sin convertirlos en una vía para eludir los controles de los módulos integrados.

Cada comprobante manual exigirá motivo, explicación, fecha efectiva, período, soporte adjunto o referencia documental, cuentas y dimensiones justificadas, usuario creador y autorizaciones configuradas. Podrá requerir preparación, revisión y aprobación por personas distintas. El administrador técnico no adquirirá automáticamente facultades para aprobar o contabilizar.

El sistema distinguirá:
- Asiento manual ordinario.
- Asiento de ajuste.
- Reclasificación.
- Apertura o carga inicial.
- Regularización de cierre.
- Reverso o compensación.
- Asiento generado por importación controlada.

Cada tipo tendrá permisos, numeración, reglas de soporte y tratamiento de período. Se impedirán asientos manuales que alteren cuentas de control de submayores sin justificar y registrar el efecto de conciliación. Las importaciones de asientos deberán superar el mismo motor de validación, aprobación, idempotencia y auditoría que los comprobantes creados en pantalla.


## 18. Correspondencia normativa y presentación de informes

El plan de cuentas y las cuentas de la entidad no se vincularán a estados financieros mediante posiciones fijas incrustadas en el código. Se mantendrá una capa de correspondencia versionada entre cuentas/subcuentas, agrupaciones, líneas de estados financieros y notas explicativas.

La correspondencia incluirá:
- Perfil normativo y tipo de sujeto.
- Informe/proforma y versión.
- Cuenta, rango o condición de selección.
- Signo y tratamiento de presentación.
- Período de vigencia.
- Fuente normativa y responsable de validación.
- Reglas para desglose, compensación y operaciones relacionadas.

Los informes publicados conservarán la versión de correspondencia utilizada y podrán reproducirse para períodos anteriores. Una modificación normativa o de plantilla afectará los períodos que correspondan según su vigencia; no alterará silenciosamente informes históricos cerrados.

Se diferenciarán informes de gestión internos y estados financieros/proformas normativos. Un reporte visualmente parecido a una proforma oficial no se presentará como oficial hasta verificar formato, datos obligatorios, alcance del sujeto y autorización de uso.

**Pruebas necesarias:** una misma cuenta mapeada de forma distinta según perfil normativo, cambio de proforma con fecha efectiva, cuenta nueva sin correspondencia, cuenta desactivada con saldo histórico, notas con desglose obligatorio y reproducción de un informe ya emitido.


## 19. Decisiones que siguen abiertas

- Perfil exacto de la primera entidad piloto y su nomenclador vigente.
- Versiones consolidadas de las normas contables y modelos aplicables a ese perfil.
- Estructura de comprobantes y numeración aprobada por la entidad.
- Política de fechas, períodos, cierres y reaperturas.
- Catálogo inicial de dimensiones y análisis obligatorios.
- Política de monedas, tasas, redondeo y diferencias de cambio.
- Reglas de contabilización de cada flujo operativo y responsables de aprobación.
- Estados financieros y proformas que se exigirán en la primera versión.
- Requisitos documentales, retención y firma/autorización.
- Alcance del registro descentralizado de UEB y su conciliación con la empresa.

El cierre de estas decisiones requiere documentación de la entidad piloto y validación profesional. No bloquea el diseño del dominio común, pero sí la codificación de reglas contables definitivas.



## 20. Contrato entre los dominios operativos y Contabilidad General

La integración contable se realizará mediante una solicitud de contabilización que comunique el hecho económico y sus referencias, no mediante escrituras directas de los módulos sobre el mayor.

### 20.1 Datos mínimos de la solicitud

El contrato conceptual deberá contemplar:

- Identificador único de la solicitud y clave de idempotencia.
- Identificador de la operación económica común.
- Organización jurídica y unidad responsable.
- Dominio, tipo de hecho y versión del contrato.
- Identificador y tipo del documento de origen.
- Fecha efectiva, fecha documental y período propuesto, si el origen lo conoce.
- Moneda, importes exactos, cantidades y datos necesarios para aplicar la regla.
- Tercero, producto, almacén, centro de costo u otras dimensiones cuando correspondan.
- Evidencias y referencias documentales.
- Usuario/servicio iniciador y contexto de autorización.
- Versión esperada de la operación para detectar cambios concurrentes.

La solicitud no debe enviar un asiento ya calculado por el módulo operativo como fuente de verdad. Podrá incluir una propuesta de contabilización o desglose informativo para revisión, pero el motor contable validará y aplicará la regla autorizada. Se exceptúan los comprobantes manuales creados dentro del propio dominio contable, sujetos a sus permisos y controles.

### 20.2 Resultado y estados de comunicación

El contrato distinguirá el estado de transporte del estado contable:

| Resultado | Significado | Acción del dominio solicitante |
|---|---|---|
| Recibida | El servidor registró la solicitud, aún no significa contabilización | Consultar o esperar resultado |
| En validación | Se están verificando regla, período, permisos y datos | No repetir con otra clave |
| Requiere revisión | La regla exige intervención o hay advertencias bloqueantes | Presentar tarea de revisión |
| Rechazada | La solicitud no cumple una regla o restricción | Corregir el origen o solicitar autorización válida |
| Contabilizada | Existe asiento definitivo y referencia persistida | Marcar el efecto contable como confirmado |
| Resultado desconocido | El cliente perdió la respuesta y no sabe si el servidor confirmó | Consultar/reintentar con la misma clave |
| Revertida/compensada | Existe un registro posterior que compensa total o parcialmente | Conservar vínculo con el hecho original |

El cliente nunca interpretará una desconexión, timeout o cierre de pantalla como rechazo ni como confirmación. Consultará el estado usando el mismo identificador idempotente.

### 20.3 Idempotencia, concurrencia y recuperación

La clave de idempotencia tendrá unicidad en el ámbito de la organización y del tipo de operación. El servidor conservará el resultado de la primera ejecución. Una repetición con la misma clave y los mismos datos devolverá el resultado original; una repetición con la misma clave y contenido incompatible se rechazará como conflicto.

El motor comprobará que el documento de origen no haya sido contabilizado previamente, que la versión del hecho no haya cambiado y que las cantidades/importes disponibles sigan siendo válidos. La validación se repetirá en el punto de confirmación para evitar condiciones de carrera.

La confirmación del efecto operativo y el asiento contable deberán tener un límite de consistencia explícito. Si residen bajo una misma autoridad transaccional, se confirmarán dentro de una unidad de trabajo coordinada. Si la implementación exige pasos recuperables, se registrará una operación pendiente con identificadores y compensaciones; nunca se mostrará éxito final mientras falte un efecto obligatorio. La tecnología concreta (transacción local, outbox/inbox u otro mecanismo) queda sujeta a la decisión de arquitectura.

### 20.4 Errores de dominio

Los errores deberán ser identificables y accionables, no mensajes genéricos. Categorías iniciales:

- Organización o unidad no autorizada.
- Documento inexistente, incompleto, cancelado o ya contabilizado.
- Cuenta inexistente, no imputable, inactiva o fuera de vigencia.
- Regla contable inexistente, ambigua o no vigente.
- Período cerrado o no abierto para el tipo de operación.
- Moneda o tasa de conversión no disponible.
- Dimensión obligatoria ausente o incompatible.
- Importe, cantidad o saldo insuficiente.
- Conflicto de versión o concurrencia.
- Usuario sin permiso de acción o alcance.
- Evidencia documental obligatoria ausente.
- Solicitud duplicada con datos diferentes.

Cada respuesta conservará un código estable, el campo o referencia afectada, una explicación breve y la posibilidad de corrección cuando exista. Los mensajes no expondrán detalles internos, secretos ni datos de otras organizaciones.


## 21. Patrones de contabilización que deberán especificarse

No se fijan aquí cuentas ni asientos definitivos. Se establecen familias de patrones que deberán parametrizarse y validarse con el nomenclador, la política contable y el marco normativo del sujeto:

| Patrón | Hecho de origen | Condición que debe resolver la regla |
|---|---|---|
| Reconocimiento de ingreso | Venta o prestación aceptada | Momento de reconocimiento, impuestos, descuentos, moneda y contraparte |
| Reconocimiento de costo/consumo | Salida de inventario o consumo | Método de valoración, costo atribuible y momento de reconocimiento |
| Nacimiento de obligación | Factura/recepción/gasto reconocido | Cuenta por pagar, cuenta transitoria, impuesto y conciliación con recepción |
| Cobro o pago | Movimiento financiero aplicado | Cancelación total/parcial de obligación y tratamiento de anticipos/diferencias |
| Devolución o nota de crédito | Documento compensatorio | Relación con origen, cantidades aceptadas, reembolso o crédito y reversos |
| Ajuste de inventario | Diferencia autorizada de conteo | Causa, valoración, autorización y cuenta de contrapartida |
| Movimiento entre cuentas financieras | Transferencia confirmada | Vincular salida/entrada sin crear ingreso o gasto duplicado |
| Depreciación/amortización | Cálculo periódico aprobado | Política, vida útil, tasa, fecha de inicio, método y vigencia |
| Reclasificación | Cambio justificado de clasificación | Período, motivo, autorización y conservación del saldo anterior |
| Asiento de cierre | Cierre del período/ejercicio | Cuentas afectadas, reglas vigentes y validación de saldos previos |

Para cada patrón se documentarán escenarios ordinarios, parciales, anulados, devueltos, con diferencias, con moneda extranjera, fuera de período y con fallos de conexión. Los ejemplos numéricos se prepararán después de obtener un nomenclador y procedimientos aprobados de la entidad piloto; no se inventarán cuentas ni tratamientos para completar una demostración.


## 22. Puerta de preparación para especificación e implementación

El núcleo podrá pasar de diseño a especificación técnica cuando:

1. La entidad piloto haya identificado el perfil normativo y entregado su nomenclador/procedimientos vigentes.
2. Un especialista haya validado comprobantes, numeración, fechas, períodos, dimensiones y estados.
3. Los flujos prioritarios tengan una matriz origen → hecho económico → regla → asiento → auxiliar → informe.
4. Los contratos de solicitud y resultado estén acordados por los dominios implicados.
5. Se hayan definido las responsabilidades de aprobación y separación de funciones.
6. Los casos de reverso, cierre, reconexión y restauración tengan resultados esperados.
7. La arquitectura de persistencia garantice idempotencia y atomicidad en el límite elegido.
8. Las pruebas contables de referencia tengan cifras esperadas aprobadas por el especialista.

Hasta cumplir estas condiciones se puede avanzar en contratos neutrales y prototipos con datos sintéticos, pero no codificar reglas contables oficiales ni declarar que un asiento automático representa el tratamiento legal de una operación real.



## 23. Matriz normativa preliminar y efectos sobre el diseño

La revisión de fuentes añade precisiones importantes a la sección normativa. La Resolución 235/2005 no debe tratarse como un texto aislado e inalterado: constituye la base de las Normas Cubanas de Información Financiera, pero ha recibido modificaciones y normas complementarias. El sistema deberá mantener un registro de normas por versión, fecha de publicación, vigencia, ámbito subjetivo, materia regulada, modificaciones, derogaciones y evidencia consultada.

| Referencia | Alcance identificado en las fuentes consultadas | Consecuencia de diseño | Estado de verificación |
|---|---|---|---|
| Resolución 235/2005 MFP | Base de las Normas Cubanas de Información Financiera | Perfiles normativos versionados; no codificar una norma general como única regla | Texto base localizado; modificaciones deben consolidarse |
| Resolución 494/2016 MFP | Clasificador de cuentas para actividad empresarial, unidades presupuestadas con tratamiento especial y sector cooperativo | Plantilla versionada por ámbito; conservar uso y contenido de cuentas | Texto y anexos localizados |
| Resolución 407/2019 MFP | Modifica el marco del clasificador 494/2016 y aspectos de proformas | No distribuir el catálogo 494 como si estuviera intacto; incorporar modificaciones verificadas | Texto localizado; revisar cadena de cambios posteriores |
| Resolución 14/2007 MFP | Datos obligatorios para modelos SC-5-01 a SC-5-05; la norma indica uso obligatorio para las entidades dentro de su alcance | La interfaz digital debe conservar los datos obligatorios del Mayor, Submayor, Análisis de Gastos, Registro de Operaciones y Comprobante de Operaciones | Texto y campos localizados; confirmar vigencia y adecuaciones posteriores |
| Resolución 100/2018 MFP | Renovación del Comité de Normas Cubanas de Contabilidad y modificación del apartado sexto de la Resolución 235 | Las interpretaciones/procedimientos contables tienen carácter de documentos técnicos según la redacción modificada; registrar también documentos técnicos aplicables | Texto localizado; no constituye por sí misma una regla de contabilización |
| Resolución 337/2020 MFP | Modifica la Resolución 235, incluyendo disposiciones de moneda de registro/presentación y sustituye normas sobre moneda extranjera | Modelo monetario configurable por perfil; separar moneda funcional, de registro y de presentación cuando corresponda | Texto localizado en Gaceta 2020; alcance específico pendiente de análisis completo |
| Resolución 351/2021 MFP | Dispone que las MIPYMES apliquen las NCIF y establece elementos específicos para ese sujeto | Perfil MIPYME separado; no extrapolar sus excepciones ni cuentas a empresa estatal | Texto localizado; alcance subjetivo claro |
| Resolución 373/2025 MFP | Modificación 1 de NEC 17 para operaciones con moneda extranjera resultantes del mercado cambiario; aplicación limitada a sujetos/segmentos definidos | Regla especializada con condición de elegibilidad, segmento y vigencia; no aplicar universalmente a todas las transacciones en divisas | Publicación 2026 localizada; revisar anexos y condiciones por entidad |

### 23.1 Datos mínimos derivados de los modelos de control

La revisión del texto íntegro disponible de la Resolución 14/2007 permite precisar que los modelos SC-5-01 a SC-5-05 especifican datos de uso obligatorio y describen objetivos distintos. El diseño digital deberá mapearlos sin asumir que todos son simples pantallas o que una interfaz sustituye automáticamente las formalidades exigidas:

- **Mayor (SC-5-01):** entidad, cuenta control, fecha, clave y número del comprobante, explicación, débitos, créditos, diferencia, autorización del folio/cuenta y número consecutivo de folio.
- **Submayor (SC-5-02):** entidad, cuenta, subcuenta, análisis, deudor/acreedor e identificador cuando proceda, fecha, documento, explicación, débitos, créditos, diferencia, autorización, fecha de habilitación y hoja consecutiva.
- **Análisis de Gastos (SC-5-03):** entidad, centro de costo o área, fecha, comprobante, cuenta/subcuenta y códigos e importes de cada elemento/análisis.
- **Registro de Operaciones (SC-5-04):** entidad, hoja consecutiva, autorización, fecha e identificación de cada documento, columnas Debe/Haber, cuenta/subcuenta, elemento de gasto u otro análisis e importe.
- **Comprobante de Operaciones (SC-5-05):** entidad, cuentas/subcuentas/análisis, folios de Mayor/Submayor, importes, origen preciso de las operaciones, confeccionador, aprobador y responsables de anotación, fecha de emisión, número consecutivo y hojas asociadas.

Los modelos SC-5-02 y SC-5-03 tienen como objetivo el análisis y cuadre con las cuentas control; el SC-5-04 registra operaciones homogéneas; el SC-5-05 resume registros y también respalda operaciones que no se incluyen en registros específicos. Estas funciones deberán reflejarse en reportes y trazabilidad, aunque la aplicación utilice un registro digital integrado.

La resolución indica que los modelos son de uso obligatorio dentro de su alcance. Antes de definir qué firma, autorización, folio o habilitación digital es admisible, se comprobará la normativa vigente de control interno, la documentación de la entidad y los requisitos de certificación. No se presume que una marca visual, un usuario conectado o un log técnico sustituyan por sí solos una firma, cuño o autorización formal.

### 23.2 Tratamiento monetario

El núcleo no asumirá que todas las entidades utilizan siempre una única moneda funcional o de registro. La Resolución 235 y sus modificaciones contienen reglas de moneda de presentación y registro; además existen normas específicas para determinados segmentos y operaciones. Cada perfil deberá declarar las monedas autorizadas y las normas aplicables.

El modelo deberá distinguir, cuando corresponda:

- Moneda de la operación/documento.
- Moneda funcional de la entidad.
- Moneda de registro contable.
- Moneda de presentación de estados financieros.
- Tasa aplicada, fecha de tasa, fuente y tipo de cambio.
- Importe original, importe convertido y diferencia reconocida.

No se incorporará una tasa fija ni una conversión automática genérica. La selección de tasa, reconocimiento de diferencias y reexpresión dependen de la norma y autorización aplicables a la operación y a la entidad. Los importes originales y convertidos se conservarán con precisión exacta y trazabilidad.

### 23.3 Registro de normas y reglas

Cada regla contable deberá poder enlazarse a una o varias referencias normativas, a una política interna aprobada o a una decisión profesional documentada. El registro de normas almacenará identificador, organismo, número/año, publicación, fecha de vigencia, alcance, anexos, modificaciones, derogaciones, documento fuente y fecha de revisión.

Una norma nueva no cambiará por sí sola los asientos históricos. Su incorporación requerirá análisis de impacto, determinación de entidades afectadas, fecha de aplicación, reglas nuevas, migraciones si proceden, pruebas de regresión y aprobación responsable.

Las fuentes de esta matriz son copias o transcripciones de publicaciones de Gaceta Oficial y repositorios que reproducen dichas publicaciones. Se priorizará la Gaceta Oficial y documentación del organismo emisor para la consolidación jurídica final. Las referencias localizadas incluyen la Resolución 235/2005, la Gaceta Extraordinaria 39/2016 con la Resolución 494/2016, la Resolución 407/2019, la Resolución 14/2007, la Resolución 100/2018, la modificación monetaria de 2020, la Resolución 351/2021 y la Resolución 373/2025. Su inclusión no certifica vigencia integral ni sustituye revisión jurídica.




### 23.4 Resolución 268/2018 MFP: Procedimiento de Control Interno No. 4

La Resolución 268/2018 aprueba el PCI No. 4, integrado al Manual de Normas de Control Interno. Su alcance declarado incluye entidades de actividad presupuestada y no presupuestada, incluidas cooperativas agropecuarias y no agropecuarias radicadas en el territorio nacional. Dispone que cada entidad diseñe sus propios procedimientos de control interno en correspondencia con el procedimiento aprobado.

El PCI No. 4 contiene controles por subsistema: efectivo en caja y banco, cuentas por cobrar, inventarios, activos fijos, cuentas por pagar, nóminas y Contabilidad General. Entre los requisitos transversales identificados figuran documentos primarios confiables y autorizados, actualización oportuna, uso correcto de cuentas, funciones con contrapartida, credenciales individuales, acceso por módulos, certificación del sistema según disposiciones vigentes, exportación estadística, restricción de acceso directo a bases de datos y emisión de balance de comprobación y proformas al cierre.

Consecuencias para el diseño:

- La segregación de funciones deberá poder configurarse y comprobarse; no bastará con una lista genérica de roles.
- La custodia de caja, la autorización, la contabilización y la revisión de arqueos serán responsabilidades diferenciables.
- El sistema soportará arqueos sorpresivos, conciliaciones de caja/bancos, control de documentos, vencimientos, expedientes y saldos auxiliares.
- Los usuarios funcionales operarán por la aplicación; no se les entregarán credenciales ni acceso directo a la base de datos.
- Se deberán conservar evidencias de cierre, balance de comprobación, proformas, salvas y revisiones.
- El requisito de exportar a SIGELITE requiere confirmar con la ONEI y la entidad piloto el formato y mecanismo vigente; no se codificará una integración basada en un formato histórico no verificado.

El detalle de los controles y su correspondencia con capacidades del producto se desarrolla en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). La norma exige que la entidad diseñe sus procedimientos propios: la aplicación debe permitir configurarlos y evidenciarlos, no imponer un único procedimiento operativo a todos los sujetos.


## 24. Hallazgos normativos concretos para el diseño de datos

La revisión de los textos publicados permite precisar requisitos de configuración, sin convertirlos todavía en reglas contables completas.

### 24.1 Resolución 494/2016 y modificación 407/2019

- La Resolución 494/2016 aprueba tanto el nomenclador como el uso y contenido de las cuentas, e integra el clasificador en la Sección IV del Manual de Normas Cubanas de Información Financiera.
- Su apartado sexto autoriza a los sistemas contables financieros soportados en tecnologías de la información a adecuar la codificación de subcuentas respecto al uso del cero a la izquierda. El sistema deberá conservar el código oficial y permitir una representación normalizada o presentación configurable sin perder equivalencia ni crear duplicados.
- El anexo define período contable como cierre mensual y ejercicio contable/económico como cierre anual. Esto refuerza la necesidad de distinguir períodos mensuales y ejercicio anual, sin asumir que todas las entidades tienen idéntica configuración excepcional.
- El anexo indica que las exigencias de revelación contenidas en las Normas Cubanas de Contabilidad prevalecen sobre el uso y contenido descritos para cada cuenta. El motor no puede tratar el texto del nomenclador como regla absoluta desconectada de la norma específica aplicable.
- La Resolución 407/2019 modifica el nomenclador aprobado por la 494/2016 e incorpora cuentas/subcuentas relacionadas, entre otras, con cuentas por cobrar con sentencia firme y cuentas por pagar en litigio, en proceso judicial o con sentencia firme. Una plantilla de cuentas debe tener versión, fecha de vigencia y procedencia normativa.

Consecuencia de diseño: las cuentas tendrán un identificador interno estable distinto del código visible. Las versiones del nomenclador relacionarán código, nombre, naturaleza, uso, vigencia y norma de procedencia. La migración de códigos preservará identidad histórica y correspondencia entre versiones.

### 24.2 Resolución 14/2007 y modelos contables

La Resolución 14/2007 enumera los modelos SC-5-01 Mayor, SC-5-02 Submayor, SC-5-03 Análisis de Gastos, SC-5-04 Registro de Operaciones y SC-5-05 Comprobante de Operaciones, y establece datos obligatorios para su diseño. Entre los campos visibles en el texto consultado aparecen identificación y código de entidad, cuenta/subcuenta, fechas, referencias de documentos, débitos, créditos, elementos de gasto y responsables según modelo.

La norma menciona sistemas manuales, mecanizados o computarizados. El diseño digital deberá poder representar y emitir la información obligatoria que resulte vigente, sin asumir que la interfaz deba copiar el formulario físico. La vigencia actual de esta resolución y su relación con normas posteriores de control interno deberán comprobarse antes de declararla requisito definitivo.

### 24.3 Resolución 235/2005 y modificaciones

La Resolución 235/2005 constituye una norma base de las Normas Cubanas de Información Financiera, pero la ficha normativa consultada registra numerosas modificaciones posteriores, incluyendo la Resolución 337/2020 y otras. No se debe implementar la resolución original aislada como si fuera el texto consolidado vigente.

La arquitectura normativa mantendrá un registro de disposiciones con organismo, número/año, publicación, ámbito subjetivo, normas modificadas/derogadas, fecha de vigencia, documentos fuente y estado de revisión. La plantilla de reglas contables solo podrá marcarse como vigente después de revisar el conjunto de modificaciones aplicables.

### 24.4 Registro de evidencia normativa

Cada plantilla de nomenclador, regla, proforma o informe normativo enlazará con una ficha de evidencia que incluya:

- Norma y disposición concreta que la respalda.
- Publicación oficial y copia documental conservada.
- Artículo, apartado, anexo o página aplicable.
- Sujetos y operaciones a los que alcanza.
- Fecha de entrada en vigor y período de aplicación.
- Modificaciones, derogaciones y disposiciones transitorias identificadas.
- Fecha y responsable de la última revisión.
- Estado: pendiente, revisada, validada por especialista o sustituida.

No será suficiente una ficha de buscador, resumen automatizado o reproducción no oficial para declarar una regla jurídicamente validada. La fuente primaria y el dictamen profesional deberán conservarse en el expediente de diseño.


## 25. Consecuencias para el modelo de cuentas y los informes

A partir de estos hallazgos, se añaden los siguientes requisitos:

1. El código de cuenta no será la clave primaria ni la identidad permanente de una cuenta.
2. Se conservarán códigos con ceros iniciales y su representación normalizada sin pérdida de equivalencia.
3. Las plantillas del nomenclador serán versionadas y aplicables por sujeto, perfil y período.
4. Las modificaciones normativas no cambiarán los asientos históricos ni la lectura de estados ya emitidos.
5. El catálogo permitirá subcuentas de uso obligatorio y restricciones por sujeto u operación.
6. Los informes y proformas se versionarán por norma, perfil y período, manteniendo el mapeo desde las cuentas utilizadas.
7. Las reglas podrán expresar que una norma específica prevalece sobre el uso general de una cuenta.
8. La evidencia normativa y la validación profesional formarán parte del control de cambios de las plantillas.

Estos requisitos no autorizan a cargar automáticamente el nomenclador completo en el producto. Primero debe obtenerse y verificarse el conjunto normativo consolidado que corresponda a la entidad piloto.



## 26. Registro normativo: estado de verificación

La revisión documental más reciente confirma que no debe tratarse ninguna de las normas base como texto aislado e inmutable. La aplicación deberá trabajar con un perfil normativo fechado y con las modificaciones aplicables al sujeto económico.

| Norma | Hallazgo documental | Tratamiento de diseño |
|---|---|---|
| Resolución 235/2005 MFP | Establece las Normas Cubanas de Información Financiera como base del registro. El registro normativo consultado la relaciona con varias modificaciones posteriores, entre ellas las Resoluciones 214/2011, 358/2013, 1100/2015 y 337/2020. | Referencia marco; no usar el texto original de 2005 como versión consolidada. Obtener manual y normas vigentes del perfil piloto. |
| Resolución 494/2016 MFP | Aprueba el clasificador de cuentas empresarial y cooperativo, con anexos de nomenclador y uso/contenido. | Base histórica del clasificador para esos sujetos; cargar solo una plantilla validada y versionada. |
| Resolución 371/2019 MFP | Modificó las Resoluciones 494 y 498, pero la Resolución 407/2019 la derogó por errores detectados en cuentas por cobrar con sentencia firme. | No tratar la 371 como modificación vigente independiente. |
| Resolución 407/2019 MFP | Modifica anexos 1 y 2 de la Resolución 494 y definiciones metodológicas de la proforma EFE 5920-04 de la Resolución 498; deroga expresamente la Resolución 371/2019. | Incorporar al expediente de consolidación normativa del clasificador y de los estados financieros. |
| Resolución 166/2021 MFP y Resolución 39/2023 MFP | La 166/2021 modificó el Anexo 2 de la 494/2016 (cuentas 865–866) y el clasificador por objeto del gasto de la 497/2016. La 39/2023 derogó expresamente la 166/2021 al sustituir el clasificador por objeto del gasto. | No asumir sin dictamen si la derogación elimina también la modificación que la 166 introdujo en la 494; mantener ambas versiones documentadas y bloquear la plantilla 865–866 hasta aclarar el efecto jurídico. |
| Resolución 498/2016 MFP | Aprueba proformas de estados financieros empresariales y su metodología; fue modificada por la Resolución 407/2019 y otras disposiciones que deben verificarse. | Mantener por separado el perfil de presentación financiera y el plan de cuentas; confirmar versión aplicable al piloto. |
| Resolución 14/2007 MFP | Establece datos obligatorios para modelos SC-5-01 Mayor, SC-5-02 Submayor, SC-5-03 Análisis de Gastos, SC-5-04 Registro de Operaciones y SC-5-05 Comprobante de Operaciones. La fuente consultada describe su alcance como obligatorio para entidades en el territorio nacional. | Usar como lista de comprobación de campos y trazabilidad; verificar vigencia, modificaciones y adecuación a la entidad antes de generar modelos oficiales. |

### 26.1 Consecuencias para el diseño del catálogo

La carga inicial del plan de cuentas no será una copia manual de una resolución ni un conjunto fijo compilado dentro de la aplicación. Se preparará como paquete normativo versionado que contendrá:

- Sujeto y perfil al que se aplica.
- Jurisdicción y autoridad emisora.
- Norma base, anexos y modificaciones incorporadas.
- Fecha de publicación, fecha de entrada en vigor y período de aplicación.
- Identificador y huella del documento fuente.
- Cuentas, subcuentas, uso/contenido y restricciones.
- Correspondencias con proformas e informes cuando proceda.
- Estado de validación y responsable que aprobó el paquete.

Una actualización normativa generará una nueva versión del paquete. No alterará cuentas, asientos ni reportes históricos ya emitidos; definirá su fecha de aplicación y el procedimiento de transición.

### 26.2 Consecuencias para comprobantes y registros

Los datos obligatorios identificados en los modelos SC-5 se convertirán en requisitos trazables del modelo digital, sin presuponer que la interfaz tenga que reproducir visualmente formularios de papel. Se mantendrán, como mínimo, la identificación de entidad y cuenta, fechas, clave/número de comprobante, explicación, importes Debe/Haber, referencias, autorizaciones y folios o identificadores equivalentes cuando resulten exigibles.

El sistema deberá permitir emitir o exportar la información en los formatos que la entidad y la autoridad requieran. La validez de un comprobante digital, la firma y la conservación documental se tratarán en el diseño de gestión documental y en la revisión jurídica; no se inferirán solo de que la información esté almacenada en una base de datos.

### 26.3 Fuentes y límites de la verificación

La revisión se apoyó en las publicaciones y textos de las Gacetas Oficiales consultadas y en fichas de normas que enlazan a las ediciones correspondientes. La identificación de modificaciones no equivale a una certificación de vigencia consolidada. Antes de convertir estas referencias en reglas de producto se obtendrán los textos oficiales completos, anexos legibles y las disposiciones posteriores que afecten al sujeto concreto.

Referencias localizadas:
- Gaceta Oficial No. 39 Extraordinaria de 2016, Resolución 494/2016: https://www.directoriocubano.com/servicios/gaceta-oficial/2016/extraordinaria/39/
- Resolución 407/2019, Gaceta Oficial No. 78 Ordinaria: https://www.cibercuba.com/s/gacetaoficial/resolucion-407-de-2019-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial No. 75 Ordinaria de 2021, Resolución 166/2021: https://www.directoriocubano.com/servicios/gaceta-oficial/2021/ordinaria/75/
- Resolución 235/2005 y relaciones de modificaciones: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2005-1274-o67/
- Resolución 14/2007, modelos SC-5: https://www.cibercuba.com/s/gacetaoficial/resolucion-14-de-2007-de-ministerio-de-finanzas-y-precios




## 27. Modelo lógico de datos contables y restricciones

Este modelo define entidades y relaciones conceptuales, sin imponer todavía tablas, ORM ni motor de base de datos. Los identificadores serán estables y no dependerán de códigos visibles ni de la numeración impresa.

### 27.1 Entidades y relaciones

- AccountingEntity representa la persona jurídica que posee los libros.
- AccountingUnit identifica una unidad contable reconocida en el alcance y facultades documentadas de la organización.
- OrgUnit representa una unidad organizativa, como una UEB, que puede no tener personalidad jurídica ni facultad de emitir estados financieros.
- AccountingPeriod pertenece a una AccountingEntity y tiene fechas, estado, política de cierre y responsables.
- ChartOfAccounts pertenece a una AccountingEntity o perfil normativo permitido y contiene versiones de cuentas.
- Account pertenece a una versión de plan de cuentas; conserva código, jerarquía, naturaleza, imputabilidad, vigencia y requisitos analíticos.
- JournalVoucher es el comprobante cabecera, con tipo, numeración, fecha, período, concepto, origen, soporte y flujo de autorización.
- JournalEntry es la unidad contable equilibrada asociada al comprobante.
- JournalLine es el apunte individual, con cuenta, lado, importe exacto, moneda, dimensiones y referencias auxiliares.
- PostingRule y PostingRuleVersion definen la regla y sus versiones inmutables.
- PostingRequest registra la solicitud de un dominio, su clave idempotente, payload/versionado, estado y resultado.
- SourceReference identifica el documento y operación del dominio propietario.
- ReversalLink enlaza un asiento original con su reverso total/parcial o ajuste.
- AccountingDimension y DimensionValue representan dimensiones analíticas configurables.
- AuditEvent conserva acciones y cambios de estado/configuración.
- NormativeReference registra la fuente, vigencia, alcance y relaciones de modificación/derogación.

### 27.2 Relaciones cardinales principales

1. Una organización contable tiene muchos períodos y uno o varios planes de cuentas versionados.
2. Un comprobante pertenece a una sola organización y período, y puede contener uno o varios asientos relacionados.
3. Cada asiento contabilizado pertenece a una sola organización y período y contiene al menos dos apuntes.
4. Cada apunte pertenece a una cuenta imputable válida para la fecha y organización del asiento.
5. Una solicitud de contabilización puede producir cero o más comprobantes según el patrón aprobado, pero una clave idempotente solo puede tener un resultado definitivo.
6. Una solicitud mantiene una o más referencias al origen; cada asiento generado debe poder rastrearse hasta la solicitud y el documento fuente.
7. Una regla tiene versiones independientes; el asiento conserva la versión aplicada.
8. Un reverso o ajuste enlaza al asiento original sin reemplazarlo.
9. Las dimensiones se aplican por reglas de cuenta y tipo de operación; no se convierten automáticamente en subcuentas.
10. Los eventos de auditoría se vinculan al objeto afectado y al actor, sin depender de que el objeto siga editable.

### 27.3 Restricciones de integridad

- La suma exacta de Debe y Haber de cada asiento debe ser igual antes de contabilizar.
- No se aceptan líneas con importe nulo, negativo o cero salvo que una norma/proceso específico defina explícitamente el tratamiento; la representación de lado y signo debe ser inequívoca.
- Un asiento contabilizado y sus líneas son inmutables.
- La organización propietaria, el período, la moneda de registro y la versión de regla se fijan al contabilizar.
- No se cambia la cuenta de una línea histórica al renombrar o reorganizar el nomenclador.
- Los códigos visibles pueden cambiar mediante una operación controlada, pero los identificadores internos y la historia de vigencias permanecen.
- Un comprobante anulado conserva número, motivo, actor y fecha; no se reutiliza su número sin base normativa/procedimental explícita.
- No se elimina una cuenta con movimientos; se desactiva, bloquea o relaciona con su sucesora mediante un proceso auditado.
- Los apuntes no se borran en cascada al eliminar o archivar documentos operativos; la relación de origen se conserva como referencia histórica.
- Las reglas aplicadas y tasas utilizadas quedan congeladas en el asiento para permitir reproducir el resultado.

### 27.4 Exactitud numérica

Importes y tasas se almacenarán en tipos decimales exactos con precisión y escala definidas por política y moneda. No se fija todavía una escala universal: el perfil normativo deberá definirla y documentarla. Los cálculos intermedios conservarán precisión suficiente y el redondeo se aplicará en el punto establecido por la norma/regla, registrando método, escala y resultado. Los adaptadores SQLite y PostgreSQL deberán superar el mismo conjunto de pruebas de equivalencia.


## 28. Dimensiones analíticas, terceros y auxiliares

El núcleo separará el código de cuenta de las dimensiones que explican quién, dónde, para qué y sobre qué documento se produjo el movimiento.

Dimensiones candidatas, activables por entidad y regla:

- Tercero: cliente, proveedor, trabajador, organismo u otra contraparte.
- Documento: factura, contrato, recibo, liquidación, comprobante u otro origen.
- Centro de costo/área: unidad de análisis del gasto o costo.
- Unidad organizativa y unidad contable: con relación jurídica y vigencia.
- Almacén, producto, lote y ubicación: cuando el hecho provenga de inventario.
- Proyecto, actividad, proceso o elemento de gasto: cuando la norma y política lo requieran.
- Moneda y segmento cambiario: cuando sea pertinente para el tratamiento de la operación.
- Fuente de financiamiento u otra clasificación sectorial: solo en perfiles que la requieran.

No se exigirá a todas las cuentas todas las dimensiones. La matriz de requisitos analíticos se definirá por cuenta, tipo de operación y perfil. Las dimensiones no reemplazan subcuentas oficiales cuando el nomenclador exige una estructura específica; tampoco se crearán cuentas nuevas para cada cliente, factura o almacén si el análisis auxiliar satisface el requisito.

Los auxiliares serán dueños de sus saldos operativos detallados. El mayor contendrá los apuntes contables agregados o detallados conforme a la política aprobada, pero siempre con referencias que permitan conciliar. Las cuentas de control deberán tener reglas explícitas de conciliación y no admitir ajustes manuales que oculten diferencias de auxiliares.


## 29. Matriz de trazabilidad y pruebas por flujo

Antes de implementar contabilizaciones automáticas, cada flujo deberá tener una ficha revisada por dominio operativo y especialista contable:

| Campo | Contenido requerido |
|---|---|
| Identificador del flujo | Código estable y versión |
| Dominio propietario | Ventas, Inventario, Tesorería, CxC, CxP u otro |
| Hecho económico | Qué ocurrió realmente y cuándo |
| Documento fuente | Tipo, estado y datos obligatorios |
| Condición de reconocimiento | Cuándo procede registrar y cuándo no |
| Regla normativa/política | Fuente, alcance, vigencia y aprobador |
| Cuentas y dimensiones | Cuentas imputables, análisis y restricciones |
| Cálculo | Base, moneda, tasa, precisión y redondeo |
| Resultado | Comprobante, asiento, auxiliar y referencias |
| Reversos | Devolución, cancelación, ajuste y compensación |
| Período | Fecha efectiva, imputación y tratamiento de cierre |
| Autorizaciones | Preparación, revisión, aprobación y contabilización |
| Fallos | Duplicidad, falta de datos, desconexión, conflicto y recuperación |
| Pruebas | Casos normales, límite, negativos y resultado esperado |

La matriz inicial deberá cubrir al menos: apertura de saldos, asiento manual, ventas a crédito y al contado, cobros parciales/totales, anticipos, devoluciones, recepción de bienes, consumo/salida de inventario, cuentas por pagar, pagos parciales/totales, transferencias financieras, ajustes autorizados, depreciación, reclasificación y cierre. No se definirá un asiento de ejemplo como oficial hasta recibir el catálogo y procedimientos de la entidad piloto.

Cada prueba deberá demostrar la cadena completa desde el documento origen hasta el apunte, su impacto en el auxiliar, el mayor y el informe, y la conducta del sistema ante repetición, cancelación, reverso, período cerrado y pérdida de conexión.


## 30. Revisión de preparación del núcleo

El diseño funcional cuenta ahora con: principios de integridad, entidades y relaciones, contratos entre dominios, ciclo de contabilización, reglas versionadas, controles de períodos, correcciones, conciliación, requisitos normativos preliminares y criterios de aceptación. La siguiente etapa documental será convertir este diseño en especificaciones por flujo y en una matriz de decisiones de arquitectura/persistencia, usando datos sintéticos.

La implementación de reglas contables queda bloqueada hasta que se disponga de catálogo y procedimientos aprobados de una entidad piloto y de validación profesional. Esta condición no detiene el trabajo sobre contratos, integridad, persistencia neutral, pruebas técnicas ni mecanismos de trazabilidad.



## 31. Matriz preliminar de integración por dominio

Esta matriz identifica qué dominio origina el hecho, qué debe conservar y qué información entrega al núcleo contable. No prescribe asientos, cuentas ni el momento normativo definitivo: estos dependen del reconocimiento aplicable, la documentación y las políticas aprobadas.

| Dominio propietario | Hecho/operación | Información que conserva el dominio | Validaciones antes de solicitar contabilización | Relación contable esperada |
|---|---|---|---|---|
| Ventas | Venta o servicio aceptado | Documento, líneas, cliente, precios, descuentos, impuestos y evidencia de entrega/aceptación | Estado válido, cliente, fecha, cantidades, política de reconocimiento | Ingreso y, si corresponde, cuenta por cobrar; vínculo al documento |
| Ventas | Devolución, descuento posterior o nota de crédito | Documento compensatorio y referencia al original | Cantidades/importes pendientes, autorización, período y relación con venta | Efecto compensatorio o ajuste trazable; no editar la venta original |
| Inventario | Salida por venta o consumo | Movimiento, almacén, artículo, cantidad, costo y documento fuente | Existencia, reserva, valoración, autorización y destino | Reconocimiento del costo/consumo según método y política aplicables |
| Inventario | Transferencia interna | Salida y entrada enlazadas, ubicaciones, cantidad y valoración | Mismo propietario, almacenes habilitados, recepción confirmada | Puede ser solo movimiento auxiliar; no crear ingreso/gasto automáticamente |
| Inventario | Ajuste de conteo, merma o pérdida | Conteo, diferencia, causa, responsable y aprobación | Recuento, evidencia, límites, autorización y valoración | Ajuste contable según causa y política, con trazabilidad |
| Recepción/abastecimiento | Recepción aceptada | Orden/solicitud, proveedor, recepción, cantidades, calidad y documento de entrega | Recepción real, tolerancias, titularidad y precio/valoración | Reconocimiento de inventario o tránsito y posible obligación/recepción pendiente, según norma |
| Cuentas por pagar | Factura u obligación reconocida | Factura, proveedor, vencimiento, impuestos, conciliación con recepción | Documento válido, no duplicado, coincidencia y período | Reconocimiento de obligación y sus componentes conforme política |
| Cuentas por pagar | Nota de débito/crédito, disputa o cancelación | Documento del proveedor, motivo y relación con obligación | Estado de obligación, autorización, importes y documentos | Ajuste/reclasificación o reverso relacionado |
| Cuentas por cobrar | Derecho de cobro reconocido | Cliente, factura, vencimiento, vencimientos parciales y estado | Documento fuente, cliente, no duplicidad y condiciones | Submayor de cliente conciliable con cuenta de control |
| Cuentas por cobrar | Cobro, compensación o incobrabilidad | Recibo, referencia bancaria/caja, aplicación y autorización | Importe recibido, asignación, saldo pendiente y evidencia | Aplicación parcial/total; anticipos o diferencias según regla |
| Caja y bancos | Cobro/pago confirmado | Movimiento financiero, cuenta, fecha valor, contraparte y comprobante | Confirmación, conciliación, autorización y prevención de duplicados | Movimiento financiero y aplicación a submayor; no duplicar ingreso/gasto |
| Caja y bancos | Transferencia entre cuentas propias | Débito y crédito enlazados | Titularidad, ambas confirmaciones, moneda y comisiones | Traspaso de fondos; comisiones/diferencias se tratan separadamente |
| Contabilidad General | Asiento manual autorizado | Justificante, concepto, cuentas, dimensiones y aprobaciones | Permiso, período, equilibrio, soporte y separación de funciones | Asiento manual identificado, revisado y auditable |
| Activos fijos (ampliación) | Alta, baja, transferencia, depreciación | Expediente, costo, vida útil, ubicación, aprobación y método | Política vigente, fecha de disponibilidad, soporte y autorización | Registro del activo y movimientos/depreciación conforme reglas aprobadas |
| Nóminas (ampliación) | Nómina aprobada y pago | Período, trabajadores, conceptos, retenciones y aprobación | Cierre de nómina, permisos, integridad y confidencialidad | Resumen contable y obligaciones, sin exponer datos personales innecesarios en el mayor |

### 31.1 Reglas de frontera

- Un documento puede generar más de un efecto contable, en fechas o momentos diferentes, siempre que los vínculos sean explícitos.
- El reconocimiento de ingreso no se presumirá idéntico a la emisión de una factura; dependerá del hecho y la norma aplicable.
- La recepción física no se confundirá automáticamente con el reconocimiento de una factura de proveedor ni con el pago.
- Un cobro no equivale por sí solo a ingreso, y un pago no equivale por sí solo a gasto.
- Una transferencia interna de inventario o de fondos no se tratará como venta, ingreso o gasto si no existe un hecho económico que lo justifique.
- Los movimientos auxiliares y contables se vincularán por referencias estables; la contabilización nunca reemplazará el historial operativo.
- Los módulos no crearán asientos manuales paralelos para compensar la falta de una regla: el caso quedará pendiente, rechazado o enviado a revisión según su estado.

### 31.2 Matriz de pruebas de extremo a extremo

Cada flujo prioritario deberá probar al menos: operación completa; parcial; documento duplicado; cancelación antes de contabilizar; reverso después de contabilizar; período cerrado; cambio de regla entre fechas; cambio de permisos; solicitud repetida; pérdida de respuesta; reconexión; restauración de respaldo; y conciliación entre auxiliar y mayor.

Los escenarios de concurrencia incluirán dos usuarios intentando contabilizar el mismo documento, dos operaciones consumiendo el mismo saldo o existencia, cambios simultáneos de período/regla y un cierre que coincide con solicitudes pendientes. El resultado esperado lo definirá la política de negocio y la autoridad transaccional, nunca el orden de llegada del cliente.


## 32. Orden recomendado para especificar los flujos

La especificación detallada se realizará en este orden, atendiendo dependencias y riesgo:

1. Plan de cuentas, períodos, comprobante manual, asiento, mayor y balance de comprobación.
2. Cuentas por cobrar + ventas + cobros, como ciclo de derecho de cobro y liquidación.
3. Cuentas por pagar + recepción/abastecimiento + pagos, como ciclo de obligación y liquidación.
4. Inventario y valoración, incluyendo movimientos internos, consumo, ajustes y costo asociado a ventas.
5. Caja y bancos, conciliación y transferencias.
6. Cierre contable mensual, conciliaciones, ajustes y reapertura controlada.
7. Informes y estados financieros aplicables al perfil normativo del piloto.
8. Flujos de activos fijos, nóminas y demás ampliaciones cuando se apruebe su alcance.

Este orden es una recomendación de trabajo para reducir dependencias, no una aprobación para incorporar todos esos dominios en la primera entrega. Cada flujo requerirá su propia matriz de requisitos, decisiones pendientes, permisos, estados, efectos, reversos y pruebas antes de implementarse.



## 33. Matriz de integración contable por flujo operativo

Esta matriz traduce las operaciones descritas en el Plan Maestro a contratos de contabilización. No prescribe números de cuentas ni tratamientos definitivos; identifica qué hecho debe existir, qué debe validar el motor y qué conciliación debe poder demostrarse.

| Dominio propietario | Hecho que puede solicitar contabilización | Datos de origen imprescindibles | Validaciones del núcleo | Resultado/relación contable |
|---|---|---|---|---|
| Ventas | Venta/factura emitida y reconocible | Factura, cliente, líneas, cantidades, descuentos, impuestos, moneda, entrega y fecha efectiva | Documento válido, regla vigente, período abierto, impuestos configurados, entrega/condición de reconocimiento | Asiento de ingreso e impuestos; derecho de cobro o liquidación inmediata según el hecho real |
| Inventario + Ventas | Salida de productos vendida | Movimiento de salida, almacén, artículos, cantidades, costo y método de valoración | Existencia disponible, costo determinable, movimiento no duplicado, fecha de salida | Asiento de costo e inventario relacionado con la venta |
| Cuentas por Cobrar | Cobro aplicado | Recibo, cliente, medio/cuenta financiera, distribución por documentos | Importe disponible, tercero coincidente, aplicaciones no excedidas, operación idempotente | Reducción del derecho de cobro y aumento del activo financiero o cuenta transitoria correspondiente |
| Cuentas por Cobrar | Anticipo recibido no aplicado | Recibo, cliente, importe, moneda y medio | No asignar a factura inexistente; identificar crédito no aplicado | Reconocimiento del anticipo/crédito según perfil; posterior aplicación separada |
| Compras/Recepción | Recepción aceptada de bienes | Documento de recepción, proveedor, artículos, cantidades aceptadas, ubicación, valoración provisional | Cantidades autorizadas, recepción no duplicada, condición aceptada, regla de reconocimiento | Reconocimiento de inventario y contrapartida transitoria u otra prevista por política |
| Cuentas por Pagar | Factura de proveedor reconocida | Factura, proveedor, líneas, impuestos, recepción/orden relacionadas y vencimientos | Duplicado documental, coincidencia de tercero, tolerancias, período, soporte | Reconocimiento de obligación y diferencias/tributos que procedan |
| Cuentas por Pagar | Pago aplicado | Orden/recibo de pago, proveedor, cuenta de salida, facturas y distribución | Fondos/medio confirmados, aplicación disponible, tercero y moneda compatibles | Reducción de obligación y disminución de fondos |
| Compras/Inventario | Devolución a proveedor | Devolución física, recepción/factura origen, cantidades, condición y nota de crédito si existe | Cantidad reversible, existencia y valoración, documento fuente, autorización | Salida/reclasificación de inventario y efecto sobre obligación/crédito según documento |
| Caja | Arqueo con diferencia aprobada | Sesión, efectivo esperado, conteo, moneda, responsable, motivo y autorización | Caja abierta/cerrada según flujo, recuento trazable, aprobación de diferencia | Ajuste explícito; nunca convertir diferencia automáticamente en venta |
| Bancos | Comisión/interés bancario identificado | Extracto, línea, cuenta, fecha valor, importe, concepto y evidencia | Línea no contabilizada, cuenta bancaria válida, clasificación autorizada | Reconocimiento del gasto/ingreso o pasivo/activo correspondiente |
| Bancos/Tesorería | Transferencia entre cuentas | Movimiento de salida, movimiento de entrada, cuentas y referencias comunes | Igualdad de importes/moneda o diferencias justificadas, origen/destino distintos, idempotencia | Reclasificación de fondos; no crea ingreso ni gasto |
| Activos Fijos | Alta de activo reconocida | Acta/factura, identificación, costo, fecha disponible para uso, ubicación y responsable | Política de capitalización, soporte, clasificación, fecha de puesta en servicio | Reconocimiento del activo y contrapartida aplicable |
| Activos Fijos | Depreciación/amortización periódica | Activo, base, método, vida útil/tasa, período y política vigente | Activo depreciable, período no procesado, método autorizado, cálculo reproducible | Gasto y depreciación/amortización acumulada |
| Activos Fijos | Baja, venta o retiro | Acta, activo, causa, valor contable, contraprestación y autorización | Activo existente, no dado de baja, cálculo de resultado y documentación | Baja de costo y depreciación acumulada; reconocimiento del resultado según norma |
| Gastos | Gasto devengado o pagado | Comprobante, proveedor/beneficiario, concepto, centro de costo, impuesto y medio | Evidencia, política de gasto/capitalización, tercero, período y autorización | Reconocimiento del gasto y pasivo o salida financiera |
| Nóminas | Nómina aprobada | Período, trabajadores, devengos, deducciones, retenciones y totales | Integridad del lote, período, permisos, conciliación de importes | Reconocimiento de gasto/obligaciones; pagos posteriores liquidan pasivos |
| Impuestos | Obligación tributaria determinada | Base, sujeto, impuesto, tasa, período, declaración y norma aplicable | Sujeto y obligación correctos, tasa/vigencia, base, redondeo y declaración conciliada | Reconocimiento de obligación/crédito fiscal; liquidación separada |
| Costos/Producción | Consumo y terminación de producción | Orden/lote, materiales, cantidades, mano de obra, costos indirectos y método | Existencias, partes de producción, distribución autorizada, evitar doble carga | Transferencia entre inventario de materiales, producción en proceso y producción terminada |
| Contabilidad General | Asiento manual autorizado | Comprobante, explicación, soporte, cuentas, dimensiones y aprobaciones | Permiso, período, equilibrio, cuentas imputables y análisis obligatorio | Asiento contabilizado con identidad, auditoría y soporte |

### 33.1 Reglas de integración que se aplican a todos los flujos

1. Un documento fuente no puede producir dos veces el mismo efecto contable para el mismo evento y versión.
2. Una misma operación puede originar varios asientos legítimos, pero cada uno tendrá finalidad, regla, momento y referencia diferenciados.
3. Los documentos comerciales, movimientos físicos, movimientos financieros y asientos son objetos distintos; sus estados no se copiarán entre sí.
4. El costo de inventario y el ingreso por venta son efectos distintos; la entrega física y la facturación pueden tener fechas distintas.
5. El cobro/pago liquida derechos u obligaciones existentes; no vuelve a reconocer el ingreso, gasto o inventario ya reconocido.
6. Los anticipos, depósitos, fondos en tránsito y cobros/pagos no aplicados conservarán su naturaleza y no se forzarán a facturas inexistentes.
7. Una transferencia entre fondos propios no se clasificará como ingreso o gasto por el solo hecho de generar dos movimientos.
8. Los impuestos y tasas se calcularán con perfil, sujeto, hecho imponible, tasa y vigencia explícitos; no se asumirán por nombre del producto ni por una tabla global no validada.
9. Los hechos que se reconozcan en un período diferente al de su documento conservarán ambas fechas y el fundamento de la imputación.
10. Las operaciones entre unidades de una misma persona jurídica se diferenciarán de operaciones entre entidades jurídicas; la eliminación en consolidación nunca borrará el asiento fuente.
11. Los lotes de contabilización conservarán detalle de cada documento y permitirán rastrear el asiento resumen hasta sus componentes.
12. Toda reversión física, financiera o contable tendrá su propio evento y vínculo; no se presumirá que revertir un asiento revierte automáticamente inventario o dinero.

### 33.2 Matriz de conciliación obligatoria

| Subsistema/auxiliar | Cuenta(s) de control del mayor | Clave de conciliación | Incidencia que debe detectarse |
|---|---|---|---|
| Cuentas por cobrar | Cuentas de derechos de cobro aplicables | Tercero + documento + moneda + organización | Saldo auxiliar sin asiento, asiento sin documento o diferencia de aplicaciones |
| Cuentas por pagar | Cuentas de obligaciones aplicables | Proveedor + documento + moneda + organización | Obligación sin factura/soporte o pago aplicado en exceso |
| Inventarios | Cuentas de inventario y cuentas transitorias aplicables | Producto + almacén + lote + valoración + período | Diferencia de cantidad/valor entre submayor y mayor |
| Caja | Cuentas de efectivo | Caja + sesión + moneda | Efectivo esperado distinto del contado o saldo contable |
| Bancos | Cuentas bancarias | Cuenta + movimiento + fecha valor + moneda | Movimiento no conciliado, duplicado o comisión sin clasificar |
| Activos fijos | Costo, depreciación acumulada y deterioro aplicables | Activo + componente + ubicación + período | Ficha auxiliar y saldo contable no coincidentes |
| Nómina | Obligaciones laborales, retenciones y gastos aplicables | Trabajador/lote + concepto + período | Total de nómina distinto de obligaciones y pagos |
| Producción/costos | Producción en proceso, inventario terminado y cuentas de costo | Orden/lote + centro de costo + período | Costos no distribuidos, duplicados o producción sin respaldo |
| Impuestos | Cuentas fiscales aplicables | Impuesto + período + declaración + sujeto | Diferencia entre libros, declaración y pagos |

Las cuentas exactas de control se asignarán desde el nomenclador aprobado para cada perfil. La conciliación debe permitir tanto diferencias de tiempo legítimas como errores reales, distinguiéndolos mediante estados y antigüedad.

### 33.3 Puerta de especificación por flujo

Antes de implementar cada integración se preparará una ficha que incluya: evento de origen, propietario, precondiciones, contrato, regla, cuentas/perfil, dimensiones, fechas, moneda, estados, autorización, asiento esperado aprobado, conciliación, reverso, errores, idempotencia y pruebas de reconexión. El flujo no se considerará listo si falta alguno de estos elementos que sea aplicable.


## 34. Modelo lógico de registros contables

Esta sección traduce el modelo funcional a entidades y relaciones independientes del motor de base de datos. No prescribe tablas SQL ni una tecnología concreta.

### 34.1 Identidad y organización

- Organización contable: persona jurídica propietaria del libro, perfil normativo y moneda aplicable.
- Unidad contable: unidad habilitada dentro de la organización, con fundamento, alcance y vigencia. No equivale automáticamente a una UEB.
- Dimensión contable: dimensión analítica tipada y configurable.
- Período y calendario contable: fechas, estado, responsables, frecuencia y reglas de cierre.

Toda entidad tendrá identificador interno estable. El código visible podrá cambiar mediante versionado sin alterar referencias históricas.

### 34.2 Catálogo

- Catálogo de cuentas: versión, perfil normativo, sujeto, vigencia, fuente y aprobación.
- Cuenta: identidad estable dentro de la organización.
- Versión de cuenta: código, nombre, jerarquía, naturaleza, imputabilidad, vigencia y requisitos analíticos.
- Correspondencia de cuentas: relación entre versiones, perfiles o sistemas, con tipo y autorización.
- Importación de cuentas: archivo, huella, versión base, solicitante, aprobador, resumen y resultado.

Separar la identidad de la cuenta de sus versiones permite conservar movimientos históricos aunque cambie el código o denominación. Las versiones no podrán solaparse de forma contradictoria.

### 34.3 Documentos y asientos

- Comprobante contable: cabecera, tipo, numeración, fechas, concepto, organización, período, estado, autor, aprobador y soporte.
- Asiento: unidad equilibrada, moneda, fecha efectiva, período, estado y referencia al comprobante.
- Apunte: cuenta y versión, lado Debe/Haber, importe exacto, moneda, tasa/base de conversión y dimensiones.
- Vínculo de origen: referencia al documento/operación y dominio propietario.
- Evidencia documental: referencia segura al soporte, evitando duplicaciones innecesarias.
- Relación entre asientos: reverso, ajuste, reclasificación, sustitución o cierre.

El asiento y sus líneas se confirman como unidad. Una vez contabilizados son inmutables; una edición de metadatos no podrá alterar la sustancia económica.

### 34.4 Reglas y solicitudes

- Regla de contabilización y versión: condiciones, cuentas, fórmulas, dimensiones, vigencia, perfil, fuente y aprobaciones.
- Solicitud de contabilización: identificador, clave idempotente, organización, tipo de hecho, origen, versión de origen, fechas y estado.
- Resultado: asiento creado, versión de regla y mensajes de validación.
- Intento técnico: reintentos sin duplicar el hecho contable.
- Aprobación: responsable, decisión, alcance y evidencia.

La regla y su versión quedarán referenciadas de forma inmutable en el resultado. Una regla nueva no recalculará resultados históricos.

### 34.5 Auditoría y saldos derivados

- Evento de auditoría: actor, acción, objeto, fecha, motivo, contexto, resultado y referencias.
- Proyección de saldo: saldo calculado por cuenta, período, moneda y dimensiones.
- Ejecución de conciliación y diferencias: fuentes, período, resultado, importe, cuenta, auxiliar, documento, causa y responsable.

Los saldos materializados son proyecciones reconstruibles desde los asientos contabilizados. No se editarán directamente. La auditoría de cambios de reglas, catálogo, período, asientos y conciliaciones tendrá protección y retención propias.


## 35. Invariantes de integridad del núcleo

1. Cada asiento pertenece a una sola organización contable y un período.
2. Cada línea utiliza una cuenta imputable y una versión vigente para la fecha efectiva, salvo excepción documentada.
3. Un asiento contabilizado tiene líneas válidas y total Debe igual a total Haber en la base de contabilización definida.
4. No se mezclan monedas sin indicar tasas, bases y reglas de conversión.
5. Ninguna línea puede tener simultáneamente importes Debe y Haber positivos.
6. Los importes son decimales exactos y respetan escala y redondeo del perfil.
7. La numeración es única dentro del ámbito configurado; los números anulados permanecen trazables.
8. La clave idempotente no puede producir dos resultados contables distintos.
9. Un asiento contabilizado no puede eliminarse ni actualizarse mediante operaciones ordinarias.
10. El reverso conserva vínculo al original y no supera su importe/cantidad reversible.
11. Una solicitud no puede referenciar una operación fuente inexistente o cancelada.
12. Una operación origen no se contabiliza dos veces por distintas rutas de integración.
13. Una cuenta con movimientos conserva identidad e historial aunque se desactive o cambie su presentación.
14. Un cierre no se confirma si fallan conciliaciones obligatorias o quedan bloqueos definidos por política.
15. Toda excepción requiere autorización explícita y auditoría.
16. Los datos de dos organizaciones jurídicas no se mezclan en un asiento; las operaciones intercompañía se representan mediante registros recíprocos separados.


## 36. Numeración y documentos anulados

La numeración visible se configurará por organización, tipo de comprobante y período o ejercicio, según norma y procedimiento interno. El identificador técnico no dependerá de la numeración visible.

La reserva y confirmación del número deberán ser transaccionales o recuperables para evitar duplicados. Si un borrador consume un número y luego se cancela, se conservará la marca de anulación y el motivo cuando proceda. No se reutilizarán números anulados. La aplicación deberá explicar los huecos mediante estado y auditoría. No se reiniciará la numeración por mes o ejercicio sin regla aprobada para ese tipo de comprobante.


## 37. Saldos iniciales y migración de apertura

La apertura contable será un proceso controlado, distinto de la importación del nomenclador. Su expediente incluirá:

- Fecha de corte y período inicial.
- Organización y unidades incluidas.
- Balance de comprobación de origen aprobado.
- Cuentas de origen/destino con correspondencias validadas.
- Saldos por cuenta, moneda y dimensiones requeridas.
- Auxiliares de clientes/proveedores por documento, vencimiento y saldo.
- Existencias por producto, almacén, lote y método de valoración.
- Saldos de caja/bancos y conciliaciones disponibles.
- Activos y depreciación acumulada cuando entren en alcance.
- Operaciones pendientes, anticipos, documentos en tránsito y diferencias.
- Responsables de preparación, revisión y autorización.
- Archivos originales, huellas y mapeos conservados.

No se cargarán solo saldos globales si el perfil requiere auxiliares por tercero/documento o si ello rompe la conciliación futura.

### 37.1 Controles de aceptación de apertura

- El balance de apertura cuadra y está aprobado.
- Los auxiliares concilian con sus cuentas de control.
- Existencias físicas/valoradas concilian con la información aprobada.
- Los saldos bancarios enlazan con conciliaciones y extractos disponibles.
- No se importan duplicados de documentos u operaciones.
- Cada diferencia tiene explicación, responsable y tratamiento acordado.
- La apertura queda bloqueada después de aceptarse; las correcciones posteriores se hacen mediante asientos/ajustes trazables.
- El resultado puede reconstruirse y auditarse desde el expediente.


## 38. Versionado de políticas contables

La organización tendrá un conjunto de políticas versionado que identifique perfil normativo, moneda, calendario, método de valoración, catálogo y proformas, reglas de contabilización, redondeo, roles y autorizaciones, vigencia y acto/documento que lo autoriza.

Un cambio genera nueva versión y puede requerir análisis de impacto. Una actualización no alterará resultados históricos sin un proceso explícito de corrección o reexpresión validado.


## 39. Pruebas de persistencia y concurrencia

El contrato de dominio deberá superar pruebas independientes del motor:

- Guardar y recuperar un asiento sin pérdida de precisión ni orden de líneas.
- Rechazar asientos desequilibrados al confirmar.
- Impedir doble numeración bajo concurrencia.
- Impedir doble contabilización de una clave idempotente bajo solicitudes simultáneas.
- Rechazar actualización si cambió la versión esperada del catálogo, regla o período.
- Mantener atomicidad entre cabecera, líneas, vínculos de origen, resultado idempotente y auditoría.
- Recuperar solicitudes confirmadas cuya respuesta se perdió.
- Restaurar respaldos y reconstruir proyecciones de saldos.
- Ejecutar migraciones de esquema sin alterar asientos históricos.
- Conciliar proyecciones con el libro de apuntes tras reconstrucción.

La selección de transacciones, bloqueos, índices y proyecciones se definirá en la especificación técnica para el motor seleccionado. Las pruebas semánticas serán comunes a la modalidad individual y multiusuario.



## 40. Actualización de referencias normativas y límites de aplicación

La revisión de las publicaciones de 2021 y 2023 permite separar normas que tienen objetos distintos y corregir un riesgo de interpretación del catálogo:

### 40.1 Resolución 166/2021 y Resolución 39/2023

La Resolución 166/2021 modificó el Anexo 2 de la Resolución 494/2016 en el rango 865–866, relativo a Otros Gastos, y también modificó el Clasificador por Objeto del Gasto aprobado por la Resolución 497/2016. Posteriormente, la Resolución 39/2023 derogó expresamente las resoluciones 497/2016 y 166/2021 al aprobar el nuevo Clasificador por Objeto del Gasto del Presupuesto del Estado.

Consecuencia: no se presentará la Resolución 166/2021 como una norma vigente autónoma ni se asumirá que sus cambios al Anexo 2 de la 494/2016 se aplican o desaparecen automáticamente por la derogación de 2023. El efecto jurídico de esa derogación sobre la modificación que 166/2021 introdujo en el clasificador de cuentas de la 494/2016 debe comprobarse mediante texto consolidado o criterio jurídico. Hasta resolverlo, las cuentas 865–866 no se publicarán en una plantilla oficial como si su contenido estuviera definitivamente confirmado.

La Resolución 39/2023 es además relevante para perfiles de contabilidad gubernamental/presupuestada: aprueba el clasificador por objeto del gasto, integra su uso en los manuales correspondientes y orienta el análisis por actividad económica o centros de costo según sus condiciones. No se confundirá este clasificador presupuestario con el nomenclador de cuentas de la actividad empresarial.

### 40.2 Resolución 224/2021: información financiera específica

La Resolución 224/2021 modifica la NEC 5 aprobada por la Resolución 498/2016 e incorpora la proforma EFE 5927-00, Estado de Pagos a Personas Naturales y Otras Formas de Gestión no Estatal, con periodicidad mensual y acumulado hasta el mes/año de cierre.

Consecuencia: el sistema de informes deberá permitir perfiles de proformas y anexos adicionales por sujeto y vigencia. Esta proforma no se convertirá en una regla universal para todas las entidades ni en un asiento contable independiente: se alimentará de registros conciliados y de los análisis/cuentas que la norma especifica para su ámbito.

### 40.3 Resolución 213/2021: organización y disciplina contable

La Resolución 213/2021 del MFP, publicada junto con el Acuerdo 9041/2021, establece indicaciones para el seguimiento de medidas de fortalecimiento de la contabilidad. Entre sus elementos se encuentran la jerarquización del área contable, su papel en interpretar, registrar, clasificar, medir y resumir hechos económicos, la revisión de estados financieros y variaciones de cuentas, la capacitación del personal y el análisis periódico de la situación económico-financiera y del control interno.

Consecuencia: además de los controles de asiento, el producto deberá facilitar flujos de revisión, alertas de incidencias, conciliaciones, preparación de informes, evidencia de revisión y seguimiento de observaciones. La aplicación no sustituye las responsabilidades de dirección, la capacitación ni las decisiones de la entidad.

### 40.4 Separación de objetos normativos

El registro de referencias debe clasificar al menos:

- Normas generales de reconocimiento, valoración, presentación y revelación.
- Nomencladores de cuentas y sus modificaciones.
- Clasificadores de gastos presupuestarios y analíticos.
- Proformas/estados financieros y definiciones metodológicas.
- Modelos de registros y control interno.
- Normas específicas por sujeto, operación, moneda o segmento.
- Procedimientos y políticas internas aprobadas.

La presencia de una norma en el mismo Manual de Normas Cubanas de Información Financiera no significa que regule el mismo objeto ni que sus catálogos puedan mezclarse. El motor de reglas deberá aplicar cada documento únicamente al sujeto, hecho, fecha y finalidad que le corresponden.

### 40.5 Registro de verificación

Cada referencia normativa tendrá un estado: localizada, texto íntegro revisado, ámbito identificado, cadena de modificaciones pendiente, vigencia confirmada por especialista o no aplicable. El sistema y la documentación del proyecto no usarán la etiqueta «vigente» basándose únicamente en que una copia se encuentre publicada en un repositorio. Se conservará el enlace a la Gaceta, identificador GOC, fecha, páginas, anexos y fecha de última revisión.

### 40.6 Residencia de datos, idioma y moneda de registro

La modificación de la Resolución 235/2005 por la Resolución 337/2020 dispone, para los libros de contabilidad, registros y documentación probatoria comprendidos en su ámbito, que se lleven en territorio nacional y en idioma español; establece el peso cubano como moneda de presentación de los estados financieros y de registro de las operaciones, valorado nominalmente, y el tratamiento de moneda extranjera según la tasa y norma contable correspondiente. Prevé un régimen particular para usuarios y concesionarios radicados en la Zona Especial de Desarrollo Mariel. La Resolución 51/2021 introdujo ajustes posteriores sobre tasas máximas de depreciación para sujetos específicos.

Estas disposiciones se convierten en condiciones de diseño que deberán validarse jurídicamente para el perfil concreto:

- La ubicación del nodo autoritativo, los respaldos, la exportación documental y cualquier proveedor externo deben someterse a revisión antes de seleccionar una ubicación o servicio fuera del país.
- Los libros, documentos e informes oficiales deberán poder emitirse en español.
- El modelo monetario distinguirá moneda de operación, moneda funcional cuando corresponda y moneda de presentación; conservará importe original, tasa, fuente, fecha y método de conversión.
- Las operaciones en moneda extranjera se resolverán mediante la norma específica aplicable al sujeto, segmento y fecha. La NEC 17, modificación 1, aprobada por Resolución 373/2025 y aplicable desde el 18 de diciembre de 2025, se limita a las operaciones comprendidas en su objeto; no constituye una política universal para toda operación en divisas.
- Las excepciones autorizadas se modelarán como perfiles con evidencia, alcance y vigencia, nunca como cambios manuales que alteren el significado histórico.

La restricción territorial es un punto de control jurídico y de arquitectura. No se seleccionará nube ni replicación transfronteriza para registros contables del perfil cubano sin verificar primero el marco vigente y obtener la autorización que corresponda.

### 40.7 Matriz de validación normativa previa a la codificación

La matriz de investigación del núcleo contable deberá mantener, para cada referencia:

| Materia | Referencias iniciales | Validación necesaria |
|---|---|---|
| Marco general de información financiera | Resolución 235/2005 y modificaciones, incluida 337/2020 y 51/2021 | Texto consolidado, sujeto, normas generales/específicas vigentes |
| Nomenclador empresarial | Resolución 494/2016, 407/2019, 166/2021 y disposiciones posteriores | Cadena de modificaciones, efecto de derogaciones y perfil del sujeto |
| Comprobantes y registros | Resolución 14/2007 | Vigencia, relación con control interno actual y campos obligatorios |
| Estados financieros | Resolución 498/2016 y modificaciones, incluida 224/2021 cuando aplique | Proformas vigentes por sujeto y período |
| MIPYMES | Resolución 351/2021 | Alcance específico y relación con certificación |
| Moneda extranjera | NCC 6, NEC 8, NEC 17 y modificaciones aplicables | Sujeto, segmento, fecha, tasa, moneda funcional y presentación |
| Depreciación/amortización | Normas contables y fiscales aplicables y política de entidad | Método, tasas, vida útil y diferencias contables/fiscales |
| Registros y soportes digitales | Resolución 14/2007, Resolución 268/2018 (PCI No. 4) y marco de control/certificación TIC | Conservación, integridad, firma, trazas, exportación estadística, acceso a la base de datos y residencia |
| Residencia de datos y documentos | Resolución 337/2020 modificatoria de la 235/2005 | Alcance territorial actual y excepciones |
| Formularios y estadísticas oficiales | Resolución ONEI 24/2026, SIEN 2026–2027 | Formularios, periodicidad, alcance por sujeto, instrucciones metodológicas, conservación de cinco años y mecanismo de entrega vigente |

El registro de cada norma tendrá estado de verificación: localizada, texto íntegro revisado, ámbito identificado, cadena de modificaciones pendiente, vigencia confirmada por especialista o no aplicable. Se conservará identificador GOC, Gaceta, fecha, páginas, anexos, disposiciones modificatorias/derogatorias, fecha de aplicación y responsable de validación.

La Resolución 166/2021 requiere especial cautela: modificó el uso y contenido del rango 865–866 del Anexo 2 de la Resolución 494/2016, además del Clasificador por Objeto del Gasto de la Resolución 497/2016; la Resolución 39/2023 derogó expresamente las resoluciones 497/2016 y 166/2021 al aprobar un nuevo clasificador presupuestario. El efecto de esa derogación sobre la modificación que 166/2021 introdujo en el clasificador de cuentas de la 494/2016 debe resolverse mediante texto consolidado o criterio jurídico. Por ello no se publicará una plantilla oficial con el contenido de esas cuentas como definitivamente confirmado.

La Resolución 14/2007 identifica datos obligatorios para los modelos SC-5-01 a SC-5-05, incluidos Mayor, Submayor y Comprobante de Operaciones. Su texto describe el uso de estos modelos en sistemas manuales o computarizados; la representación digital debe conservar los datos obligatorios que sigan vigentes sin reproducir necesariamente los formularios físicos.

Esta matriz es una guía de investigación, no una certificación de vigencia ni un dictamen jurídico. Ninguna regla contable oficial se codificará basándose solo en que una copia de la norma esté disponible en un repositorio.


### 40.8 SIEN 2026–2027 y proformas estadísticas

La Resolución 24/2026 de la ONEI aprueba el SIEN para 2026–2027. Su Anexo II incluye proformas del MFP para actividad empresarial (5920-04, 5921-04, 5922-04, 5924-04, 5925-04, 5926-04 y 5927-00), actividad presupuestada (5910-05 a 5916-05 y 5917-00) y contratos de asociación económica internacional (6001-00 a 6005-00). El Anexo I incluye, entre otros, el formulario 5941-01 de indicadores seleccionados de la contabilidad, de periodicidad anual, y el 5909-00 de distribución de utilidades.

La Resolución 24/2026 dispone que los centros informantes conserven durante cinco años los formularios que contienen información reportada. El sistema deberá versionar el catálogo de formularios, su periodicidad, sujeto, instrucciones metodológicas, convenio informativo, destinatario, fecha de emisión y evidencia de entrega.

La existencia de una proforma en el SIEN no significa que sea aplicable a toda entidad. La selección dependerá del sujeto, actividad, alcance y convenio informativo. La referencia a SIGELITE en el PCI No. 4 de la Resolución 268/2018 se mantiene como asunto técnico pendiente: las fuentes revisadas no confirman el mecanismo de intercambio vigente para todos los sujetos en 2026–2027. No se implementará un formato o integración por suposición; se solicitarán especificaciones actuales a ONEI y a la entidad piloto.
