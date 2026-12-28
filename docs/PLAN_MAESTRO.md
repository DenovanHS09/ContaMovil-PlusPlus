# Plan maestro de ContaMovil ++

> Documento de planificación vivo. Recoge la visión, los acuerdos y las líneas de investigación del proyecto. No sustituye las especificaciones técnicas ni convierte automáticamente cada propuesta en una funcionalidad aprobada.

**Estado:** investigación funcional y arquitectura en consolidación  
**Plataforma inicial:** Android  
**Documento:** versión 0.2

## 1. Propósito y visión

ContaMovil ++ aspira a ser una aplicación de contabilidad y gestión empresarial para Android, construida como un sistema modular, integrado, local y escalable. No debe convertirse en una colección de módulos independientes: las operaciones relacionadas deben compartir datos, conservar su trazabilidad y producir los efectos que correspondan en las demás áreas.

La Contabilidad General será el núcleo contable. Los módulos operativos se organizarán alrededor de un modelo común de datos y operaciones. La solución debe poder crecer con nuevos módulos sin tener que reconstruir la aplicación ni duplicar registros.

Este documento reúne decisiones confirmadas, propuestas por evaluar y temas que todavía requieren investigación. Se actualizará a medida que avance el estudio.

## 2. Estados de planificación

Para evitar confundir ideas con compromisos de desarrollo, se utilizarán estos estados:

- **Definido:** principio o decisión acordada explícitamente.
- **Propuesto:** capacidad o enfoque que parece conveniente, pero cuya inclusión y alcance aún deben aprobarse.
- **Pendiente de análisis:** asunto que necesita investigación, comparación o definición.
- **Futuro:** posibilidad de ampliación que no forma parte del alcance inmediato conocido.

La clasificación podrá cambiar cuando se complete el análisis funcional y se establezcan las versiones del producto.

## 3. Principios del proyecto

### 3.1 Plataforma y funcionamiento

- **Definido:** desarrollo Android primero. Windows se estudiará cuando la base Android esté suficientemente avanzada y consolidada.
- **Definido:** aplicación orientada al funcionamiento local y sin dependencia obligatoria de servicios en la nube o de una cuenta externa.
- **Definido:** priorizar compatibilidad, fluidez y consumo moderado de recursos en dispositivos modestos, incluido el dispositivo de referencia Redmi A2 Plus con Android 13 y arquitectura ARM de 32 bits.
- **Definido:** mantener y utilizar Gradle Wrapper desde el inicio para reproducir el entorno de compilación.
- **Definido:** la base de datos debe permanecer cifrada.

### 3.2 Integración funcional

- **Definido:** los módulos actuales y futuros forman parte de un único sistema integrado.
- **Definido:** los datos maestros compartidos deben tener una identidad común; cada módulo podrá añadir información especializada sin crear copias independientes de la misma entidad.
- **Definido:** una operación debe repercutir en los módulos relacionados cuando corresponda.
- **Definido:** los efectos de una operación deben ser coherentes, trazables y protegidos contra duplicaciones.
- **Definido:** las anulaciones, devoluciones y correcciones deben conservar el historial; no se debe borrar silenciosamente la evidencia de operaciones confirmadas.
- **Definido:** la experiencia de integración de sistemas como Versat sirve de referencia conceptual, sin implicar copiar su tecnología o implementación.

### 3.3 Experiencia visual

- **Definido:** Material You / Material 3 será la base visual.
- **Definido:** Tabler Icons será la biblioteca de iconografía.
- **Definido:** la interfaz debe ser compacta, clara, moderna y fluida.
- **Propuesto:** Inicio como centro de operaciones y un acceso destacado a un catálogo de módulos, con búsqueda, categorías, favoritos y accesos rápidos.
- **Definido:** Contabilidad General será el módulo principal; Inventarios y los demás módulos no deben quedar limitados a una barra inferior fija de pocos destinos.
- **Pendiente de análisis:** concretar la navegación, jerarquía de pantallas y comportamiento del catálogo antes de implementarlos.

## 4. Modelo de sistema integrado

### 4.1 Datos maestros compartidos

**Propuesto:** mantener entidades comunes con identificadores únicos y relaciones coherentes. Entre ellas:

- Clientes y contactos.
- Proveedores.
- Productos y servicios.
- Unidades de medida y conversiones.
- Almacenes y ubicaciones.
- Cuentas contables.
- Monedas, tasas de cambio e impuestos.
- Medios de pago y cuentas de caja/banco.
- Centros de costo, áreas, proyectos u otras dimensiones, si el análisis confirma su utilidad.

Los módulos podrán mantener atributos propios, pero deberán referirse a la misma entidad maestra cuando representen al mismo cliente, proveedor, producto o cuenta.

### 4.2 Núcleo común de operaciones

**Propuesto:** disponer de servicios y contratos de dominio compartidos para coordinar validaciones, cálculos, auditoría y operaciones que afecten a más de un módulo.

Cada operación relevante debería poder identificar, según corresponda:

- Identificador único.
- Tipo y origen.
- Fecha efectiva y fecha de registro.
- Estado y referencias a documentos relacionados.
- Módulos y saldos afectados.
- Usuario o responsable, cuando exista gestión de usuarios.
- Historial de cambios, anulaciones y correcciones.

**Definido como requisito funcional:** evitar el doble procesamiento. La idempotencia y el control de concurrencia deben proteger las operaciones frente a reintentos y fallos.

**Pendiente de análisis técnico:** determinar los mecanismos concretos de coordinación y recuperación. La base de datos local será la fuente de verdad; no se utilizarán exportaciones CSV como mecanismo interno de integración.

### 4.3 Coherencia y atomicidad

**Definido como requisito:** cuando una operación necesite producir varios efectos relacionados, no debe quedar confirmada a medias. Los cambios necesarios deben completarse coordinadamente o recuperarse de forma segura.

Ejemplos que deberán contemplarse:

- Una venta puede generar una factura, reducir existencias, actualizar el saldo del cliente, afectar caja o bancos y producir los asientos contables correspondientes.
- Un cobro puede reducir una cuenta por cobrar, actualizar el documento, incrementar caja o bancos y registrar el efecto contable.
- Una recepción de mercancías puede incrementar existencias, actualizar costos, reflejar la obligación con el proveedor y generar el efecto contable correspondiente.
- Un gasto puede afectar caja o bancos, la cuenta de gasto y las dimensiones de control que correspondan.
- Una devolución puede revertir o ajustar los efectos originales sin perder la trazabilidad de la operación inicial.

No toda operación debe generar necesariamente un asiento contable; la regla dependerá de su naturaleza y de la configuración contable. Sí deben registrarse todos los efectos operativos y financieros que correspondan.

## 5. Mapa preliminar de módulos

Esta clasificación es orientativa y no equivale a aprobar todos los módulos para la primera versión.

### 5.1 Núcleo

| Área | Papel previsto | Estado |
|---|---|---|
| Contabilidad General | Plan de cuentas, comprobantes, libro mayor, balances e informes contables | Definido como núcleo |
| Datos maestros compartidos | Identidades comunes de clientes, proveedores, productos y demás entidades | Propuesto |
| Operaciones, validaciones y auditoría | Coordinación, trazabilidad, integridad y prevención de duplicados | Definido como necesidad; diseño pendiente |
| Informes y análisis integrado | Indicadores, estados financieros, análisis operativo, consultas transversales, comparaciones y trazabilidad hasta los registros de origen | Propuesta de estudio; criterios funcionales documentados en la sección 6S |
| Integración externa, intercambio de datos y migración | Importación guiada, exportación, migración histórica, respaldos, restauración e interoperabilidad controlada | Propuesta de estudio; criterios funcionales documentados en la sección 6T |

### 5.2 Módulos operativos a estudiar

| Módulo | Capacidades que deben evaluarse | Estado |
|---|---|---|
| Inventarios | Existencias, almacenes, movimientos, costos, lotes, vencimientos, conteos y transferencias | Propuesto |
| Facturación | Ofertas, facturas, pagos parciales, vencimientos, devoluciones y saldos de clientes | Propuesto |
| Caja y Bancos | Cuentas, movimientos, apertura/cierre, arqueos y conciliación | Propuesto |
| Cobros y Pagos | Cobros de clientes, pagos a proveedores, aplicaciones parciales y distribución | Propuesto |
| Gastos | Registro, clasificación, aprobación y relación con caja/bancos y contabilidad | Propuesto |
| Compras y Proveedores | Solicitudes u órdenes, recepción, obligaciones, pagos y costos | Pendiente de análisis |

### 5.3 Ampliaciones posibles

| Área | Capacidades a investigar | Estado |
|---|---|---|
| Activos Fijos | Altas, bajas, ubicación, depreciación, revalorización y trazabilidad | Futuro / pendiente de análisis |
| Mantenimiento | Planes, órdenes de trabajo, piezas, gastos y disponibilidad de activos | Futuro / pendiente de análisis |
| Punto de Venta (POS) | Ventas rápidas, pagos divididos, caja, devoluciones e integración con inventario | Futuro / pendiente de análisis |
| Contratos | Obligaciones periódicas, vencimientos, renovaciones e historial | Futuro |
| CRM y seguimiento comercial | Prospectos, clientes, organizaciones, oportunidades, embudo, actividades, tareas, retención y previsiones comerciales | Propuesta de estudio; criterios funcionales documentados en la sección 6U |
| Gestión de servicios, atención al cliente y posventa | Casos, solicitudes, SLA, ofertas, órdenes, visitas, intervenciones, partes, garantías, reclamaciones y seguimiento | Propuesta de estudio; criterios funcionales documentados en la sección 6V |
| Gestión comercial, canales de venta y distribución | Segmentos, canales, listas de precios, ofertas, pedidos, representantes, crédito comercial, preparación y cumplimiento de entregas | Propuesta de estudio; criterios funcionales documentados en la sección 6W |
| Control de costos y proyectos | Centros de costo, presupuestos y seguimiento por actividad | Futuro / pendiente de análisis |
| Personal y Nóminas | Expedientes, asistencia, tiempo, remuneraciones, obligaciones y costo laboral | Futuro / pendiente de análisis |
| Impuestos y obligaciones fiscales | Catálogo fiscal, cálculo, créditos, retenciones, declaraciones, pagos y conciliación | Futuro / pendiente de análisis |
| Gestión especializada | Flotas, servicios, inmuebles u otras áreas según utilidad real | Futuro |

La inclusión de Compras, POS u otros módulos en el mapa no significa que estén aprobados para la primera versión.

| Empresas, sucursales y unidades de negocio | Entidades legales, grupo, establecimientos, unidades operativas, centros de costo/beneficio, asignaciones y consolidación | Propuesta de estudio; criterios documentados en la sección 6X |
| Datos maestros y catálogos compartidos | Identidades, roles, terceros, productos, servicios, unidades, conversiones, clasificaciones, deduplicación e historial | Propuesta de estudio; criterios documentados en la sección 6Y |
| Selección e incorporación de personal | Vacantes, candidatos, entrevistas, evaluaciones, ofertas, contratación e incorporación | Propuesta de estudio; alcance pendiente (sección 7A) |
| Gobierno corporativo y participaciones | Socios, accionistas, participaciones, instrumentos de capital, eventos societarios y escenarios | Capacidad especializada futura; jurisdicción y necesidad pendientes (sección 7B) |
| Gestión legal especializada | Expedientes jurídicos, conflictos, plazos, fondos fiduciarios y facturación profesional | Referencia sectorial; fuera del alcance general inicial (sección 7C) |
| Comunicación, agenda y colaboración | Mensajes, calendario, tareas, reuniones, recordatorios y coordinación entre módulos | Propuesta de capacidades de apoyo; alcance pendiente (sección 7D) |
| Creación documental, formularios y firma | Plantillas, PDF, formularios, revisión, consentimiento, firma y evidencias | Propuesta transversal; validez y alcance pendientes (sección 7E) |
| Módulos sectoriales | Agricultura/agroindustria y otras verticales especializadas según necesidad | Investigación futura; no aprobados (sección 7F) |
| Automatización y flujos configurables | Reglas, recurrencias, aprobaciones, acciones, auditoría y recuperación | Propuesta transversal; alcance pendiente (sección 7G) |
| Registros configurables e interoperabilidad analítica | Tablas auxiliares, fórmulas controladas, importación/exportación y hojas de cálculo | Capacidad complementaria futura; límites pendientes (sección 7H) |
| Auditoría de cobertura de Everything | Clasificación de aplicaciones, exclusiones, límites técnicos y licencias | Revisión documental registrada en sección 7I |
| Riesgos y seguros | Matriz de riesgos, pólizas, coberturas, siniestros y recuperaciones | Capacidad futura; necesidad y jurisdicción pendientes (sección 7J) |
| Suministros y consumos | Servicios, medidores, lecturas, tarifas, prorrateos y eficiencia | Propuesta; alcance pendiente (sección 7K) |
| Gestión agrícola y agropecuaria | Fincas, parcelas, campañas, cultivos, labores, cosecha, ganadería, trazabilidad y costos | Vertical sectorial en estudio; alcance pendiente (sección 7L) |
| Planificación de demanda y abastecimiento | Previsión, necesidades netas, reposición, proveedores, transferencias y MRP | Propuesta transversal; métodos pendientes (sección 7M) |

## 6. Flujos transversales que el diseño debe cubrir

Los siguientes flujos son escenarios de referencia para comprobar que el sistema se concibe de forma integrada:

1. **Venta al contado:** documento de venta, existencias, medio de cobro, caja/banco y contabilidad.
2. **Venta a crédito:** documento, existencias, saldo del cliente, cobros posteriores y contabilidad.
3. **Cobro parcial:** aplicación al documento correcto, saldo pendiente, caja/banco y registro contable.
4. **Devolución:** referencia al documento original, cantidades devueltas, ajuste de inventario, devolución de dinero o crédito y reversión/ajuste contable.
5. **Compra y recepción:** proveedor, documento de compra, recepción parcial o total, existencias, costo, cuenta por pagar y contabilidad.
6. **Pago a proveedor:** aplicación a una o varias obligaciones, reducción de deuda, movimiento de caja/banco y contabilidad.
7. **Gasto:** clasificación, comprobante, medio de pago, dimensión de control y asiento correspondiente.
8. **Transferencia entre cuentas:** salida y entrada vinculadas, sin duplicar el movimiento económico.
9. **Inventario físico:** conteo, diferencias justificadas, valoración y ajustes controlados.
10. **Anulación o corrección:** conservar la operación original y documentar sus efectos correctivos.

Estos flujos deberán convertirse más adelante en especificaciones funcionales y pruebas de aceptación.

## 6A. Matriz preliminar de integración

Esta matriz expresa el comportamiento que ContaMovil ++ deberá diseñar. No describe una integración ya implementada en Everything ni funcionalidades ya construidas en ContaMovil ++. Los efectos contables concretos dependerán de las reglas, el método contable y la configuración de cada operación.

### 6A.1 Entidades compartidas

| Entidad común | La utilizan principalmente | Datos o relaciones que deben mantenerse coherentes |
|---|---|---|
| Tercero (cliente/proveedor) | Facturación, Compras, Gastos, Caja, Contabilidad | Identidad única, datos generales, roles, documentos y saldos por cobrar/pagar |
| Producto o servicio | Inventarios, Facturación, Compras, POS, Contabilidad | Código, descripción, unidad, impuestos, cuentas asociadas, estado y trazabilidad |
| Almacén/ubicación | Inventarios, Compras, POS, Mantenimiento | Existencias por ubicación, movimientos y responsables |
| Documento comercial | Facturación, Compras, Cobros/Pagos, Contabilidad | Número, fecha, tercero, líneas, moneda, vencimiento, estado y documentos relacionados |
| Cuenta contable | Contabilidad y módulos operativos | Clasificación, saldo derivado del mayor y referencias de contabilización |
| Caja/cuenta bancaria | Caja y Bancos, Cobros/Pagos, POS, Gastos, Contabilidad | Cuenta, moneda, movimientos, conciliaciones y cierres |
| Operación económica | Todos los módulos que generen efectos | ID único, origen, fecha, estado, referencias, efectos aplicados y reversos |
| Activo | Activos Fijos, Mantenimiento, Inventarios, Gastos, Contabilidad | Identidad, ubicación, responsable, costo, vida útil, depreciación e historial |

Un tercero puede desempeñar simultáneamente el papel de cliente y proveedor. No se deben crear dos personas maestras por tener roles comerciales distintos. Los saldos por cobrar y por pagar se calcularán por sus documentos y movimientos, no se editarán como cifras independientes.

### 6A.2 Matriz de operaciones y efectos

| Operación de origen | Efectos operativos | Efectos financieros/contables | Referencias y controles |
|---|---|---|---|
| Oferta aceptada / factura | Crear documento definitivo y mantener vínculo con la oferta | Reconocer ingreso, impuesto y cuenta por cobrar o cobro inmediato según corresponda | Oferta origen, factura destino, conversión única |
| Venta de productos | Reducir existencias; registrar salida y costo | Ingreso, impuesto, costo de venta, caja/banco o cuenta por cobrar | Factura, líneas, almacén, movimiento de stock y asiento vinculados |
| Cobro de cliente | Aplicar importe a una o varias deudas; actualizar saldo pendiente | Aumentar caja/banco y reducir cuentas por cobrar | Recibo, documentos aplicados, medio de pago y operación de origen |
| Devolución de venta | Reingresar mercancía cuando corresponda; registrar condición y ubicación | Reembolso o crédito al cliente; reversión/ajuste de ingreso, impuesto y costo | Documento original, líneas devueltas, devolución y movimiento compensatorio |
| Orden de compra | Reservar cantidades solicitadas y registrar proveedor/precios acordados | Por sí sola puede no generar asiento ni deuda | Orden, proveedor, instantánea de precios y cantidades |
| Recepción de compra | Aumentar existencias por cantidades realmente recibidas; actualizar costo | Reconocer inventario y obligación o cuenta transitoria según política | Orden, recepción, lote, ubicación, costo real y cantidades pendientes |
| Factura de proveedor | Vincular factura con recepción/orden; reconocer diferencias | Registrar inventario/gasto, impuestos y cuenta por pagar | Factura, recepción, proveedor y líneas; impedir doble reconocimiento |
| Pago a proveedor | Aplicar pago a una o varias facturas | Reducir caja/banco y cuentas por pagar | Recibo de pago, facturas aplicadas, importe y saldo restante |
| Gasto pagado | Registrar gasto y adjuntos; asignar categoría/centro de costo | Reconocer gasto/impuesto y salida de caja/banco o deuda | Comprobante, tercero, medio de pago y cuenta |
| Transferencia entre cuentas | Registrar salida y entrada relacionadas | Reclasificar fondos sin duplicar ingresos ni gastos | Una operación con dos movimientos vinculados |
| Ajuste de inventario | Registrar conteo, diferencia y motivo | Ajustar inventario y cuenta de diferencia según política | Conteo, existencia esperada, cantidad real, autorización y asiento |
| Apertura/cierre de caja | Registrar fondo, movimientos, ventas y conteo final | Conciliar efectivo esperado con efectivo contado; registrar diferencias autorizadas | Sesión diaria, arqueo, responsable, instantánea de cierre |
| Conciliación bancaria | Vincular líneas del extracto con movimientos registrados | Identificar diferencias y registrar ajustes explícitos cuando proceda | Extracto, línea, movimiento, estado conciliado y cierre |
| Mantenimiento de activo | Registrar orden, piezas, mano de obra, tiempo fuera de servicio | Capitalizar o reconocer gasto según naturaleza y política | Activo, orden, proveedor, piezas, factura y costo |
| Depreciación | Actualizar valor contable y calendario del activo | Reconocer gasto de depreciación y depreciación acumulada | Activo, período, método, cálculo y asiento |
| Anulación/corrección | Revertir efectos operativos aplicables sin borrar historia | Asientos o movimientos compensatorios | Operación original, motivo, autorización y operación correctiva |

### 6A.3 Reglas transversales obligatorias

1. **Identidad única:** un cliente/proveedor/producto/cuenta no se duplica porque lo utilicen varios módulos.
2. **Origen trazable:** cada documento o movimiento derivado conserva la referencia a la operación que lo originó.
3. **Una sola contabilización:** un mismo hecho económico no puede generar dos asientos por ser procesado desde dos módulos.
4. **Aplicaciones parciales:** pagos, cobros, recepciones y devoluciones admiten cantidades o importes parciales sin perder el saldo pendiente.
5. **Idempotencia persistente:** reintentar una operación no debe crear otro documento, movimiento o asiento.
6. **Coordinación transaccional:** los efectos que deban confirmarse juntos se guardan coordinadamente o se recuperan sin dejar estados intermedios visibles como definitivos.
7. **Historial protegido:** los documentos confirmados se corrigen mediante anulaciones, devoluciones o ajustes trazables, no mediante borrado silencioso.
8. **Estados derivados:** saldos, vencimientos y estados como parcial/pagado deben calcularse desde documentos y aplicaciones, evitando cifras duplicadas que puedan divergir.
9. **Reglas contables configurables:** el reconocimiento de inventario, gastos, impuestos, costos y activos debe seguir políticas contables explícitas.
10. **Conciliación independiente de contabilización:** conciliar un movimiento bancario no debe volver a contabilizarlo; solo confirma su correspondencia con el extracto.

### 6A.4 Límites detectados en Everything que no debemos reproducir

- Invoicing conserva sus propias facturas y pagos; Accounting tiene sus propios documentos y contabilización. La exportación contable no equivale a una operación integrada.
- Inventory registra órdenes y recepciones, pero la recepción no genera por sí misma la factura de proveedor ni la cuenta por pagar en Accounting.
- Accounting usa contactos y artículos propios; Inventory, Invoicing y POS mantienen sus propias listas de terceros y productos.
- POS mantiene productos, ventas, caja y movimientos de inventario propios; sus mecanismos de recuperación no constituyen una transacción compartida con Inventory y Accounting.
- Expense conserva sus propios gastos, categorías y extractos, con conciliación separada de la contabilidad.
- La conversión de una oferta a factura en Invoicing utiliza dos escrituras y mecanismos de reparación/reintento; no equivale a una transacción atómica entre todos los módulos.
- La recepción de órdenes de Inventory serializa cambios de stock y conserva su registro, pero no coordina por sí sola obligaciones y asientos de otros módulos.

Por tanto, ContaMovil ++ debe tener un único modelo compartido de operaciones y entidades, aunque la interfaz y las reglas especializadas permanezcan organizadas por módulos.

### 6A.5 Decisiones aún pendientes

- Determinar el momento exacto del reconocimiento contable de compras y recepciones, según el método y las políticas configuradas.
- Definir si se permitirá recibir mercancía sin factura, facturar antes de recibir o conciliar diferencias entre pedido, recepción y factura.
- Definir reglas para costos adicionales de adquisición, descuentos, devoluciones al proveedor y variaciones de precio.
- Determinar qué operaciones requieren autorización, doble aprobación o bloqueo por período cerrado.
- Definir el alcance inicial de caja, bancos, POS, activos y mantenimiento.
- Diseñar la política de inventario negativo, reservas, lotes, vencimientos y valoración.
- Especificar la recuperación ante cierre inesperado del proceso durante una operación multi-módulo.

## 6B. Diseño integrado de Compras e Inventario

Esta sección recoge el primer estudio detallado de los procesos de abastecimiento. Las reglas aquí descritas son criterios de diseño propuestos; las políticas contables definitivas y su configuración quedan pendientes de validación.

### 1. Separar los hechos del proceso

Una compra puede atravesar varios hechos distintos, que deben conservar identidad y referencias comunes sin confundirse:

1. **Solicitud o necesidad:** identifica qué hace falta y por qué. Puede originarse en mínimos, demanda, producción o solicitud manual.
2. **Orden de compra:** compromiso con el proveedor. Conserva proveedor, artículos/servicios, cantidades, unidad, precio pactado, moneda, descuentos, impuestos previstos, condiciones y fecha esperada. Por sí sola no aumenta existencias ni crea una deuda contabilizada.
3. **Recepción física:** deja constancia de lo que realmente llegó, cuándo, dónde, en qué condición y en qué cantidad. Puede ser parcial, completa, excedente o rechazada.
4. **Factura del proveedor:** reconoce el documento comercial recibido, sus importes, impuestos, cargos, vencimientos y diferencias respecto de lo pedido o recibido.
5. **Obligación por pagar:** representa el saldo exigible al proveedor, con aplicaciones parciales, anticipos, notas de crédito y vencimientos.
6. **Pago:** mueve dinero desde caja/banco y se aplica a una o varias obligaciones.
7. **Devolución al proveedor:** registra la salida física y su vínculo con la recepción y factura original; puede generar una nota de crédito o quedar pendiente de compensación.

Cada hecho debe tener su propio identificador, estado, fecha efectiva, fecha de registro, origen y relaciones. No se debe crear una factura ficticia para poder recibir mercancía ni registrar una deuda solo porque se emitió una orden.

### 2. Recepciones parciales, excedentes y faltantes

- Una orden puede tener varias recepciones, cada una con líneas, cantidades efectivas, ubicación, lote/serie cuando corresponda, condición y responsable.
- La cantidad pendiente se deriva de lo ordenado menos lo recibido y lo cancelado, con reglas explícitas para devoluciones y correcciones.
- El sistema debe impedir que una recepción supere lo pendiente sin autorización expresa. Un excedente autorizado debe quedar identificado y justificado, no ocultarse dentro de una recepción normal.
- Una entrega incompleta conserva el pedido abierto. El usuario puede mantener el saldo pendiente, modificar la fecha prevista o cerrar/cancelar justificadamente lo que no llegará.
- Mercancía dañada, vencida, en cuarentena o rechazada no debe incorporarse automáticamente a las existencias disponibles. Debe poder quedar en una ubicación/estado de inspección hasta su aceptación, devolución o baja.
- Las recepciones sin orden deben ser posibles solo como flujo controlado, con motivo, proveedor y autorización, para no bloquear operaciones legítimas ni perder trazabilidad.
- Una recepción corregida no se borra: se registra reversión o movimiento compensatorio vinculado al hecho original.

### 3. Reconocimiento contable y factura pendiente

Se propone distinguir la recepción física de la factura del proveedor mediante una cuenta transitoria configurable, por ejemplo **mercancías recibidas pendientes de facturar**:

- Al aceptar una recepción de inventario, se reconoce la existencia y su valor provisional, con contrapartida en la cuenta transitoria correspondiente, si la política contable adoptada así lo establece.
- Cuando llega la factura, se compara con la recepción y se reclasifica la obligación transitoria hacia cuentas por pagar, registrando impuestos, cargos y diferencias que correspondan.
- Si la factura llega antes que la mercancía, el documento puede registrarse como factura pendiente de recepción o compra en tránsito, sin aumentar existencias disponibles antes de la recepción física.
- Si pedido, recepción y factura no coinciden, el sistema conserva los tres valores y presenta la diferencia para revisión; no modifica silenciosamente el precio pactado ni la cantidad recibida.
- El pago cancela o reduce la obligación mediante su aplicación; no vuelve a reconocer el costo o la existencia.
- La cuenta transitoria debe poder conciliarse por proveedor, orden, recepción y factura, mostrando partidas abiertas y antigüedad.

Este esquema es una propuesta funcional, no una imposición de tratamiento contable universal. Las cuentas, el momento de reconocimiento y las excepciones deben configurarse conforme a las normas y políticas aplicables a la entidad.

### 4. Comparación de tres documentos

Para las compras que lo requieran, debe existir comparación entre:

- **Orden:** qué se autorizó comprar y a qué precio.
- **Recepción:** qué llegó realmente y fue aceptado.
- **Factura:** qué está cobrando el proveedor.

La comparación debe revisar cantidades, precios, descuentos, impuestos, cargos adicionales, moneda y unidad de medida. Debe admitir tolerancias configurables y exigir revisión cuando se excedan. No se debe bloquear toda compra por diferencias menores inevitables, pero tampoco permitir que una diferencia relevante se convierta en obligación o costo definitivo sin control.

### 5. Costo de adquisición y valoración

El costo del inventario no debe reducirse necesariamente al precio unitario de la orden. El diseño debe permitir identificar y distribuir, cuando corresponda, transporte, seguro, manipulación, aranceles y otros costos directamente atribuibles, así como separar impuestos recuperables de los que formen parte del costo.

- Guardar precio pactado, precio facturado, costo provisional de recepción y costo final asignado como valores diferenciados.
- Distribuir cargos adicionales mediante métodos configurables y documentados (por valor, cantidad, peso, volumen u otro criterio aplicable).
- Mantener el detalle de costo por recepción y lote, aunque el producto también muestre un costo resumido.
- Estudiar y decidir el método de valoración de existencias (por ejemplo, promedio ponderado o FIFO) antes de implementarlo. No asumir que el promedio móvil de Everything es suficiente para todos los escenarios.
- Las diferencias posteriores de factura, transporte o valoración deben generar ajustes trazables, sin reescribir el historial de movimientos.
- Conservar precisión decimal adecuada para cantidades, precios, tasas y distribuciones; no heredar el redondeo monetario fijo de dos decimales de Everything.

### 6. Devoluciones y notas de crédito

La devolución debe enlazar la salida física con la recepción original, los lotes afectados y, cuando exista, la factura del proveedor. Debe distinguirse entre devolución física, reclamación, sustitución y nota de crédito. Si la mercancía ya fue consumida o vendida, el sistema no debe permitir una salida ficticia de existencias: se registra la reclamación económica o el ajuste que corresponda. La nota de crédito reduce la obligación o genera saldo a favor, sin duplicar el efecto de inventario.

### 7. Lecciones concretas de Everything

- Inventory conserva órdenes con líneas históricas, proveedor, código y precio congelados al emitir el pedido.
- Admite recepción parcial por línea, recepción completa, cierre de faltantes y costos distintos para entregas específicas.
- La recepción actualiza existencias, costo promedio y actividad dentro de un mismo registro de operación recuperable; el journal permite reconstruir proyecciones si falla una escritura posterior.
- El modelo de lotes y ubicaciones aporta ideas útiles para rastrear dónde quedó la mercancía.
- El flujo revisado no integra por sí mismo factura de proveedor, cuentas por pagar, impuestos ni pago con Accounting.
- Su costo se redondea a dos decimales y la cantidad medida a tres; ContaMovil ++ deberá usar precisión definida por magnitud y política.
- La recepción permite cantidades superiores a las pendientes sin una autorización diferenciada; se propone corregir este límite.
- Sus recepciones de órdenes no solicitan datos de vencimiento para cada lote, por lo que generan lotes sin fecha conocida cuando el producto controla caducidad. ContaMovil ++ deberá capturar los datos disponibles en el momento de recibir.

### 8. Criterios de integración para ContaMovil ++

- Una recepción aceptada debe coordinar existencias, lotes, costo provisional, cuenta transitoria y auditoría en una operación recuperable.
- La factura debe enlazarse con una o varias recepciones y órdenes, y una recepción puede cubrirse con varias facturas cuando el proceso lo requiera.
- Las aplicaciones entre factura, nota de crédito, anticipo y pago deben ser parciales y trazables.
- Los efectos contables deben generarse una sola vez mediante identificadores de operación e idempotencia persistente.
- La anulación o corrección debe producir efectos compensatorios relacionados, no eliminar el hecho histórico.
- Las consultas deben permitir conocer pedido, recibido, aceptado, rechazado, facturado, pendiente de facturar, pagado y devuelto, sin mantener cifras duplicadas que puedan divergir.

### 9. Decisiones que siguen pendientes

1. Método de valoración de inventario y tratamiento de diferencias de costo.
2. Cuentas y reglas para mercancía recibida pendiente de factura y compras en tránsito.
3. Tratamiento de impuestos recuperables/no recuperables y cargos de adquisición.
4. Tolerancias y autorizaciones para excedentes, faltantes y diferencias de precio.
5. Recepciones sin orden y facturas sin recepción.
6. Tratamiento de mercancía en inspección, dañada, vencida o en cuarentena.
7. Devoluciones, sustituciones, notas de crédito y reclamaciones.
8. Reglas de compras de servicios y gastos que no generan existencias.

## 6C. Diseño integrado de Ventas y Devoluciones

Esta sección documenta la segunda ronda de análisis funcional. Las reglas constituyen criterios de diseño para el sistema integrado; el tratamiento fiscal y contable definitivo dependerá de las políticas y normas aplicables.

### 1. La venta como operación económica única

Una venta puede originar varios efectos relacionados, pero no equivalentes:

1. **Oferta o presupuesto:** propuesta comercial que no genera por sí sola ingreso, deuda ni movimiento de inventario.
2. **Pedido o aceptación:** compromiso del cliente. Puede reservar existencias si la política lo permite, pero reservar no equivale a entregar ni a vender.
3. **Preparación y entrega:** salida física de productos, con cantidades efectivamente entregadas, almacén, lotes y responsable.
4. **Factura o documento de venta:** reconoce el importe comercial, descuentos, impuestos, moneda y condiciones de pago.
5. **Cuenta por cobrar:** saldo exigible al cliente cuando la venta se realiza a crédito.
6. **Cobro:** entrada de dinero que se aplica total o parcialmente a una o varias deudas.
7. **Devolución, descuento posterior o nota de crédito:** corrige el efecto comercial original mediante referencias y movimientos compensatorios.
8. **Costo de venta:** reconoce el valor contable de las existencias que salieron, de acuerdo con el método de valoración adoptado.

Una venta al contado puede generar documento, ingreso, impuesto y entrada de efectivo en una operación coordinada. Una venta a crédito genera la cuenta por cobrar y el ingreso, aunque el dinero llegue después. No se debe reconocer el ingreso nuevamente cuando se cobra una factura ya contabilizada.

### 2. Venta de productos y servicios

- Las líneas deben identificar producto o servicio, cantidad, unidad, precio, descuento, tratamiento fiscal y cuenta/criterio contable aplicable.
- Para productos, la entrega debe enlazarse con los movimientos de inventario y el costo de las unidades efectivamente despachadas.
- Para servicios, no debe inventarse una salida de existencias; se aplican reglas de ingreso, costos y ejecución del servicio.
- El documento conserva una instantánea de descripción, código, unidad, precio, descuentos, impuestos y datos del cliente utilizados al emitirlo. Cambios posteriores en el catálogo no reescriben documentos históricos.
- Una factura puede contener varias líneas, distintos tratamientos fiscales y, cuando corresponda, entregas parciales relacionadas.
- Deben diferenciarse pedido, facturación y entrega: puede facturarse antes o después del despacho según el proceso, pero el sistema debe reflejar con precisión lo pendiente de entregar y lo pendiente de facturar.
- Una factura emitida no debe descontar inventario automáticamente si la mercancía aún no salió físicamente, salvo que la política del negocio defina expresamente otro evento de salida.
- Debe controlarse la disponibilidad y evitar existencias negativas accidentales. Si se permiten excepciones, deben requerir permiso, motivo y trazabilidad.

### 3. Contabilización de una venta

Como modelo de referencia, en una venta de productos a crédito pueden existir estos efectos:

- Débito a cuentas por cobrar por el total exigible.
- Crédito a ingresos por el importe neto de la venta.
- Crédito a impuestos por pagar por los tributos repercutidos, cuando corresponda.
- Débito al costo de ventas y crédito a inventario por el costo de los productos efectivamente entregados, conforme al método de valoración.

En una venta cobrada inmediatamente, el débito inicial será a caja, banco o cuenta de cobros pendientes de depositar, según el medio y el circuito de liquidación. En una venta a crédito, el cobro posterior reduce cuentas por cobrar y aumenta caja/banco; no vuelve a generar ingresos ni impuestos sobre la misma venta.

Los descuentos comerciales deben reflejarse en la base y presentación que corresponda. Deben distinguirse descuentos incluidos en la factura de descuentos concedidos después de emitirla. Los impuestos deben calcularse según la configuración fiscal aplicable, conservando tasas, bases, exenciones y redondeos utilizados en el documento.

### 4. Cobros, pagos divididos y aplicaciones

- Una factura puede recibir múltiples cobros parciales y conservar el saldo pendiente.
- Un cobro puede aplicarse a varias facturas del mismo cliente, con distribución explícita por documento.
- El cobro no aplicado debe permanecer como anticipo o saldo a favor del cliente, no perderse ni asignarse arbitrariamente.
- Deben admitirse pagos por efectivo, banco y otros medios configurados, incluidos cobros divididos cuando el proceso lo requiera.
- La suma de aplicaciones no puede superar el importe disponible del cobro ni el saldo aplicable de cada documento, salvo que el excedente se registre expresamente como anticipo.
- La fecha del cobro, la fecha valor bancaria, la fecha de aplicación y la fecha de registro pueden ser distintas y deben conservarse cuando el proceso lo necesite.
- Los estados de factura (pendiente, parcial, pagada, vencida, anulada, en disputa, incobrable) deben derivarse de sus documentos, aplicaciones, fechas y ajustes, evitando mantener estados duplicados e inconsistentes.
- Los saldos por moneda deben conservarse separados. Una conversión a moneda base debe guardar la tasa, fecha y criterio utilizados, además de permitir registrar diferencias de cambio cuando corresponda.

### 5. Devoluciones parciales y totales

Una devolución no debe tratarse como una nueva venta negativa sin vínculo con la venta original. Debe registrar:

- Documento de origen y líneas originales afectadas.
- Cantidad devuelta por línea, unidad, lote/serie y fecha.
- Motivo, condición de los productos y destino físico.
- Importe comercial que se revierte, descuentos e impuestos asociados.
- Si se devuelve dinero, se aplica una nota de crédito, se genera saldo a favor o se sustituye el producto.
- Usuario responsable, autorización y evidencia cuando sea necesaria.

La cantidad devuelta acumulada no puede superar la cantidad vendida y aún susceptible de devolución. En devoluciones parciales, el cálculo de importes, descuentos e impuestos debe distribuirse de forma acumulativa para evitar diferencias de redondeo o reembolsar dos veces la misma parte.

### 6. Reintegro físico y financiero no son lo mismo

- Si el producto vuelve en condiciones aptas y se acepta para la venta, se reincorpora al inventario mediante un movimiento vinculado a la devolución.
- Si está dañado, incompleto, vencido o pendiente de inspección, debe ir a cuarentena, reparación, merma o ubicación específica; no debe aumentar automáticamente las existencias disponibles.
- Si el producto no vuelve físicamente (por ejemplo, compensación comercial o reclamación de precio), no se registra una entrada ficticia de inventario.
- La nota de crédito reduce la deuda del cliente o crea saldo a favor; el reembolso de efectivo/banco es un movimiento financiero independiente.
- Si la factura aún no fue cobrada, una devolución puede reducir la cuenta por cobrar sin que exista una salida de dinero.
- Si ya se cobró, el reintegro debe limitarse a lo que corresponda y puede ser parcial. No se debe devolver dinero por encima del saldo reembolsable.
- La sustitución de un producto debe enlazar la devolución y la nueva entrega, conservando ambos movimientos y evitando duplicar ingreso o salida de existencias.

### 7. Costo de venta y valoración

- La salida de inventario debe conservar el costo aplicado en el momento de la entrega, según el método de valoración aprobado.
- La devolución de productos aptos debe recuperar el costo que corresponda a las unidades devueltas, preferentemente enlazando el costo original de salida cuando el método y la trazabilidad lo permitan.
- No se debe valorar una devolución al precio de venta ni al costo actual del catálogo si difiere del costo de la salida original.
- Diferencias por deterioro, pérdida de valor o imposibilidad de reincorporar mercancía deben reflejarse como ajustes separados y autorizados.
- Para ventas de servicios, comisiones u otros conceptos sin inventario, el costo se reconoce según su naturaleza y reglas propias.
- Los márgenes e informes deben basarse en ingresos netos, descuentos, devoluciones, impuestos excluidos del ingreso cuando corresponda y costo de venta; no solo en el total cobrado.

### 8. Lecciones concretas de Everything

**Invoicing**
- Calcula saldos a partir de pagos registrados y permite pagos parciales, recibos numerados y reembolsos negativos.
- Serializa los registros de pago por factura y vuelve a comprobar el límite reembolsable después de reservar el número del recibo.
- Limita el reembolso al total efectivamente pagado, neto de reembolsos anteriores.
- Conserva pagos eliminados temporalmente en una papelera recuperable y mantiene historial de recordatorios y documentos.
- Sus informes distinguen facturado de cobrado, antigüedad de saldos y prorrateo de impuestos según importes pagados.
- La integración con Accounting es principalmente una exportación de pagos; no constituye un único libro mayor ni una operación multi-módulo atómica.

**Accounting**
- Distingue factura de venta a crédito, recibo de venta cobrado directamente, cobro posterior, nota de crédito y recibo de reembolso.
- Su modelo de partida doble separa ingresos/impuestos, cuentas por cobrar y movimientos de efectivo.
- Admite aplicaciones de cobros a documentos y conserva importes no aplicados.
- El código revisado calcula postings contables y de caja por separado; es una referencia útil para distinguir devengo de movimiento monetario.
- No se debe asumir que esa lógica resuelve por sí sola la integración con el inventario ni el costo de los productos vendidos.

**POS**
- Admite pagos divididos, ventas pendientes/reanudables, devoluciones parciales por línea, saldo de cantidades reembolsables y registro de devoluciones en el período en que ocurren.
- Su cálculo de devolución limita cantidades a las aún reembolsables y distribuye importes acumulativamente para evitar devolver dos veces la misma parte.
- Permite decidir si la mercancía devuelta vuelve a existencias; la política debe refinarse para distinguir producto vendible, cuarentena y merma.
- Bloquea la devolución de una venta que aún no se ha sincronizado, porque el registro de la devolución podría persistir sin el historial original.
- Conserva la venta original y agrega referencias a la devolución, en lugar de borrarla.
- Mantiene su propia caja, catálogo, clientes y movimientos; no comparte un núcleo transaccional con Inventory y Accounting.

### 9. Criterios de integración para ContaMovil ++

- Una operación de venta debe tener un identificador común y relacionar documento, entrega, movimientos de inventario, costo, impuestos, cuenta por cobrar/cobro y auditoría.
- La emisión, entrega y cobro pueden ocurrir en fechas diferentes; cada evento produce solo los efectos que le corresponden.
- La contabilización de ingreso, impuesto y costo debe generarse una sola vez por el hecho económico aplicable.
- Las devoluciones deben crear relaciones explícitas con las líneas y cantidades originales y coordinar nota de crédito, reintegro físico, costo e impuestos.
- Los cobros deben poder aplicarse parcialmente a varios documentos, y las aplicaciones deben poder revertirse mediante operaciones trazables.
- La recuperación tras fallos no debe dejar una factura sin sus efectos necesarios ni repetir cobros, salidas de inventario o asientos.
- La venta de mostrador y la facturación tradicional deben utilizar el mismo núcleo de operaciones, aunque sus interfaces y pasos sean distintos.
- Los informes deben distinguir ventas emitidas, entregadas, cobradas, pendientes, devueltas y anuladas, evitando sumar dos veces la misma operación.

### 10. Decisiones que siguen pendientes

1. Evento exacto de reconocimiento de ingresos para cada tipo de venta y prestación de servicios.
2. Reglas para facturación anticipada, entregas parciales, reservas y ventas pendientes de despacho.
3. Método de valoración de inventario y cálculo del costo de venta.
4. Tratamiento fiscal de descuentos, devoluciones, anticipos y notas de crédito.
5. Política de reintegros: efectivo, banco, compensación, saldo a favor y sustituciones.
6. Tolerancias, autorizaciones y controles de existencias negativas.
7. Reglas para ventas en moneda extranjera y diferencias de cambio.
8. Integración de POS, caja, depósitos, comisiones y liquidaciones de medios de pago.

## 6D. Diseño integrado de Cuentas por Cobrar y Cuentas por Pagar

Esta ronda estudia el control de las obligaciones de clientes y proveedores. El objetivo es que los saldos se expliquen mediante documentos, pagos, créditos y aplicaciones identificables, no mediante cifras editables o registros duplicados.

### 6D.1 Conceptos que deben mantenerse separados

- **Documento por cobrar:** factura u otro documento válido que origina un derecho de cobro.
- **Documento por pagar:** factura de proveedor u otro documento que origina una obligación.
- **Cobro o pago:** movimiento de dinero recibido o entregado, con su fecha, importe, moneda, medio y cuenta de destino/origen.
- **Aplicación:** vínculo que indica qué parte de un cobro, pago, anticipo o crédito cancela qué documento.
- **Crédito disponible:** importe recibido o reconocido que todavía no se ha aplicado a una obligación concreta.
- **Saldo pendiente:** parte del documento que continúa abierta después de todas sus aplicaciones válidas.
- **Vencimiento:** fecha contractual o calculada en que debe cumplirse la obligación; no debe confundirse con la fecha de emisión, recepción o pago.

Un cobro no debe crear una segunda factura ni un pago a proveedor debe modificar el documento original. La aplicación conecta los registros y permite reconstruir el estado de cada obligación.

### 6D.2 Modelo de cobros y cuentas por cobrar

**Propuesto:** el sistema debe permitir:

- Registrar cobros totales o parciales de un cliente.
- Aplicar un mismo cobro a varias facturas, incluso cuando ninguna quede totalmente saldada.
- Recibir anticipos sin factura asociada y conservarlos como crédito disponible del cliente.
- Aplicar posteriormente el anticipo a una o varias facturas del mismo cliente.
- Mantener importes no aplicados cuando el cobro exceda las facturas pendientes, sin inventar una factura ni reconocer un ingreso adicional.
- Registrar notas de crédito y otros créditos del cliente, aplicándolos total o parcialmente.
- Deshacer una aplicación mediante una operación trazable, sin borrar el cobro ni alterar su importe original.
- Distinguir cobro recibido, cobro depositado y cobro conciliado; cada estado responde a un hecho diferente.

El saldo por cobrar de una factura se obtendrá del total exigible menos las aplicaciones válidas. El crédito disponible del cliente se obtendrá de los cobros y créditos todavía no aplicados, con su tratamiento contable correspondiente.

### 6D.3 Modelo de pagos y cuentas por pagar

**Propuesto:** aplicar los mismos principios a los proveedores:

- Registrar pagos totales y parciales de facturas.
- Distribuir un pago entre varias facturas del mismo proveedor.
- Registrar anticipos entregados antes de recibir la factura o la mercancía.
- Mantener pagos no aplicados como anticipos/créditos disponibles del proveedor.
- Aplicar posteriormente esos importes a facturas u obligaciones reconocidas.
- Registrar notas de crédito del proveedor y aplicarlas a una o varias facturas.
- Permitir pagos combinados o liquidaciones parciales sin perder el detalle por documento.
- Revertir aplicaciones de forma trazable, conservando el pago y el historial.
- Distinguir pago emitido, confirmado por el medio de pago y conciliado con banco/caja.

Un anticipo a proveedor no debe reducir arbitrariamente una cuenta por pagar que todavía no existe. Debe conservarse como activo o saldo anticipado según la política contable y aplicarse cuando corresponda.

### 6D.4 Reglas de aplicación y validación

1. Cada aplicación debe identificar el documento origen del saldo, el cobro/pago o crédito utilizado, el importe aplicado, la fecha y la operación que la registró.
2. Un cobro solo puede aplicarse a obligaciones del mismo cliente; un pago o crédito de proveedor, a obligaciones del mismo proveedor.
3. Una aplicación no puede superar el saldo pendiente del documento ni el crédito disponible del movimiento que se aplica.
4. La suma de aplicaciones de un cobro/pago no puede superar su importe válido; las notas de crédito tampoco pueden utilizarse por encima de su saldo disponible.
5. Deben admitirse aplicaciones parciales, múltiples y sucesivas, conservando el saldo remanente.
6. Los reintentos no pueden duplicar cobros, pagos, aplicaciones ni asientos.
7. Una modificación o anulación debe recalcular los saldos afectados y validar de nuevo las aplicaciones relacionadas.
8. No se deben eliminar documentos o movimientos que ya tengan aplicaciones confirmadas; se corregirán mediante reversos o movimientos compensatorios.
9. Las aplicaciones y sus reversos deben pertenecer a una única operación coordinada con los efectos contables y de caja/banco que correspondan.
10. La fecha de aplicación, la fecha del movimiento monetario y la fecha del documento deben conservarse por separado.

**Control adicional propuesto:** antes de confirmar una aplicación, mostrar el saldo disponible del movimiento y el saldo pendiente de cada documento. Si una operación deja crédito sin aplicar, informarlo claramente en lugar de descartarlo o distribuirlo silenciosamente.

### 6D.5 Vencimientos, estados y antigüedad de saldos

**Propuesto:** cada factura y obligación debe conservar fecha de emisión/registro, condiciones de pago, fecha de vencimiento y moneda. La fecha de vencimiento podrá calcularse desde los términos acordados, pero debe poder registrarse una fecha contractual explícita cuando corresponda.

Los estados deben derivarse de los importes y fechas, no mantenerse como cifras independientes:

- Borrador o pendiente de aprobación, cuando aplique.
- Abierto: saldo pendiente y aún no vencido.
- Parcial: tiene aplicaciones, pero conserva saldo pendiente.
- Vencido: conserva saldo pendiente y pasó su fecha de vencimiento.
- Pagado/cobrado: saldo pendiente igual a cero.
- Anulado: documento invalidado mediante el procedimiento correspondiente.
- En disputa o retenido: estado de control propuesto, sin confundirlo con pago o anulación.

Los informes de antigüedad deben poder calcularse a una fecha de corte y agrupar el saldo pendiente, por ejemplo, en no vencido, 1–30, 31–60, 61–90 y más de 90 días. Los intervalos definitivos serán configurables o aprobados durante el diseño.

El informe debe permitir consultar:
- Total pendiente por cliente o proveedor.
- Documentos y vencimientos individuales.
- Importe original, importe aplicado y saldo restante.
- Días de atraso a la fecha de corte.
- Créditos y anticipos no aplicados, presentados por separado.
- Moneda original y, si se habilita consolidación, su equivalente en moneda base con la tasa y fecha utilizadas.

Un saldo a favor no debe ocultarse dentro de una factura ni compensarse automáticamente con documentos de otro tercero.

### 6D.6 Estados de cuenta y seguimiento

**Propuesto:** generar estados de cuenta cronológicos por cliente y proveedor que muestren, como mínimo:

- Saldo inicial a la fecha seleccionada.
- Facturas, notas de débito/crédito y otros documentos.
- Cobros o pagos recibidos/emitidos.
- Aplicaciones concretas a cada documento.
- Reversiones, ajustes y anulaciones.
- Créditos y anticipos disponibles.
- Saldo final y documentos todavía pendientes.

Cada línea debe poder abrir su documento u operación de origen. El estado de cuenta es una vista derivada de los registros; no será una fuente paralela de saldos.

También se estudiarán recordatorios de vencimiento, promesas de pago, disputas y acuerdos de liquidación, sin asumir que todos deban formar parte de la primera versión.

### 6D.7 Compensaciones, notas de crédito y castigos

- Las notas de crédito de clientes y proveedores deben ser documentos identificables, vinculados al documento que corrigen cuando exista, y aplicables por partes.
- La devolución física de mercancía, la nota de crédito y el reintegro de dinero son hechos distintos que deben relacionarse, no confundirse.
- La compensación entre cuentas por cobrar y por pagar de un mismo tercero requiere una operación explícita, autorización y soporte; no debe realizarse automáticamente por el mero hecho de compartir identidad.
- Las compensaciones entre terceros diferentes no se permitirán como regla general sin una relación jurídica y autorización documentadas.
- Un descuento, condonación o castigo de deuda no es un cobro. Debe registrarse como ajuste específico, con motivo, autorización y efecto contable.
- Los anticipos y saldos a favor deben poder devolverse, aplicarse o mantenerse disponibles según el procedimiento autorizado, sin transformarse silenciosamente en ingresos o gastos.

### 6D.8 Lecciones concretas de Everything

**Accounting — `src/accounting/src/lib/txn.js` y `src/accounting/src/lib/store.js`**

- Distingue facturas, pagos, facturas de proveedor, pagos a proveedor, notas de crédito y créditos de proveedor.
- Los cobros y pagos contienen una lista de aplicaciones a documentos, por lo que un movimiento puede liquidar varias obligaciones.
- Calcula en una vista derivada los importes totales, aplicaciones acumuladas, saldos abiertos y vínculos entre documentos y movimientos.
- Comprueba que una aplicación no exceda el saldo disponible y que el tercero coincida; también limita el uso de notas de crédito y créditos de proveedor a su importe.
- Conserva importes no aplicados como crédito pendiente del tercero. En el esquema de caja, la parte no aplicada mantiene su tratamiento en cuentas por cobrar o pagar hasta que se aplique.
- Distingue base contable de devengo y base de caja; los informes y asientos deben respetar la base seleccionada.
- Define condiciones de pago y vencimientos, y deriva estados como abierto, parcial, vencido y pagado.
- La revisión también muestra límites que deben verificarse y corregirse al diseñar nuestro modelo: importes en centavos enteros, dos decimales, y aplicaciones almacenadas como vínculos dentro de transacciones sin constituir por sí solas un registro independiente de asignaciones y reversos con garantías de atomicidad multi-módulo.

**Invoicing — `src/invoicing/src/lib/store.js`**

- Registra pagos parciales por factura, recibos numerados y reembolsos negativos.
- Serializa los registros de pago de una misma factura y vuelve a validar el límite de reembolso después de esperar la reserva del número del recibo.
- Limita el reembolso a lo efectivamente cobrado, neto de reembolsos anteriores.
- Mantiene pagos eliminados temporalmente en una papelera recuperable.
- Su estructura está centrada en pagos de una factura; no sustituye un submayor integrado que permita distribuir libremente un cobro entre varias facturas, proveedores y créditos.
- La exportación de pagos hacia Accounting no equivale a una única operación económica compartida.

**Conclusión:** Everything aporta reglas valiosas para aplicaciones, saldos, anticipos, vencimientos y controles de sobreaplicación, pero ContaMovil ++ debe elevarlas a un modelo común de obligaciones y asignaciones. Los saldos por cobrar y pagar deben poder explicarse desde sus documentos y movimientos relacionados, sin duplicar el registro del dinero ni la contabilización.

### 6D.9 Criterios propuestos para ContaMovil ++

- Mantener un submayor de obligaciones por cobrar y por pagar, conectado con el núcleo contable y los terceros maestros compartidos.
- Registrar cobros, pagos, créditos y aplicaciones como hechos identificables y trazables.
- Permitir asignaciones parciales y múltiples, anticipos y saldos disponibles.
- Derivar saldos y estados desde documentos, aplicaciones y reversos confirmados.
- Proteger las aplicaciones contra exceso, duplicación, tercero incorrecto y concurrencia.
- Coordinar en una sola operación los cambios necesarios en obligaciones, caja/bancos, créditos y contabilidad.
- Mantener moneda, escala decimal, tasa de cambio y redondeo según reglas explícitas; no adoptar el límite global de dos decimales de Everything.
- Distinguir deuda, crédito disponible, dinero recibido/entregado, conciliación y castigo.
- Proporcionar antigüedad de saldos y estados de cuenta reconstruibles a una fecha de corte.
- Conservar el historial y permitir auditoría desde el saldo hasta los documentos y movimientos de origen.

### 6D.10 Decisiones pendientes

1. Definir políticas de anticipos de clientes y proveedores y las cuentas contables que los representarán.
2. Establecer reglas de aplicación automática sugerida frente a aplicación manual confirmada.
3. Determinar si se admitirán compensaciones entre saldos de cliente y proveedor del mismo tercero y bajo qué autorizaciones.
4. Definir tratamiento de diferencias de cambio, pagos en moneda distinta y redondeos.
5. Establecer períodos, tolerancias y permisos para modificar aplicaciones después de cierres contables.
6. Definir procedimientos de castigo, condonación, disputas y acuerdos de pago.
7. Aprobar los intervalos de antigüedad, estados y formato de los estados de cuenta.
8. Especificar reversión, recuperación y pruebas de concurrencia para cobros, pagos y aplicaciones múltiples.

## 6E. Diseño integrado de Cierres y Períodos Contables

Esta sección estudia cómo proteger la integridad de la información una vez revisada y cerrada una etapa contable. El cierre debe ser un proceso verificable y controlado, no solo un filtro de fechas ni una opción que impida editar algunos documentos.

### 6E.1 Períodos contables y calendario

**Propuesto:** el sistema debe manejar períodos contables explícitos, con fechas inicial y final, estado, responsable y referencias a sus comprobaciones. La configuración debe contemplar:

- Ejercicio fiscal y fecha de inicio, que no necesariamente coinciden con el año natural.
- Períodos mensuales y trimestrales dentro del ejercicio.
- Cierre anual, vinculado a los períodos que lo componen.
- Períodos especiales de ajuste, si la política contable lo requiere.
- Fechas de bloqueo y fechas de corte diferenciadas cuando resulte necesario.

Un período podrá estar abierto, en revisión, cerrado provisionalmente, cerrado definitivamente o reabierto mediante autorización. Los nombres y transiciones definitivos se concretarán al diseñar permisos y flujos.

El sistema debe identificar el período por la fecha contable efectiva de cada operación, sin confundirla con fecha de captura, modificación, emisión, recepción o conciliación.

### 6E.2 Proceso de cierre mensual

**Propuesto:** el cierre mensual debe guiar al responsable mediante una lista de comprobaciones, con resultado, evidencia, observaciones y responsable cuando corresponda:

1. Revisar operaciones pendientes, documentos incompletos y movimientos sin clasificar.
2. Verificar que las facturas, cobros, pagos, gastos, compras y movimientos de inventario del período estén registrados.
3. Revisar cuentas por cobrar y pagar, vencimientos, anticipos y saldos no aplicados.
4. Conciliar caja, bancos y otros medios de pago hasta la fecha de corte.
5. Revisar inventarios, diferencias, mercancías en tránsito y operaciones pendientes de recepción/facturación.
6. Revisar impuestos, retenciones y obligaciones relacionadas, cuando apliquen.
7. Revisar activos, depreciaciones y gastos acumulados, cuando esos módulos estén habilitados.
8. Ejecutar comprobaciones del libro diario, mayor, balance de comprobación y estados financieros.
9. Investigar saldos anómalos, cuentas transitorias y diferencias sin justificar.
10. Generar el informe de cierre y registrar la aprobación.

No todas las comprobaciones serán obligatorias para todas las empresas: dependerán de los módulos activados y de la configuración contable. Una comprobación omitida debe quedar identificada, no presentarse como realizada.

### 6E.3 Cierre provisional y definitivo

Se propone distinguir dos etapas:

- **Cierre provisional:** indica que el período fue revisado y queda protegido frente a modificaciones ordinarias, pero permite completar la revisión autorizada y corregir incidencias antes de la aprobación final.
- **Cierre definitivo:** registra la aprobación y aplica las restricciones de edición correspondientes. Toda excepción posterior requiere un procedimiento autorizado y deja evidencia.

El cierre debe conservar una ficha con período, fechas, usuario responsable, fecha/hora, estado, comprobaciones, observaciones, informes generados y versión de las reglas/configuración relevantes. Si hay más de un responsable, debe poder registrarse quién preparó y quién aprobó.

### 6E.4 Bloqueo de operaciones y dependencias

**Propuesto:** el bloqueo debe considerar el efecto completo de una operación, no solo la fecha del registro que el usuario intenta editar.

- Impedir modificaciones, eliminaciones o anulaciones ordinarias de operaciones contabilizadas en períodos cerrados.
- Impedir que una operación abierta altere indirectamente registros o saldos de un período cerrado.
- Revisar dependencias: aplicaciones de cobros/pagos, depósitos, conciliaciones, movimientos de inventario, documentos de origen y asientos derivados.
- No permitir que cambiar la fecha de un documento sea un mecanismo para eludir el bloqueo.
- Mantener diferenciadas la fecha económica y la fecha de registro/corrección.
- Permitir operaciones posteriores legítimas —por ejemplo, cobrar en un período abierto una factura de un período cerrado— sin reescribir la historia del período anterior.
- Validar el período y los permisos en el núcleo de operaciones, no únicamente en la interfaz.

Una operación multi-módulo debe respetar el mismo criterio de cierre en todos sus efectos. Si una parte no puede registrarse sin modificar un período cerrado, la operación debe detenerse o seguir un flujo explícito de ajuste; nunca dejar efectos parciales.

### 6E.5 Correcciones después del cierre

El cierre no debe convertir un error en algo imposible de corregir, pero tampoco permitir que se reescriba silenciosamente la historia.

**Propuesto:**

- En períodos abiertos, corregir mediante edición controlada cuando no se haya comprometido la trazabilidad.
- En períodos cerrados, utilizar reversos, notas de ajuste o asientos correctivos en un período abierto, según la naturaleza del error y las reglas contables.
- Conservar el registro original, el motivo de la corrección, la referencia al documento/operación original, el usuario, la fecha de registro y la aprobación.
- Distinguir la fecha del hecho original de la fecha en que se registra su corrección.
- Si una corrección requiere afectar legalmente un período ya declarado, permitir una reapertura excepcional, con autorización y evidencia, en lugar de trasladar automáticamente todos los errores al período actual.
- Recalcular saldos y efectos derivados sin borrar ni duplicar los movimientos originales.

Las correcciones deben coordinar documentos, submayores, inventario, caja/bancos y Contabilidad General. No se admitirán correcciones manuales independientes en cada módulo.

### 6E.6 Reapertura excepcional

**Propuesto:** reabrir un período será una acción privilegiada, no una opción ordinaria de edición.

La solicitud deberá registrar:
- Período solicitado y alcance de la reapertura.
- Motivo y documentación de respaldo.
- Usuario solicitante y usuario que autoriza.
- Fecha/hora de autorización y duración o condición de la excepción.
- Operaciones permitidas y restricciones que continúan vigentes.
- Cambios realizados durante la reapertura.
- Nueva revisión y aprobación del cierre.

Debe poder configurarse una autorización de doble control para períodos definitivos o ejercicios ya presentados. Al terminar, el período vuelve a cerrarse y se genera una nueva versión del expediente de cierre, sin sobrescribir la evidencia anterior.

### 6E.7 Cierre anual y resultado del ejercicio

El cierre anual requiere reglas propias y no debe confundirse con el cierre mensual ni con el simple bloqueo de una fecha.

**Propuesto:** contemplar:
- Revisión final de ingresos, gastos, costos, impuestos y ajustes del ejercicio.
- Verificación de cuentas patrimoniales, saldos iniciales y continuidad con el ejercicio siguiente.
- Determinación del resultado del ejercicio y su tratamiento según la política contable aplicable.
- Asientos de cierre y apertura, cuando correspondan.
- Conservación de estados financieros y balance de comprobación de cierre.
- Traslado controlado de saldos patrimoniales al nuevo ejercicio.
- Protección del ejercicio cerrado y referencia entre el asiento de apertura y los saldos de cierre anteriores.

No se debe asumir una única regla universal para distribuir o transferir resultados: las cuentas, reservas, pérdidas acumuladas, impuestos y demás destinos dependerán del marco contable y la configuración aprobada. La automatización debe basarse en reglas explícitas y revisables.

### 6E.8 Conciliaciones, inventario y comprobaciones transversales

El cierre contable debe apoyarse en las comprobaciones de los módulos relacionados:

- **Caja y bancos:** conciliaciones terminadas o diferencias justificadas, cheques y transferencias pendientes, depósitos en tránsito y saldos por cuenta.
- **Cuentas por cobrar/pagar:** documentos vencidos, saldos no aplicados, anticipos, créditos, disputas y conciliación de submayores con las cuentas de control del mayor.
- **Inventario:** cantidades y valoración, conteos físicos, ajustes aprobados, lotes, mercancías en tránsito y diferencias entre recepción y factura.
- **Activos fijos:** altas, bajas, depreciación y conciliación con cuentas contables, cuando el módulo exista.
- **Impuestos:** bases, créditos, débitos, pagos y saldos pendientes.
- **Operaciones integradas:** ausencia de operaciones incompletas, duplicadas o pendientes de recuperación.

Las diferencias no deben ocultarse mediante asientos automáticos sin explicación. Toda regularización debe indicar origen, motivo, responsable y autorización.

### 6E.9 Auditoría e historial de cambios

**Propuesto:** mantener un historial protegido de eventos relevantes, separado de las vistas operativas y de los datos que el usuario puede editar.

Cada evento importante debe poder registrar:
- Identificador de evento y de operación económica.
- Entidad y registro afectados.
- Acción realizada y motivo.
- Estado anterior y posterior, o una diferencia suficiente para reconstruir el cambio.
- Usuario o actor responsable y fecha/hora.
- Dispositivo o sesión cuando sea pertinente y no comprometa la privacidad.
- Referencia a autorización, período, reverso o corrección relacionada.

Deben quedar auditados, como mínimo, creación, modificación, anulación, reversión, aplicación/desaplicación de saldos, conciliación, cierre, reapertura, cambio de configuración contable y restauración de copias.

El historial no debe poder alterarse mediante la edición normal de registros. Si una corrección de auditoría fuera necesaria, debe generar un evento nuevo que explique la rectificación. La conservación, cifrado, exportación y protección frente a manipulación deben definirse para el entorno local y el modelo de seguridad de la aplicación.

### 6E.10 Copias de seguridad y recuperación

Un cierre debe poder conservarse y verificarse incluso ante pérdida o daño del dispositivo.

**Propuesto:**
- Crear copias de seguridad coherentes que incluyan datos, configuración, identificadores, relaciones, historial y evidencias necesarias.
- Validar integridad y versión del esquema antes de restaurar.
- Evitar restauraciones parciales que dejen operaciones multi-módulo incompletas.
- Registrar cuándo se creó, verificó y restauró una copia.
- Proteger las copias con el mecanismo de cifrado aprobado para la aplicación.
- Permitir consultar o exportar el expediente de cierre y sus informes.
- Definir procedimientos de recuperación ante interrupciones durante una operación, cierre, reapertura o restauración.

La copia de seguridad no sustituye al historial de auditoría ni el cierre sustituye a la copia. Son controles complementarios.

### 6E.11 Lecciones concretas de Everything

**Accounting — `src/accounting/src/lib/store.js`, `src/accounting/src/lib/txn.js`, `src/accounting/src/lib/ledger.js` y `src/accounting/README.md`**

- Tiene una fecha de cierre global (`closeDate`) que bloquea la edición ordinaria de transacciones fechadas hasta ese día.
- La validación considera tanto la fecha nueva como la fecha anterior de una transacción editada, evitando eludir el bloqueo cambiando la fecha.
- La eliminación y anulación revisan operaciones dependientes. La anulación conserva el documento y su número, pero neutraliza su efecto; la eliminación devuelve información para poder restaurar el registro y sus dependencias.
- Permite una excepción específica: aplicar o retirar un crédito de un período cerrado sobre documentos de períodos abiertos, siempre que el resto del crédito permanezca sin cambios y los documentos afectados estén abiertos.
- El README describe conciliaciones bancarias con guardado, finalización, historial, reversión de la última conciliación e informe de transacciones conciliadas que se modificaron posteriormente.
- El mayor y los informes se derivan de las transacciones y sus apuntes; admite consultas por período y balance a una fecha.
- El código revisado no muestra un flujo completo de cierre mensual/anual con checklist, aprobación, expediente versionado y reapertura de doble autorización.
- El método `batch()` agrupa escrituras y notificaciones dentro del almacén, pero las escrituras individuales se envían al mecanismo de persistencia por separado. Agrupar cambios en una sola notificación no demuestra atomicidad durable ante una interrupción.
- El README menciona un registro de cambios recientes, pero la documentación revisada no permite tratarlo como un libro de auditoría inmutable y completo.

**Conclusión:** el bloqueo por fecha, la protección de dependencias y la anulación reversible son patrones útiles. Sin embargo, ContaMovil ++ necesita un proceso formal de cierre y un historial de auditoría protegido, y debe asegurar la consistencia durable de operaciones coordinadas más allá de agrupar notificaciones o escrituras.

### 6E.12 Criterios propuestos para ContaMovil ++

- Manejar períodos mensuales, trimestrales y anuales con fechas y estados explícitos.
- Separar revisión, cierre provisional, cierre definitivo y reapertura autorizada.
- Integrar una lista de comprobaciones adaptada a los módulos activos.
- Aplicar bloqueos desde el núcleo común y a todas las dependencias de una operación.
- Registrar correcciones posteriores mediante reversos o ajustes trazables.
- Mantener la continuidad entre cierre y apertura de ejercicios.
- Proteger los eventos de auditoría contra modificación ordinaria.
- Coordinar el cierre con conciliaciones, inventario, obligaciones, impuestos y demás módulos habilitados.
- Garantizar que los cambios multi-módulo y las restauraciones sean recuperables y coherentes.
- Mantener informes y expedientes de cierre consultables sin alterar los registros históricos.

### 6E.13 Decisiones pendientes

1. Definir calendario fiscal, duración de períodos y tratamiento de períodos especiales.
2. Determinar qué comprobaciones serán obligatorias según el tipo de empresa y módulos activos.
3. Establecer responsables, permisos y reglas de doble aprobación.
4. Definir qué operaciones posteriores pueden registrarse sin reabrir un período.
5. Aprobar los procedimientos de ajuste, reversión y reapertura.
6. Determinar las reglas de cierre anual, resultado del ejercicio y asientos de apertura.
7. Definir contenido, retención, exportación y protección del historial de auditoría.
8. Especificar garantías de atomicidad, recuperación y restauración de datos.
9. Determinar los informes y documentos que integrarán el expediente de cierre.

## 6F. Diseño integrado de Caja, Bancos y Conciliación

### 6F.1 Una sola realidad financiera

Caja, bancos, cobros, pagos y contabilidad no deben mantener saldos independientes. Cada movimiento económico tendrá una identidad única en el núcleo común y producirá los efectos que correspondan en las cuentas financieras, los documentos relacionados y el libro mayor.

Se distinguirán, sin duplicar su información:

- **Cuenta financiera:** cuenta contable que representa efectivo, banco, caja menor, cuenta de pago o tarjeta de crédito.
- **Caja física:** fondo de efectivo bajo custodia de una persona, terminal o punto de venta. Puede tener sesiones de apertura y cierre.
- **Cuenta bancaria:** cuenta mantenida en una entidad financiera, con saldo contable y movimientos del extracto.
- **Medio de pago:** efectivo, transferencia, cheque, tarjeta u otro canal. El medio describe cómo se liquidó una operación; no sustituye la cuenta donde se recibe o entrega el dinero.
- **Movimiento financiero:** entrada, salida, transferencia, depósito, retiro, comisión, ajuste o liquidación, siempre enlazado con su origen y sus efectos.

Una caja física puede estar asociada a una cuenta contable de efectivo, pero no constituye por sí sola otro saldo contable independiente. Una tarjeta de crédito debe conservar su naturaleza de obligación y no confundirse con una cuenta bancaria.

### 6F.2 Operaciones que deben compartir el núcleo

Como mínimo, se contemplarán los siguientes flujos:

1. **Cobro en efectivo:** cancela total o parcialmente la cuenta por cobrar, aumenta la caja correspondiente y genera el efecto contable una sola vez.
2. **Cobro por banco o transferencia:** cancela la obligación y aumenta la cuenta bancaria seleccionada, conservando referencia, fecha y comprobante.
3. **Pago en efectivo:** reduce caja, cancela o reduce la obligación correspondiente y registra el destino contable.
4. **Pago desde banco:** reduce la cuenta bancaria y aplica el pago a la factura, proveedor, gasto u obligación que corresponda.
5. **Depósito de efectivo:** reduce la caja física y registra el dinero en tránsito hasta confirmar su entrada en el banco. La confirmación bancaria completa el traslado; no crea un segundo ingreso.
6. **Retiro bancario:** reduce el banco y aumenta la caja o fondo receptor, mediante una transferencia enlazada.
7. **Transferencia entre cuentas:** registra origen y destino como partes de una sola operación, con referencias comunes y sin reconocer ingresos o gastos ficticios.
8. **Comisiones e intereses:** se registran como conceptos propios, relacionados con el movimiento bancario que los originó.
9. **Liquidación de tarjetas y plataformas:** separa ventas, importes retenidos, comisiones, devoluciones y neto depositado; evita contabilizar de nuevo la venta al recibir la liquidación.
10. **Gastos menores y movimientos de caja:** se relacionan con su comprobante, responsable, motivo y cuenta de destino.

Las operaciones podrán ser parciales o combinar varios medios de pago. El sistema conservará la distribución de importes y comprobará que la suma de sus componentes coincida con el total liquidado.

### 6F.3 Apertura, custodia y cierre de caja

Cada sesión de caja tendrá, como mínimo:

- Identificador, caja física, responsable y período de trabajo.
- Fecha y hora de apertura, fondo inicial y moneda.
- Entradas y salidas no asociadas directamente a ventas.
- Ventas, cobros, devoluciones y pagos clasificados por medio.
- Traspasos entre cajas, entregas a tesorería y depósitos pendientes.
- Efectivo esperado, conteo real, diferencia y fecha/hora de cierre.
- Estado de la sesión y registro de autorizaciones o incidencias.

El efectivo esperado se calculará desde los movimientos confirmados de la sesión, sin aceptar como autoridad una cifra enviada por la pantalla. El fondo inicial no es ingreso del período y no debe sumarse otra vez a las ventas.

El conteo podrá desglosarse por denominaciones cuando resulte útil. Se conservarán el importe esperado, el contado y la diferencia. Las diferencias positivas o negativas no se ocultarán ni se incorporarán automáticamente a ventas: requerirán una causa y, según las reglas que se definan, un ajuste a una cuenta autorizada.

Una sesión cerrada conservará una instantánea de sus cifras y movimientos. Una devolución o corrección posterior no reescribirá silenciosamente el cierre anterior: se registrará en la sesión o período que corresponda y mantendrá el vínculo con la operación original.

### 6F.4 Movimientos de caja y correcciones

Cada entrada o salida manual incluirá importe, dirección, fecha efectiva, motivo, responsable y referencia cuando exista. Se distinguirán los movimientos con efecto monetario de los eventos de control que no mueven dinero, como abrir el cajón sin venta.

Los errores se corregirán mediante movimientos compensatorios enlazados al original, no mediante la edición destructiva de un movimiento ya confirmado. Las anulaciones conservarán motivo, autor, fecha y autorización.

Los traspasos entre cajas tendrán origen y destino, y no podrán crear ni destruir efectivo en el conjunto de cajas. Si la entrega se realiza físicamente en momentos distintos, podrá existir un estado intermedio de efectivo en tránsito.

### 6F.5 Extractos y movimientos bancarios

La importación de extractos deberá admitir formatos habituales disponibles y permitir revisar el mapeo de columnas antes de incorporar los datos. Cada línea importada conservará cuenta, fecha, fecha valor si existe, descripción, importe, moneda, referencia bancaria y datos originales relevantes.

El proceso tendrá estados claramente diferenciados:

- Pendiente de revisión.
- Coincidencia sugerida.
- Vinculada a una operación existente.
- Incorporada como nueva operación.
- Excluida con motivo.
- En conflicto o pendiente de resolución.

La detección de duplicados utilizará identificadores bancarios cuando existan y, en su ausencia, una huella estable construida con datos de la línea. Reimportar un extracto no podrá duplicar operaciones ya procesadas.

Las reglas automáticas podrán sugerir categorías, contactos, cuentas o tratamientos según cuenta, dirección, descripción e importe. Una regla no debe contabilizar silenciosamente una línea de forma irreversible: su automatización, límites y autorizaciones deberán ser configurables.

Las coincidencias propuestas considerarán cuenta, importe, dirección, fecha y estado de la operación. El sistema impedirá vincular una misma operación a varias líneas incompatibles o procesar dos veces una misma línea. Se permitirán coincidencias divididas o agrupadas cuando el caso económico lo justifique, con importes y referencias explícitos.

### 6F.6 Conciliación bancaria

La conciliación comparará el saldo contable de la cuenta con el saldo final del extracto a una fecha determinada. Debe distinguirse entre:

- **Importado:** la línea existe en el extracto.
- **Vinculado o registrado:** la línea ya tiene una operación identificada en los libros.
- **Liquidado/compensado:** el movimiento ha sido confirmado por el banco o por el medio de pago, cuando esa información esté disponible.
- **Conciliado:** el movimiento ha sido incluido en una conciliación finalizada.

El proceso incluirá saldo inicial, fecha de corte, saldo final del extracto, movimientos seleccionados, operaciones pendientes y diferencia calculada. Se podrá guardar un borrador y continuar después.

No se forzará el cierre de una conciliación con diferencias sin mostrar su causa y solicitar el tratamiento autorizado. Un ajuste, comisión o interés será una operación contable identificable, no una cifra que modifique artificialmente el saldo de conciliación.

Al finalizar, se conservará una instantánea de las operaciones incluidas y de sus importes en ese momento. Cualquier modificación posterior deberá aparecer como discrepancia y requerir revisión. La reversión de una conciliación no borrará su historia: quedará registrada como reversión o reapertura autorizada, con motivo y trazabilidad.

La conciliación bancaria no sustituye el arqueo físico de caja. Ambos controles se relacionan mediante depósitos, retiros y movimientos en tránsito, pero verifican hechos diferentes.

### 6F.7 Integración con ventas, cobros, pagos y contabilidad

- Una venta no se vuelve a reconocer como ingreso cuando el banco liquida el cobro.
- Un cobro aplicado a una factura reduce su saldo y aumenta la cuenta financiera elegida; no crea una segunda venta.
- Un pago a proveedor reduce la obligación y la cuenta financiera; no duplica el gasto ni la compra.
- Un depósito enlaza el efectivo entregado con el abono bancario posterior.
- Las comisiones de tarjeta o banco se reconocen separadamente del importe bruto de la venta o cobro.
- Los pagos divididos generan componentes enlazados a la misma operación, con sus cuentas, importes y estados.
- Una devolución conserva la relación con la venta y con el medio de reintegro; el movimiento de efectivo o banco no se confundirá con la devolución física de inventario.
- Los saldos de caja, bancos, cuentas por cobrar, cuentas por pagar y libro mayor deberán poder compararse y explicarse desde las operaciones de origen.

Las vistas de Caja, Bancos, POS, Cobros y Pagos podrán tener funciones distintas, pero consultarán y registrarán sobre el mismo modelo de operaciones. Ninguna tendrá un libro de saldos paralelo.

### 6F.8 Operaciones pendientes, trabajo sin conexión y recuperación

Las operaciones locales deberán poder conservarse de forma segura cuando no exista conexión, sin depender de un servicio remoto para consultar o registrar la actividad ordinaria.

Cada operación pendiente tendrá un identificador estable, estado, origen y clave de idempotencia. Al reintentarse, el sistema comprobará si sus efectos ya fueron aplicados para evitar duplicados. Los movimientos de caja no podrán quedar fuera de la cola de recuperación si la venta relacionada sí se conserva.

La confirmación de una operación que afecta varias áreas deberá ser coordinada: o quedan registrados todos los efectos requeridos, o el sistema conserva un estado pendiente recuperable y no presenta la operación como completamente confirmada. Los respaldos y restauraciones deberán mantener juntos las sesiones de caja, movimientos, depósitos, líneas de extracto, conciliaciones y referencias contables.

### 6F.9 Controles, permisos y períodos cerrados

Se deberán definir permisos diferenciados para abrir/cerrar caja, registrar entradas y salidas, autorizar diferencias, anular movimientos, importar extractos, vincular líneas, finalizar conciliaciones y revertirlas.

Los controles incluirán límites de efectivo, fondos máximos, doble autorización para diferencias o movimientos sensibles cuando corresponda, separación de funciones, comprobantes, historial de cambios y alertas de operaciones pendientes.

Los cierres de períodos deberán considerar también sesiones de caja, depósitos en tránsito, conciliaciones incompletas, movimientos bancarios pendientes y efectos relacionados. Una corrección posterior al cierre se realizará mediante ajuste o reverso autorizado, conservando tanto la fecha del hecho como la fecha de registro de la corrección.

### 6F.10 Lecciones concretas de Everything

**Accounting**

- Mantiene cuentas de efectivo, banco y tarjeta dentro del plan contable y un registro por cuenta con saldo acumulado y estado liquidado/conciliado.
- Importa extractos CSV y OFX, permite revisar cada línea, incorporarla, vincularla a operaciones existentes, tratar pagos de facturas y excluir líneas.
- Omite líneas ya importadas y ofrece reglas por cuenta, dirección, descripción e importe.
- Sugiere coincidencias por cuenta, importe y cercanía de fecha, evitando operaciones ya vinculadas o conciliadas.
- Distingue líneas marcadas como compensadas de operaciones conciliadas: una operación puede figurar como compensada y todavía no estar incluida en una conciliación final.
- La conciliación conserva identificadores e importes históricos, permite borradores, finalización, revisión de historial y reversión de la última conciliación.
- Las transferencias, depósitos, pagos de tarjetas y fondos no depositados tienen tipos de operación diferenciados.
- Límite: el método `batch()` agrupa notificaciones, pero las escrituras de cada registro se persisten individualmente. No equivale a una transacción durable atómica.
- Límite: determinados flujos registran primero la operación y después el vínculo con la línea bancaria o la conciliación. Un fallo en el segundo paso puede dejar efectos parciales que ContaMovil ++ debe evitar.

**POS**

- Mantiene sesiones de caja por día con fondo inicial, entradas y salidas, ventas, devoluciones, propinas y efectivo esperado.
- Calcula el cierre a partir de las ventas y movimientos registrados, guarda el efectivo contado y la diferencia, y conserva una instantánea del resumen para que un cambio posterior no reescriba el informe cerrado.
- Corrige errores de caja mediante movimientos compensatorios y registra incluso aperturas del cajón sin venta.
- Permite pagos divididos y distingue propinas de ingresos por venta.
- Dispone de una cola local para ventas terminadas cuando falla la conexión, con identificadores para evitar duplicados.
- Límite: caja, ventas, existencias y clientes de POS tienen persistencia propia y no forman un único modelo con Accounting.
- Límite: la cola offline protege las ventas, pero no convierte por sí sola todos los movimientos de caja en operaciones integradas recuperables.

**Conclusión de la auditoría:** son patrones valiosos de control, conciliación, trazabilidad y continuidad. No debemos copiar la separación de libros ni la persistencia por escrituras independientes. ContaMovil ++ debe coordinar caja física, bancos, documentos, inventarios y contabilidad desde una operación común.

### 6F.11 Criterios propuestos para ContaMovil ++

1. Un solo registro financiero por hecho económico, con referencias cruzadas a sus documentos y módulos.
2. Caja física, cuenta contable y medio de pago serán conceptos relacionados, pero no intercambiables.
3. Todo movimiento tendrá origen, destino, fecha, moneda, importe, responsable, estado y trazabilidad.
4. Depósitos, retiros y transferencias no generarán ingresos o gastos ficticios.
5. El cierre de caja conservará una instantánea verificable y las diferencias tendrán tratamiento explícito.
6. Importar, vincular y conciliar líneas bancarias serán estados distintos.
7. La deduplicación y la idempotencia serán persistentes, no dependerán únicamente de la pantalla o del dispositivo.
8. Los cierres y las reversiones conservarán el historial; no se borrarán operaciones confirmadas para corregir errores.
9. Las operaciones multi-módulo deberán coordinar sus efectos y recuperarse sin duplicar ni perder registros.
10. Los saldos de caja, bancos y mayor deberán poder conciliarse desde el historial de operaciones.

### 6F.12 Decisiones pendientes

- Si las sesiones de caja se organizarán por día, turno, terminal o una combinación configurable.
- Si una persona podrá custodiar varias cajas y cómo se registrarán los traspasos.
- Tratamiento de fondos iniciales, fondos fijos, caja menor y reposiciones.
- Cuentas contables para faltantes, sobrantes, efectivo en tránsito, comisiones e intereses.
- Reglas de autorización y límites para diferencias de caja, anulaciones y reversiones.
- Formatos bancarios y mecanismos de importación que se admitirán inicialmente.
- Algoritmo de identificación de duplicados cuando el banco no proporcione un identificador único.
- Tratamiento de depósitos pendientes, cheques, transferencias no confirmadas y pagos en tránsito.
- Conciliación de tarjetas, plataformas y liquidaciones con comisiones o retenciones.
- Reglas para conciliaciones con diferencias, reaperturas y correcciones posteriores al cierre.
- Alcance inicial de POS y de la gestión de múltiples cajas, bancos y monedas.
- Políticas de operación offline, sincronización local y recuperación ante fallos.
- Permisos, doble autorización y conservación de evidencias según el contexto de uso.

## 6G. Diseño integrado de Activos Fijos y Depreciación

### 6G.1 El activo como entidad y como saldo contable

Un activo fijo no puede reducirse a una cuenta del plan contable ni a una ficha descriptiva. Cada bien deberá contar con un registro individual o por componentes homogéneos, vinculado a sus documentos de origen y a las cuentas que representan su valor, depreciación acumulada y deterioro.

Se distinguirán:

- **Ficha del activo:** identidad, descripción, clase, ubicación, custodio, responsable, estado, número de inventario, serie, fabricante y demás datos físicos o administrativos.
- **Valor contable:** costo reconocido, componentes, depreciación acumulada, deterioro, valor neto en libros y movimientos de valor.
- **Datos fiscales:** base fiscal, método y vida útil fiscal, incentivos o reglas particulares, cuando el marco aplicable los requiera.
- **Historial operativo:** mantenimiento, reparaciones, inspecciones, traslados, asignaciones, seguros y documentación.
- **Trazabilidad documental:** solicitud, orden, recepción, factura, pago, contrato, acta de puesta en servicio, mejoras, venta o baja.

La ficha identifica el bien; el libro mayor refleja su valor agregado por cuentas. Ambos deben poder conciliarse. Ninguna pantalla de activos mantendrá un saldo paralelo independiente de la contabilidad.

### 6G.2 Clasificación y alcance

El diseño deberá permitir clasificar, al menos, bienes muebles, equipos, maquinaria, vehículos, mobiliario, edificios, instalaciones y otros activos de uso duradero. También se estudiará el tratamiento de activos intangibles, terrenos, activos en construcción y activos biológicos, sin asumir que todos pertenecerán a la primera versión.

Cada clase podrá definir cuentas y políticas por defecto, pero las reglas contables y fiscales deberán ser configurables según la normativa y el tipo de entidad. El sistema no impondrá una vida útil, tasa o método universal.

Se distinguirán los activos propios, arrendados, recibidos en comodato, bajo custodia y de terceros. La posesión física no demuestra por sí sola la propiedad ni el reconocimiento contable. Los contratos de arrendamiento y sus posibles activos y pasivos asociados requerirán reglas específicas según el marco contable elegido.

### 6G.3 Alta y reconocimiento inicial

El alta podrá originarse en:

- Compra directa de un bien.
- Recepción de una compra de inventario que se destina a uso propio.
- Construcción, fabricación o montaje interno.
- Aporte de propietarios, donación, transferencia o incorporación autorizada.
- Regularización documentada de un bien existente.

El proceso deberá enlazar el activo con su origen y evitar que el mismo importe permanezca simultáneamente como inventario, gasto y activo fijo. Una factura de proveedor podrá incluir varias unidades o componentes y dar origen a varios registros de activos, conservando el reparto del costo y la referencia al documento original.

El costo inicial podrá incluir precio de adquisición y costos directamente atribuibles a dejar el bien en condiciones y ubicación para su uso previsto, de acuerdo con la política contable aplicable. Descuentos, impuestos recuperables, financiación, gastos posteriores y costos no atribuibles deberán tratarse mediante reglas explícitas, no mediante una suma indiscriminada.

Se contemplarán anticipos, recepción pendiente de factura, activos en tránsito y obras en curso. Mientras el bien no esté disponible para su uso, su costo podrá permanecer en una cuenta de construcción o montaje en proceso. La transferencia a la clase definitiva se realizará al cumplirse las condiciones de puesta en servicio, con fecha, evidencia y autorización.

### 6G.4 Ficha, componentes y ciclo de vida

La ficha conservará código interno, descripción, clase, ubicación, responsable, custodio, proveedor, documento de origen, fecha de adquisición, fecha de puesta en servicio, serie o identificación física, estado y adjuntos.

Un activo complejo podrá dividirse en componentes significativos cuando tengan vidas útiles, patrones de consumo o sustituciones diferentes. La sustitución de un componente deberá permitir dar de baja su valor contable anterior e incorporar el nuevo, evitando mantener ambos valores.

Los movimientos de ubicación, responsable, custodia o estado no modificarán por sí solos el valor contable. Se conservará el historial de cada cambio, con fecha efectiva y responsable.

### 6G.5 Depreciación contable

La depreciación distribuirá sistemáticamente el importe depreciable durante la vida útil estimada del activo o componente. Como mínimo, el cálculo considerará:

- Costo reconocido y componentes.
- Valor residual estimado.
- Importe depreciable.
- Fecha en que queda disponible para su uso.
- Vida útil y unidad de medida.
- Método de depreciación.
- Convención de inicio y fin del cálculo.
- Frecuencia y período de contabilización.
- Cambios posteriores de estimaciones y su fecha de aplicación.

Se estudiarán métodos como línea recta, saldo decreciente y unidades de producción o uso. La selección dependerá del patrón de consumo de beneficios económicos, no de una preferencia visual ni de una tasa fija universal.

El cálculo deberá contemplar altas durante el período, activos totalmente depreciados que continúan en uso, suspensiones justificadas, componentes, cambios de vida útil, valor residual y bajas parciales. La depreciación no comenzará automáticamente en la fecha de factura si el bien aún no está disponible para su uso.

Cada período generará un detalle reproducible por activo y componente. La contabilización será identificable, equilibrada y vinculada al cálculo que la originó. Una segunda ejecución del mismo período no podrá duplicar el gasto ni la depreciación acumulada.

### 6G.6 Estimaciones, deterioro y revaluación

La vida útil, el valor residual y el método podrán revisarse cuando existan evidencias que lo justifiquen. Los cambios de estimación deberán conservar el valor anterior, el nuevo, el motivo, la autorización y la fecha desde la que se aplican. No se reescribirá silenciosamente la depreciación de períodos cerrados.

Se estudiará el reconocimiento de deterioros, pérdidas por daño, obsolescencia o reducción recuperable del valor, así como las reversiones permitidas por el marco contable aplicable. La revaluación, cuando proceda, tendrá un tratamiento separado de la depreciación ordinaria y deberá respetar las políticas de la clase de activo.

Los eventos de seguro, siniestro, reparación, desuso o pérdida física podrán iniciar una revisión, pero no modificarán automáticamente el valor contable sin evaluación y autorización.

### 6G.7 Mantenimiento, reparaciones y mejoras

El historial de mantenimiento deberá relacionarse con el activo correspondiente, órdenes de trabajo, piezas, servicios, proveedores, responsables, costos y comprobantes.

Se diferenciarán:

- **Mantenimiento y reparación ordinarios:** conservan el bien en condiciones de funcionamiento y, por regla general, se reconocen como gasto del período según la política aplicable.
- **Mejoras o sustituciones capitalizables:** incrementan beneficios futuros, capacidad, calidad o vida útil y pueden incorporarse al valor del activo cuando cumplen los criterios de reconocimiento.
- **Inspecciones y mantenimiento preventivo:** generan historial operativo y costos; no se capitalizan automáticamente por estar asociados a un activo.
- **Sustitución de componentes:** puede requerir baja del componente sustituido y alta del nuevo.

La clasificación requerirá criterios y límites configurables, revisión de la naturaleza económica del trabajo y autorización cuando corresponda. El hecho de consumir piezas del inventario no determinará por sí solo si el costo es gasto o mejora capitalizable.

### 6G.8 Traslado, venta y baja

El ciclo de vida deberá admitir traslado, cambio de custodio, puesta fuera de servicio, venta, donación, pérdida, destrucción y baja por obsolescencia.

La baja conservará fecha efectiva, causa, autorización, documento, importe recibido si existe, costos de disposición, valor neto en libros y resultado de la operación. El costo histórico y la depreciación acumulada se retirarán de las cuentas correspondientes. La diferencia entre contraprestación neta y valor contable dará lugar al resultado que corresponda según las reglas aplicables.

Una venta de activo no se confundirá con una venta ordinaria de inventario. La operación deberá relacionar el comprobante de venta, cobro, salida física, baja del activo y resultado contable sin duplicar ingresos o movimientos financieros.

Las bajas parciales y la sustitución de componentes deberán ser posibles sin eliminar el historial del activo principal. Una baja anulada o corregida se resolverá mediante reverso trazable y no mediante borrado de la operación original.

### 6G.9 Integración transversal

- **Compras y proveedores:** la orden, recepción, factura y obligación originan o completan el costo del activo; se evita duplicar inventario o gasto.
- **Inventario:** un bien comprado para comercialización que se destina a uso interno debe transferirse mediante una operación identificable a la categoría de activo correspondiente.
- **Caja y Bancos:** los pagos, anticipos, préstamos, depósitos y cobros por venta se registran en sus cuentas financieras; la depreciación no genera salida de efectivo.
- **Contabilidad General:** altas, transferencias, depreciaciones, deterioros, revaluaciones y bajas generan los asientos correspondientes una sola vez.
- **Mantenimiento:** órdenes, piezas, mano de obra, inspecciones y reparaciones se vinculan al activo y se clasifican como gasto o mejora conforme a reglas autorizadas.
- **Cuentas por pagar:** la factura del proveedor conserva su saldo y sus aplicaciones aunque el bien ya esté recibido o puesto en servicio.
- **Presupuestos y proyectos:** se podrá identificar inversión aprobada, costo comprometido, costo ejecutado y desviación por proyecto o centro de costo.
- **Auditoría y períodos:** las altas, cambios de estimación, contabilizaciones, traslados, autorizaciones y bajas respetan los cierres y dejan evidencia.

### 6G.10 Informes, conciliación y control físico

Se contemplarán registros de activos, altas y bajas del período, movimientos de costo, depreciación por período, depreciación acumulada, valor neto en libros, activos totalmente depreciados en uso, activos sin ubicación o custodio, obras en curso y conciliación entre subregistro y mayor.

El inventario físico de activos permitirá verificar existencia, identificación, estado, ubicación y responsable. Las diferencias no modificarán automáticamente el registro contable: generarán incidencias para investigación, autorización y ajuste documentado.

Los informes podrán consultarse a una fecha histórica y reproducir los valores a esa fecha. Se conservarán los parámetros y resultados de los cálculos utilizados en cada cierre.

### 6G.11 Lecciones concretas de Everything

**Accounting**

- El plan contable contempla una clase de cuenta `fixedAsset`, una cuenta de ejemplo para activos fijos, otra para depreciación acumulada y una cuenta de gasto de depreciación.
- El balance general agrupa las cuentas de tipo activo fijo, y el flujo de efectivo clasifica movimientos de activos como actividades de inversión.
- Las cuentas permiten registrar saldos y movimientos contables, pero no constituyen un subregistro por bien.
- En los tipos y generadores de asientos revisados no se identificó un ciclo específico de altas, depreciación periódica, cambios de estimación, deterioro, revaluación y baja. Un asiento manual puede registrar importes, pero no sustituye un módulo de activos ni su calendario.
- La estructura contable sirve como referencia para la relación entre costo, depreciación acumulada, gasto y resultado de baja, no como implementación funcional suficiente.

**Fleet**

- La ficha de vehículos conserva propiedad, fecha de puesta en servicio, vida útil operativa estimada en meses o lecturas, valor de reventa estimado, fecha y precio de compra.
- Mantiene historial de combustible, mantenimiento, reparaciones, piezas, órdenes de trabajo, asignaciones y gastos.
- El informe de costo total de propiedad suma compra y costos operativos y resta el valor estimado de reventa. Es una medida de gestión y no calcula depreciación contable.
- Las vidas útiles y recordatorios de Fleet se orientan al mantenimiento por tiempo o medidor, no a la asignación sistemática del importe depreciable.
- La compra de vehículos y el historial operativo no generan por sí solos un alta contable coordinada con Accounting.

**Property Management**

- Aporta un libro mayor de doble partida y dimensiones para relacionar operaciones con propiedades, unidades, contratos y proveedores.
- Permite clasificar compras y gastos en cuentas, pero en la estructura funcional revisada no se identificó un subregistro general de activos con depreciación y baja.
- Sus órdenes de mantenimiento, facturas y costos vinculados a propiedades pueden inspirar la trazabilidad de trabajos, pero no reemplazan el ciclo de vida contable de un activo.

**Conclusión de la auditoría:** Everything aporta datos operativos y cuentas contables de referencia, pero no un módulo general de Activos Fijos. ContaMovil ++ deberá diseñar este ciclo y conectarlo al núcleo común, en lugar de considerar suficiente una cuenta de activo o un informe de costos.

### 6G.12 Criterios propuestos para ContaMovil ++

1. Cada activo o componente tendrá identidad persistente y trazabilidad documental.
2. El subregistro de activos y el mayor contable deberán conciliarse a cualquier fecha.
3. La adquisición, recepción, capitalización y puesta en servicio serán etapas diferenciadas.
4. La depreciación se calculará por activo/componente con parámetros explícitos y reglas configurables.
5. La contabilización será idempotente y coordinada con el cierre del período.
6. Se distinguirán depreciación contable y fiscal, sin mezclar bases ni calendarios.
7. Mantenimiento, reparación y mejora tendrán tratamientos diferentes y justificados.
8. Deterioros, revaluaciones, cambios de estimación y bajas conservarán su historial.
9. La venta o baja del activo coordinará documento, cobro, salida física y resultado contable.
10. La verificación física generará incidencias y ajustes autorizados, nunca cambios silenciosos.
11. Los informes deberán ser reproducibles y conservar sus parámetros de cálculo.
12. El diseño será suficientemente flexible para activos muebles, inmuebles, equipos y otras clases que se aprueben.

### 6G.13 Decisiones pendientes

- Alcance inicial: activos tangibles, intangibles, terrenos, obras en curso y activos biológicos.
- Marcos contables y fiscales que se soportarán, así como sus diferencias y prioridades.
- Umbral de capitalización y tratamiento de bienes de bajo valor o vida corta.
- Métodos de depreciación, convenciones de inicio, frecuencia y calendario.
- Tratamiento de componentes, sustituciones y bajas parciales.
- Cuentas contables por clase y reglas de contabilización.
- Costo inicial, impuestos, intereses, costos atribuibles y anticipos.
- Obras en curso, fabricación propia y activos recibidos sin factura definitiva.
- Deterioro, revaluación, seguros y pérdidas.
- Tratamiento de arrendamientos, comodatos y activos de terceros.
- Reglas para mejoras, reparaciones y mantenimiento.
- Autorizaciones, inventarios físicos, evidencia y doble control.
- Migración de activos ya existentes y saldos iniciales de costo y depreciación acumulada.
- Integración del módulo con presupuestos, proyectos, centros de costo y mantenimiento.

## 6H. Diseño integrado de Contabilidad de Costos y Presupuestos

### Objetivo y alcance

La contabilidad de costos debe explicar cuánto cuesta operar, prestar un servicio, ejecutar un proyecto o producir un bien; dónde se originan esos costos, quién responde por ellos y cómo se comparan con lo planificado. El presupuesto debe servir para planificar, autorizar, controlar y revisar, no convertirse en un registro financiero paralelo.

Se distinguen tres planos relacionados, pero no intercambiables:

- **Contabilidad financiera:** registra los hechos económicos en el libro mayor, con sus cuentas, fechas, importes y documentos de origen.
- **Contabilidad de gestión y costos:** clasifica y analiza esos hechos por centros de responsabilidad, actividades, productos, servicios, proyectos, órdenes de trabajo o producción y otros objetos de costo.
- **Presupuestación:** registra previsiones aprobadas y sus revisiones; permite compararlas con ejecución, compromisos y pronósticos.

Los tres planos deben compartir identificadores y trazabilidad, pero conservar su finalidad y reglas. Una asignación analítica no debe crear por sí sola un segundo gasto ni duplicar un asiento contable.

### Hallazgos de la auditoría de Everything

**Accounting**

- La aplicación mantiene un libro mayor de partida doble y permite clasificar líneas de facturas, gastos y cuentas por pagar en cuentas contables.
- Conserva en los documentos datos históricos de cuentas de artículos e impuestos para que los cambios posteriores no reescriban períodos anteriores.
- Sus informes de resultados, mayor, balance y otros estados se calculan desde los apuntes contables.
- Las líneas pueden conservar referencias como contacto y cliente facturable, pero en el modelo revisado no se identificó un sistema general de centros de costos, proyectos u órdenes de producción con distribución de costos indirectos.
- Los importes se manejan en centavos enteros y no deben trasladarse sin adaptar la precisión decimal requerida por ContaMovil ++.

**Property Management**

- Dispone de presupuestos anuales asociados a una propiedad y líneas por cuenta contable.
- Cada línea puede utilizar un importe mensual uniforme o una lista de doce importes mensuales.
- El informe de presupuesto frente a ejecución compara los apuntes reales de las cuentas de ingresos y gastos, filtrados por propiedad y período.
- La desviación se presenta con signo favorable positivo: mayor ingreso real que presupuestado o menor gasto real que presupuestado.
- El libro mayor conserva dimensiones de propiedad y unidad; las facturas de proveedores pueden distribuir líneas por propiedad/unidad y los pagos mantienen esa distribución.
- Es una referencia útil para presupuestos segmentados y dimensiones analíticas, pero su modelo no equivale a una estructura empresarial general de centros de costos ni a un sistema de costos de producción.

**Field Service**

- Las cotizaciones estiman beneficios utilizando el costo unitario de productos o servicios.
- Los trabajos disponen de una vista de rentabilidad que contempla costo de líneas, mano de obra obtenida de partes de horas y gastos vinculados al trabajo.
- Las líneas permiten separar cantidad, precio de venta y costo unitario; las hojas de tiempo registran horas por trabajador y pueden asociarse a un trabajo.
- Es una referencia para costear servicios y trabajos concretos, aunque sus cálculos monetarios usan centavos y su aplicación mantiene datos propios, sin integración contable transversal con Accounting.

**Fleet**

- Las órdenes de trabajo y entradas de servicio separan mano de obra y piezas.
- La mano de obra se calcula por horas y tarifa o mediante un costo fijo; las piezas conservan cantidad y costo unitario.
- Al completar una orden, se registra el servicio, se resuelven incidencias/recordatorios y se descuentan las piezas utilizadas.
- Los informes calculan costos de combustible, mantenimiento y otros gastos por vehículo, costos por distancia y costo total de propiedad durante la vida útil.
- Aporta patrones de costeo operativo y consumo de materiales, pero no un modelo general de costos empresariales ni depreciación contable de activos.

**Conclusión de la auditoría:** Everything aporta ejemplos aprovechables de presupuesto por dimensión, rentabilidad de trabajos y costos operativos. En los módulos inspeccionados no se encontró un ciclo integrado de centros de costos, distribución general de gastos indirectos, costos de producción, trabajo en proceso y costo unitario de producción. Estas capacidades deberán diseñarse para ContaMovil ++ y no considerarse resueltas por copiar uno de esos módulos.

### Modelo propuesto para ContaMovil ++

**1. Centros de costos y objetos de costo**

- Permitir una estructura jerárquica de centros de costos, con código, nombre, responsable, vigencia, estado y centro superior.
- Diferenciar el centro de responsabilidad del objeto cuyo costo se calcula. Un centro puede acumular gastos; un proyecto, servicio, producto, orden de trabajo, orden de producción, cultivo/campaña o activo puede recibir costos.
- Mantener dimensiones compartidas y reutilizables: sucursal, departamento, área, actividad, proyecto, contrato, producto/servicio, almacén, activo y orden.
- No obligar a que toda operación tenga un centro de costos. Definir qué operaciones requieren dimensión, cuáles la permiten y cómo se tratan las excepciones.
- Permitir distribuciones entre varios centros u objetos cuando exista una regla documentada, conservando el importe original y el detalle de la distribución.

**2. Clasificación de costos**

- Distinguir costos directos e indirectos, fijos y variables, controlables y no controlables, así como costos de período y costos incorporables al producto o servicio.
- Registrar materiales, mano de obra, servicios contratados, uso de equipos, depreciación y otros componentes.
- Mantener separadas la cuenta contable, la naturaleza del costo, el centro responsable y el objeto de costo. Una cuenta contable no sustituye estas dimensiones.
- Conservar cantidades, unidades de medida, tarifas, costos unitarios, moneda y precisión aplicable, además del importe monetario.
- Diferenciar costo presupuestado, estándar, estimado y real. No reemplazar el costo histórico real por un estándar actualizado.

**3. Distribución de costos indirectos**

- Definir reglas configurables de distribución por período, con origen, centros emisores y receptores, base de reparto, tasa o ponderación, vigencia y autorización.
- Considerar bases como horas de trabajo, horas-máquina, unidades producidas, superficie, consumo, volumen, personal u otra magnitud justificable.
- Permitir distribuciones escalonadas cuando un centro auxiliar presta servicios a otros centros.
- Conservar la versión de la regla, la base utilizada, los importes distribuidos y los redondeos; los residuos deben asignarse de manera determinista.
- Evitar ciclos de distribución y dobles aplicaciones.
- La distribución analítica debe ser trazable y no generar nuevos gastos financieros. Si una política exige reclasificar apuntes del mayor, esa reclasificación será una operación contable explícita y balanceada.

**4. Costeo de productos, servicios y producción**

- Integrar materiales y consumos con Inventario, respetando lotes, unidades, almacenes, devoluciones y método de valoración que finalmente se apruebe.
- Integrar mano de obra con partes de trabajo/tiempo y sus tarifas, distinguiendo horas productivas, improductivas, extraordinarias y tiempos indirectos cuando corresponda.
- Incorporar servicios externos, uso de equipos, mantenimiento y depreciación de activos cuando sean atribuibles.
- Permitir órdenes de producción o trabajo con materiales previstos y reales, operaciones, mano de obra, costos indirectos, cantidades producidas, mermas, desperdicios, subproductos y resultados.
- Diferenciar costos acumulados en proceso de los costos transferidos a productos terminados; no reconocer como inventario un gasto que no cumpla los criterios contables aplicables.
- Calcular costo unitario a partir de cantidades e importes acumulados, conservando la precisión interna y la política de redondeo.
- Comparar costo estándar/estimado con costo real y explicar variaciones por precio, consumo, rendimiento, tarifa, eficiencia y volumen cuando los datos estén disponibles.
- Tratar producción agrícola, pecuaria u otros procesos sectoriales como una posible ampliación especializada; sus reglas, unidades, ciclos, cosechas, activos biológicos y criterios de valoración requieren investigación propia y no deben imponerse al modelo general sin aprobación.

**5. Presupuestos**

- Permitir presupuestos por ejercicio y período, con líneas por cuenta, centro de costos y dimensiones u objetos seleccionados.
- Admitir importes anuales, mensuales uniformes y distribuciones mensuales diferentes; contemplar presupuestos por cantidad y precio cuando el tipo de operación lo justifique.
- Mantener versiones, escenarios y revisiones: borrador, revisión, aprobado, vigente, sustituido y cerrado, con responsable, fecha, motivo y autorización.
- Permitir presupuestos operativos, de inversión y de caja, relacionados pero no intercambiables.
- Definir límites, tolerancias y alertas; distinguir aviso, bloqueo y autorización excepcional. Una orden o gasto no debe bloquearse automáticamente hasta definir las políticas y permisos.
- Distinguir presupuesto aprobado, compromisos pendientes (por ejemplo, órdenes autorizadas), ejecución real y pronóstico al cierre.
- Comparar por período y acumulado: presupuesto, comprometido, real, saldo disponible, desviación absoluta y porcentual.
- Conservar el presupuesto vigente en cada momento y la versión que autorizó una operación; una modificación posterior no debe reescribir el control histórico.

**6. Integración transversal**

- **Contabilidad General:** los importes reales se obtienen de los apuntes del mayor; las dimensiones analíticas deben acompañar la operación y sus apuntes cuando correspondan.
- **Compras y Proveedores:** solicitudes y órdenes autorizadas pueden generar compromisos presupuestarios; recepción y factura actualizan el estado y el costo real sin duplicar el gasto.
- **Inventarios:** los consumos de materiales alimentan el costo del objeto receptor; las entradas, salidas, transferencias y devoluciones conservan origen y valoración.
- **Ventas y Facturación:** ingresos, descuentos, devoluciones y costo de venta se relacionan con producto, servicio, proyecto o centro cuando proceda.
- **Caja y Bancos / CxP / CxC:** pagos y cobros actualizan tesorería y saldos, pero no vuelven a contabilizar un costo o ingreso ya reconocido.
- **Activos Fijos:** depreciación y costos de mantenimiento pueden atribuirse a centros u objetos; las mejoras capitalizables deben distinguirse de gastos de mantenimiento.
- **Personal y operaciones:** partes de tiempo y tarifas alimentan costos de mano de obra, evitando crear gastos o nóminas duplicadas.
- **Proyectos, órdenes de trabajo y producción:** reciben costos de las operaciones de origen y muestran acumulación, avance, costo previsto y real.
- **Auditoría y cierres:** distribuciones, revisiones presupuestarias, cambios de dimensión, ajustes y cierres deben quedar autorizados y trazables.

**7. Informes y control**

- Presupuesto frente a ejecución por cuenta, centro, proyecto, producto/servicio y período.
- Costos por centro, objeto, actividad, orden y unidad producida.
- Costos directos/indirectos, fijos/variables y análisis de contribución cuando proceda.
- Rentabilidad por producto, servicio, cliente, contrato o proyecto, distinguiendo facturación, cobro y costo.
- Variaciones de precio, consumo, rendimiento, mano de obra, distribución y volumen.
- Compromisos pendientes, saldo presupuestario, proyección de cierre y tendencias.
- Conciliación entre costos analíticos, inventario en proceso/terminado y cuentas del mayor.
- Informes reproducibles a una fecha de corte, con detalle hasta los documentos y operaciones que originaron cada importe.

### Reglas de integridad y criterios de aceptación

- Un hecho económico se registra una sola vez; sus dimensiones y relaciones se propagan por referencias comunes.
- Las operaciones de distribución, cierre de costos y transferencia de producción deben ser idempotentes, trazables y recuperables.
- Una operación que afecta inventario, producción, costos y contabilidad debe coordinar sus efectos como una unidad lógica, sin dejar estados parciales.
- Los costos reales deben poder rastrearse hasta su documento, movimiento, tiempo, consumo o asiento de origen.
- Las reglas de distribución, tarifas, métodos de valoración y versiones presupuestarias deben conservar vigencia histórica.
- Las correcciones posteriores se realizan mediante reversos o ajustes autorizados, no alterando silenciosamente períodos cerrados.
- Las sumas distribuidas deben coincidir exactamente con el importe de origen conforme a la política de precisión y redondeo.
- Los informes de costos deben poder conciliarse con el mayor y con los subregistros operativos correspondientes.
- No se impondrá una única estructura de centros de costos, un método de valoración o una política de presupuesto a todos los tipos de organización.

### Pendientes de definición

- Estructura y jerarquía de centros de costos; dimensiones obligatorias y opcionales.
- Catálogo de objetos de costo y alcance de la primera versión.
- Bases, secuencia, periodicidad y autorizaciones de distribución indirecta.
- Métodos de costeo de inventario y producción; tratamiento de mermas, subproductos y trabajo en proceso.
- Tarifas de mano de obra, capacidad normal, tiempos improductivos y costos de equipos.
- Tipos de presupuesto, versiones, escenarios, responsables, tolerancias y compromisos.
- Políticas de control preventivo frente a alertas y autorizaciones.
- Integración con nómina, proyectos y producción especializada.
- Tratamiento fiscal y contable según el marco aplicable.
- Informes mínimos y criterios de conciliación.
- Qué capacidades pertenecen a la primera versión y cuáles se reservan para ampliaciones.

## 6I. Diseño integrado de Personal, Tiempo de Trabajo, Nóminas y Mano de Obra

### Objetivo y separación funcional

El sistema debe permitir identificar a las personas que trabajan para la organización, conservar sus condiciones laborales, registrar el tiempo y las incidencias, calcular las remuneraciones y distribuir el costo de la mano de obra a las actividades que lo originan. Estas funciones están relacionadas, pero no son equivalentes ni deben confundirse en un único registro.

Se distinguen cuatro ámbitos:

- **Gestión de personal:** expediente, relación laboral o contractual, puesto, área, centro, vigencia, condiciones y documentación.
- **Organización del trabajo:** jornadas, turnos, calendarios, disponibilidad, asignaciones, ausencias y asistencia.
- **Tiempo y actividad:** horas ordinarias y extraordinarias, partes de trabajo, tareas, proyectos, órdenes de servicio o producción y tiempo no productivo.
- **Nóminas y obligaciones laborales:** períodos de pago, conceptos remunerativos y deducciones, cálculo, revisión, aprobación, pago y contabilización.

La inclusión de cada ámbito en una versión deberá decidirse por separado. No se presupone que ContaMovil ++ vaya a convertirse desde su primera versión en un sistema completo de recursos humanos.

### Hallazgos de la auditoría de Everything

**Shifts**

- Mantiene empleados, roles, turnos, disponibilidad, ausencias, intercambios, asistencia y configuración.
- Registra por turno presencia, tardanza o ausencia, con horas de entrada y salida; calcula tardanzas, duración trabajada y resuelve turnos que cruzan la medianoche.
- Permite objetivos y máximos de horas semanales, límites de descanso, horas diarias y días consecutivos, con advertencias.
- Calcula costo laboral previsto a partir de minutos netos, tarifa horaria y descansos no remunerados; admite una regla opcional de umbral y multiplicador de horas extra.
- Desglosa costos y horas por día, rol y empleado; compara el costo proyectado con un presupuesto semanal y muestra cuándo faltan tarifas para completar el cálculo.
- Exporta hojas de tiempo con datos de asistencia y columnas preparadas para nómina, y genera informes de horas programadas frente a trabajadas, pagos estimados, costos por rol y tardanzas.
- **Límites:** las tarifas son números simples y los cálculos monetarios utilizan aritmética numérica común; el presupuesto es principalmente semanal y de costo laboral previsto. No se identificó un motor completo de nóminas, reglas fiscales/laborales, liquidaciones, obligaciones ni asientos integrados. La aplicación usa Puter como backend y conserva sus propias colecciones de empleados y turnos.

**Time Tracking (Hourly)**

- Registra tiempo mediante cronómetro o entradas manuales, con cliente, proyecto y tarea.
- Permite hojas semanales y mensuales, informes por período y exportación.
- Las tarifas pueden heredarse desde la configuración general, cliente o proyecto, o definirse en una entrada concreta.
- Distingue horas facturables y no facturables; aplica redondeos, mínimos facturables y reglas por cliente.
- Mantiene presupuestos de proyectos y anticipos mensuales, con indicadores de consumo y avisos por umbrales.
- Convierte tiempo pendiente de facturar en líneas de factura y conserva tarifas y datos de marca en la factura emitida.
- **Límites:** su finalidad es facturación de servicios y control de tiempo, no remuneración laboral. La tarifa facturable al cliente no es el salario ni el costo patronal del trabajador. Los datos se almacenan mediante Puter y archivos mensuales; no constituyen un registro laboral integrado con Contabilidad.

**Field Service**

- Los partes de horas registran persona, trabajo, inicio, fin, pausas y duración; también admiten minutos introducidos directamente.
- Las horas alimentan la rentabilidad de trabajos y se combinan con materiales y gastos asociados.
- Aporta un modelo útil para vincular el tiempo con una orden o servicio, pero no gestiona por sí solo una nómina general ni sus obligaciones.

**Fleet**

- Los contactos y técnicos pueden tener funciones, datos de licencia y tarifas de mano de obra.
- Las órdenes de trabajo separan tareas, horas por tarifa o costo fijo, piezas, descuentos e impuestos.
- Al completar la orden se conserva el servicio, se actualizan incidencias y recordatorios y se descuentan piezas.
- Los costos se analizan por vehículo, tipo de servicio y período.
- **Límites:** la tarifa de un técnico en una orden es un componente de costo operativo, no una liquidación salarial. No debe duplicarse como pago al trabajador ni como gasto independiente.

**Hiring**

- Gestiona puestos vacantes, candidatos, entrevistas, evaluaciones, ofertas y aceptación.
- La aceptación de una oferta puede iniciar una lista de incorporación.
- Es una referencia para el proceso previo al ingreso, pero no sustituye el expediente del trabajador activo, el control de asistencia ni las nóminas.

**Conclusión de la auditoría:** Everything ofrece buenas referencias para turnos, asistencia, partes de horas, costos por trabajo y control de presupuestos laborales. No se encontró en los módulos revisados un ciclo completo e integrado de expediente laboral, cálculo de nómina, deducciones, obligaciones, pago, contabilización y distribución de costos. ContaMovil ++ deberá diseñar esa integración sin copiar los almacenes independientes ni las dependencias de nube.

### Modelo propuesto para ContaMovil ++

**1. Identidad y expediente del trabajador**

- Utilizar una identidad única de persona, que pueda relacionarse con el expediente laboral y con otras relaciones legítimas sin duplicar sus datos generales.
- Mantener ficha laboral con código interno, datos de contacto necesarios, estado, fecha de ingreso y, cuando corresponda, fecha de salida.
- Registrar puesto, función, departamento, centro de costo, responsable, lugar de trabajo y asignaciones con períodos de vigencia.
- Conservar contratos, nombramientos, cambios de condiciones, documentos y observaciones con acceso controlado.
- Diferenciar trabajador, contratista, proveedor de servicios y otros terceros. No todo pago a una persona constituye salario.
- Conservar historial de cambios de puesto, tarifa, jornada, centro y condiciones; las modificaciones no deben reescribir nóminas ya cerradas.
- Evitar almacenar datos personales que no sean necesarios para las funciones aprobadas.

**2. Organización del trabajo y asistencia**

- Configurar calendarios laborales, jornadas, turnos, descansos, días festivos y períodos de trabajo.
- Registrar asignaciones y cambios de turno, ausencias, permisos, licencias, vacaciones y otras incidencias, según el alcance que se apruebe.
- Capturar entrada y salida reales, pausas y correcciones autorizadas; diferenciar horario planificado de tiempo efectivamente trabajado.
- Admitir turnos nocturnos, jornadas que cruzan fechas, trabajo por turnos y períodos incompletos.
- Mantener estados como planificado, iniciado, completado, pendiente de revisión y corregido.
- Definir tolerancias, reglas de tardanza, descansos y límites de jornada como políticas configurables, no como constantes universales.
- Permitir correcciones justificadas de asistencia sin borrar la marca original, conservando quién corrigió, cuándo y por qué.
- Las advertencias de exceso de jornada o descanso insuficiente deben poder configurarse según la política y el marco aplicable.

**3. Partes de tiempo y asignación de mano de obra**

- Permitir partes de tiempo por trabajador, fecha, actividad, proyecto, orden de trabajo, orden de producción o centro de costo.
- Diferenciar horas ordinarias, extraordinarias, nocturnas, festivas, productivas, improductivas, de capacitación, espera y otras categorías configurables.
- Distinguir tiempo de asistencia de tiempo imputado a una actividad: una persona puede estar presente y distribuir su jornada entre varios objetos de costo.
- Permitir distribuir una jornada entre varios trabajos o centros, conservando el total de minutos y evitando imputaciones duplicadas.
- Mantener tarifas internas de costo laboral separadas de tarifas de venta o facturación al cliente.
- Admitir costo por hora, costo fijo o costo por unidad/actividad cuando proceda, con vigencia y versión histórica.
- Vincular el parte aprobado con la nómina y con Costos y Presupuestos; el mismo tiempo no debe pagarse ni costearse dos veces.
- Los tiempos de proyectos y servicios pueden alimentar facturación cuando corresponda, pero las horas no facturables también deben poder formar parte del costo.

**4. Componentes y ciclo de nómina**

- Definir períodos de nómina y calendarios de corte, cálculo, revisión, aprobación y pago.
- Mantener conceptos configurables de remuneración: salario base, jornal, horas extra, recargos, incentivos, comisiones, bonificaciones, pagos en especie u otros conceptos permitidos.
- Separar deducciones del trabajador, retenciones, aportes u obligaciones del empleador, anticipos, préstamos, embargos u otros conceptos solo cuando sean aplicables y estén autorizados.
- Cada concepto debe definir su naturaleza, base de cálculo, signo, tratamiento contable, tratamiento fiscal/laboral y vigencia; no se deben codificar porcentajes legales como valores universales.
- Calcular importes desde las condiciones vigentes, tiempo aprobado, incidencias y reglas aplicables al período.
- Conservar el detalle del cálculo: base, tasa, cantidad, fórmula o regla, redondeo, versión y origen de cada componente.
- Permitir ajustes manuales justificados, sujetos a permisos y trazabilidad.
- Generar un borrador, detectar incidencias, revisar diferencias y obtener aprobación antes de confirmar la nómina.
- Una nómina confirmada debe quedar congelada como versión histórica. Los cambios posteriores deben realizarse mediante ajustes, complementarias o reversos autorizados.
- Emitir recibos individuales y resúmenes de nómina, con acceso restringido.
- Diferenciar importe devengado, deducciones, neto a pagar, obligaciones pendientes y pagos efectivamente realizados.

**5. Pagos, obligaciones y contabilización**

- La nómina aprobada puede generar obligaciones por pagar al personal y obligaciones frente a terceros u organismos, según los conceptos configurados.
- El pago puede realizarse en efectivo, banco u otro medio admitido, total o parcialmente, con referencias y comprobantes.
- Un pago debe aplicarse a la obligación correcta y actualizar su saldo sin volver a generar el gasto reconocido al calcular la nómina.
- La contabilización debe separar, según política, gasto de remuneraciones, obligaciones por pagar, deducciones, aportes patronales y pagos.
- La fecha del período trabajado, la fecha de cálculo, la fecha de contabilización y la fecha de pago deben conservarse por separado.
- Las nóminas y sus pagos deben respetar cierres contables; una corrección posterior al cierre debe utilizar el procedimiento autorizado.
- Los asientos deben poder rastrearse hasta la nómina, trabajador y concepto, con controles de acceso para evitar exponer información salarial en informes generales.

**6. Integración con Costos y Presupuestos**

- El costo laboral debe poder analizarse por trabajador, puesto, centro, actividad, proyecto, orden, servicio, producto o período.
- Distinguir salario bruto, neto pagado y costo total para la organización; no son magnitudes intercambiables.
- Incorporar, cuando corresponda, los costos patronales y beneficios atribuibles, sin duplicar obligaciones ni gastos.
- Distribuir costos compartidos con bases documentadas, como horas aprobadas, jornadas, unidades producidas o reglas específicas.
- Comparar costo previsto, comprometido, devengado y pagado; explicar diferencias por horas, tarifas, ausencias, horas extra y cambios de asignación.
- Las tarifas internas de costo deben poder diferir de las tarifas comerciales utilizadas en facturación.
- Los informes de rentabilidad de servicios y proyectos deben sumar el costo de mano de obra de origen, no crear un gasto ficticio adicional.
- La imputación analítica de la nómina debe conciliar con las cuentas del mayor y con el total de nómina confirmado.

**7. Integración transversal**

- **Contabilidad General:** recibe los asientos derivados de nóminas y pagos; no calcula de nuevo el salario ni duplica gastos.
- **Caja y Bancos / Cobros y Pagos:** ejecuta y aplica pagos; conserva medio, fecha, referencia y saldo pendiente.
- **Costos y Presupuestos:** recibe horas y costos por dimensiones, compromisos y ejecución.
- **Proyectos, Facturación y Field Service:** relacionan tiempo con trabajos y servicios; distinguen costo interno de precio facturado.
- **Inventarios y Producción:** relacionan mano de obra con consumos, órdenes, productos y cantidades producidas.
- **Activos Fijos y Mantenimiento:** permiten atribuir horas de técnicos a activos u órdenes, y evaluar si el trabajo es mantenimiento o una mejora capitalizable según política.
- **Compras y Proveedores:** mantienen separados los servicios contratados de la remuneración de empleados.
- **Auditoría y Cierres:** registran cambios de condiciones, correcciones, aprobaciones, cálculos, pagos y reaperturas.

**8. Informes y controles**

- Nómina por período, trabajador, departamento y concepto, con totales y obligaciones pendientes.
- Resumen de asistencia, horas planificadas y reales, ausencias, tardanzas y horas extra.
- Costo laboral por centro, actividad, proyecto, orden y producto/servicio.
- Diferencias entre costo previsto, devengado y pagado.
- Partes de tiempo pendientes de aprobación, incompletos o duplicados.
- Conciliación de nómina, pagos, obligaciones y mayor contable.
- Historial de cambios de tarifa, jornada, asignación y condiciones.
- Acceso restringido a salarios, deducciones y datos personales; los informes operativos generales deben mostrar solo la información necesaria.

### Reglas de integridad y criterios de aceptación

- Una persona mantiene una identidad común y no se duplica al aparecer en varios módulos.
- Asistencia, tiempo imputado, nómina, obligación y pago son registros distintos, vinculados por referencias.
- La tarifa facturable no se utiliza como salario ni como costo laboral sin una regla explícita.
- Un parte de tiempo aprobado no puede imputarse dos veces a nómina, proyecto u objeto de costo.
- Una nómina confirmada conserva las condiciones y reglas que se utilizaron para calcularla.
- Un pago reduce una obligación existente y no vuelve a reconocer el gasto.
- Las distribuciones de mano de obra deben conciliar con el total de costo de origen; los residuos de redondeo se asignan de forma determinista.
- Los períodos cerrados, las correcciones y los cambios de condiciones conservan su historia y autorización.
- Los datos personales y salariales requieren permisos específicos, copias cifradas y protección equivalente a la del resto de la base.
- Las reglas laborales, fiscales, de aportes y retenciones deben configurarse según la jurisdicción y la organización; no se asumirá una legislación universal.

### Pendientes de definición

- Si Personal, Asistencia, Partes de Tiempo y Nóminas serán módulos independientes o áreas coordinadas, y qué alcance tendrá cada uno.
- Tipos de relación laboral y contrataciones que se admitirán.
- Datos mínimos del expediente y políticas de conservación documental.
- Calendarios, jornadas, turnos, descansos, vacaciones, licencias y ausencias.
- Métodos de captura y aprobación de asistencia y partes de tiempo.
- Conceptos salariales, deducciones, aportes, retenciones y reglas de cálculo aplicables.
- Frecuencia de nómina, cortes, pagos parciales, anticipos, ajustes y liquidaciones.
- Tratamiento de moneda, precisión, redondeos y cambios de tasa.
- Reglas de distribución de mano de obra y costos patronales.
- Permisos, segregación de funciones y protección de datos salariales.
- Integración normativa y contable con la jurisdicción que finalmente se defina.
- Capacidades que pertenecen a la primera versión y cuáles se reservan para ampliaciones.

## 6J. Diseño integrado de Impuestos y Obligaciones Fiscales

### Objetivo y alcance

El sistema debe determinar el tratamiento fiscal de cada operación, calcular los importes correspondientes, conservar la evidencia y las reglas aplicadas, reconocer saldos fiscales, controlar vencimientos y pagos, y producir información conciliable para declaraciones y revisiones.

Se distinguen funciones que no deben confundirse:

- **Configuración tributaria:** impuestos, tasas, jurisdicción, vigencia, bases, exenciones, sujetos y reglas.
- **Determinación:** cálculo por línea y documento, incluidos descuentos, devoluciones, anticipos y ajustes.
- **Registro contable:** reconocimiento de impuestos repercutidos, soportados, retenidos, pendientes, recuperables o por pagar.
- **Cumplimiento:** reportes, declaraciones, vencimientos, presentación, pagos y evidencia.
- **Control fiscal:** conciliaciones entre documentos, libros, cuentas fiscales, declaraciones y pagos.

El alcance normativo queda pendiente de definir. No se deben codificar tasas, umbrales, formularios ni tratamientos legales propios de una jurisdicción como reglas universales. Las funciones fiscales deben ser configurables y estar sujetas a validación profesional antes de utilizarse para presentar declaraciones.

### Hallazgos de la auditoría de Everything

**Accounting**

- Mantiene tasas de impuesto sobre ventas identificadas por nombre y porcentaje, y permite aplicarlas a líneas gravables de documentos de venta.
- Calcula el impuesto sobre la base gravable después de distribuir proporcionalmente el descuento global entre líneas; admite una excepción de importe de impuesto introducido manualmente.
- Conserva en el documento contabilizado una copia de la tasa aplicada, de modo que modificar la tasa vigente no reescribe operaciones históricas ni períodos cerrados.
- Los asientos reconocen el impuesto cobrado como pasivo separado de los ingresos.
- El informe Sales Tax Liability agrupa ventas, base gravable, importes no gravables e impuesto por tasa; las notas reflejan pagos y ajustes registrados en el período.
- Permite registrar pagos de impuestos y dispone de cierre contable para proteger períodos ya presentados.
- **Límites:** el enfoque es principalmente impuesto sobre ventas. No equivale a un motor tributario multi jurisdicción ni a un ciclo completo de declaraciones. No se identificó una solución general para impuesto soportado recuperable, retenciones en ambos sentidos, créditos fiscales, declaraciones con múltiples anexos o conciliación fiscal integral. Los importes se calculan en centavos enteros y porcentajes en puntos básicos; no trasladar esa limitación a ContaMovil ++.

**Invoicing**

- Admite una lista de impuestos con nombre y tasa, aplicables a nivel de documento y con tratamientos específicos por línea.
- Diferencia líneas con impuesto, líneas sin impuesto y documentos con distintas tasas; permite precios con impuesto incluido o impuesto añadido al precio.
- Mantiene notas explicativas para documentos sin impuesto, con motivos como inversión del sujeto pasivo, tipo cero, exención o régimen de pequeña empresa.
- Conserva la información tributaria utilizada en documentos emitidos y ofrece una base útil para representar tratamientos distintos.
- **Límites:** está orientado a facturación y presentación del documento. No constituye un libro fiscal completo ni calcula por sí solo declaraciones, obligaciones tributarias de compras, retenciones o pagos a la administración.

**POS**

- Configura tasas nombradas y asignación fiscal por producto; permite indicar producto sin impuesto o heredar tasa predeterminada.
- Calcula impuesto por línea, descuentos y dos modalidades: impuesto añadido al precio e impuesto incluido en el precio.
- Conserva tasa, nombre, importe, base, precio, datos de registro y demás elementos relevantes en la venta; los reembolsos mantienen el tratamiento original.
- El resumen fiscal separa bases, impuestos y totales por tasa, y distingue operaciones gravadas a tasa cero de operaciones sin impuesto. Excluye ventas anuladas y compensa devoluciones.
- Genera un documento imprimible de resumen fiscal por período.
- **Límites:** POS conserva sus propios impuestos, ventas y datos; no comparte un libro fiscal con Accounting ni garantiza que el resumen constituya una declaración legal completa. La precisión monetaria se basa en centavos.

**Conclusión de la auditoría:** Everything aporta patrones sólidos de cálculo por línea, tasas múltiples, descuentos, precios inclusivos, conservación histórica y reportes por tasa. Sus aplicaciones mantienen modelos tributarios separados y no ofrecen, en los módulos revisados, un ciclo fiscal general integrado de compras, ventas, retenciones, créditos, declaraciones, obligaciones y pagos. ContaMovil ++ debe centralizar las reglas y los registros fiscales dentro de su modelo común.

### Modelo propuesto para ContaMovil ++

**1. Perfil fiscal y jurisdicciones**

- Configurar la identidad fiscal de la organización, números de registro, jurisdicciones y establecimientos cuando corresponda.
- Diferenciar domicilio fiscal, lugar de operación, lugar de entrega, residencia del tercero y otros datos que puedan determinar el tratamiento.
- Mantener períodos fiscales y calendarios de obligaciones separados cuando no coincidan con los períodos contables.
- Permitir más de una jurisdicción o régimen si el alcance futuro lo requiere, sin imponer complejidad innecesaria a una instalación sencilla.
- Los datos de registro y los tratamientos fiscales deben conservar su vigencia histórica.

**2. Catálogo central de tributos y reglas**

Cada tributo debe poder definir, según corresponda:

- Identificador, nombre, descripción, autoridad o jurisdicción.
- Tipo: impuesto indirecto, impuesto sobre ventas/consumo, impuesto soportado, retención, contribución, tasa o cargo fiscal.
- Porcentaje, importe fijo, fórmula, escala o combinación autorizada.
- Base imponible, conceptos incluidos/excluidos y orden de aplicación.
- Tratamiento: gravado, tasa cero, exento, no sujeto, no aplicable, inversión del sujeto pasivo u otros estados definidos por la normativa.
- Carácter incluido en precio o añadido al precio.
- Cuentas contables para impuesto repercutido, soportado, recuperable, retenido y obligación por pagar.
- Vigencia desde/hasta, estado, jurisdicción y versión de regla.
- Reglas de redondeo, precisión y momento de cálculo.
- Requisitos de evidencia y códigos fiscales para documentos o declaraciones.

Una tasa modificada debe generar una nueva versión o vigencia, nunca alterar documentos ya emitidos. La eliminación lógica o desactivación debe impedir nuevas aplicaciones sin destruir referencias históricas.

**3. Determinación fiscal por operación**

- Determinar tratamiento por organización, tercero, producto/servicio, tipo de operación, ubicación, fecha y documento.
- Permitir que una misma factura contenga líneas con tratamientos diferentes.
- Separar base imponible, tasa, cuota fiscal y total de la línea.
- Distribuir descuentos globales entre bases de forma reproducible y conciliable; conservar el método aplicado.
- Soportar impuestos incluidos en el precio y añadidos al precio sin duplicar la cuota.
- Definir orden y dependencias cuando existan varios tributos sobre una misma base.
- Diferenciar tasa cero, exención, no sujeción y ausencia de impuesto; no representarlas todas como tasa 0%.
- Permitir ajustes manuales solo con motivo, permiso y evidencia, conservando el cálculo original.
- Aplicar reglas específicas a anticipos, entregas parciales, notas de crédito, devoluciones, anulaciones, descuentos posteriores y diferencias de cambio cuando la normativa lo exija.
- Guardar en cada documento una instantánea de regla, tasa, base, cuota, tratamiento, jurisdicción, fecha fiscal y cuentas utilizadas.

**4. Impuestos en compras y créditos fiscales**

- Diferenciar impuesto incluido en costo/gasto, impuesto soportado recuperable y no recuperable.
- Registrar base y cuota por línea de factura de proveedor, vinculadas a la recepción, factura y proveedor cuando corresponda.
- Determinar recuperabilidad según la naturaleza de la adquisición, uso, documentación y reglas aplicables.
- Los importes recuperables pueden reconocerse en cuentas fiscales específicas; los no recuperables forman parte del costo, gasto o valor del activo según la operación.
- Mantener créditos fiscales originados, aplicados, pendientes, vencidos, ajustados o sujetos a revisión.
- Conciliar factura, recepción, orden y registro fiscal sin duplicar la cuota por recibir mercancía y luego contabilizar la factura.
- Las notas de crédito y devoluciones deben revertir o ajustar el crédito fiscal de origen según corresponda.

**5. Retenciones y obligaciones de terceros**

- Distinguir retenciones practicadas a proveedores, retenciones sufridas por la organización y deducciones laborales; son relaciones fiscales diferentes aunque todas puedan crear saldos.
- Configurar sujeto obligado, sujeto retenido, concepto, base, tasa, límites, vigencia, certificado y fecha de exigibilidad.
- Registrar importe bruto, retención, neto liquidado y obligación frente a la autoridad.
- Permitir certificados o comprobantes de retención y su vínculo con la factura, pago o nómina de origen.
- Controlar créditos por retenciones sufridas y obligaciones por retenciones practicadas, sin confundirlas con pagos ordinarios.
- Evitar que el registro de una retención duplique el gasto, ingreso, obligación o movimiento de caja que ya existe.

**6. Libro fiscal y obligaciones**

- Mantener un subregistro fiscal derivado de documentos y operaciones confirmadas, con referencias al origen y a los apuntes contables.
- Distinguir impuesto causado, impuesto cobrado, impuesto soportado, crédito recuperable, retención, saldo a favor y obligación pendiente.
- Mantener saldos por tributo, período, jurisdicción y estado.
- Registrar ajustes fiscales, diferencias temporales o permanentes y operaciones no deducibles cuando el alcance normativo lo requiera.
- No asumir que fecha de factura, entrega, pago, contabilización y exigibilidad fiscal son siempre la misma; cada hecho debe conservar su fecha.
- Los movimientos fiscales deben ser trazables, idempotentes y corregibles mediante reversos o ajustes, no mediante eliminación destructiva.

**7. Declaraciones y cumplimiento**

- Configurar calendarios, frecuencia, vencimientos, responsables y estado de cada obligación.
- Preparar declaraciones a partir del subregistro fiscal, con totales por casilla, tasa, base y tratamiento.
- Conservar período, versión del cálculo, datos fuente, ajustes, fecha de preparación, revisión, aprobación y presentación.
- Diferenciar borrador, revisado, aprobado, presentado, pagado, rectificado y cerrado.
- Permitir exportación en formatos configurables cuando no exista integración oficial; la exportación no debe convertirse en el registro interno primario.
- Guardar número de presentación, acuse, justificante y documentos de soporte.
- Las declaraciones rectificativas deben conservar la original y mostrar qué cambió.
- La aplicación no debe afirmar que una declaración está presentada por el mero hecho de generar un archivo o informe.

**8. Pagos, compensaciones y saldos**

- Registrar pagos de tributos con fecha, importe, medio, referencia, período y obligación a la que se aplican.
- Admitir pagos parciales, anticipos, pagos agrupados, créditos a favor, compensaciones autorizadas, devoluciones de la administración, intereses y recargos cuando proceda.
- Diferenciar saldo declarado, saldo exigible, saldo pagado, saldo a favor y saldo pendiente.
- Integrar el pago con Caja y Bancos y Contabilidad General sin volver a reconocer el gasto o impuesto ya causado.
- Mantener conciliación entre obligación fiscal, declaración, movimiento financiero y asiento.
- Las correcciones posteriores al cierre requieren autorización y registro compensatorio.

**9. Integración transversal**

- **Facturación y Ventas:** determina impuesto repercutido por línea, conserva instantáneas, genera notas de crédito y devuelve cuotas de origen.
- **Compras y Proveedores:** determina impuesto soportado y recuperabilidad; relaciona factura, recepción, obligación y crédito fiscal.
- **Inventarios:** separa impuesto recuperable del costo de adquisición y considera impuestos no recuperables en la valoración correspondiente.
- **Activos Fijos:** trata impuestos recuperables y no recuperables en el costo de alta; enlaza ajustes y bajas.
- **Nóminas y Personal:** integra retenciones y contribuciones laborales cuando se defina su alcance, sin confundirlas con otros impuestos.
- **Caja y Bancos / Cobros y Pagos:** registra pagos, anticipos, devoluciones y compensaciones fiscales.
- **Contabilidad General:** recibe apuntes desde el núcleo fiscal, concilia cuentas y conserva el origen de cada asiento.
- **Costos y Presupuestos:** distingue impuestos recuperables, no recuperables, obligaciones y cargas fiscales previstas.
- **Cierres y Auditoría:** controla períodos, bloqueos, rectificaciones, evidencias y trazabilidad.

**10. Informes y controles**

- Ventas por tasa, base imponible, cuota, tasa cero, exención y no sujeción.
- Compras por tributo soportado, recuperable y no recuperable.
- Retenciones practicadas y sufridas, certificados pendientes y créditos por aplicar.
- Obligaciones fiscales por período, jurisdicción y vencimiento.
- Declaraciones preparadas, presentadas, rectificadas y pendientes.
- Pagos, anticipos, saldos a favor, devoluciones y deudas.
- Conciliación entre subregistro fiscal, documentos, cuentas contables, declaraciones y bancos.
- Operaciones sin clasificación fiscal, con tasa vencida o regla ausente.
- Diferencias entre cálculo original y ajuste posterior.
- Acceso restringido a datos de identificación fiscal y documentación sensible.

### Reglas de integridad y criterios de aceptación

- Todos los módulos utilizan el mismo catálogo de tributos y las mismas versiones de reglas.
- Cada operación económica genera un único efecto fiscal por concepto y origen; los reintentos no duplican cuotas ni obligaciones.
- Los documentos emitidos conservan la tasa y regla vigentes al momento de su confirmación.
- La base, cuota y total de cada línea y documento deben conciliar después de descuentos, redondeos, devoluciones y ajustes.
- Tasa cero, exento, no sujeto y no gravado permanecen diferenciados.
- Un impuesto recuperable no incrementa indebidamente el costo; uno no recuperable se incorpora al costo o gasto que corresponda.
- La contabilización fiscal no duplica ingresos, gastos, cuentas por cobrar/pagar ni movimientos de caja.
- Declaraciones y pagos se vinculan a su período y obligación, con trazabilidad hasta las operaciones de origen.
- Los cambios posteriores a un período cerrado se resuelven con rectificaciones, reversos o ajustes autorizados.
- Las reglas legales se versionan y requieren validación para la jurisdicción y período aplicables.
- Las cifras fiscales deben poder reconstruirse con las reglas, documentos y evidencias que existían al confirmar cada operación.

### Pendientes de definición

- Jurisdicción o jurisdicciones iniciales y marco legal que se aplicará.
- Tributos que se soportarán en la primera versión y sus regímenes.
- Catálogo de tratamientos, exenciones, tasas cero y operaciones no sujetas.
- Reglas de localización, momento de exigibilidad, base imponible y descuentos.
- Tratamiento de impuestos incluidos en precios y múltiples tributos.
- Recuperabilidad de impuestos en compras, inventarios y activos.
- Retenciones, contribuciones laborales y certificados.
- Calendarios, modelos y formatos oficiales de declaración.
- Pagos parciales, anticipos, compensaciones, devoluciones, intereses y recargos.
- Precisión, redondeo y moneda para cada tributo.
- Cuentas contables y políticas de conciliación.
- Evidencias, permisos, conservación documental y aprobación de declaraciones.
- Exportaciones o integraciones oficiales que realmente estén disponibles.
- Funciones iniciales frente a futuras ampliaciones; no se asumirá una plataforma de presentación electrónica sin estudiar disponibilidad y requisitos.

## 6K. Diseño integrado de Comercio Exterior, Importaciones y Exportaciones

**Estado: propuesta de diseño; necesidad, alcance y prioridad pendientes de análisis.** Esta sección no aprueba por sí sola un módulo de comercio exterior para la primera versión. Sus capacidades podrán distribuirse entre Compras, Inventario, Proveedores, Caja y Bancos, Contabilidad General e Impuestos; un módulo especializado solo se justificaría si el volumen y la complejidad operativa lo requieren.

### 6K.1. Alcance funcional que debe estudiarse

- Operaciones de importación y exportación, con expediente único, contraparte, país de origen/destino, moneda, condiciones comerciales, responsables, fechas y estado.
- Cotización internacional, proforma, orden o contrato, confirmación, embarque, recepción, factura comercial, documentos de transporte, seguro, despacho aduanero, liquidación de gastos y cierre.
- Compras internacionales con entregas parciales, mercancía en tránsito, recepción parcial, diferencias, daños, faltantes, excedentes y rechazo.
- Exportaciones vinculadas a pedidos, disponibilidad, preparación, despacho, documentos comerciales y de transporte, facturación, cobro y prueba de salida.
- Registro documental: factura comercial, lista de empaque, conocimiento de embarque o guía aérea, certificado de origen, póliza, declaración aduanera, permisos y comprobantes de gastos. La obligatoriedad depende del país, producto y operación; no debe codificarse como universal.
- Seguimiento de hitos, vencimientos, responsables, incidencias, costos comprometidos y costos efectivamente liquidados.

### 6K.2. Monedas y tipos de cambio

- Cada documento y movimiento conserva su moneda original; nunca se suman importes de monedas distintas como si fueran equivalentes.
- La empresa define una moneda funcional/base para sus informes y registros contables, según la política que corresponda.
- La tasa debe guardar moneda origen, moneda destino, valor, sentido de cotización, fecha efectiva, fuente, fecha de registro y, cuando proceda, tipo de tasa (comercial, bancaria, aduanera, contractual u otra).
- Congelar en cada documento y operación la tasa utilizada, evitando que una modificación posterior altere documentos históricos.
- Distinguir tasa de cotización, tasa de contabilización y tasa aplicada por banco o autoridad; sus diferencias deben ser visibles y conciliables.
- Calcular y registrar diferencias cambiarias realizadas al liquidar obligaciones y, cuando la política contable lo exija, diferencias no realizadas al cierre.
- Permitir pagos desde una moneda distinta a la de la deuda, con importe entregado, importe aplicado, tasa efectiva, comisiones y diferencia cambiaria explícitos.
- Las tasas introducidas manualmente pueden servir como referencia; cualquier fuente automática futura deberá ser opcional, verificable y no sustituir la tasa realmente aplicada.

### 6K.3. Costos de importación y costo puesto en almacén

El costo de adquisición debe poder reconstruirse desde sus componentes, sin duplicarlos:

- Precio de mercancía y descuentos.
- Transporte internacional y nacional atribuible.
- Seguro, manipulación, carga/descarga, almacenaje y gastos portuarios o aeroportuarios.
- Aranceles y otros gravámenes no recuperables que deban formar parte del costo.
- Impuestos recuperables, depósitos, anticipos y gastos que deban mantenerse separados.
- Servicios de agente, despacho y otros cargos atribuibles, según política aprobada.

Los gastos comunes deben distribuirse entre líneas o productos mediante bases configurables y justificables (valor, peso, volumen, cantidad u otra base pertinente). La distribución debe conservar el total original, el método, los factores y los importes asignados. Los gastos conocidos después de la recepción podrán ajustar el costo de forma trazable, sin reescribir movimientos históricos ni duplicar costos.

El costo puesto en almacén alimentará la valoración de Inventario y, cuando corresponda, el costo de ventas. No debe confundirse el costo aduanero, la base fiscal y el costo contable: pueden obedecer a reglas diferentes.

### 6K.4. Integración transversal propuesta

| Hecho u operación | Efectos coordinados |
|---|---|
| Aprobación de compra internacional | Compras, proveedor, compromisos y presupuesto; sin asiento automático por una mera proforma |
| Anticipo al proveedor | Caja/Bancos, anticipo y cuenta del proveedor; vínculo con expediente y orden |
| Embarque y mercancía en tránsito | Expediente, cantidades en tránsito, documentos y seguimiento; sin simular existencias disponibles |
| Recepción física | Inventario, lotes/ubicación, diferencias y recepción pendiente de factura |
| Factura comercial | Cuentas por pagar, impuestos, costo de adquisición y conciliación con orden/recepción |
| Liquidación de gastos de importación | Proveedores o acreedores, Caja/Bancos, impuestos y distribución del costo atribuible |
| Pago en otra moneda | Banco/caja, cancelación total o parcial de la deuda, comisiones y diferencia cambiaria |
| Despacho de exportación | Pedido, reserva/entrega, salida de Inventario, documentos y expediente |
| Factura y cobro de exportación | Facturación, cuentas por cobrar, impuestos, bancos y diferencias cambiarias |
| Ajuste o devolución | Referencia al expediente/documento original, corrección de cantidades, costos, obligaciones y efectos fiscales |

La operación compartirá identificadores y referencias de origen con el núcleo común. La recepción, la factura, el pago y el despacho son hechos diferentes; ninguno debe crear por duplicado el efecto de otro módulo. Las operaciones multi-módulo deberán respetar atomicidad, idempotencia, reversos y recuperación.

### 6K.5. Hallazgos de la auditoría de Everything

- **Inventory:** contempla proveedores múltiples por producto, códigos y precios propios de cada proveedor, presentaciones, plazos de entrega y órdenes con recepción parcial. La orden conserva el código y precio acordados; la recepción actualiza existencias y costo. Su modelo no resuelve por sí mismo moneda extranjera, expediente aduanero, costos logísticos distribuidos ni obligaciones de Accounting.
- **Accounting:** permite documentos de compra, facturas de proveedor, pagos, transferencias, extractos y conciliación. Su modelo monetario trabaja en centavos enteros y dos decimales, por lo que no debe trasladarse sin adaptación a la precisión decimal prevista para ContaMovil ++.
- **Invoicing:** admite monedas configurables por documento y una moneda base para consolidar informes; los documentos en otra moneda pueden conservar una tasa. Esto es una referencia para separar moneda del documento y moneda de consolidación, pero no constituye un motor completo de diferencias cambiarias ni de comercio exterior.
- **Contracts:** conserva moneda por contrato y agrupa los totales por moneda. La conversión comparativa utiliza tasas introducidas por el usuario y registra su fecha; si falta una tasa, evita presentar un total parcial como total consolidado. Es un patrón útil de transparencia, no una solución contable de FX.
- No se identificó en los módulos revisados un flujo integral que conecte importación/exportación, documentos aduaneros, tránsito, liquidación de gastos, costo puesto en almacén y contabilidad mediante una operación económica común.
- Las aplicaciones auditadas dependen de Puter y de modelos de datos independientes. Sus reglas funcionales pueden estudiarse, pero no se trasladará esa dependencia ni se conservarán sus módulos aislados.

### 6K.6. Criterios de diseño para ContaMovil ++

1. Moneda original y moneda funcional son dimensiones distintas; no se mezclan ni se sustituyen.
2. Toda tasa utilizada debe ser identificable, fechada, explicable y conservada como snapshot.
3. La tasa de referencia no reemplaza la tasa real aplicada por el banco, proveedor o autoridad.
4. Diferencias cambiarias, comisiones y gastos se registran separadamente y se concilian.
5. El costo puesto en almacén se calcula desde componentes trazables y reglas de distribución reproducibles.
6. Impuestos recuperables, no recuperables, aranceles, depósitos y cargos deben clasificarse sin asumir que todos forman parte del costo.
7. La mercancía en tránsito no se confunde con existencias físicamente disponibles.
8. Recepción, factura, despacho, pago y cobro conservan fechas y estados independientes.
9. Los documentos y cantidades deben conciliarse entre orden, embarque, recepción y factura.
10. El expediente debe conservar documentos, responsables, incidencias, aprobaciones y cambios.
11. Toda integración usa el núcleo común, referencias de origen e idempotencia; no se crearán libros paralelos.
12. Las reglas aduaneras, fiscales, monetarias y documentales serán configurables por jurisdicción y validadas antes de ofrecer automatizaciones legales o fiscales.

### 6K.7. Decisiones pendientes

- Países, jurisdicciones y tipos de operación que realmente se necesitan.
- Si el proyecto requiere importaciones/exportaciones completas o solo compras en moneda extranjera.
- Moneda funcional, políticas de tasas, fuentes autorizadas, fecha de reconocimiento y diferencias cambiarias.
- Métodos de distribución de flete, seguro, aranceles y otros costos.
- Tratamiento de impuestos recuperables, depósitos, anticipos y gastos no atribuibles.
- Control de mercancía en tránsito, seguros, pérdidas, reclamaciones y entregas parciales.
- Documentos, permisos, validaciones y reportes requeridos por jurisdicción.
- Relación con presupuestos, proyectos, costos y aprobaciones.
- Alcance inicial, permisos, auditoría, almacenamiento documental y operación sin conexión.

## 6L. Diseño integrado de Producción, Transformación y Trazabilidad

**Estado: propuesta de diseño; alcance y prioridad pendientes de análisis.** La auditoría de Everything no encontró un módulo de fabricación o producción integral. Sí encontró funciones parciales de kits, lotes, inventario, órdenes de trabajo y costos de servicios. Esta sección estudia lo que faltaría construir sin asumir que toda empresa necesita un módulo industrial completo.

### 6L.1. Planificación y estructura de producción

- Catálogo de productos terminados, semielaborados, materias primas, materiales auxiliares, envases y subproductos.
- Fórmulas o listas de materiales (BOM) versionadas, con cantidades, unidades, mermas previstas, sustitutos autorizados y vigencia.
- Rutas de fabricación y operaciones: etapas, centros de trabajo, equipos, tiempos estándar, responsables y controles.
- Órdenes de producción con producto, cantidad planificada, fecha, prioridad, fórmula y ruta congeladas como snapshot.
- Planificación según pedidos, inventario disponible, reservas, plazos, capacidad y materiales pendientes.
- Producción bajo pedido, para inventario, por lotes o continua, según el tipo de actividad.
- Reprogramaciones y cambios de fórmula documentados y autorizados.

### 6L.2. Ejecución y movimientos de materiales

- Reserva de materias primas sin confundir reserva con consumo físico.
- Entrega de materiales a producción, consumo real, devoluciones al almacén y sustituciones justificadas.
- Producción parcial, pausas, cierre, rechazo y reproceso.
- Registro de producto terminado, semielaborados, subproductos, residuos y mermas reales.
- Lotes de entrada y lotes resultantes vinculados, con cantidades y fechas.
- Separación entre consumo teórico, consumo real y variación.
- Transferencias entre almacén, zona de producción, cuarentena y almacén de producto terminado.
- No permitir que una orden cerrada vuelva a consumir materiales al reintentarse; toda corrección se registra como operación compensatoria o reapertura autorizada.

### 6L.3. Costos de producción

- Materias primas y componentes realmente consumidos.
- Mano de obra directa desde partes de tiempo aprobados, sin duplicar el costo de nómina.
- Costos indirectos asignados mediante centros, tasas y bases de distribución configurables.
- Costos de energía, uso de equipos, servicios y otros conceptos atribuibles, conforme a la política aprobada.
- Costos reales frente a estándar o planificados; análisis de variaciones de consumo, rendimiento, precio y tiempo.
- Producción en proceso y transferencia de su valor al producto terminado al reconocer la producción.
- Tratamiento explícito de desperdicios normales/anormales, reproceso, subproductos y producción conjunta.
- Distribución de costos conjuntos por métodos configurables, sin imponer una regla universal.
- Conciliación de consumos, producción obtenida, inventario y asientos contables.

### 6L.4. Lotes, trazabilidad y calidad

- Identidad de lote/serie para materias primas, semielaborados y productos terminados cuando la actividad lo requiera.
- Relación de genealogía: qué lotes de entrada se usaron para obtener cada lote de salida y dónde terminó cada lote.
- Fechas de fabricación, recepción, vencimiento, inspección y liberación.
- Atributos de calidad, muestras, resultados, tolerancias, certificados y responsable de aprobación.
- Estados: pendiente de inspección, aprobado, rechazado, cuarentena, liberado, bloqueado y retirado.
- No permitir que mercancía en cuarentena o rechazada se consuma o venda sin autorización trazable.
- No conformidades, causas, acciones correctivas/preventivas y reprocesos.
- Trazabilidad hacia adelante y hacia atrás para inmovilizar existencias, localizar clientes/proveedores afectados y documentar retiradas.
- La calidad puede ser un componente transversal de Compras, Inventario, Producción y Ventas; un módulo dedicado dependerá de la complejidad requerida.

### 6L.5. Integración con otros módulos

| Hecho | Efectos coordinados |
|---|---|
| Pedido confirmado | Ventas, planificación, reservas y previsión de materiales |
| Orden de producción aprobada | Producción, capacidad, materiales reservados y costos previstos |
| Entrega de materiales | Inventario, lotes consumidos y costo en proceso |
| Registro de tiempo | Personal, mano de obra y costo de la orden |
| Consumo real y merma | Inventario, producción en proceso y variaciones de costo |
| Producción parcial/terminada | Lotes resultantes, existencias, calidad y costo transferido |
| Rechazo o reproceso | Cuarentena, inventario, costos y acciones correctivas |
| Venta/despacho | Reserva, trazabilidad del lote, salida y costo de ventas |
| Devolución/retiro | Cliente, lote, inventario, calidad, costos y efectos contables |
| Cierre de período | Producción en proceso, variaciones, inventario, costos y Contabilidad General |

Los eventos deberán conservar la orden de producción y el origen de cada movimiento. La integración utilizará una única operación identificable, con idempotencia, reversos y recuperación. No se mantendrán existencias ni costos independientes dentro del módulo productivo.

### 6L.6. Hallazgos de la auditoría de Everything

- **Inventory / kits:** permite definir componentes de un kit, calcular disponibilidad y costo a partir de sus componentes, consumir componentes y producir existencias del kit. La implementación limita las recetas a un solo nivel y está orientada a kits comerciales o ensamblajes sencillos; no es un planificador ni un sistema de órdenes de producción industrial. Su cálculo de costo utiliza redondeo de dos decimales.
- **Inventory / lots:** mantiene cantidades por fecha de vencimiento y aplica FEFO (primero en vencer, primero en salir). Su modelo de lote es deliberadamente ligero: no conserva número de lote del proveedor, costo individual ni genealogía completa de transformación.
- **Inventory / stock:** distingue ubicaciones y movimientos, con historial y recuperación de operaciones. Puede servir de base conceptual para movimientos entre almacenes y zonas productivas, pero no representa por sí solo un proceso de fabricación.
- **Fleet:** las órdenes de trabajo coordinan mano de obra, piezas, gastos, historial de servicio y consumo de piezas al completar el trabajo. Es una referencia de ejecución y costos de trabajos, no de transformación de materias primas.
- **Field Service:** enlaza solicitudes, ofertas, trabajos, visitas, tiempos, gastos y facturas. Aporta ideas para planificación, asignación y costeo de servicios, pero no incluye fabricación.
- No se encontró en las áreas revisadas un flujo completo de BOM multinivel, órdenes de producción, planificación de capacidad, producción en proceso, genealogía de lotes, calidad industrial y liquidación integral de costos.
- Las aplicaciones mantienen datos y persistencia independientes, y dependen de Puter. Se aprovechan los patrones funcionales, no esa separación ni la dependencia tecnológica.

### 6L.7. Criterios de diseño para ContaMovil ++

1. Distinguir kits comerciales, ensamblaje sencillo y producción formal; no forzar todos los casos al mismo flujo.
2. Las fórmulas, rutas, unidades y parámetros deben tener versiones y vigencias; una orden conserva la versión usada.
3. Diferenciar reservas, entregas, consumos, devoluciones y producción real.
4. Registrar cantidades y unidades con precisión apropiada, sin redondeo monetario o físico global arbitrario.
5. Mantener genealogía entre lotes de entrada y salida cuando la trazabilidad sea necesaria.
6. Separar control de calidad, liberación de inventario y contabilización de costos.
7. La producción en proceso debe poder conciliarse con consumos, tiempos, costos y productos obtenidos.
8. No duplicar mano de obra ya registrada en Personal/Nóminas ni gastos ya capturados en otros módulos.
9. Las mermas, rechazos, reprocesos y subproductos requieren clasificación, motivo y autorización.
10. Las correcciones preservan la operación original y generan movimientos trazables.
11. Las reglas de producción, calidad y costeo serán configurables según actividad y jurisdicción.
12. El diseño debe permitir empezar por ensamblajes simples y crecer sin bloquear un modelo multinivel futuro.

### 6L.8. Decisiones pendientes

- Actividades productivas que se desean cubrir y si existe una necesidad real en la primera versión.
- Diferencia entre kits, ensamblaje, fabricación por lotes y producción continua.
- BOM multinivel, versiones, sustitutos, coproductos y subproductos.
- Planificación de materiales y capacidad, calendarios y centros de trabajo.
- Métodos de costeo y tratamiento de producción en proceso.
- Registro de tiempos, máquinas, energía y costos indirectos.
- Reglas de merma, rendimiento, reproceso y desperdicio.
- Requisitos de lote, serie, vencimiento, calidad y retirada.
- Aprobaciones, segregación de funciones, permisos y auditoría.
- Alcance inicial y módulos que deben soportar estas capacidades de forma transversal.

## 6M. Diseño integrado de Logística y Gestión Avanzada de Almacenes

**Estado: propuesta de diseño; alcance y prioridad pendientes de análisis.** La logística debe coordinar el recorrido físico de los bienes desde su recepción hasta su almacenamiento, movimiento interno, preparación, despacho, transporte, entrega y eventual devolución. No debe convertirse en una segunda contabilidad de existencias ni en un conjunto de almacenes aislados por módulo.

### 6M.1. Alcance y conceptos que deben distinguirse

- **Almacén:** instalación o unidad operativa donde se custodian bienes. Puede representar una instalación completa, un almacén de materias primas, productos terminados, repuestos, cuarentena o devoluciones.
- **Ubicación interna:** zona, pasillo, estantería, nivel, celda o posición dentro del almacén. Debe poder organizarse jerárquicamente y admitir códigos legibles.
- **Existencia:** cantidad física y disponible de un producto en una ubicación, con sus unidades, lotes/series y estado.
- **Reserva:** cantidad comprometida para un pedido, orden de producción, servicio u otra necesidad; no equivale a una salida física.
- **Movimiento:** hecho trazable que cambia la ubicación, condición o custodia de una cantidad.
- **Operación logística:** expediente que agrupa tareas y movimientos relacionados, como una recepción, transferencia, preparación, expedición o devolución.
- **Envío/entrega:** transporte y puesta a disposición del destinatario; no debe confundirse con la factura, el cobro ni la salida contable.
- **Custodia y propiedad:** la mercancía puede estar físicamente en un lugar sin ser propiedad de la empresa, o ser propiedad de la empresa mientras está en tránsito o en poder de un tercero.

### 6M.2. Estructura de almacenes y ubicaciones

- Varias instalaciones, sucursales y almacenes, con responsables y reglas operativas propias.
- Jerarquía configurable de zonas, pasillos, estanterías, niveles y posiciones, con códigos únicos y búsqueda rápida.
- Tipos y funciones de ubicación: recepción, almacenamiento, preparación, despacho, cuarentena, devoluciones, producción, tránsito, consignación y ubicaciones virtuales de control.
- Capacidad física opcional por peso, volumen, unidades, pallets o posiciones; alertas de sobreocupación y restricciones por tipo de producto.
- Reglas de compatibilidad para mercancías peligrosas, alimentos, productos incompatibles, temperatura controlada u otras condiciones especiales, cuando la actividad lo requiera.
- Atributos de ubicación: acceso restringido, temperatura, humedad, condiciones de conservación, prioridad de picking y estado habilitado/bloqueado.
- Traslados entre almacenes propios y ubicaciones internas como procesos distintos, con confirmación de origen y destino cuando corresponda.
- Las ubicaciones no deben confundirse con sucursales contables, centros de costo ni entidades jurídicas: pueden relacionarse, pero conservan su significado.

### 6M.3. Recepción, inspección y entrada logística

- Aviso o planificación de llegada, proveedor/remitente, orden de compra, documento de transporte y referencia externa.
- Recepción total o parcial, por línea y por bulto, con cantidades esperadas y realmente recibidas.
- Diferencias: faltantes, excedentes, sustituciones, daños, mercancía equivocada, documentos incompletos y rechazo.
- Identificación de lote, serie, vencimiento, fecha de fabricación, origen y etiquetas desde el momento de recepción.
- Inspección y control de calidad antes de liberar las existencias; estados de cuarentena, aceptado, rechazado y pendiente de revisión.
- Recepción en zona temporal y posterior ubicación definitiva (put-away), sin considerar disponible mercancía que todavía no ha sido liberada.
- Recepciones sin orden previa mediante un flujo autorizado y documentado, nunca como entrada anónima.
- Vincular cada recepción con Compras, Comercio Exterior, Inventario y Cuentas por Pagar cuando proceda, sin crear una factura ni una deuda automáticamente por el mero hecho de descargar mercancía.

### 6M.4. Almacenamiento y movimientos internos

- Asignación de ubicación sugerida por capacidad, compatibilidad, rotación, frecuencia de salida, lote y condiciones de conservación.
- Reubicaciones entre posiciones, consolidación o división de unidades logísticas y cambios de zona.
- Transferencias entre almacenes con estados diferenciados: solicitada, preparada, despachada, en tránsito, recibida y con diferencias.
- Confirmación de salida y recepción para evitar que una transferencia se contabilice como disponible simultáneamente en origen y destino.
- Existencias en tránsito como estado/localización controlada, con responsable, origen, destino y fecha prevista.
- Movimientos por lote o serie, conservando la identidad y genealogía de los bienes.
- Bloqueo temporal de ubicaciones, recuentos cíclicos, cambios de capacidad y movimientos excepcionales autorizados.
- Las correcciones de ubicación deben conservar el movimiento anterior y su motivo, no sobrescribir silenciosamente el historial.

### 6M.5. Reservas, preparación de pedidos y despacho

- Reservas vinculadas a pedidos de venta, órdenes de producción, trabajos de servicio, transferencias u otras necesidades aprobadas.
- Disponibilidad calculada a partir de existencia física, estado de calidad, reservas, bloqueos y mercancía en tránsito; no basta con mostrar la cantidad total.
- Reglas de asignación configurables: FEFO para productos con vencimiento, FIFO, lote específico, serie concreta, ubicación preferida u otras políticas justificadas.
- Preparación (picking) por pedido, lote de pedidos, zona, recorrido o prioridad; lista de artículos, ubicaciones, cantidades y sustituciones permitidas.
- Confirmación de cantidades realmente recogidas, faltantes, productos dañados y líneas no completadas.
- Consolidación, embalaje (packing), bultos, pesos, volúmenes, etiquetas y documentos de expedición.
- Despacho con responsable, transportista, vehículo, fecha, destino, referencias, bultos y estado de salida.
- Diferenciar pedido preparado, mercancía despachada, entrega confirmada y factura emitida. Ninguno de esos estados debe inferirse automáticamente de otro sin una regla explícita.
- Entregas parciales, múltiples envíos por pedido, entregas fallidas y reintentos sin duplicar movimientos ni documentos.

### 6M.6. Transporte, distribución y prueba de entrega

- Expediente de envío con destinatario, direcciones, contactos, ventanas de entrega, instrucciones y referencias comerciales.
- Modalidades de transporte propio, contratado o recogida por el cliente; transportista, vehículo, conductor y servicios externos cuando sean necesarios.
- Planificación básica de rutas y paradas, agrupación de entregas por zona, prioridad y capacidad del vehículo. La optimización avanzada de rutas queda como posible ampliación.
- Registro de salida, eventos de tránsito, incidencias, intentos, entrega parcial o completa, rechazo y devolución al origen.
- Prueba de entrega: fecha/hora, persona que recibe, firma o evidencia documental/fotográfica cuando esté habilitada y autorizada.
- Costos de transporte, seguro, manipulación y distribución asociados al envío y, cuando corresponda, distribuidos entre mercancías o pedidos con reglas reproducibles.
- Seguimiento consultable sin depender obligatoriamente de un servicio externo; integraciones con transportistas serían opcionales.
- La confirmación de entrega puede activar procesos posteriores —por ejemplo, cerrar una obligación de entrega o permitir una facturación— según la política comercial, pero no debe registrar un cobro ni un asiento por sí sola.

### 6M.7. Devoluciones y logística inversa

- Devolución vinculada al pedido, envío, cliente, proveedor, línea, lote/serie y motivo.
- Recepción física separada de la aprobación comercial o financiera de la devolución.
- Clasificación del bien recibido: reintegrable a existencias, cuarentena, reparación, reacondicionamiento, devolución al proveedor, destrucción o merma.
- Inspección, evidencia, responsable y resolución autorizada.
- Reposición de inventario solo cuando el estado y la calidad lo permitan.
- Devolución al proveedor coordinada con Compras, recepción original, nota de crédito y Cuentas por Pagar cuando corresponda.
- Devolución de cliente coordinada con Ventas, Inventario, nota de crédito, Cuentas por Cobrar y reintegro si procede.
- Evitar que una devolución logística genere automáticamente un reembolso financiero o una nota de crédito sin aprobación y vínculo documental.

### 6M.8. Inventarios físicos, control y trazabilidad logística

- Recuentos generales y cíclicos por almacén, zona, ubicación, producto, lote o serie.
- Conteo ciego opcional, sesiones reanudables, registro de quién contó y quién verificó, y separación entre conteo y aprobación de diferencias.
- Diferencias entre existencia teórica y física con causas, evidencias y autorización; los ajustes deben generar movimientos trazables.
- Trazabilidad de extremo a extremo: proveedor/origen, recepción, lote/serie, ubicaciones recorridas, reservas, preparación, despacho, transporte y destinatario.
- Consultas de genealogía hacia atrás y hacia delante para localizar mercancía afectada por incidencias, vencimientos o retiradas.
- Indicadores: exactitud de inventario, ocupación, rotación, permanencia, tiempo de recepción, tiempo de preparación, pedidos completos, entregas a tiempo, daños y pérdidas.
- Historial de operaciones y movimientos con filtros por fecha, producto, almacén, ubicación, lote, documento, responsable y estado.

### 6M.9. Integración transversal con el sistema

- **Compras y Proveedores:** órdenes, avisos de llegada, recepciones, diferencias, devoluciones y mercancía pendiente de factura.
- **Inventario:** fuente única de existencias, reservas, lotes, series, unidades, costos y movimientos.
- **Ventas y Facturación:** disponibilidad, reserva, preparación, despacho, entrega, devolución y vínculo con documentos comerciales.
- **Producción:** suministro a centros de trabajo, entrega de materiales, devolución de sobrantes y entrada de productos terminados.
- **Comercio Exterior:** mercancía en tránsito, expedientes de importación/exportación, documentos, gastos y liberación aduanera.
- **Caja y Bancos / Contabilidad:** solo los efectos económicos que realmente correspondan; movimientos físicos no deben producir ingresos, gastos ni pagos ficticios.
- **Activos Fijos:** traslado y custodia de bienes de uso, distinguiendo movimientos físicos de cambios de titularidad o valor contable.
- **Personal y Mantenimiento:** responsables, turnos, equipos, tareas y costos operativos, sin duplicar horas ni gastos.
- **Calidad y Auditoría:** inspecciones, bloqueos, liberaciones, incidencias, aprobaciones y evidencia.
- Cada movimiento tendrá identidad, origen, destino, documento relacionado, estado y referencia de operación comunes. Las operaciones compuestas deberán coordinar sus efectos y permitir recuperación o compensación sin duplicar existencias.

### 6M.10. Hallazgos de la auditoría de Everything

- **Inventory:** ofrece existencias por ubicación, transferencias, códigos de estantería, mínimos por ubicación, reposición sugerida, recepción parcial de órdenes, salidas en cesta, lotes con FEFO, conteos reanudables, escaneo y registro de actividad. Sus ubicaciones son esencialmente depósitos/buckets identificados; el código de estantería es una etiqueta simple por producto y ubicación, no una jerarquía de zonas, pasillos y posiciones.
- **Inventory / stock.js:** el modelo distribuye cantidades por identificador de ubicación y calcula el total como valor derivado. Incluye mínimos y códigos de estantería por ubicación, pero no capacidad física, reglas de compatibilidad, tareas de ubicación ni un mapa de almacén.
- **Inventory / replenish.js:** calcula faltantes por ubicación, reserva excedentes para no prometer la misma cantidad a dos destinos y distingue lo transferible de lo que debe comprarse. Es una recomendación de reposición interna, no un sistema de planificación logística.
- **Inventory / takeout.js:** permite preparar una cesta de salidas escaneadas, reanudable y confirmada en conjunto. La salida registra motivo, ubicación y nota, pero no equivale a picking por pedido, embalaje, despacho o prueba de entrega.
- **Recepción de órdenes:** admite cantidades realmente recibidas, parciales y costos diferentes; el stock llega a la ubicación habitual o indicada. No modela por completo zonas temporales, inspección, cuarentena, put-away, bultos ni coordinación con factura y deuda de proveedor.
- **Lotes y conteos:** conserva fechas de vencimiento y aplica FEFO; los lotes son deliberadamente ligeros y no incluyen por sí mismos número de lote del proveedor ni costo individual. Los conteos guardan sesión, diferencias e historial, pero no conforman un WMS integral.
- **POS:** aporta flujos de venta y caja, pero su inventario y operación de punto de venta permanecen separados de Inventory; no debe copiarse esa duplicación.
- **Field Service y Fleet:** aportan asignación de trabajos, consumo de materiales, piezas, vehículos, costos e historial de servicio. No constituyen una red de almacenes ni una solución general de transporte y distribución.
- En las rutas y módulos revisados no se identificó un proceso completo de gestión de almacenes con ubicaciones jerárquicas, capacidad, put-away, picking/packing, expediciones, transportistas, prueba de entrega y logística inversa integrada.
- La persistencia de Inventory utiliza Puter y su propio diario de operaciones. Se pueden estudiar sus patrones de movimientos, sesiones y recuperación, pero no trasladar su dependencia tecnológica ni su modelo de datos aislado.

### 6M.11. Criterios de diseño para ContaMovil ++

1. Mantener una única fuente de verdad para existencias y movimientos, compartida por todos los módulos.
2. Diferenciar almacén, ubicación interna, sucursal, entidad jurídica, centro de costo y ubicación virtual.
3. No confundir existencia física, disponible, reservada, bloqueada, en cuarentena y en tránsito.
4. Registrar por separado recepción, inspección, liberación, almacenamiento, reserva, preparación, despacho y entrega.
5. Una transferencia no debe crear ni destruir existencias globales; durante el tránsito la cantidad debe permanecer identificada y no disponible en ambos extremos.
6. La mercancía recibida no se considerará disponible hasta que cumpla las reglas de inspección y liberación aplicables.
7. Lotes, series, vencimientos, unidades y costos deben conservar su identidad a lo largo de los movimientos.
8. Las reservas deben tener vencimiento, estado, origen y reglas de liberación para evitar compromisos obsoletos.
9. Las salidas, devoluciones y ajustes requieren motivo, referencia y permisos adecuados.
10. La entrega física no equivale automáticamente a facturación, cobro, reconocimiento de ingresos o transferencia de propiedad.
11. Los procesos parciales y las operaciones offline deben poder reanudarse sin duplicar movimientos; las confirmaciones concurrentes deben validar disponibilidad.
12. La auditoría debe poder reconstruir quién movió qué, desde dónde, hacia dónde, cuándo, por qué y bajo qué autorización.
13. Las reglas de almacenamiento, preparación, transporte y conservación serán configurables según actividad y capacidad real de la organización.
14. La primera versión debe priorizar almacenes y transferencias fiables; las funciones WMS avanzadas podrán incorporarse gradualmente sin romper el modelo común.

### 6M.12. Decisiones pendientes

- Si la primera versión necesita uno o varios almacenes y qué complejidad de ubicaciones debe admitir.
- Jerarquía de ubicaciones, códigos, capacidad y unidades logísticas (cajas, pallets, bultos).
- Política de disponibilidad, reservas, prioridades y vencimiento de reservas.
- Reglas de recepción, inspección, cuarentena y liberación.
- Métodos de ubicación y preparación: FEFO, FIFO, lote/serie específica y recorridos.
- Tratamiento de transferencias en tránsito y confirmación en destino.
- Necesidad de picking, packing, expedición y prueba de entrega desde la primera etapa.
- Gestión de transporte propio, transportistas externos, rutas y costos.
- Flujos de devolución, reparación, reacondicionamiento y destrucción.
- Requisitos sectoriales de conservación, seguridad, calidad y trazabilidad.
- Permisos, segregación de funciones, autorizaciones, evidencias y auditoría.
- Alcance de funcionamiento sin conexión, recuperación, concurrencia y sincronización.
- Indicadores logísticos y nivel de informes necesarios.
- Integraciones externas y formatos de etiquetas/documentos.
- Prioridad y alcance inicial frente a las demás áreas del Plan Maestro.

## 6N. Diseño integrado de Mantenimiento de Activos, Equipos e Instalaciones

**Estado: propuesta de diseño; alcance, prioridad y profundidad funcional pendientes de análisis.** El mantenimiento debe gestionar la conservación y disponibilidad de los bienes durante su vida útil. No es simplemente un listado de reparaciones: incluye planificación preventiva, detección de fallos, inspecciones, órdenes de trabajo, personal y proveedores, repuestos, tiempos de parada, costos y evaluación del estado de los activos. Debe servir tanto a equipos móviles como a maquinaria, herramientas, edificios e instalaciones, sin forzar a todos los bienes a utilizar los mismos formularios o calendarios.

### 6N.1. Alcance y conceptos fundamentales

- **Activo mantenible:** bien o componente que requiere inspecciones, conservación, reparación o seguimiento técnico. Puede ser un activo fijo, equipo arrendado, bien recibido en custodia o instalación compartida.
- **Ficha técnica:** identidad, clasificación, fabricante, modelo, número de serie, características, documentación, ubicación, responsable y condición.
- **Mantenimiento:** conjunto de acciones para conservar o recuperar la capacidad funcional del activo.
- **Solicitud:** aviso de necesidad, avería, anomalía o servicio requerido. No es todavía una orden autorizada ni una reparación ejecutada.
- **Inspección:** evaluación planificada o extraordinaria de condiciones, mediciones y cumplimiento. Puede detectar incidencias, pero no debe modificar por sí sola el estado contable del activo.
- **Orden de trabajo (OT):** autorización y expediente de ejecución que agrupa tareas, recursos, responsables, repuestos, tiempos, riesgos, costos y resultados.
- **Intervención/parte de trabajo:** actividad realmente realizada, con fecha, técnico, duración, lecturas, materiales y evidencias.
- **Plan preventivo:** reglas y calendario de tareas repetitivas aplicables a uno o varios activos.
- **Historial técnico:** secuencia trazable de inspecciones, fallos, intervenciones, cambios, costos y resultados del activo.
- **Disponibilidad:** condición operativa del activo para cumplir su función. No equivale a que esté físicamente presente ni a que figure activo en el registro contable.

### 6N.2. Catálogo y ficha de activos mantenibles

- Identidad única y relación con el registro de Activos Fijos cuando el bien sea propiedad de la organización y esté reconocido como activo.
- Admitir también bienes arrendados, cedidos, en comodato, bajo custodia o de terceros; su mantenimiento no implica que la empresa sea propietaria.
- Clasificación por familia y función: vehículos, maquinaria agrícola o industrial, equipos eléctricos, herramientas, informática, refrigeración, instalaciones, edificios y componentes.
- Datos técnicos configurables según categoría: fabricante, modelo, serie, capacidad, potencia, voltaje, combustible, dimensiones, especificaciones y documentación.
- Fecha de adquisición o incorporación, puesta en servicio, garantía, proveedor, contrato, vida útil estimada, condición y criticidad operativa.
- Ubicación física, sucursal, almacén, área, centro de trabajo y responsable/custodio, con historial de traslados.
- Medidores acumulativos o de uso: kilometraje, horas de funcionamiento, ciclos, producción, consumo u otros contadores apropiados al equipo.
- Relaciones entre activo principal, componentes, accesorios, conjuntos y sistemas. Una reparación de un componente debe poder identificarse sin perder la referencia al equipo principal.
- Estados operativos configurables: disponible, en servicio, en observación, limitado, fuera de servicio, en mantenimiento, retirado o pendiente de evaluación.
- Adjuntos: manuales, planos, certificados, garantías, fotografías, informes, contratos y comprobantes.
- No duplicar la ficha del activo fijo: Mantenimiento utilizará la identidad común y aportará su historial técnico y operativo.

### 6N.3. Solicitudes, averías e incidencias

- Registro desde operadores, custodios, inspecciones, sensores o responsables de mantenimiento.
- Identificación del activo, ubicación, fecha, solicitante, síntoma, descripción, fotografías, lecturas y condiciones en que ocurrió el problema.
- Clasificación por tipo, causa aparente, seguridad, impacto, prioridad y urgencia.
- Evaluación de impacto: riesgo para personas, daño adicional, interrupción de producción/servicio, calidad, medio ambiente y costo.
- Estados diferenciados: recibida, evaluada, aprobada, planificada, en ejecución, pendiente de repuesto, resuelta, verificada, rechazada o cancelada.
- Distinguir incidencia informativa, anomalía, avería confirmada, solicitud de servicio y trabajo programado.
- Posibilidad de agrupar incidencias relacionadas en una sola orden de trabajo, conservando cada origen.
- Reapertura o generación de una nueva incidencia si el problema persiste o reaparece; no borrar el historial anterior.
- Reglas para declarar un activo restringido o fuera de servicio cuando la seguridad o el daño lo requiera.
- Vincular las incidencias detectadas durante inspecciones con su formulario, resultado, evidencia y elemento evaluado.

### 6N.4. Estrategias y planes de mantenimiento

- **Preventivo por tiempo:** tareas según días, semanas, meses, años o calendario operativo.
- **Preventivo por uso:** intervalos de kilometraje, horas, ciclos, unidades producidas u otro medidor.
- **Regla combinada:** ejecutar cuando se alcance el primero de varios límites (por ejemplo, fecha o horas de uso).
- **Correctivo:** intervención originada por una avería o anomalía.
- **Predictivo/por condición:** futura ampliación basada en mediciones, tendencias, vibración, temperatura, consumo, desgaste u otras señales; no asumir sensores ni servicios conectados en la primera etapa.
- Planes reutilizables por categoría, modelo, familia o activo individual, con tareas, frecuencias, instrucciones, recursos y criterios de aceptación.
- Aplicación de planes a múltiples activos con excepciones y parámetros individuales; los cambios de un plan deben conservar la versión que utilizó cada orden ya creada.
- Calendarios, temporadas, horas de operación, días no laborables y ventanas de parada.
- Tolerancias y avisos de vencimiento próximo, vencido o excedido por uso.
- Historial de cumplimiento: tareas previstas, realizadas, omitidas, reprogramadas, atrasadas y su justificación.
- Posponer una tarea no debe hacerla aparecer como realizada ni reiniciar falsamente su intervalo.
- Planes de inspección reglamentaria, calibración, lubricación, limpieza, ajustes, sustitución de consumibles y pruebas funcionales.
- Planes de parada general, mantenimiento estacional y revisiones mayores, cuando la actividad lo requiera.

### 6N.5. Inspecciones, revisiones y mediciones

- Formularios configurables por tipo de activo, operación, etapa o normativa aplicable.
- Preguntas de aprobado/reprobado, opciones, valores numéricos, rangos, medidores, texto, fecha, fotografías, firma y observaciones.
- Listas de comprobación de seguridad, condición física, funcionamiento, limpieza, lubricación, conexiones, fugas, desgaste y calibración.
- Inspecciones de rutina, preoperacionales, periódicas, posteriores a reparación, recepción y devolución.
- Programación por fecha, uso, turno o evento.
- Registro de inspector, responsable, fecha/hora, ubicación, lecturas, resultados y evidencia.
- Comparación con inspecciones anteriores y detección de deterioro o tendencias.
- Hallazgos con criticidad, recomendación, plazo y relación con una solicitud u orden de trabajo.
- Aprobación, rechazo y liberación del activo por personal autorizado cuando el riesgo o regulación lo requiera.
- Mantener el resultado original de una inspección; una corrección posterior debe quedar identificada y justificada.
- Certificados y calibraciones con vigencia, tolerancia, proveedor y evidencia.

### 6N.6. Órdenes de trabajo y ejecución

- Creación desde planes preventivos, incidencias, inspecciones, solicitudes, proyectos o instrucciones autorizadas.
- Identificación de activo, ubicación, alcance, prioridad, responsable, fechas objetivo, restricciones, causa, diagnóstico y procedimiento.
- Clases de trabajo: inspección, preventivo, correctivo, emergencia, instalación, modificación, calibración, mejora y parada mayor.
- Estados explícitos: borrador, pendiente de aprobación, planificada, asignada, en curso, en espera, completada, verificada, cerrada y cancelada.
- Tareas y subtareas con secuencia, duración prevista, especialidad, instrucciones, criterios de aceptación y responsable.
- Asignación de técnicos internos, cuadrillas, supervisores y contratistas; calendario y carga de trabajo.
- Registro de inicio, pausa, espera, reanudación y terminación, con motivos de parada y tiempos reales.
- Partes de trabajo por persona, tarea, turno, equipo y proyecto; diferenciar horas normales, extraordinarias, desplazamiento y tiempo improductivo cuando corresponda.
- Diagnóstico, causa raíz, acciones ejecutadas, piezas sustituidas, mediciones antes/después, pruebas y recomendaciones.
- Trabajo realizado parcialmente, pendiente de materiales, subcontratado o rechazado, sin marcar como terminado todo el expediente.
- Revisión técnica y conformidad del solicitante/operador antes del cierre cuando aplique.
- Órdenes repetitivas o trabajos relacionados deben mantener referencias y evitar duplicación de actividades.
- Reapertura controlada si la reparación falla; conservar la fecha y resultado de la intervención anterior.

### 6N.7. Seguridad, permisos y control de riesgos

- Evaluación de riesgos previa al trabajo según tipo de activo, tarea, ubicación y entorno.
- Permisos de trabajo para actividades que lo requieran: electricidad, altura, espacios confinados, soldadura, excavación, sustancias peligrosas u otras categorías configurables.
- Aislamiento de energías, bloqueo y etiquetado (LOTO) cuando corresponda, con responsable, puntos de aislamiento, verificación y liberación.
- Equipos de protección, herramientas especiales, certificaciones y competencias requeridas.
- Coordinación de trabajos simultáneos, contratistas, áreas ocupadas y operación de equipos próximos.
- Suspensión de la orden cuando existan condiciones inseguras o permisos vencidos.
- Registro de incidentes, casi accidentes, daños, exposición y acciones preventivas.
- No sustituir con el software los procedimientos de seguridad ni la validación técnica exigida por la normativa aplicable.

### 6N.8. Repuestos, materiales, herramientas y servicios externos

- Solicitud y reserva de repuestos por orden, con identificación de artículo, unidad, cantidad y prioridad.
- Consulta de existencias disponibles, ubicación, lote/serie, estado y plazo de reposición en el Inventario común.
- Entrega de materiales al técnico o centro de trabajo y registro de devolución de sobrantes.
- Consumo real vinculado a la orden, equipo y tarea; no descontar existencias al crear una solicitud ni al aprobar un presupuesto.
- Repuestos reparables, intercambiables, recuperados, sustituidos y enviados a reparación externa.
- Herramientas y equipos de medición asignados, disponibilidad, calibración y devolución.
- Compras de repuestos y servicios coordinadas con Compras, recepción y Proveedores; evitar catálogos o existencias paralelos.
- Contratistas y talleres externos, contratos, tarifas, alcance, garantías de reparación, evaluaciones y documentos.
- Servicios subcontratados, órdenes externas, entregas parciales, conformidad y factura vinculada.
- Umbrales de stock mínimo, criticidad de repuestos, tiempos de suministro y alternativas autorizadas.
- Los repuestos usados deben mantener trazabilidad de lote/serie cuando sea relevante y registrar el activo donde fueron instalados.

### 6N.9. Costos, presupuesto y tratamiento contable

- Presupuesto de orden por mano de obra, materiales, repuestos, servicios externos, transporte, consumibles, energía y otros conceptos.
- Comparación de costo estimado, comprometido y real, con explicación de desviaciones.
- Costos directos e indirectos asignables al activo, orden, centro de costo, proyecto, sucursal o actividad.
- Integración con Personal y Nóminas para el costo laboral real, sin volver a registrar horas o salarios como si fueran movimientos independientes.
- Integración con Inventario para costo de repuestos consumidos, devoluciones y ajustes.
- Integración con Compras y Cuentas por Pagar para servicios y facturas de terceros.
- Distinguir reparación/conservación que constituye gasto del período de una mejora o sustitución que pudiera capitalizarse conforme a la política contable aplicable.
- La capitalización no se decidirá por el nombre de la orden ni por un umbral universal: requiere reglas contables y autorización.
- Si una intervención capitalizable modifica el valor, vida útil o componentes del activo, coordinar con Activos Fijos y conservar el detalle técnico y documental.
- Registrar provisiones, garantías, recuperaciones o compensaciones solo cuando existan reglas y soporte adecuados.
- Informes de costo por activo, familia, ubicación, tipo de mantenimiento, proveedor, orden y período.
- Indicadores de costo de mantenimiento por hora, kilómetro, ciclo, unidad producida o período, según corresponda.

### 6N.10. Disponibilidad, paradas y desempeño operativo

- Calendario de disponibilidad del activo y períodos planificados de mantenimiento.
- Registro de inicio y fin de parada, causa, alcance y efecto operativo.
- Diferenciar parada planificada, avería, espera de repuesto, falta de personal, proveedor, inspección y otras causas.
- Tiempo medio entre fallos (MTBF), tiempo medio de reparación (MTTR), disponibilidad, cumplimiento preventivo y recurrencia de averías.
- Indicadores de órdenes pendientes, vencidas, en espera, duración, costo y porcentaje de trabajos urgentes.
- Análisis de activos críticos, fallos repetidos, componentes de mayor costo y causas raíz.
- Planificación de recursos y ventanas de mantenimiento para reducir interrupciones.
- Los indicadores deben usar definiciones consistentes y datos verificables; no mezclar horas calendario, horas operativas y horas de trabajo.

### 6N.11. Garantías, contratos y ciclo de vida

- Garantías de fabricante, proveedor, repuesto o intervención, con cobertura, vigencia, límites y documentos.
- Avisos antes del vencimiento y validación de cobertura antes de aprobar una reparación pagada.
- Contratos de mantenimiento preventivo/correctivo, SLA, tiempos de respuesta, visitas incluidas, exclusiones y renovaciones.
- Historial de servicios prestados y compromisos del proveedor.
- Evaluación de reparación frente a sustitución, costo acumulado, edad, disponibilidad, criticidad y valor residual.
- Alta en servicio, cambios de ubicación, modernización, sustitución de componentes, transferencia, retiro y baja.
- Recomendación de renovación basada en evidencia operativa y económica, no solo en la antigüedad.
- Cierre técnico de vida útil con inspección, destino, piezas recuperables, residuos, documentación y coordinación con Activos Fijos.
- Distinguir retiro operativo, disposición física y baja contable; son decisiones vinculadas pero no necesariamente simultáneas.

### 6N.12. Integración transversal con ContaMovil ++

- **Activos Fijos:** comparte identidad, clasificación, componentes, ubicación, custodio y estado. Mantenimiento aporta intervenciones, condición, costos y evidencia; Activos Fijos conserva valores, depreciación y disposición contable.
- **Inventario y Logística:** comparte artículos, repuestos, almacenes, ubicaciones, lotes, reservas, entregas, devoluciones y movimientos.
- **Compras y Proveedores:** solicitudes, órdenes, servicios externos, repuestos, contratos, recepción y facturas.
- **Personal y Nóminas:** técnicos, competencias, turnos, asignaciones, horas y costo laboral, sin duplicar la nómina.
- **Proyectos y Costos:** trabajos de instalación, modernización, paradas y mejoras, con presupuesto, centro de costo y liquidación.
- **Contabilidad General:** gasto de mantenimiento, consumo de materiales, servicios recibidos, obligaciones y capitalización autorizada, una sola vez.
- **Caja y Bancos / Cuentas por Pagar:** pagos y obligaciones se originan en los documentos financieros correspondientes, no en el simple cierre técnico de una orden.
- **Producción:** disponibilidad de equipos, paradas, órdenes, consumo de materiales y costos de mantenimiento por centro de trabajo.
- **Calidad y Auditoría:** inspecciones, certificados, hallazgos, permisos, evidencias, autorizaciones y trazabilidad.
- **Logística:** traslados a taller, equipos en reparación externa, repuestos en tránsito y recepción de equipos reparados.
- Cada solicitud, inspección, orden, intervención, consumo, factura y movimiento debe tener identificadores y relaciones de origen comunes, sin duplicar datos maestros ni efectos económicos.

### 6N.13. Hallazgos de la auditoría de Everything

- **Fleet:** es la referencia funcional más amplia para vehículos y equipos móviles. Incluye fichas, kilometraje/medidores, asignaciones, inspecciones configurables, formularios preoperacionales, fallos que generan incidencias, recordatorios por fecha o medidor, programas reutilizables, órdenes de trabajo, técnicos, proveedores, tareas, mano de obra, repuestos, compras, combustible, gastos, historial, garantías/renovaciones e informes de costos y cumplimiento.
- **Fleet / recordatorios:** calcula vencimientos por fecha o medidor y permite combinar ambos, aplicando el límite que ocurra primero. Conserva historial de cumplimiento y puede vincular la finalización a una entrada de servicio.
- **Fleet / órdenes de trabajo:** contempla estados, prioridad, técnico, proveedor, líneas de trabajo, horas y tarifas, repuestos, descuentos e impuestos. Al completar crea/actualiza la entrada de servicio, resuelve incidencias y recordatorios vinculados y descuenta los repuestos. Al reabrir y modificar una orden calcula diferencias de consumo para no descontar dos veces el mismo uso.
- **Fleet / inspecciones:** permite formularios con opciones, rangos, lecturas, notas, fotos y firma. Los elementos fallidos pueden crear incidencias relacionadas con la inspección y el activo.
- **Fleet / repuestos y compras:** mantiene existencias por ubicación, pasillo y punto de reposición; órdenes de compra con recepción parcial; el consumo de repuestos se refleja al completar la orden. Sin embargo, este inventario es propio de Fleet y no comparte el modelo de Inventory.
- **Fleet / costos:** informa combustible, servicio y otros gastos, costo por vehículo y tareas, pero sus importes usan centavos enteros y el modelo no reemplaza el núcleo contable ni el costeo integrado que necesita ContaMovil ++.
- **Fleet / persistencia:** su store aplica cambios localmente, conserva caché offline y sincroniza colecciones por separado. El propio flujo de escritura indica que cada bucket se escribe individualmente; si una operación modifica orden, servicio, incidencias, recordatorios y repuestos, no hay garantía de atomicidad durable entre todas esas colecciones. La sincronización y el backend dependen de Puter.
- **Property Management:** aporta solicitudes y órdenes de mantenimiento para propiedades y unidades, ubicación concreta, solicitante, acceso al inmueble, prioridad, vencimiento, técnico, proveedor, piezas y mano de obra. También incluye inspecciones por áreas con fotografías, comparación con la inspección anterior y creación de órdenes desde hallazgos.
- **Property Management / límites:** permite convertir una orden en factura de proveedor y enlazarla, pero la orden y la factura siguen siendo registros distintos; su flujo no equivale a un mantenimiento industrial completo ni a una integración transaccional con el inventario común.
- **Field Service:** aporta agenda de trabajos y visitas, asignación de personal, tiempos, gastos, materiales, tareas y facturación por trabajo/visita. Es útil para la ejecución de servicios internos o externos, pero no es un registro de activos, mantenimiento preventivo ni gestión de repuestos.
- Las tres aplicaciones tienen modelos y persistencias independientes, con dependencia de Puter. Se estudian sus reglas y experiencias; no se traslada esa fragmentación, su stack web ni sus dependencias al proyecto Android.

### 6N.14. Criterios de diseño para ContaMovil ++

1. Mantener una identidad común para cada activo mantenible y relacionarla con Activos Fijos cuando corresponda, sin exigir propiedad para poder gestionar su mantenimiento.
2. Diferenciar solicitud, incidencia, inspección, plan, orden, intervención, consumo, factura y pago.
3. No considerar realizada una tarea preventiva por posponerla, cerrarla administrativamente o cambiar su fecha.
4. Las frecuencias por tiempo y uso deben calcularse con lecturas confiables y reglas versionadas.
5. Las órdenes deben conservar la versión de plan, instrucciones, materiales previstos y criterios vigentes al ser autorizadas.
6. La existencia de repuestos debe consultarse en el Inventario común; reservar, entregar, consumir y devolver son hechos diferentes.
7. Los consumos se registran cuando ocurren y deben poder revertirse o corregirse con trazabilidad, no mediante ajustes silenciosos.
8. Una orden puede incluir varias intervenciones y una intervención puede tener resultados parciales; el estado final debe derivarse de condiciones verificables.
9. Separar diagnóstico técnico, autorización, ejecución, verificación y cierre cuando el riesgo o costo lo justifique.
10. La mano de obra, materiales y servicios se reconocen una sola vez en sus módulos de origen y se relacionan con la orden.
11. Distinguir costo de reparación, gasto del período y mejora capitalizable; esta última requiere reglas y autorización contable.
12. Seguridad, competencias, permisos y evidencias deben ser configurables según el tipo de actividad y jurisdicción.
13. Las correcciones y reaperturas conservan la historia original y generan eventos trazables.
14. Las operaciones que afecten orden, inventario, servicio, activo y contabilidad deben coordinarse mediante el núcleo común, con idempotencia, atomicidad lógica y recuperación ante fallos.
15. La primera etapa puede cubrir fichas, solicitudes, órdenes, tareas, repuestos y preventivo básico; análisis predictivo, sensores, optimización y mantenimiento industrial avanzado pueden incorporarse después.
16. La interfaz debe permitir registrar y consultar trabajos con rapidez en dispositivos modestos, sin cargar grandes historiales o paneles innecesarios.

### 6N.15. Decisiones pendientes

- Tipos de activos y actividades de mantenimiento que se necesitan realmente en la primera versión.
- Relación entre el registro de Activos Fijos y activos arrendados, cedidos o de terceros.
- Campos técnicos por categoría, componentes y medidores admitidos.
- Tipos de mantenimiento, frecuencias, calendarios, tolerancias y reglas por uso.
- Profundidad del constructor de planes y formularios de inspección.
- Flujo de solicitudes, prioridades, aprobaciones y órdenes.
- Gestión de cuadrillas, técnicos, competencias, turnos, tiempos y contratistas.
- Alcance de permisos de seguridad, aislamiento y certificaciones.
- Reglas de reserva, entrega, consumo y devolución de repuestos.
- Costos, presupuestos, garantías, contratos y tratamiento contable de mejoras.
- Gestión de paradas, criticidad, indicadores y análisis de fallos.
- Requisitos de operación offline, concurrencia, recuperación y auditoría.
- Alcance inicial para vehículos, maquinaria, instalaciones, herramientas y equipos informáticos.
- Integración con proyectos, producción, calidad y logística.
- Qué funciones avanzadas —sensores, mantenimiento predictivo y optimización— quedan fuera de la primera etapa.

## 6O. Diseño integrado de Gestión de Proyectos y Contratos

**Estado: propuesta de diseño; alcance, prioridad y profundidad funcional pendientes de análisis.** Esta sección estudia capacidades para proyectos internos, inversiones, obras, prestación de servicios, iniciativas productivas y acuerdos comerciales. No aprueba por sí sola un módulo completo para la primera versión. Según el uso real, algunas funciones podrán residir en módulos existentes y otras justificar un espacio especializado.

La finalidad es disponer de una visión común del proyecto y de sus compromisos sin crear copias de facturas, movimientos de inventario, partes de tiempo, órdenes de trabajo, pagos ni asientos contables.

### 6O.1. Conceptos que deben mantenerse diferenciados

1. **Proyecto:** esfuerzo temporal o de alcance definido, con objetivo, responsables, planificación, recursos, presupuesto, resultados esperados y seguimiento.
2. **Contrato:** acuerdo con una contraparte que establece derechos, obligaciones, condiciones, importes, plazos, garantías, entregables y consecuencias.
3. **Presupuesto:** previsión económica aprobada o en revisión. Puede existir a nivel de proyecto, fase, actividad, contrato o partida, pero debe identificarse su versión y alcance.
4. **Centro de costo:** dimensión analítica para acumular y analizar costos de una unidad organizativa. No es necesariamente un proyecto ni tiene que finalizar cuando este termina.
5. **Orden de trabajo:** autorización y registro operativo de una actividad concreta. Puede pertenecer a un proyecto o contrato, pero conserva su flujo propio.
6. **Tarea o actividad:** unidad de trabajo que contribuye a una fase, entregable o resultado. No sustituye una operación económica ni una orden especializada.
7. **Hito:** punto verificable de control, entrega, aceptación, aprobación o facturación. No debe confundirse con una tarea de duración.
8. **Compromiso:** obligación futura o reserva de recursos —por ejemplo, una orden de compra aprobada— que afecta la previsión disponible, pero todavía no equivale necesariamente a un gasto contabilizado.
9. **Certificación o avance valorado:** evidencia de una cantidad de trabajo ejecutada y aceptada, que puede servir de base a una factura, estimación o pago según las condiciones contractuales.
10. **Expediente:** conjunto organizado de documentos, versiones, evidencias, aprobaciones y comunicaciones relacionadas con un proyecto o contrato.

Estas entidades deben poder relacionarse mediante identificadores y referencias comunes. No se debe forzar que todo proyecto tenga contrato, que todo contrato sea un proyecto o que todo gasto pertenezca a uno.

### 6O.2. Tipos de proyectos y escenarios

El modelo debe ser suficientemente general para contemplar:

- Proyectos de inversión y adquisición de activos.
- Obras civiles, instalaciones, ampliaciones y rehabilitaciones.
- Proyectos agrícolas, productivos y de transformación.
- Desarrollo de productos, servicios o mejoras internas.
- Servicios prestados a clientes y trabajos contratados a terceros.
- Proyectos de mantenimiento mayor y paradas planificadas.
- Proyectos financiados por presupuestos propios, créditos, subvenciones o aportes.
- Proyectos compartidos entre departamentos, unidades o entidades, cuando la organización lo requiera.

Las plantillas podrán ofrecer estructuras iniciales distintas sin crear sistemas incompatibles. Un proyecto agrícola, una obra y un servicio pueden utilizar fases, tareas y controles diferentes, pero deben compartir identidad, presupuesto, compromisos, costos, documentos, estados y trazabilidad.

### 6O.3. Estructura, fases, actividades y dependencias

Se propone estudiar una estructura jerárquica configurable:

- Proyecto.
- Fases o etapas.
- Paquetes de trabajo o componentes.
- Actividades y tareas.
- Entregables y criterios de aceptación.
- Hitos de control.

Cada elemento podrá tener código, nombre, descripción, responsable, fechas previstas y reales, duración, estado, prioridad, porcentaje de avance, dependencias, evidencias y relaciones con otros registros.

Las dependencias deberán distinguir, al menos, actividades que no pueden comenzar antes de otra, actividades que requieren una aprobación y tareas que pueden desarrollarse en paralelo. El sistema deberá advertir ciclos, fechas incompatibles y cambios que afecten la ruta de ejecución.

La planificación podrá representarse mediante listas, tableros y cronogramas. Un diagrama de Gantt avanzado o la nivelación automática de recursos se consideran capacidades posteriores, no requisitos obligatorios de la primera etapa.

El porcentaje de avance no debe aceptarse como un dato aislado sin contexto: podrá proceder de tareas terminadas, cantidades ejecutadas, entregables aceptados o certificaciones, según el método definido para el proyecto.

### 6O.4. Contratos y acuerdos relacionados

El sistema deberá poder gestionar contratos con clientes, proveedores, contratistas, trabajadores y otras contrapartes, según el alcance que se apruebe.

Información a estudiar:

- Tipo, número, objeto, contraparte, responsables y proyecto relacionado.
- Fechas de preparación, firma, entrada en vigor, vencimiento y terminación.
- Moneda, importe, periodicidad, impuestos y condiciones de pago.
- Alcance, anexos, cláusulas, garantías, seguros, penalizaciones y retenciones.
- Anticipos, pagos por hitos, certificaciones, entregas y obligaciones.
- Renovaciones, prórrogas, modificaciones, suspensiones y terminación.
- Documentos firmados, adendas, comunicaciones y evidencias.
- Responsables de revisión, aprobación y seguimiento.

Las modificaciones contractuales deberán conservar versiones y fechas de vigencia. Una adenda no debe reescribir las condiciones que regían operaciones anteriores.

Se distinguirán contratos marco, contratos específicos, órdenes derivadas y acuerdos de servicio cuando corresponda. La relación entre ellos deberá ser explícita y no crear obligaciones duplicadas.

### 6O.5. Obligaciones, entregables y cumplimiento

Cada contrato o proyecto podrá generar obligaciones asignadas a una parte responsable, con fecha prevista, condición de cumplimiento, evidencia y estado.

Se contemplan:

- Entregas de bienes, servicios, informes y documentación.
- Pagos, anticipos, certificaciones y garantías.
- Avisos previos, renovaciones y vencimientos.
- Inspecciones, pruebas, aprobaciones y aceptación.
- Hitos de ejecución y compromisos de calidad.
- Obligaciones recurrentes o periódicas.

Una obligación podrá estar pendiente, en curso, cumplida, vencida, suspendida, disputada o cancelada, conservando el historial de cambios. Cumplir una obligación deberá requerir la evidencia adecuada cuando su naturaleza lo exija.

Las alertas y calendarios podrán reunir vencimientos de contratos, hitos, tareas, garantías y entregables, sin duplicar los registros originales.

### 6O.6. Presupuesto, versiones y control de cambios

Cada proyecto podrá tener un presupuesto base aprobado y versiones posteriores, con motivo, fecha, responsable y autorización.

La estructura podrá contemplar:

- Ingresos previstos y financiación.
- Mano de obra propia y contratada.
- Materiales, suministros y repuestos.
- Equipos, alquileres y uso de activos.
- Servicios externos, transporte y logística.
- Gastos indirectos y costos administrativos.
- Impuestos, seguros, garantías y contingencias.
- Reservas y partidas no distribuidas.

Se distinguirán presupuesto original, presupuesto vigente, modificaciones aprobadas, compromisos, costos reales, estimación al término y desviaciones.

El sistema no deberá cambiar silenciosamente el presupuesto original cuando se apruebe una modificación. La comparación histórica debe poder responder qué se aprobó inicialmente, qué cambió, quién lo autorizó y cuál es la previsión vigente.

La disponibilidad presupuestaria se calculará teniendo en cuenta los compromisos válidos y los consumos reales, sin contabilizar dos veces una misma obligación. Las reglas de bloqueo, advertencia o autorización por exceso quedarán configurables.

### 6O.7. Recursos, asignaciones y capacidad

Los proyectos podrán requerir recursos compartidos:

- Personal, responsables, técnicos y cuadrillas.
- Materiales, productos, herramientas y repuestos.
- Maquinaria, vehículos, equipos e instalaciones.
- Servicios de proveedores y contratistas.
- Espacios, almacenes y capacidades productivas.

La asignación indicará recurso, cantidad, período, responsable, proyecto, fase o actividad y estado. Debe diferenciarse lo planificado, solicitado, reservado, entregado, consumido y devuelto.

El sistema podrá advertir conflictos de calendario, sobreasignación de personal, indisponibilidad de equipos o falta de materiales. La planificación avanzada de capacidad y optimización automática queda pendiente de estudiar.

Los datos maestros y las existencias se consultarán desde sus módulos propietarios. El proyecto no mantendrá un catálogo paralelo de productos, empleados, activos o proveedores.

### 6O.8. Costos, compromisos y rentabilidad

La consulta económica del proyecto deberá reunir información originada en los módulos correspondientes:

- Costos de materiales a partir de movimientos y consumos reales de Inventario.
- Mano de obra a partir de partes de tiempo y registros aprobados de Personal.
- Servicios externos desde Compras, contratos y facturas de proveedores.
- Gastos desde Gastos y Caja/Bancos, cuando corresponda.
- Uso, alquiler, mantenimiento y depreciación de activos según las reglas contables.
- Ingresos desde facturación, certificaciones y otros documentos válidos.
- Costos indirectos distribuidos desde Contabilidad de Costos.

Se mostrarán por separado:

1. Presupuesto vigente.
2. Compromisos aprobados aún no ejecutados o facturados.
3. Costos devengados o reconocidos.
4. Pagos realizados y saldos pendientes.
5. Ingresos facturados, reconocidos y cobrados.
6. Estimación de costo e ingreso al finalizar.
7. Desviación y resultado esperado.

No se considerará que un pago equivale siempre a un costo del período ni que una factura equivale automáticamente a avance físico. Las bases contables y analíticas deberán respetar las reglas de cada operación.

La rentabilidad podrá analizarse por proyecto, fase, contrato, cliente, tipo de actividad y período, evitando sumar importes de monedas distintas sin una conversión identificada y fechada.

### 6O.9. Ejecución, avances, certificaciones y entregas

Para proyectos donde el avance físico o técnico sea importante, se estudiará el registro de:

- Cantidades previstas, ejecutadas, verificadas y aceptadas.
- Unidades de medida y precios contractuales.
- Partes diarios, informes de actividad y evidencias.
- Mediciones, inspecciones, pruebas y controles de calidad.
- Certificaciones parciales y acumuladas.
- Trabajos adicionales, cambios de alcance y trabajos rechazados.
- Entregas parciales, recepción provisional y recepción definitiva.

Una certificación deberá conservar período, alcance, cantidades, precios, deducciones, retenciones, anticipos aplicados, aprobaciones y documentos de soporte.

La certificación técnica, la factura, la cuenta por cobrar y el cobro son hechos distintos. Cuando una certificación autorice facturar, se generará una referencia hacia el documento correspondiente; no se duplicará el ingreso ni se creará un cobro ficticio.

### 6O.10. Facturación, pagos y condiciones económicas

Los contratos podrán definir anticipos, pagos periódicos, pagos por hitos, pagos por cantidades ejecutadas, retenciones, garantías y liquidaciones finales.

El sistema deberá relacionar las condiciones con:

- Ofertas, pedidos y facturas de Ventas.
- Facturas de proveedores y obligaciones de Compras.
- Cuentas por Cobrar y Cuentas por Pagar.
- Cobros, pagos y anticipos.
- Caja, bancos y conciliaciones.
- Impuestos, retenciones y Contabilidad General.

Se distinguirán importe contratado, importe certificado, importe facturado, importe reconocido, importe cobrado o pagado y saldo pendiente. Los anticipos y retenciones deberán aplicarse mediante registros explícitos y conciliables.

Las penalizaciones, descuentos, reclamaciones y cambios de alcance requerirán motivo, aprobación y efecto documentado. No se modificarán documentos ya emitidos para simular una liquidación posterior.

### 6O.11. Documentos, expediente y comunicaciones

Cada proyecto y contrato podrá disponer de un expediente organizado por categorías:

- Contratos, anexos y adendas.
- Presupuestos y sus revisiones.
- Planos, diseños, especificaciones y memorias.
- Órdenes, solicitudes y autorizaciones.
- Informes, partes, mediciones y certificaciones.
- Facturas, comprobantes y liquidaciones.
- Fotografías, inspecciones y evidencias de entrega.
- Actas, comunicaciones y decisiones.

Los documentos conservarán fecha, autor, versión, clasificación, relación con el registro de origen y permisos de acceso. Las sustituciones no deberán borrar la versión que justificó una aprobación o una operación histórica.

El expediente podrá permitir búsqueda y filtros por proyecto, contrato, contraparte, fase, tipo documental y período. El almacenamiento de archivos debe seguir las reglas de seguridad y copia de respaldo del sistema, sin depender de servicios externos obligatorios.

### 6O.12. Seguimiento, riesgos, cambios y cierre

El seguimiento deberá permitir identificar retrasos, desviaciones presupuestarias, compromisos vencidos, falta de recursos, entregables pendientes y riesgos.

Se estudiarán:

- Registro de riesgos, probabilidad, impacto, responsable y respuesta.
- Incidencias, problemas, decisiones y solicitudes de cambio.
- Aprobación de cambios de alcance, costo y plazo.
- Registro de causas de retraso y medidas correctivas.
- Indicadores de avance, cumplimiento, costo y calidad.
- Alertas por vencimientos, desviaciones y bloqueos.

El cierre del proyecto deberá verificar entregables, aceptación, liquidación económica, contratos, anticipos, garantías, inventario de materiales sobrantes, activos incorporados, documentos y obligaciones pendientes.

El cierre operativo del proyecto no sustituye el cierre contable del período ni autoriza a eliminar saldos pendientes. Podrán existir proyectos terminados que mantengan garantías, reclamaciones o pagos por liquidar.

### 6O.13. Hallazgos de la auditoría de Everything

**Contracts**
- Mantiene acuerdos con tipo, contraparte, importe, moneda, plazo, etiquetas, notas y documentos adjuntos.
- Controla renovaciones, períodos contractuales, avisos de no renovación, decisiones y un historial de términos anteriores.
- Registra obligaciones de ambas partes, pagos, entregables y avisos; admite recurrencia y conserva ocurrencias cumplidas.
- Puede extraer sugerencias de obligaciones desde documentos o texto, que deben revisarse antes de guardarse.
- Genera calendarios de vencimientos y avisos.
- Sus límites: no es un gestor integral de proyectos, no modela fases, dependencias, recursos, presupuesto de ejecución ni costos reales. Su almacenamiento está centrado en contratos y contactos y depende de Puter.

**Time Tracking (Hourly)**
- Relaciona clientes y proyectos, con tareas, horas, notas, tiempos facturables y no facturables.
- Las tarifas pueden heredarse desde el valor general, cliente o proyecto, y conservar períodos de vigencia.
- Incluye presupuestos por horas o importe, totales mensuales o globales, alertas de consumo y reportes por cliente, proyecto y tarea.
- Permite facturar tiempo, bloquear tarifas y condiciones usadas en facturas, incluir gastos trasladables y registrar pagos parciales.
- Conserva historial al archivar proyectos y clientes.
- Sus límites: el proyecto se orienta a facturación de horas; no ofrece una EDT completa, dependencias, hitos contractuales, compras, inventario compartido ni presupuesto integral de inversión. La sincronización y persistencia dependen de Puter.

**Field Service**
- Aporta el flujo solicitud → presupuesto/oferta → trabajo → visitas → factura → pago.
- Los trabajos pueden ser recurrentes, asignarse a equipos, contener tareas, visitas, materiales, tiempos y gastos.
- Calcula rentabilidad considerando líneas, mano de obra y gastos vinculados; permite facturar el trabajo completo o visitas terminadas.
- Incluye agenda, partes de tiempo, gastos con comprobantes, adjuntos e informes.
- Sus límites: está orientado a empresas de servicios y trabajos operativos; no sustituye la planificación general de proyectos, el control completo de contratos ni el modelo común de costos. Los registros y persistencia son propios de la aplicación.

**Property Management**
- Incluye presupuestos anuales por entidad y cuenta, planificación mensual y comparación presupuesto-real.
- Mantiene tareas con responsables, prioridad, vencimiento, estado y relaciones con propiedades, contratos de arrendamiento, solicitudes y órdenes de trabajo.
- Las órdenes de mantenimiento registran mano de obra, piezas, proveedores y facturas relacionadas.
- Su libro contable y sus dimensiones están adaptados a propiedades y unidades; no constituyen un gestor de proyectos genérico ni un presupuesto integrado con todos los módulos.
- Su persistencia y modelo son independientes.

**CRM**
- Aporta clientes, empresas, contactos, actividades, oportunidades, etapas, historial y previsiones comerciales.
- Los valores de oportunidades y previsiones permiten estudiar el vínculo entre captación comercial, contratos y proyectos.
- No equivale a la ejecución de proyectos ni al registro financiero de contratos; sus datos no deben convertirse en una segunda fuente de clientes o ingresos.

**Accounting y Expense**
- Accounting ofrece facturas, facturas de proveedores, pagos, gastos, líneas imputables a clientes, presupuestos, informes y libro mayor.
- Expense permite agrupar gastos en informes, adjuntar recibos, aprobarlos y relacionarlos con extractos.
- Estos datos pueden alimentar el costo de un proyecto mediante referencias, pero las aplicaciones no proporcionan una dimensión de proyecto universal ni coordinación completa con todas las demás.
- Los importes y mecanismos de persistencia de estas aplicaciones no deben trasladarse sin adaptación: existen modelos de centavos enteros y dependencias de Puter.

**Conclusión de la auditoría:** Everything contiene patrones funcionales útiles para contratos, seguimiento comercial, horas, trabajos, presupuestos y costos. Sin embargo, no ofrece un sistema único de gestión de proyectos y contratos con recursos, ejecución, certificaciones y contabilidad coordinados. Se estudiarán sus reglas y experiencias, no su fragmentación, su stack web ni sus dependencias externas.

### 6O.14. Criterios de diseño para ContaMovil ++

1. Mantener identidades únicas para proyectos, contratos, fases, actividades, hitos, entregables, presupuestos y expedientes.
2. No confundir proyecto, contrato, centro de costo, presupuesto, tarea, orden de trabajo, factura ni certificación.
3. Permitir proyectos sin contrato y contratos sin proyecto, así como relaciones de uno a varios o varios a varios cuando tengan sentido.
4. Relacionar las operaciones de cada módulo con el proyecto y la fase correspondientes, sin copiar sus registros.
5. Conservar versiones de contratos, presupuestos, planes, tarifas y condiciones vigentes al aprobar cada operación.
6. Separar presupuesto, compromiso, costo real, pago, ingreso facturado, ingreso reconocido y cobro.
7. Registrar los recursos planificados, reservados, entregados, consumidos y devueltos como estados distintos.
8. Relacionar horas y costos laborales con Personal y los partes de tiempo, sin convertir una tarifa interna en salario ni en factura automáticamente.
9. Consultar materiales, existencias y movimientos desde Inventario; no mantener existencias paralelas por proyecto.
10. Coordinar compras, facturas, certificaciones, cobros, pagos y asientos mediante el núcleo común, con identificadores de origen e idempotencia.
11. Las operaciones que afecten varios módulos deben confirmarse de forma coordinada o recuperarse sin dejar efectos parciales incoherentes.
12. Las modificaciones de alcance, presupuesto y contrato requieren motivo, versión, autorización y trazabilidad.
13. Mantener monedas originales y conversiones identificadas por fecha, par, fuente y tipo de cambio; nunca sumar monedas distintas sin regla explícita.
14. Permitir informes históricos reproducibles a una fecha de corte, sin recalcular el pasado con tarifas o presupuestos actuales.
15. Aplicar permisos por proyecto, contrato, información financiera y documentos sensibles.
16. Diseñar el uso cotidiano para equipos modestos y trabajo offline, con carga progresiva de cronogramas, expedientes e historiales extensos.
17. Empezar por una base útil de proyectos, fases, tareas, responsables, fechas, presupuesto y vínculos; dejar planificación avanzada, portafolios, nivelación de recursos y analítica predictiva para etapas posteriores.

### 6O.15. Decisiones pendientes

- Qué tipos de proyectos se necesitan realmente en el ámbito inicial y cuáles serán plantillas posteriores.
- Si la primera versión requiere proyectos completos o solo una dimensión de seguimiento asociada a operaciones.
- Estructura jerárquica, profundidad de fases y paquetes de trabajo.
- Métodos de planificación, dependencias, calendarios y cálculo de avance.
- Tipos de contratos, cláusulas, garantías, renovaciones, retenciones y penalizaciones.
- Aprobaciones, firmas, permisos y segregación de funciones.
- Versionado de presupuestos, reservas, compromisos y tolerancias de desviación.
- Reglas de asignación y disponibilidad de personal, equipos, materiales y servicios.
- Métodos de certificación, medición, aceptación y facturación por hitos.
- Distribución de costos indirectos y cálculo de rentabilidad.
- Tratamiento de anticipos, retenciones, monedas y diferencias cambiarias.
- Expediente documental, tamaños, formatos, búsqueda y respaldo offline.
- Indicadores y reportes mínimos necesarios.
- Relación con centros de costo, presupuestos generales, producción, mantenimiento, activos y comercio exterior.
- Requisitos de operación concurrente, recuperación, auditoría y cierre.
- Qué capacidades quedan fuera de la primera etapa para preservar simplicidad y rendimiento.

## 6O-A. Profundización del Diseño de Gestión de Proyectos y Contratos

### 6O-A.1. Alcance y propósito

La Gestión de Proyectos y Contratos debe permitir planificar, ejecutar, controlar y cerrar iniciativas temporales o compromisos contractuales, relacionando sus dimensiones operativas, documentales, humanas y económicas. No debe limitarse a un tablero de tareas ni convertirse en una contabilidad paralela.

El diseño debe servir para distintos escenarios:
- Proyectos internos de mejora, organización, investigación o transformación.
- Proyectos de inversión, construcción, instalación, ampliación y modernización.
- Proyectos productivos, agrícolas, industriales, logísticos y de servicios.
- Trabajos ejecutados para clientes, por cuenta propia o mediante terceros.
- Contratos de clientes, proveedores, servicios, mantenimiento, arrendamiento, empleo, licencias y otros acuerdos.
- Programas o carteras que agrupan varios proyectos relacionados, cuando esa complejidad esté justificada.

El alcance funcional se estudiará de forma gradual. La existencia de una capacidad en Everything no significa que deba incorporarse automáticamente a la primera versión.

### 6O-A.2. Entidades que deben mantenerse diferenciadas

1. **Proyecto:** iniciativa con objetivo, alcance, responsable, período, estado y resultado esperado. Puede existir sin contrato y puede relacionarse con varios contratos.
2. **Programa o cartera:** agrupación de proyectos que comparten objetivos, recursos o prioridades. Es una ampliación avanzada, no un requisito inicial.
3. **Contrato:** acuerdo formal entre partes, con objeto, alcance pactado, vigencia, condiciones, obligaciones, importes, hitos, anexos y reglas de modificación. Puede cubrir un proyecto, varios proyectos o una prestación recurrente.
4. **Presupuesto del proyecto:** previsión aprobada de ingresos, costos, recursos y períodos. No equivale al contrato ni a una cuenta contable.
5. **Centro de costo:** dimensión organizativa para acumular y analizar costos. Puede recibir costos de varios proyectos y un proyecto puede distribuirse entre varios centros.
6. **Estructura de desglose del trabajo (EDT/WBS):** descomposición del alcance en fases, paquetes de trabajo, actividades y entregables.
7. **Tarea o actividad:** unidad de trabajo planificable y asignable. No debe confundirse con una orden de trabajo de mantenimiento ni con un movimiento económico.
8. **Hito:** acontecimiento o resultado verificable en una fecha o condición determinada. Puede habilitar una revisión, certificación, aceptación o facturación.
9. **Entregable:** resultado que debe producirse y, cuando corresponda, presentarse y ser aceptado por una parte.
10. **Orden de trabajo:** instrucción operativa para ejecutar un servicio, reparación, fabricación o intervención. Puede pertenecer a un proyecto, pero conserva su propio flujo.
11. **Documento comercial o financiero:** oferta, pedido, factura, certificación, nota de crédito, obligación, cobro o pago. Mantiene su identidad y su módulo de origen.

Las relaciones deben permitir cardinalidades reales: un contrato puede cubrir varios proyectos; un proyecto puede depender de contratos diferentes; una tarea puede producir varios consumos o entregables; un hito puede relacionarse con una certificación y una factura sin convertirse en ellas.

### 6O-A.3. Ficha y ciclo de vida del proyecto

Cada proyecto podrá disponer, según su tipo, de:
- Código interno único, nombre, descripción y objetivo.
- Tipo, categoría, unidad organizativa y prioridad.
- Cliente, entidad promotora, propietario, beneficiario y otras partes relacionadas.
- Responsable, patrocinador, director y equipo participante.
- Fecha prevista y real de inicio y terminación.
- Estado de ciclo de vida: propuesta, evaluación, aprobado, planificado, activo, suspendido, en revisión, finalizado, cancelado o cerrado, con transiciones controladas.
- Alcance, exclusiones, supuestos, restricciones, criterios de éxito y condiciones de aceptación.
- Ubicación, instalación, finca, unidad productiva, obra o centro relacionado.
- Moneda de planificación y moneda funcional, cuando corresponda.
- Documentos, fotografías, planos, especificaciones, actas, comunicaciones y evidencias.
- Etiquetas, categorías y relaciones con otros proyectos.

La ficha debe conservar versiones de los datos relevantes. Cambiar el responsable, las fechas o el alcance no debe borrar quién tomó la decisión ni los valores anteriores cuando estos afecten el control del proyecto.

### 6O-A.4. Alcance, fases, actividades y dependencias

- Descomponer el proyecto en fases, paquetes de trabajo, actividades y entregables mediante una EDT configurable.
- Permitir distintos niveles de detalle según el tamaño del proyecto, sin obligar a usar una estructura compleja en trabajos sencillos.
- Definir responsables, participantes, fechas, duración estimada, prioridad, esfuerzo, recursos requeridos y criterios de terminación.
- Relacionar actividades mediante dependencias, por ejemplo inicio-inicio, fin-inicio, fin-fin o restricciones justificadas.
- Identificar ruta crítica y holguras en proyectos que requieran programación avanzada.
- Registrar tareas recurrentes solo cuando respondan a una regla operativa real.
- Diferenciar avance físico, avance temporal, esfuerzo consumido y avance financiero; no calcular un único porcentaje mezclando magnitudes distintas.
- Permitir reprogramaciones sin perder la fecha y el plan aprobados anteriormente.
- Mantener tareas, órdenes de trabajo y visitas de servicio enlazadas, sin duplicar sus registros.

### 6O-A.5. Hitos, entregables, certificaciones y aceptación

- Definir hitos con fecha prevista, responsable, descripción, criterios verificables, estado y evidencias.
- Relacionar hitos con actividades, fases, entregables y condiciones contractuales.
- Registrar entregables en preparación, presentados, observados, aprobados, rechazados o sustituidos.
- Conservar revisiones, comentarios, responsables, fechas de presentación y aceptación.
- Permitir actas de recepción, conformidad, avance de obra, certificaciones de servicios y aprobaciones parciales.
- Diferenciar certificación técnica de derecho a facturar, emisión de factura, reconocimiento de ingreso y cobro.
- Un hito completado no debe generar automáticamente una factura o un asiento si faltan validaciones comerciales, fiscales o contables.
- Las retenciones, garantías, anticipos y liberaciones se tratarán como condiciones financieras relacionadas con el contrato y los documentos que correspondan.

### 6O-A.6. Presupuesto, estimaciones y control económico

El presupuesto debe poder estructurarse por fase, paquete de trabajo, actividad, recurso, cuenta, centro de costo, período y moneda, según el nivel requerido.

Debe contemplar:
- Costos directos e indirectos.
- Materiales, productos, repuestos y consumibles.
- Mano de obra interna y externa.
- Equipos, maquinaria, uso de activos y alquileres.
- Servicios contratados, transporte, logística, seguros, permisos y otros gastos.
- Impuestos recuperables y no recuperables, tratados conforme al motor fiscal.
- Contingencias, reservas y riesgos económicos.
- Ingresos previstos, precio contratado, margen y rentabilidad esperada, cuando el proyecto sea comercial.
- Presupuestos iniciales, revisiones, versiones y presupuesto vigente aprobado.
- Compromisos originados en órdenes de compra, contratos, pedidos y servicios autorizados.
- Costos reales procedentes de documentos y movimientos registrados en los módulos de origen.
- Costos pendientes de recibir o facturar, estimaciones y provisiones, claramente separados de los importes contabilizados.
- Desviaciones por importe, porcentaje, fase, actividad, recurso y período.

El sistema deberá distinguir presupuesto aprobado, presupuesto revisado, comprometido, ejecutado, facturado, pagado y estimado al cierre. Estos conceptos no son intercambiables. El control presupuestario no debe crear movimientos contables por sí mismo.

### 6O-A.7. Recursos, asignaciones y seguimiento de ejecución

- Asignar trabajadores, equipos, vehículos, instalaciones, materiales, herramientas y servicios a proyectos, fases o actividades.
- Consultar disponibilidad y reservas en los módulos responsables, sin crear una segunda existencia de inventario ni una ficha laboral duplicada.
- Registrar partes de tiempo y esfuerzo con fecha, trabajador, actividad, proyecto, centro de costo y tipo de hora.
- Distinguir horas trabajadas, horas facturables, horas no facturables, horas extra y tiempos improductivos.
- Aplicar tarifas internas de costo y tarifas comerciales facturables por separado.
- Conservar la tarifa, moneda y reglas aplicables al momento de registrar o aprobar el tiempo; los cambios posteriores no deben revalorizar silenciosamente períodos ya aprobados o facturados.
- Registrar materiales previstos, reservados, entregados, consumidos y devueltos como estados distintos.
- Relacionar equipos y activos con períodos de uso, costos operativos y órdenes de trabajo cuando sea necesario.
- Controlar responsables, carga de trabajo, asignaciones simultáneas y conflictos de disponibilidad.
- Registrar avances, incidencias, riesgos, decisiones, cambios, reuniones y observaciones.

### 6O-A.8. Gestión de contratos y obligaciones

La ficha contractual debe contemplar:
- Número o código, título, tipo, contraparte y contactos autorizados.
- Objeto, alcance, entregables, exclusiones y anexos.
- Fecha de firma, inicio, terminación, períodos de vigencia y renovaciones.
- Valor, moneda, periodicidad, forma de pago, anticipos, retenciones, garantías y límites.
- Condiciones de precio, tarifas, reajustes, penalizaciones, descuentos y revisiones.
- Obligaciones de cada parte, responsables, fechas de cumplimiento y evidencias.
- Cláusulas de notificación, preaviso, renovación automática, terminación, suspensión y resolución de controversias.
- Documentos originales, modificaciones, adendas, versiones y firmas.
- Estado contractual y decisiones documentadas: en preparación, revisión, vigente, suspendido, vencido, renovado, terminado o rescindido.

Las obligaciones pueden ser pagos, entregables, servicios, informes, avisos, garantías, seguros, permisos u otras acciones. Deben poder repetirse con reglas de calendario y conservar historial de cada cumplimiento. Las obligaciones financieras deben enlazarse con Cuentas por Cobrar/Pagar; las obligaciones no financieras permanecen en el seguimiento contractual.

Los avisos de vencimiento y renovación deben calcularse con fechas de vigencia, períodos de preaviso y reglas del contrato. Una decisión de renovar, no renovar, notificar o terminar debe quedar registrada con fecha, responsable y evidencia. La renovación crea un nuevo período o versión contractual; no sobrescribe la historia anterior.

### 6O-A.9. Certificaciones, facturación, cobros y pagos

- Relacionar contratos y proyectos con ofertas, pedidos, facturas, certificaciones, notas de crédito y documentos de proveedores.
- Permitir facturación por anticipo, hito, avance certificado, entrega, período, visita, unidad de obra o precio global, según el contrato.
- Soportar facturación parcial y acumulativa, evitando facturar dos veces el mismo entregable, cantidad o visita.
- Distinguir importe contratado, ejecutado, certificado, facturado, cobrado y pendiente.
- Relacionar retenciones contractuales, anticipos y garantías con sus documentos y fechas de liberación.
- Los pagos a proveedores y cobros de clientes se aplican a las obligaciones correspondientes y actualizan Caja/Bancos y Contabilidad una sola vez.
- Los contratos de precio fijo, por tiempo y materiales, por tarifa periódica, por unidad, por hitos o mixtos deben poder modelarse sin forzar todos al mismo esquema.
- Las diferencias de alcance y trabajos adicionales requieren autorización, presupuesto revisado y, cuando corresponda, adenda contractual antes de generar obligaciones o facturación.

### 6O-A.10. Gestión de cambios, riesgos y control documental

- Registrar solicitudes de cambio de alcance, plazo, costo, calidad o recursos.
- Evaluar impacto en cronograma, presupuesto, contratos, riesgos y entregables.
- Mantener estados de solicitud, análisis, aprobación, rechazo, implementación y verificación.
- No modificar la línea base aprobada sin una revisión formal y trazable.
- Mantener registro de riesgos con probabilidad, impacto, responsable, respuesta y estado.
- Registrar incidencias, problemas, decisiones, actas, comunicaciones y acciones correctivas.
- Conservar documentos por versión, tipo, fecha, autor, proyecto/contrato relacionado y nivel de acceso.
- Mantener enlaces a archivos comunes cuando el documento ya exista en otro módulo, evitando copias divergentes.
- Proteger información contractual, laboral, financiera y de clientes mediante permisos específicos y auditoría de consulta o modificación cuando sea necesario.

### 6O-A.11. Informes y análisis

El módulo deberá permitir consultas e informes como:
- Cartera de proyectos por estado, responsable, prioridad, cliente, unidad y período.
- Cronograma previsto frente al real, hitos atrasados y actividades críticas.
- Avance físico, avance de entregables y avance financiero por separado.
- Presupuesto inicial y vigente frente a compromisos, costos reales y estimación al cierre.
- Desviaciones de plazo, costo, recursos y alcance.
- Rentabilidad prevista y real, ingresos contratados, facturados y cobrados.
- Costos por fase, actividad, centro de costo, trabajador, equipo, material y proveedor.
- Contratos próximos a vencer, obligaciones pendientes, renovaciones y garantías.
- Certificaciones, entregables pendientes de aceptación y facturación pendiente.
- Anticipos, retenciones, cuentas por cobrar y pagar vinculadas.
- Historial de cambios, decisiones, riesgos y cumplimiento.
- Comparación entre proyectos y análisis de cartera, sin sumar monedas diferentes como si fueran una sola.

Los informes deben poder reconstruirse a una fecha de corte y distinguir datos originales, revisiones aprobadas, valores reales y estimaciones.

### 6O-A.12. Integración transversal con ContaMovil ++

- **Datos maestros:** clientes, proveedores, trabajadores, productos, servicios, unidades, almacenes, activos y cuentas conservan identidad única.
- **Ventas y Facturación:** contratos, ofertas, pedidos, entregas, certificaciones, facturas y notas de crédito comparten referencias y evitan duplicar ingresos o cantidades.
- **Compras y Proveedores:** órdenes, servicios contratados, recepciones, facturas y compromisos se vinculan al proyecto y a sus partidas presupuestarias.
- **Inventario y Logística:** reservas, entregas, consumos, devoluciones y traslados se registran en el inventario común y se atribuyen al proyecto.
- **Personal y Nóminas:** asignaciones y partes de tiempo se relacionan con proyectos y centros; el costo laboral se reconoce según el proceso de nómina y las reglas contables, sin duplicarlo.
- **Caja y Bancos / Cuentas por Cobrar y Pagar:** anticipos, cobros, pagos, retenciones y saldos se relacionan con documentos y contratos.
- **Contabilidad General:** recibe los efectos contables originados en las operaciones reales, con dimensiones de proyecto, actividad y centro de costo; no contabiliza de nuevo los importes mostrados en el presupuesto.
- **Costos y Presupuestos:** comparte dimensiones, versiones presupuestarias, distribuciones y ejecución real.
- **Activos Fijos y Mantenimiento:** vincula inversiones, instalaciones, equipos, obras en curso, mejoras capitalizables, órdenes y costos de mantenimiento.
- **Producción y Calidad:** relaciona órdenes, lotes, controles, entregables, cantidades, consumos y costos cuando el proyecto incluya producción o transformación.
- **Comercio Exterior y Logística:** vincula expedientes, importaciones, exportaciones, embarques, gastos atribuibles y entregas a proyectos.
- **Auditoría y Cierres:** registra aprobaciones, cambios de línea base, certificaciones, modificaciones contractuales, aplicaciones, reversos y cierres.

Cada efecto debe conservar su identificador de origen y una referencia al proyecto o contrato. La atribución a varios proyectos debe definirse mediante distribución explícita y verificable; no se debe copiar un gasto o movimiento para que aparezca en cada proyecto.

### 6O-A.13. Hallazgos de la auditoría de Everything

- **Projects:** es una referencia funcional de gestión ligera. Incluye proyectos, tableros Kanban, columnas configurables, tareas, prioridades, etiquetas, responsables, listas de comprobación, comentarios, archivos, vistas guardadas, búsqueda entre proyectos, agenda Today, tareas recurrentes, hitos con fechas y progreso, y cronograma tipo Gantt con reprogramación. El proyecto admite un resumen/brief, plantillas, duplicación, archivo, papelera, puntos de restauración, historial de deshacer/rehacer y exportación de calendario.
- **Projects / límites:** el propio README lo caracteriza como una herramienta ligera tipo Trello/Asana, no como gestión empresarial avanzada. No aporta por sí solo un modelo completo de contratos, EDT formal, línea base de costos y plazos, recursos valorizados, compromisos de compra, certificaciones, facturación por hitos, control de cambios formal ni rentabilidad contable. Su persistencia depende de Puter y sus documentos de proyecto son independientes.
- **Contracts:** permite contratos de servicios, proveedores, NDA, empleo, arrendamiento, licencias y otros; contraparte, valor, moneda, periodicidad, etiquetas, notas, estado, documentos adjuntos, contactos, renovaciones y obligaciones de ambas partes. Incluye obligaciones recurrentes con historial de ocurrencias, preavisos, decisiones de renovación/terminación, calendario de vencimientos, importación CSV y restauración de datos.
- **Contracts / límites:** las obligaciones se guardan junto al contrato y los documentos en su propio espacio de almacenamiento. Los importes se agrupan por moneda y una conversión manual se presenta como estimación. No es un sistema de proyectos, cuentas por cobrar/pagar ni ejecución contractual integrada con inventario y contabilidad.
- **Time Tracking (Hourly):** separa clientes, proyectos y registros de tiempo; permite cronómetro, partes manuales, tareas/notas, horas facturables y no facturables, presupuestos por horas o importe, tarifas por defecto/cliente/proyecto/registro y tarifas con vigencia. Al facturar congela tarifa, redondeo, mínimo y moneda para proteger el historial. Tiene entradas agrupadas por mes y facturación/exportación.
- **Time Tracking / límites:** su proyecto es principalmente una dimensión de tiempo facturable, no una estructura completa de fases, hitos, contratos, recursos, costos y entregables. Sus clientes y proyectos no comparten identidad con los demás módulos de Everything.
- **Field Service:** aporta un flujo operativo request → quote → job → visits → invoice → payment. Los trabajos pueden ser únicos o recurrentes, asignan equipo, visitas y recordatorios de facturación; las ofertas incluyen líneas, descuentos, impuestos y anticipos; las facturas pueden emitirse por trabajo o visita; pagos se aplican a facturas. Sus informes incluyen ingresos, antigüedad de cuentas, conversión de ofertas, visitas, gastos y clientes.
- **Field Service / costos:** estima beneficio con costos de líneas, mano de obra de partes de tiempo y gastos relacionados. Es un patrón útil para servicios, pero no reemplaza el presupuesto integral ni la contabilidad de costos; sus datos y flujo son propios. Las conversiones y actualizaciones relacionadas se realizan en varias escrituras, por lo que no constituyen garantía de atomicidad durable entre todos los registros.
- **Property Management:** aporta presupuestos anuales por propiedad y cuenta, distribuidos por mes, y comparación de presupuesto frente a ejecución. Sus tareas y órdenes de mantenimiento permiten relacionar trabajo con propiedad, unidad, proveedor y costos. El libro financiero puede filtrar por propiedades, pero la dimensión propiedad no equivale a una estructura genérica de proyectos.
- **Accounting y Expense:** ofrecen patrones de clasificación de transacciones, cuentas, gastos, presupuestos e informes. No proporcionan una dimensión de proyecto común a todas las aplicaciones ni una asignación integral de costos y compromisos a proyectos.
- Las aplicaciones citadas utilizan estructuras y persistencias independientes y dependen de Puter. Se deben estudiar sus reglas funcionales, no trasladar esa separación de datos, el stack web, las dependencias ni los mecanismos de nube a ContaMovil ++.

### 6O-A.14. Criterios de diseño para ContaMovil ++

1. Mantener proyecto, programa, contrato, presupuesto, centro de costo, tarea, hito, entregable, orden de trabajo y documento financiero como entidades diferenciadas y relacionadas.
2. Permitir proyectos sin contrato y contratos sin proyecto; no forzar relaciones que no correspondan al negocio.
3. Usar identificadores comunes y referencias de origen para relacionar operaciones, sin duplicar clientes, proveedores, productos, personal, activos o documentos.
4. Separar alcance, cronograma, avance físico, esfuerzo, presupuesto, compromiso, costo real, facturación, cobro y rentabilidad.
5. Conservar líneas base y versiones aprobadas; las reprogramaciones y revisiones no deben borrar el plan anterior.
6. Registrar cambios de alcance, presupuesto y plazo mediante solicitudes, evaluación y autorización.
7. Un hito o tarea terminada no debe producir por sí solo un asiento, factura, cobro o pago sin cumplir las reglas del módulo responsable.
8. Los costos reales deben proceder de operaciones originales y atribuirse al proyecto una sola vez.
9. Los costos compartidos deben distribuirse con criterios explícitos, reproducibles y reversibles.
10. Congelar snapshots de tarifas, precios, moneda y condiciones aplicables cuando se aprueben o facturen documentos.
11. Distinguir obligación contractual no financiera de obligación financiera y enlazar esta última con CxC/CxP.
12. Las certificaciones, anticipos, retenciones, garantías y facturación acumulativa deben controlar cantidades e importes ya aplicados.
13. Las renovaciones contractuales y recurrencias deben conservar períodos anteriores e historial de cumplimiento.
14. La eliminación de un proyecto o contrato con operaciones relacionadas debe bloquearse o pasar por un proceso de archivo/cierre y dependencias; no borrar efectos económicos.
15. Las operaciones multi-módulo deben ser idempotentes, coordinadas, trazables y recuperables ante fallos.
16. Los permisos deben diferenciar consulta, planificación, aprobación, modificación contractual, certificación, autorización de gasto y cierre.
17. La experiencia básica debe ser ligera y útil en proyectos pequeños; EDT avanzada, ruta crítica, cartera, valor ganado y escenarios pueden añadirse progresivamente.
18. La operación local/offline debe permitir capturar avances y partes de tiempo, resolver conflictos de sincronización sin sobrescribir silenciosamente y validar las operaciones económicas antes de confirmarlas.
19. Los informes deben respetar moneda, fecha de corte, versiones presupuestarias y estados de cada documento.
20. La primera implementación no debe abarcar automáticamente todas las funciones descritas; la prioridad y el alcance se decidirán tras el análisis global de módulos.

### 6O-A.15. Decisiones pendientes

- Qué tipos de proyectos se necesitan inicialmente y cuáles se reservarán para etapas posteriores.
- Si la primera versión requiere únicamente ficha, tareas, responsables, hitos y presupuesto básico, o también EDT y cronograma avanzado.
- Nivel de profundidad de fases, dependencias, ruta crítica y línea base.
- Tratamiento de programas y carteras de proyectos.
- Dimensiones presupuestarias, monedas, períodos, contingencias y reservas.
- Políticas para costos compartidos, tarifas internas, mano de obra y uso de activos.
- Relación entre presupuesto, compromiso, costo real, provisión y estimación al cierre.
- Modalidades contractuales prioritarias y campos específicos por tipo.
- Modelos de certificación, anticipos, retenciones, garantías, penalizaciones y facturación.
- Reglas de aprobación de cambios de alcance, plazo, costo y condiciones contractuales.
- Gestión de riesgos, incidencias, documentos, firmas y permisos.
- Integración con compras, ventas, producción, mantenimiento, logística y comercio exterior.
- Indicadores de avance, desempeño, rentabilidad y control de cartera.
- Requisitos de trabajo offline, concurrencia, restauración y auditoría.
- Qué funciones avanzadas —valor ganado, planificación de cartera, simulación de escenarios y análisis predictivo— quedan fuera del alcance inicial.

## 6P. Diseño integrado de Gestión de Calidad y Control de Procesos

**Estado: propuesta de diseño; alcance, prioridad y profundidad funcional pendientes de análisis.** Esta sección estudia un sistema transversal de calidad aplicable a materiales, productos, procesos, servicios, equipos y entregas. No aprueba por sí sola un módulo especializado para la primera versión. Las funciones básicas podrán formar parte de los módulos operativos y un espacio común de calidad se justificará cuando la complejidad y el volumen lo requieran.

El objetivo es prevenir defectos, verificar requisitos, documentar evidencias, controlar no conformidades y asegurar que las acciones adoptadas sean eficaces. La calidad no debe limitarse a una inspección final: debe acompañar las operaciones desde la planificación y recepción hasta la producción, almacenamiento, mantenimiento y entrega.

### 6P.1. Conceptos y límites funcionales

Se deberán diferenciar los siguientes conceptos:

1. **Calidad:** grado en que un producto, servicio o proceso cumple requisitos definidos y satisface el uso previsto.
2. **Requisito o criterio de aceptación:** condición verificable que debe cumplirse, con su método de evaluación, tolerancia y evidencia necesaria.
3. **Plan de calidad:** conjunto organizado de controles, responsables, frecuencias, criterios, registros y respuestas previstos para un proceso, producto o proyecto.
4. **Inspección:** actividad de comprobación en un momento o etapa determinada.
5. **Ensayo o medición:** procedimiento para obtener un resultado cuantitativo o cualitativo mediante un método definido.
6. **Muestra:** unidad o conjunto de unidades seleccionadas para evaluar un lote, proceso o población.
7. **Lote de inspección:** conjunto identificado de material o productos sometidos a una misma evaluación.
8. **Defecto:** incumplimiento identificado en una característica o requisito.
9. **No conformidad:** incumplimiento documentado de un requisito aplicable. Puede afectar un producto, servicio, proceso, documento o sistema.
10. **Incidencia:** evento o problema operativo que requiere atención; no toda incidencia constituye una no conformidad formal.
11. **Contención:** medida inmediata para impedir que un material, producto o servicio posiblemente no conforme avance o se utilice indebidamente.
12. **Corrección:** acción que elimina un incumplimiento detectado en un caso concreto.
13. **Acción correctiva:** acción destinada a eliminar la causa de una no conformidad y prevenir su repetición.
14. **Acción preventiva o de mejora:** medida que reduce un riesgo o mejora un proceso antes de que aparezca una no conformidad.
15. **Liberación:** autorización documentada para utilizar, trasladar, continuar procesando o entregar algo que ha superado los controles aplicables.
16. **Trazabilidad:** capacidad de reconstruir el origen, los movimientos, transformaciones, controles, resultados y destino de un elemento.

Una inspección no equivale a una aprobación automática. Un resultado pendiente, una muestra insuficiente o una medición sin instrumento válido no deberán presentarse como conformidad.

### 6P.2. Alcance de calidad y objetos controlados

El modelo debe poder aplicarse a:

- Materias primas, materiales auxiliares, envases y suministros recibidos.
- Productos terminados, semielaborados, subproductos y lotes de producción.
- Operaciones, etapas y parámetros de procesos productivos.
- Servicios prestados y trabajos ejecutados por personal propio o terceros.
- Equipos, instrumentos de medición, instalaciones y condiciones ambientales.
- Almacenes, condiciones de conservación, manipulación y transporte.
- Documentos, registros, procedimientos y entregables de proyectos o contratos.
- Productos devueltos, reclamaciones, garantías y servicios posventa.

El objeto controlado conservará su identidad en el módulo propietario. Calidad registrará controles, resultados, decisiones y referencias, sin convertirse en un segundo inventario, catálogo de productos, registro de activos, expediente de mantenimiento o sistema de facturación.

### 6P.3. Requisitos, especificaciones y planes de control

Se estudiará un catálogo versionado de requisitos y especificaciones por producto, familia, proveedor, proceso, cliente, contrato o tipo de servicio.

Cada criterio podrá definir:

- Característica a comprobar y descripción.
- Unidad de medida, formato y precisión requerida.
- Valor nominal, límites inferior y superior, tolerancias o lista de respuestas válidas.
- Método, procedimiento e instrumento de evaluación.
- Frecuencia y etapa de control.
- Tamaño de muestra y regla de selección, cuando aplique.
- Responsable y nivel de autorización.
- Evidencia requerida y condiciones de aceptación.
- Respuesta prevista ante resultado fuera de criterio.

Los planes de control podrán organizar controles de recepción, proceso, producto terminado, despacho, mantenimiento o servicio. Deberán conservar versión, vigencia, aprobación y alcance.

Un cambio de especificación no debe alterar retroactivamente el criterio aplicado a un lote o una inspección anterior. Cada resultado conservará la versión de la regla utilizada.

### 6P.4. Inspecciones, listas de comprobación y ensayos

Las inspecciones podrán ser programadas, por evento, por recepción, por etapa de producción, por muestreo, por reclamación o por solicitud extraordinaria.

Los formularios configurables podrán incluir:

- Secciones y preguntas.
- Conforme/no conforme, sí/no y opciones múltiples.
- Valores numéricos, rangos, tolerancias y unidades.
- Lecturas de instrumentos y condiciones de medición.
- Texto, observaciones y motivos.
- Fotografías, documentos y archivos adjuntos.
- Fecha, hora, ubicación, responsable y firma.
- Resultado automático y decisión de revisión.

Se deberá distinguir entre una respuesta informativa y una respuesta que determina conformidad. Las preguntas obligatorias, los rangos inválidos y las evidencias requeridas se validarán antes de finalizar.

Los formularios podrán reutilizarse mediante plantillas, pero las inspecciones realizadas conservarán una instantánea de los criterios vigentes. Editar una plantilla no modificará controles históricos.

Las mediciones podrán conservar resultado original, unidad, método, instrumento, calibración aplicable, fecha, responsable y observaciones. Los datos corregidos deberán mantener el valor anterior y la justificación.

### 6P.5. Muestreo, lotes y planes de aceptación

Para controles por lotes se estudiará la selección de muestras y la decisión sobre el conjunto inspeccionado.

Se contemplan:

- Identificación de lote, cantidad total y cantidad inspeccionada.
- Tamaño de muestra y método de selección.
- Número y tipo de defectos encontrados.
- Clasificación por gravedad o impacto.
- Criterios de aceptación, rechazo o inspección adicional.
- Muestreo aleatorio, por etapas o dirigido, según la naturaleza del proceso.
- Reinspección y ampliación de muestra con motivo documentado.

Los planes estadísticos de muestreo, niveles de inspección y límites de calidad aceptable deberán ser configurables y sustentados en la norma o política que corresponda. No se impondrá un plan universal sin conocer el sector y los requisitos aplicables.

Una muestra aprobada no debe confundirse con la inspección individual de todas las unidades. La decisión sobre el lote conservará el método utilizado y sus limitaciones.

### 6P.6. Control de recepción y evaluación de proveedores

La recepción podrá activar controles según producto, proveedor, criticidad, historial, contrato y especificación vigente.

El flujo propuesto será:

1. Identificar la recepción y su documento de origen.
2. Registrar cantidad recibida y lotes o números de serie disponibles.
3. Determinar los controles exigidos.
4. Registrar muestras, mediciones, documentos y evidencias.
5. Clasificar resultados y no conformidades.
6. Asignar estado de aceptación, aceptación condicionada, cuarentena o rechazo.
7. Autorizar la liberación o registrar la devolución y otras disposiciones.
8. Relacionar resultados con proveedor, orden, factura y lote de inventario.

El material pendiente de inspección no deberá confundirse con existencias disponibles para consumo o venta. Las reglas de cuarentena, ubicación restringida y disponibilidad deben residir coordinadamente con Inventario.

La evaluación de proveedores podrá considerar calidad de entregas, defectos, rechazos, puntualidad, respuesta a reclamaciones y cumplimiento documental. Los indicadores deberán tomar en cuenta volúmenes y períodos para evitar comparaciones engañosas.

La no conformidad del proveedor podrá generar reclamación, reposición, devolución, nota de crédito o acción correctiva, pero cada efecto se registrará en el módulo correspondiente.

### 6P.7. Control durante la producción y los procesos

Los controles de proceso deberán vincularse a órdenes de producción, fórmulas, rutas, etapas, equipos, turnos y lotes.

Se estudiará:

- Parámetros de proceso y rangos permitidos.
- Inspecciones iniciales, durante el proceso y finales.
- Registro de temperaturas, tiempos, cantidades, humedad, presión u otras variables pertinentes.
- Verificación de equipos e instrumentos utilizados.
- Control de materiales y componentes incorporados.
- Identificación de productos en proceso y lotes afectados.
- Rechazos, reprocesos, desperdicios y mermas.
- Aprobación para continuar a la siguiente etapa.
- Trazabilidad de operario, equipo, fecha, turno y condiciones.

Un resultado fuera de criterio podrá detener una etapa o poner en retención el lote según la política aplicable. La liberación deberá estar autorizada y documentada.

Los controles no deben duplicar las capturas de producción. Si una medición ya pertenece a una operación productiva, calidad la referenciará o validará, conservando la fuente original.

### 6P.8. No conformidades, defectos y reclamaciones

Cada no conformidad tendrá un registro identificable y relacionado con el origen:

- Recepción, proveedor o compra.
- Producto, lote, serie o ubicación.
- Orden y etapa de producción.
- Inspección, ensayo o instrumento.
- Servicio, visita o trabajo.
- Cliente, devolución, garantía o reclamación.
- Documento, contrato, proyecto o proceso interno.

Datos a considerar:

- Descripción objetiva y requisito incumplido.
- Fecha de detección y fecha del hecho, si son distintas.
- Responsable, área y origen.
- Clasificación de gravedad, alcance y prioridad.
- Cantidad afectada y unidades de medida.
- Riesgo para seguridad, uso, cumplimiento o cliente.
- Evidencias, fotografías y resultados.
- Contención inmediata y responsable.
- Disposición propuesta y aprobaciones.
- Análisis de causa y acciones.
- Verificación de eficacia y cierre.

Los estados podrán incluir detectada, en evaluación, contenida, en investigación, con acción pendiente, en verificación, cerrada, reabierta o aceptada bajo concesión autorizada.

Se deberá distinguir una corrección local de una acción correctiva que trate la causa. Cerrar un registro no deberá borrar su historial ni liberar automáticamente otros lotes o documentos relacionados.

### 6P.9. Contención, cuarentena y disposición del material

Ante un resultado no conforme se estudiarán medidas como:

- Bloqueo preventivo de disponibilidad.
- Traslado a ubicación de cuarentena.
- Identificación física y documental.
- Suspensión de consumo, transformación, despacho o entrega.
- Evaluación de otros lotes o productos potencialmente afectados.
- Devolución al proveedor.
- Reprocesamiento o reparación.
- Reclasificación o uso alternativo autorizado.
- Destrucción, descarte o baja.
- Aceptación excepcional bajo concesión documentada.

La disposición deberá indicar cantidad, alcance, autoridad, motivo y evidencia. Cuando una parte del lote sea conforme y otra no, se conservarán cantidades separadas y trazables.

La cuarentena de calidad y el bloqueo por inventario no deben ser dos saldos independientes. El estado de disponibilidad se coordinará con Inventario y las operaciones de salida deberán respetarlo.

### 6P.10. Acciones correctivas, preventivas y mejora continua

Las acciones podrán originarse en no conformidades, auditorías, reclamaciones, indicadores, análisis de riesgos o propuestas de mejora.

El flujo podrá incluir:

1. Definición del problema y alcance.
2. Contención inmediata.
3. Análisis de causas.
4. Identificación de causa raíz y factores contribuyentes.
5. Plan de acción con responsables, recursos y fechas.
6. Aprobación y ejecución.
7. Evidencias de implementación.
8. Verificación de resultados.
9. Evaluación de recurrencia y eficacia.
10. Cierre o reapertura.

Se estudiarán métodos de análisis como los cinco porqués, diagrama causa-efecto y análisis de modos y efectos de fallo. Serán herramientas de apoyo, no sustitutos de la evidencia.

Una acción podrá generar tareas, mantenimiento, capacitación, cambio de especificación, modificación de proceso, reclamación a proveedor o ajuste documental. Cada resultado se registrará en su módulo propietario.

Las acciones vencidas, ineficaces o repetidas deberán escalarse. La misma causa recurrente podrá relacionar varias no conformidades sin fusionar ni borrar sus expedientes.

### 6P.11. Equipos de medición, calibración y validez de resultados

Los instrumentos de medición deberán relacionarse con Activos y Mantenimiento cuando corresponda.

Se estudiará el registro de:

- Identificación, tipo, fabricante y número de serie.
- Rango, resolución y precisión.
- Ubicación y responsable.
- Estado de uso y criticidad.
- Certificados de calibración o verificación.
- Fecha de calibración, vencimiento e intervalo.
- Resultados, desviaciones y ajustes.
- Mantenimiento, reparación y sustitución.
- Restricciones o retirada de uso.

Un instrumento vencido, dañado o fuera de tolerancia podrá quedar bloqueado para controles que requieran validez metrológica.

Si se descubre que un instrumento estaba fuera de tolerancia, deberá poder identificarse qué inspecciones, lotes y decisiones pudieron verse afectados durante el período correspondiente. La reevaluación de resultados deberá quedar documentada.

### 6P.12. Auditorías, procedimientos y documentación controlada

Se podrán gestionar auditorías internas, externas, de proveedores, de procesos o de sistemas, con alcance, criterios, equipo auditor, calendario, hallazgos y seguimiento.

Los procedimientos, instrucciones, especificaciones y formularios deberán tener versiones, responsables, aprobaciones, fechas de vigencia y estado de publicación.

Se contemplan:

- Plan y programa de auditoría.
- Listas de verificación.
- Evidencias y registros.
- Hallazgos y clasificación.
- No conformidades y observaciones.
- Acciones y responsables.
- Informes, aprobaciones y cierre.
- Historial de auditorías y recurrencias.

Los documentos obsoletos no deberán presentarse como vigentes para nuevas operaciones. Los registros históricos conservarán la versión aplicada cuando se ejecutó el control.

No se presumirá certificación o conformidad con una norma por disponer de listas de comprobación. Las normas, requisitos legales y acreditaciones deberán identificarse y verificarse según la jurisdicción y el sector.

### 6P.13. Indicadores, tendencias y reportes

Los indicadores deberán permitir analizar la calidad por período, producto, lote, proveedor, proceso, instalación, equipo, cliente y responsable, siempre que los datos tengan base comparable.

Se estudiarán, entre otros:

- Porcentaje de lotes aceptados y rechazados.
- Tasa de defectos y unidades no conformes.
- Rendimiento a la primera pasada.
- Reprocesos, desperdicio y costo de mala calidad.
- No conformidades abiertas, vencidas y recurrentes.
- Tiempo medio de resolución.
- Eficacia de acciones correctivas.
- Cumplimiento de inspecciones programadas.
- Calidad de proveedores.
- Reclamaciones, devoluciones y garantías.
- Tendencias de parámetros de proceso.
- Instrumentos con calibración próxima o vencida.

Los denominadores, períodos y reglas de cálculo deberán ser explícitos. Un porcentaje de rechazo sin indicar cantidad inspeccionada puede inducir a conclusiones incorrectas.

Los reportes deberán poder reconstruirse a una fecha de corte y distinguir datos confirmados, pendientes y estimados.

### 6P.14. Integración transversal con los módulos

- **Compras y Proveedores:** criterios de recepción, evaluación de proveedores, reclamaciones, reposiciones y devoluciones.
- **Inventario y Almacenes:** lotes, series, cuarentena, liberación, ubicación restringida, vencimientos, movimientos y disponibilidad.
- **Producción:** planes de control, parámetros, muestras, resultados por etapa, genealogía, reprocesos y liberación de producto.
- **Ventas y Facturación:** requisitos de clientes, aceptación de entregas, reclamaciones, devoluciones, garantías y evidencias de servicio.
- **Mantenimiento y Activos:** inspecciones de equipos, calibración, instrumentos, averías, disponibilidad y órdenes de trabajo.
- **Personal y Nóminas:** competencias, formación, autorizaciones, asignación de inspectores y registros de capacitación.
- **Proyectos y Contratos:** criterios contractuales, entregables, certificaciones, inspecciones de obra, aceptación y obligaciones.
- **Logística:** conservación, transporte, condiciones de almacenamiento y pruebas de entrega.
- **Contabilidad y Costos:** costo de inspección, reproceso, desperdicio, devolución, garantía, reclamación y costo de mala calidad.
- **Caja, Bancos y Cuentas por Cobrar/Pagar:** efectos económicos derivados de créditos, devoluciones, penalizaciones, reembolsos y pagos.
- **Auditoría y Cierres:** historial de controles, autorizaciones, liberaciones, ajustes y conciliación de efectos.

Una no conformidad podrá bloquear una operación o iniciar una acción en otro módulo, pero deberá existir una relación explícita entre registros y una sola fuente de verdad para cada hecho.

### 6P.15. Hallazgos de la auditoría de Everything

**Fleet: inspecciones y mantenimiento**
- Dispone de un constructor de formularios con respuestas conforme/no conforme, selección múltiple, rangos numéricos, lecturas de medidores, texto, fecha, fotos, firma y secciones.
- Permite asignar formularios a vehículos y programar inspecciones periódicas.
- La ejecución móvil facilita respuestas rápidas, avance, notas y fotografías ante fallos.
- Al enviar una inspección puede abrir una incidencia por cada elemento fallido, conservando referencias al formulario, elemento y envío.
- La incidencia puede resolverse mediante servicio, orden de trabajo o nota. La edición de un servicio puede reabrir incidencias si se elimina la relación que las resolvía.
- Los informes permiten analizar elementos con más fallos y cumplimiento de inspecciones.
- Sus límites: está orientado a vehículos y equipos, no a calidad industrial de productos, recepción de materias primas, procesos de fabricación o planes de muestreo. El modelo es independiente y depende de Puter.

**Property Management: inspecciones de propiedades**
- Registra inspecciones programadas y completadas por propiedad, unidad y tipo.
- Evalúa condiciones por áreas, conserva notas y fotografías y permite comparar con la inspección anterior.
- Los hallazgos pueden originar órdenes de trabajo de reparación.
- Sus límites: se centra en el estado físico de inmuebles; no ofrece especificaciones de producto, muestreo industrial, trazabilidad de lotes ni gestión general de no conformidades.

**Inventory: lotes, vencimientos y conteos**
- Mantiene cantidades por lote y ubicación, aplica FEFO para consumir lotes con vencimiento próximo y alerta sobre productos vencidos o próximos a vencer.
- Los conteos físicos se organizan en sesiones reanudables, congelan cantidades esperadas, distinguen no contado de cero y conservan diferencias y resúmenes históricos.
- Sus límites: el modelo de lote es deliberadamente ligero; no conserva por sí mismo número de lote del proveedor, costo por lote ni genealogía completa. Los conteos detectan diferencias de existencias, pero no sustituyen una inspección de calidad ni una disposición de no conformidad.

**Projects: listas y seguimiento de tareas**
- Ofrece tareas, hitos, asignaciones, listas de comprobación, comentarios, adjuntos, historial y plantillas.
- Puede inspirar la ejecución y seguimiento de acciones correctivas.
- Sus listas de comprobación son pasos de tareas, no un sistema de criterios de aceptación, evidencias, resultados medidos y decisiones de liberación.

**Field Service**
- Registra tareas, visitas, materiales, tiempos, gastos, adjuntos y ejecución de trabajos.
- Puede aportar evidencia sobre calidad de servicios y trabajos realizados.
- No constituye un sistema formal de calidad, ensayos, muestreo o acciones correctivas.

**Conclusión de la auditoría:** Everything ofrece componentes sólidos para inspecciones de equipos, formularios, incidencias, conteos, lotes y listas de trabajo, pero no un sistema transversal de calidad industrial. La oportunidad de ContaMovil ++ consiste en conectar esos patrones con recepción, producción, inventario, mantenimiento, contratos, costos y contabilidad mediante un núcleo común, sin reproducir aplicaciones aisladas ni sus dependencias de nube.

### 6P.16. Criterios de diseño para ContaMovil ++

1. Mantener identidades únicas para planes, especificaciones, versiones, inspecciones, ensayos, muestras, resultados, defectos, no conformidades y acciones.
2. Conservar la versión de criterios aplicada a cada control y no modificar resultados históricos al cambiar una plantilla.
3. Diferenciar resultado pendiente, conforme, no conforme, no aplicable y no evaluado.
4. No interpretar ausencia de datos como aprobación.
5. Exigir método, unidad, instrumento y evidencia cuando el criterio lo requiera.
6. Mantener trazabilidad desde proveedor y recepción hasta lote, transformación, producto terminado y destino.
7. Coordinar cuarentena y liberación con el estado real de disponibilidad de Inventario.
8. Relacionar cada no conformidad con su origen y alcance, evitando crear copias de la operación original.
9. Distinguir contención, corrección, disposición, acción correctiva y verificación de eficacia.
10. Evitar que cerrar una incidencia libere automáticamente material o producto sin autorización.
11. Mantener historial de modificaciones, mediciones, firmas, decisiones, responsables y autorizaciones.
12. Permitir inspecciones offline y sincronización segura, con prevención de envíos duplicados.
13. Coordinar acciones que afecten varios módulos con idempotencia, trazabilidad y recuperación coherente.
14. Separar el costo de inspección, reproceso, desperdicio, garantía y devolución, sin duplicar costos ni asientos.
15. Proteger datos de proveedores, clientes, trabajadores, auditorías y documentos según permisos.
16. Diseñar formularios compactos y rápidos en Android, con controles adecuados para captura móvil, cámara y lectura de códigos.
17. Mantener indicadores reproducibles, con denominadores, fechas y criterios explícitos.
18. Empezar por inspecciones, criterios básicos, incidencias y trazabilidad; reservar estadística avanzada, SPC y automatización compleja para etapas posteriores.

### 6P.17. Decisiones pendientes

- Sectores y procesos prioritarios para la primera etapa.
- Si la calidad se inicia como capacidades compartidas o como módulo visible independiente.
- Tipos de controles y objetos cubiertos en el alcance inicial.
- Estructura de especificaciones, unidades, tolerancias y versiones.
- Formularios, métodos de ensayo y evidencia obligatoria.
- Reglas de muestreo, tamaño de muestra y aceptación por lote.
- Estados de cuarentena, bloqueo, aceptación condicionada y liberación.
- Clasificación de defectos, riesgos y no conformidades.
- Análisis de causa, aprobaciones y verificación de eficacia.
- Gestión de proveedores, reclamaciones y costos por mala calidad.
- Calibración, validez y trazabilidad de instrumentos.
- Auditorías, procedimientos, normas y requisitos legales aplicables.
- Integración con lotes, producción, mantenimiento, proyectos y contratos.
- Indicadores prioritarios y frecuencia de análisis.
- Permisos, firmas, segregación de funciones y conservación de evidencias.
- Funcionamiento offline, sincronización, recuperación y respaldo de fotografías.
- Precisión numérica y reglas de redondeo por tipo de medición.
- Qué capacidades estadísticas y automatizaciones se reservan para el futuro.

## 6Q. Diseño integrado de Gestión Documental y Archivo Empresarial

**Estado: propuesta de diseño; alcance y prioridad pendientes de análisis.** Esta sección no aprueba por sí sola un gestor documental completo para la primera versión. La gestión de archivos debe comenzar como una capacidad transversal del núcleo y crecer según las necesidades reales de los módulos.

### 6Q.1. Propósito y principios

La Gestión Documental deberá permitir crear, recibir, clasificar, consultar, relacionar, conservar y recuperar documentos y evidencias de la actividad empresarial. Su función no será sustituir los módulos propietarios ni duplicar sus registros económicos, sino proporcionar una forma común de localizar y proteger los archivos que respaldan sus operaciones.

Principios:

1. Un archivo podrá estar relacionado con una o varias entidades mediante referencias explícitas, sin copiar innecesariamente sus bytes.
2. La factura, el asiento, el movimiento de inventario, el contrato y la inspección conservarán su identidad y fuente de verdad en el módulo que los administra.
3. El documento y su archivo binario serán conceptos distintos: un registro documental puede tener una o varias versiones y cada versión podrá apuntar a un archivo concreto.
4. Las relaciones documentales deberán sobrevivir a cambios de nombre, número, estado o ubicación de las entidades.
5. El acceso, modificación, descarga, sustitución y eliminación deberán respetar permisos y dejar trazabilidad cuando corresponda.
6. El funcionamiento esencial será local y offline; no dependerá de Puter, almacenamiento externo ni servicios de IA.
7. La captura móvil, el consumo de almacenamiento y la búsqueda deberán ser adecuados para dispositivos modestos.

### 6Q.2. Modelo conceptual: documento, archivo, versión y expediente

Se estudiarán entidades diferenciadas:

- **Documento:** registro lógico con título, tipo, clasificación, fechas, emisor, referencia, estado y metadatos.
- **Archivo:** contenido binario asociado a una versión, con formato, tamaño, ubicación interna e identificador de integridad.
- **Versión:** revisión inmutable de un documento, con fecha, autor, motivo y archivo asociado. Una nueva versión no sobrescribirá silenciosamente la anterior.
- **Expediente:** conjunto organizado de documentos y referencias vinculados a un asunto, operación, proyecto, cliente, proveedor, trabajador, activo o período.
- **Adjunto:** relación de un archivo o documento con una entidad propietaria. No será necesariamente un expediente independiente.
- **Evidencia:** documento o archivo que respalda una inspección, autorización, entrega, recepción, pago, reclamación, auditoría o decisión.
- **Firma y aprobación:** actos identificables, con responsable, fecha, alcance y evidencia. La imagen de una firma no se considerará por sí sola una firma electrónica jurídicamente válida.
- **Referencia externa:** enlace o identificador a un archivo que no reside dentro del almacenamiento administrado por la aplicación. Su disponibilidad deberá poder verificarse y no se tratará como copia local.

Los metadatos no deberán confundirse con el contenido binario. La eliminación de una relación no deberá destruir un archivo que siga siendo utilizado por otro documento o expediente.

### 6Q.3. Clasificación y taxonomía documental

Se propone una clasificación configurable, con categorías iniciales como:

- Contabilidad: comprobantes, justificantes, asientos respaldados, cierres, conciliaciones y estados.
- Ventas: ofertas, pedidos, facturas, recibos, notas de crédito, entregas y reclamaciones.
- Compras: solicitudes, órdenes, recepciones, facturas de proveedores, devoluciones y garantías.
- Tesorería: comprobantes de cobro y pago, extractos, transferencias y conciliaciones.
- Personal: expedientes laborales, contratos, asistencia, formación y nóminas, con permisos reforzados.
- Activos y mantenimiento: fichas, garantías, manuales, inspecciones, certificados y órdenes de trabajo.
- Inventario, producción y calidad: fichas técnicas, lotes, controles, resultados, no conformidades y liberaciones.
- Proyectos y contratos: contratos, adendas, presupuestos, entregables, certificaciones y actas.
- Administración general: licencias, registros, correspondencia, políticas y documentación institucional.

Cada documento podrá tener tipo, categoría, etiquetas, palabras clave, entidad emisora, contraparte, número o referencia, fecha de emisión, fecha de recepción, vigencia, vencimiento, idioma, confidencialidad y estado. Las categorías y campos obligatorios deberán poder adaptarse sin alterar los documentos históricos.

### 6Q.4. Expedientes y relaciones con el sistema integrado

Los expedientes podrán organizarse por ejercicio, operación, tercero, proyecto, contrato, activo, proceso, lote o asunto. Un expediente podrá contener documentos propios y referencias a documentos ya existentes.

Se estudiarán relaciones como:

- Una factura enlazada con su oferta, pedido, entrega, cobros, nota de crédito y comprobantes.
- Una compra enlazada con solicitud, orden, recepciones, factura del proveedor, pagos y documentos de transporte.
- Un expediente de personal con contrato, modificaciones, formación, asistencia y documentos de nómina, sujeto a acceso restringido.
- Un activo con factura de adquisición, garantía, manual, inspecciones, mantenimiento y baja.
- Un lote con certificados del proveedor, recepción, controles de calidad, transformaciones y destino.
- Un proyecto con contrato, presupuesto, órdenes, avances, certificaciones, actas y cierre.
- Un período contable con conciliaciones, comprobantes, autorizaciones y expediente de cierre.

La relación documental no creará una segunda factura, pago o movimiento. Cuando un documento sea generado por un módulo, ese módulo conservará su registro original y el archivo documental se vinculará mediante su identificador.

### 6Q.5. Incorporación y captura de documentos

Se contemplan varias vías de entrada:

- Selección de archivos desde el dispositivo.
- Captura con cámara y digitalización de documentos en Android.
- Incorporación de fotografías, imágenes, PDF y formatos ofimáticos habituales.
- Generación interna de PDF desde facturas, recibos, informes y comprobantes.
- Importación por lotes con revisión previa de nombres, tipos, tamaños y posibles duplicados.
- Incorporación de documentos recibidos por medios externos cuando el usuario los seleccione.
- Vinculación de archivos ya existentes dentro del repositorio documental.

La captura móvil deberá permitir recortar, girar, corregir perspectiva, ordenar páginas y generar un PDF cuando resulte necesario. El procesamiento de imágenes será opcional y ajustable para no consumir excesiva memoria o batería.

La aplicación deberá validar tipo real, tamaño y nombre seguro; no confiar únicamente en la extensión declarada. Los archivos potencialmente ejecutables o formatos no admitidos se tratarán con restricciones y nunca se abrirán automáticamente.

### 6Q.6. Versionado, revisión y vigencia

Se deberá distinguir entre:

- Documento en preparación.
- Documento recibido o incorporado.
- Pendiente de revisión.
- Revisado o validado.
- Aprobado, cuando exista un flujo de autorización.
- Vigente.
- Sustituido por una versión posterior.
- Vencido, cuando exista una fecha de vigencia.
- Anulado o archivado.

La sustitución de un documento conservará la versión anterior y permitirá conocer cuál estaba vigente en una fecha determinada. Las versiones deberán registrar autor, fecha, motivo, origen y, cuando proceda, aprobador.

Los documentos controlados —procedimientos, formularios, especificaciones, contratos y políticas— podrán requerir revisión y aprobación antes de entrar en vigor. No se permitirá que un cambio de archivo modifique retroactivamente la evidencia utilizada en una operación ya confirmada.

### 6Q.7. Búsqueda, filtros e indexación

Se propone una búsqueda común por:

- Título, nombre de archivo y número documental.
- Tipo, categoría y etiquetas.
- Tercero, proyecto, contrato, activo, lote u otra entidad relacionada.
- Fechas de emisión, recepción, carga, vigencia y vencimiento.
- Estado, autor, responsable y nivel de confidencialidad.
- Contenido textual indexado cuando esté disponible y permitido.

La búsqueda deberá mostrar el contexto de cada resultado: expediente, módulo de origen, entidad relacionada, versión, fecha y estado. Los resultados respetarán los permisos; no se revelará ni siquiera el nombre de un documento confidencial a usuarios sin autorización.

La indexación se realizará de forma progresiva y recuperable. Los archivos grandes o numerosos no deberán cargarse íntegramente en memoria para realizar una búsqueda. Se estudiarán índices locales que puedan reconstruirse después de una restauración.

### 6Q.8. Lectura, OCR y extracción asistida

Se priorizará la lectura directa de PDF con capa de texto y formatos que puedan procesarse localmente. Para imágenes o PDF escaneados se podrá ofrecer OCR local si su tamaño y rendimiento son adecuados.

La extracción de datos podrá sugerir número, fecha, emisor, importe, moneda, vencimiento o contenido relevante, pero:

- El resultado será una propuesta, nunca un registro confirmado automáticamente.
- El usuario deberá revisar los datos antes de incorporarlos a una operación.
- Se conservará el archivo original y se distinguirá el texto extraído del contenido fuente.
- Se indicará cuándo el texto procede de OCR y podrá requerirse una advertencia de menor fiabilidad.
- No se enviarán documentos a servicios externos ni a modelos de IA sin una acción explícita, información clara y consentimiento.
- Los datos sensibles de personal, finanzas, clientes y proveedores no se utilizarán para entrenar ni alimentar servicios externos por defecto.

OCR avanzado, clasificación automática y extracción inteligente quedarán como capacidades posteriores, no como requisitos para el funcionamiento básico.

### 6Q.9. Integridad, duplicados y conservación

Cada archivo incorporado deberá contar con un identificador estable y una huella criptográfica calculada sobre sus bytes. La huella permitirá detectar duplicados exactos y comprobar integridad, pero no sustituirá controles de acceso ni una firma digital.

Se estudiarán:

- Detección de archivos idénticos antes de almacenar otra copia.
- Detección de posibles duplicados por nombre, tamaño, fecha y contenido, sin eliminarlos automáticamente.
- Verificación de integridad al leer, copiar, exportar y restaurar.
- Registro de archivos ausentes, dañados o con referencias rotas.
- Políticas de retención por tipo documental, entidad y jurisdicción.
- Bloqueo de eliminación cuando existan obligaciones legales, cierres, auditorías o dependencias activas.
- Archivo histórico y conservación de documentos sustituidos.
- Eliminación definitiva autorizada, con registro de la decisión y revisión de referencias compartidas.

La papelera será un mecanismo de recuperación temporal, no un archivo histórico ni una garantía de conservación legal. Los plazos de retención deberán configurarse según el tipo de documento y la normativa aplicable; no se impondrá un plazo universal.

### 6Q.10. Seguridad, privacidad y permisos

Los permisos se definirán por acción y alcance: consultar metadatos, abrir, descargar, incorporar, modificar, crear versiones, aprobar, compartir, archivar y eliminar.

Se contemplarán restricciones por módulo, expediente, categoría, entidad, sucursal, período y nivel de confidencialidad. Los expedientes laborales, nóminas, datos financieros sensibles, contratos y documentación legal requerirán controles específicos.

La base cifrada y el almacenamiento de archivos deberán protegerse conjuntamente. La seguridad de la base de datos no implica que los archivos externos o exportados estén cifrados automáticamente. Se evaluará cifrado de archivos en reposo, gestión de claves, acceso temporal y protección de copias de seguridad.

Toda exportación o transferencia de documentos sensibles deberá ser explícita y quedar registrada cuando corresponda. No se expondrán rutas internas, claves ni ubicaciones privadas en enlaces públicos.

### 6Q.11. Firma, aprobación y validez jurídica

Se diferenciarán la firma manuscrita digitalizada, la confirmación interna de aprobación, la firma electrónica y la firma digital basada en certificados.

El sistema podrá registrar quién aprobó un documento, cuándo, qué versión y con qué alcance. La captura de una rúbrica o imagen no demostrará por sí sola identidad, integridad ni validez jurídica.

La integración con proveedores de firma electrónica, certificados, sellado de tiempo o validación legal será opcional y futura. Antes de ofrecer validez jurídica se deberán estudiar las leyes, autoridades certificadoras y requisitos de cada jurisdicción.

### 6Q.12. Generación documental y plantillas

Los módulos podrán generar documentos a partir de plantillas controladas: facturas, ofertas, recibos, órdenes, actas, informes, certificados, estados de cuenta y reportes.

Se conservarán los datos y reglas utilizados en la generación, junto con la versión de plantilla y la fecha. Una nueva plantilla no alterará PDF históricos ya emitidos.

Se estudiarán formatos imprimibles y exportables, con identidad visual, numeración, paginación, firmas, anexos y metadatos. La generación de documentos oficiales deberá respetar los requisitos de cada tipo y jurisdicción.

### 6Q.13. Respaldo, restauración y continuidad offline

El respaldo deberá incluir de forma coherente metadatos, relaciones, versiones y archivos binarios. No bastará con guardar un JSON que contenga referencias a archivos que no se copiaron.

Se requieren:

- Inventario de archivos incluidos, tamaño y huella de integridad.
- Manifiesto de versiones y relaciones.
- Verificación antes de restaurar.
- Restauración completa o cancelación sin dejar expedientes parcialmente recuperados.
- Detección de referencias rotas y archivos huérfanos.
- Compatibilidad entre versiones del esquema y migraciones.
- Exportación selectiva por expediente, módulo, período o entidad, cuando sea seguro.
- Copias locales cifradas y medios externos elegidos por el usuario.

El trabajo offline permitirá consultar documentos disponibles localmente, incorporar nuevos archivos y mantener operaciones pendientes de forma segura. Las sincronizaciones futuras, si se habilitan, deberán resolver conflictos sin sobrescribir versiones ni duplicar relaciones. No se asumirá sincronización en nube como requisito de la primera versión.

### 6Q.14. Integración transversal y responsabilidades

- **Contabilidad General:** comprobantes, justificantes, asientos, conciliaciones, cierres e informes; el libro mayor seguirá siendo la fuente contable.
- **Ventas y Facturación:** PDF emitidos, ofertas, pedidos, entregas, recibos, notas de crédito y evidencias; la factura seguirá perteneciendo a Facturación.
- **Compras y Proveedores:** solicitudes, órdenes, recepciones, facturas, reclamaciones y certificados.
- **Caja y Bancos:** comprobantes de cobro/pago, extractos, transferencias y conciliaciones.
- **Personal y Nóminas:** expedientes, contratos, formación y nóminas con acceso restringido.
- **Inventario, Producción y Calidad:** fichas técnicas, lotes, controles, resultados, certificados y liberaciones.
- **Activos y Mantenimiento:** facturas de adquisición, garantías, manuales, inspecciones y órdenes.
- **Proyectos y Contratos:** acuerdos, adendas, presupuestos, actas, entregables y certificaciones.
- **Logística y Comercio Exterior:** documentos de transporte, embarque, aduanas, seguros y entrega.
- **Auditoría y Cierres:** evidencia de autorizaciones, correcciones, cierres, restauraciones y conservación.

Cada módulo será responsable de sus datos de negocio y solicitará al núcleo documental la incorporación, relación, consulta o conservación de los archivos correspondientes. El núcleo documental no deberá modificar por su cuenta saldos, estados económicos ni cantidades de inventario.

### 6Q.15. Hallazgos de la auditoría de Everything

**Records**
- Ofrece campos de adjuntos, registros enlazados bidireccionalmente, vistas, comentarios, historial de cambios, búsqueda rápida e importación/exportación CSV, TSV y JSON.
- Almacena archivos y miniaturas en un directorio de adjuntos y conserva referencias en los registros.
- Divide los registros en bloques, limita escrituras, utiliza un diario local IndexedDB y recupera cambios pendientes al volver a abrir la base.
- Puede inspirar relaciones, metadatos, vistas y recuperación de cambios.
- Sus límites: funciona sobre Puter y su modelo de bases/tablas configurables no sustituye entidades de dominio ni un archivo empresarial con control formal de versiones, retención, permisos documentales y relaciones transaccionales.

**Contracts**
- Adjunta acuerdos firmados y modificaciones a contratos; permite leer PDF, imágenes y texto dentro de la aplicación.
- Extrae texto de PDF y usa OCR para escaneos, solicitando consentimiento cuando se necesita.
- Conserva archivos en un directorio separado y referencias en los metadatos del contrato.
- Tiene papelera recuperable por 30 días que conserva los archivos durante el período de recuperación.
- Su búsqueda se concentra en contratos, contactos, etiquetas, notas y obligaciones; no es una búsqueda documental transversal.

**CRM**
- Mantiene adjuntos relacionados con contactos, empresas y oportunidades, con metadatos separados de los bytes.
- Valida rutas para impedir que una importación o un dato manipulado apunte a archivos ajenos al área de la aplicación.
- Incorpora papelera, recuperación temporal y limpieza de adjuntos huérfanos.
- Es una referencia útil para referencias seguras y ciclo de vida de archivos, pero sus adjuntos no se comparten como servicio común con otros módulos.

**Field Service**
- Adjunta fotos, recibos y documentos a clientes, solicitudes, ofertas, trabajos, facturas y gastos.
- Redimensiona imágenes grandes, limita tamaños, permite vista previa, descarga y eliminación, y mantiene referencias de archivo en los registros.
- Tiene almacenamiento de demostración en memoria y rutas alternativas para Puter o negocios compartidos.
- No proporciona un expediente corporativo, versionado formal ni retención común.

**Fleet**
- Reúne en una vista los documentos y fotografías asociados a vehículos, incidencias, servicios, órdenes de trabajo, inspecciones, combustible, gastos, contactos, proveedores, piezas y órdenes de compra.
- Permite filtrar por origen y vehículo, buscar por nombre y entidad relacionada y abrir archivos desde su registro propietario.
- Demuestra el valor de una vista documental agregada, aunque su ámbito se limita a Fleet y su almacenamiento sigue siendo independiente.

**Property Management**
- Adjunta archivos y fotografías a propiedades, contratos de alquiler, inquilinos, órdenes de trabajo y otros registros.
- Optimiza imágenes, ofrece vista previa y carga múltiple, y guarda referencias pequeñas junto a los registros.
- No establece un archivo empresarial transversal ni un control completo de versiones y retención.

**Invoicing**
- Genera PDF con texto seleccionable, conserva adjuntos junto a ofertas y facturas y permite ofrecerlos en páginas compartidas o enviarlos por correo.
- Incorpora importación CSV con asignación de columnas, vista previa y validación de filas, además de respaldo y restauración.
- Conserva documentos por año y archivos adjuntos en rutas separadas; su papelera mantiene documentos recuperables durante un plazo definido.
- Los documentos emitidos siguen siendo parte del módulo de facturación y no un expediente general.

**Accounting**
- Permite adjuntar archivos a transacciones y ofrece búsqueda general, informes, exportación, auditoría y respaldo/restauración.
- Su diseño separa archivos de los registros contables y utiliza almacenamiento local del usuario, caché y cola de cambios.
- No constituye por sí solo un archivo documental con taxonomía, versionado y retención transversal.

**Expense**
- Conserva recibos como archivos separados de los registros de gastos y permite OCR para extraer datos sugeridos.
- El OCR puede utilizar visión o texto reconocido y requiere revisión de los datos extraídos.
- Los recibos están ligados al gasto; no existe un archivo corporativo compartido.

**Projects**
- Adjunta archivos a tareas y permite enlazar archivos del Drive en vez de duplicarlos.
- Incluye exportación de proyectos a Markdown y CSV, respaldos ZIP con adjuntos y puntos de restauración.
- Mantiene documentos y adjuntos por proyecto, con papelera y restauración; no ofrece taxonomía documental común a toda la empresa.

**Matices confirmados al revisar los archivos de implementación**

- **Records:** el README advierte que la aplicación está en desarrollo alfa y recomienda conservar respaldos; el almacenamiento principal descrito está en Puter. El diario IndexedDB protege cambios pendientes y facilita su reproducción, pero no convierte el modo local de desarrollo en una solución empresarial offline lista para producción. Los adjuntos tienen rutas propias y miniaturas, mientras que la base genérica no incorpora un ciclo formal de aprobación y conservación documental.
- **Contracts:** la lectura PDF utiliza pdf.js bajo demanda; extrae texto de la capa nativa y reserva OCR para escaneos o imágenes, con consentimiento. La extracción está limitada para controlar tiempo y volumen, y las obligaciones sugeridas requieren revisión humana. Es un patrón útil, no una garantía de reconocimiento ni de validez jurídica.
- **CRM:** el módulo restringe las rutas de adjuntos a su carpeta interna y aplica un límite de tamaño por archivo. Esta validación de rutas y la limpieza de archivos huérfanos son patrones de seguridad que merece la pena estudiar. No equivalen a permisos documentales transversales ni a versionado.
- **Projects:** permite enlazar archivos existentes de Drive para evitar copias, pero reconoce que un enlace puede dejar de estar disponible. Sus respaldos de proyecto contemplan adjuntos, lo que demuestra que la exportación debe incluir los bytes y no solo las referencias.
- **Field Service y Property Management:** ambos reducen imágenes cuando resulta posible y mantienen límites y referencias de archivo. Property Management limita además la caché de previsualización para contener el consumo de memoria. Son decisiones relevantes para Android, pero sus adjuntos siguen perteneciendo a sus propios modelos.
- **Expense:** los recibos se guardan separados de los registros de gasto, organizados por identificador de gasto. La extracción visual propone datos que se confirman; la conciliación de extractos es otra función y no sustituye el archivo documental.
- **Invoicing:** genera PDF con texto seleccionable y permite adjuntar documentos a ofertas y facturas, incluso para compartir o enviar por correo. Esto es generación y distribución documental ligada a Facturación, no un repositorio común.
- **Accounting:** el respaldo inspeccionado valida el formato, la versión, las colecciones y ciertos tipos de registros antes de restaurar. Ese patrón sirve para validar datos estructurados, pero no debe confundirse con un respaldo documental completo: un archivo documental necesita incluir y verificar también sus contenidos binarios, versiones y relaciones.

**Conclusión de la auditoría:** Everything aporta patrones útiles de adjuntos, vista previa, OCR, búsqueda, exportación, papelera, respaldo, optimización de imágenes y relaciones con registros. Sin embargo, cada aplicación administra sus propios archivos y referencias. No se encontró un servicio común que reúna expedientes, versiones controladas, conservación, permisos, integridad y búsqueda transversal para toda la organización. Además, buena parte de las implementaciones depende de Puter y no debe trasladarse como arquitectura a ContaMovil ++.

### 6Q.16. Criterios de diseño para ContaMovil ++

1. Mantener separados documento lógico, archivo binario, versión, expediente, adjunto, evidencia y firma.
2. Utilizar identificadores estables y relaciones explícitas con entidades propietarias.
3. Evitar copias innecesarias y conservar una sola fuente de verdad para cada documento económico.
4. Permitir que un archivo se relacione con varios registros sin que eliminar una relación destruya otras.
5. Mantener versiones históricas y conocer qué versión estaba vigente en una fecha.
6. Registrar origen, autor, fechas, motivo, estado y aprobaciones.
7. Verificar integridad mediante huellas y controles de lectura/restauración.
8. Detectar duplicados sin eliminar automáticamente archivos.
9. Aplicar permisos por acción, módulo, expediente y confidencialidad.
10. No revelar metadatos de documentos restringidos en resultados de búsqueda.
11. Separar papelera temporal de archivo histórico y retención legal.
12. Evitar apertura automática de formatos peligrosos y validar contenido y rutas.
13. Permitir captura móvil eficiente, carga progresiva y miniaturas sin consumir memoria excesiva.
14. Mantener operación local/offline y recuperación de cargas interrumpidas.
15. Respaldar conjuntamente metadatos, relaciones, versiones y archivos.
16. No permitir que OCR o extracción automática confirmen operaciones sin revisión humana.
17. Diferenciar aprobación interna de firma electrónica jurídicamente válida.
18. Conservar documentos emitidos con su plantilla y datos de generación.
19. Coordinar los efectos documentales multi-módulo con trazabilidad e idempotencia.
20. Comenzar con adjuntos seguros, expedientes básicos, consulta, exportación y respaldo; reservar OCR avanzado, firma externa, retención automatizada y flujos complejos para etapas posteriores.

### 6Q.17. Decisiones pendientes

- Tipos documentales y categorías prioritarias para el primer alcance.
- Si el núcleo documental se presenta inicialmente como servicio transversal, pantalla propia o ambas opciones.
- Formatos admitidos y límites de tamaño por tipo.
- Almacenamiento interno, cifrado de archivos y gestión de claves.
- Estructura de expedientes, metadatos obligatorios y etiquetas.
- Política de versiones y documentos controlados.
- Reglas para adjuntos compartidos, referencias externas y archivos duplicados.
- OCR local disponible, formatos de lectura y límites de procesamiento.
- Búsqueda por metadatos y contenido, e idiomas de indexación.
- Permisos por módulo, expediente, categoría, entidad y confidencialidad.
- Retención, archivo histórico, bloqueo legal y eliminación definitiva según jurisdicción.
- Aprobaciones, firmas internas y eventual integración de firma electrónica.
- Plantillas, PDF, numeración y conservación de documentos emitidos.
- Captura con cámara, escaneo multipágina y optimización de imágenes.
- Respaldo, restauración, exportación selectiva y verificación de integridad.
- Acceso offline, recuperación de cargas y futuras reglas de sincronización.
- Relación con auditoría, cierres, calidad, proyectos y contratos.
- Capacidad de almacenamiento y controles de rendimiento para el dispositivo de referencia.
- Qué capacidades serán esenciales, posteriores o futuras y qué requisitos legales deberán validarse antes de implementarlas.

## 6R. Diseño integrado de Seguridad, Usuarios, Roles, Permisos y Auditoría

**Estado: propuesta de diseño; políticas, alcance multiusuario y controles definitivos pendientes de análisis.** La seguridad no se limita al cifrado de la base de datos. Debe proteger identidad, acceso, operaciones, archivos, sesiones, respaldos y trazabilidad de todo el sistema. Esta sección define criterios para el núcleo común; no aprueba por sí sola un sistema multiempresa, sincronización en nube ni una administración compleja para la primera versión.

### 6R.1. Objetivos y modelo de amenazas

La aplicación deberá proteger la confidencialidad, integridad, disponibilidad y trazabilidad de la información contable, comercial, financiera, laboral y operativa. Se analizarán el acceso por terceros al dispositivo, pérdida o robo, sesiones abiertas, credenciales débiles, suplantación, abuso de permisos, manipulación de datos o respaldos, archivos temporales expuestos, conflictos offline, restauraciones incorrectas, alteración de la hora y compromiso del sistema operativo.

El cifrado local reduce la exposición de datos en reposo, pero no garantiza protección absoluta cuando el dispositivo está desbloqueado, comprometido o bajo control de un atacante con privilegios suficientes.

### 6R.2. Identidad, usuario y organización

Se distinguirán persona, usuario, organización, cuenta de acceso, dispositivo, sesión, rol, permiso, alcance, aprobación y actor de auditoría. Los identificadores serán estables y no dependerán de nombres visibles. Los registros históricos conservarán la identidad y descripción del actor vigentes al momento de la operación, incluso si luego cambia su nombre o se desactiva su cuenta.

Una persona podrá tener varios roles o acceder a más de una organización si esa capacidad se aprueba en el futuro. No se presupone que la primera versión deba incluir multiempresa o sincronización.

### 6R.3. Autenticación y credenciales

La autenticación deberá funcionar sin exigir una cuenta externa ni conexión permanente. Se estudiarán el alta del propietario, creación e invitación de usuarios, credenciales locales protegidas mediante derivación de clave con sal individual, intentos fallidos con espera progresiva, cambio de contraseña o PIN, cierre de sesiones y recuperación de acceso.

No se almacenarán contraseñas en texto claro ni se incluirán credenciales o claves maestras en el código, repositorio, registros o respaldos sin protección. Un PIN corto no deberá ser la única barrera criptográfica. La recuperación de credenciales y la recuperación de datos cifrados son problemas diferentes; el usuario deberá conocer qué ocurre si pierde las credenciales o la clave de recuperación.

La biometría del dispositivo podrá estudiarse como comodidad para desbloquear una clave protegida, no como sustituto de identidad ni de permisos.

### 6R.4. Sesiones y dispositivos

Se estudiarán bloqueo manual y automático por inactividad, autenticación al volver desde segundo plano, cierre explícito, revocación de sesiones, límites de intentos, dispositivos autorizados y protección de vistas recientes y notificaciones. El bloqueo no deberá confirmar borradores por accidente. Al cerrar sesión o cambiar de usuario se limpiarán datos temporales sensibles según una política definida.

### 6R.5. Roles y perfiles de referencia

Se proponen perfiles personalizables para estudiar: propietario, administrador, contabilidad, ventas y facturación, caja y cobros, almacén e inventario, compras y proveedores, personal y nóminas, auditor/consulta y perfiles especializados para mantenimiento, producción, calidad o proyectos.

Estos nombres no son roles cerrados ni permisos aprobados. Una persona podrá acumular funciones compatibles, pero no se permitirá que la combinación anule controles de separación de funciones. Administrar usuarios no concederá automáticamente acceso a información financiera, laboral o confidencial.

### 6R.6. Permisos por acción y alcance

Los permisos se definirán por acción y recurso, no únicamente por pantalla. Se estudiarán consultar, crear, editar, importar, exportar, confirmar, contabilizar, emitir, entregar, cerrar, cobrar, pagar, transferir, conciliar, ajustar, aprobar, anular, revertir, reabrir y administrar configuración.

La autorización podrá depender del módulo, entidad, organización, sucursal, caja, cuenta, almacén, ubicación, centro de costo, responsable, importe, moneda, estado, período y sensibilidad de los datos. Los alcances podrán limitarse a una sucursal, caja, almacén, proyecto, área, cliente, proveedor o conjunto de registros.

Ejemplos: un cajero opera solo las cajas asignadas; un almacenero mueve existencias en ubicaciones autorizadas, sin cambiar la valoración; un vendedor no consulta nóminas; un responsable de nómina no obtiene acceso general a datos financieros; un auditor consulta evidencias sin modificarlas.

La interfaz podrá ocultar acciones no permitidas, pero la validación real se ejecutará en la capa de dominio antes de modificar datos. Las restricciones alcanzarán búsquedas, informes, exportaciones, adjuntos y notificaciones.

### 6R.7. Separación de funciones y aprobaciones

Se estudiará el doble control para pagos o transferencias importantes, cambios de datos bancarios de proveedores, ajustes de inventario, cierres, reaperturas, reglas fiscales, cuentas críticas, administración de permisos, restauraciones y eliminaciones definitivas.

Una operación sensible podrá pasar por borrador, pendiente de revisión, aprobada, rechazada, ejecutada, anulada o revertida. La aprobación quedará vinculada al contenido exacto revisado. Si cambian importe, tercero, cuenta, fecha, líneas o cantidades relevantes, la aprobación podrá invalidarse y requerir una nueva.

No todas las operaciones necesitarán doble aprobación. Los umbrales y excepciones deberán ser configurables y conservar motivo, autorizador y evidencia.

### 6R.8. Protección de información y cifrado

La base de datos cifrada ya es un criterio definido. La protección deberá extenderse a archivos, adjuntos, fotografías, miniaturas, índices, texto OCR, temporales, exportaciones, configuración, credenciales y respaldos. Se distinguirán claves de cifrado, credenciales y secretos de sesión. Se estudiará Android Keystore y un mecanismo de recuperación de claves.

El cifrado de la base de datos no implica que los archivos externos estén cifrados. Cada tipo de contenido requiere una política explícita. Se evitará mostrar datos sensibles en registros técnicos, errores, notificaciones o vistas recientes.

### 6R.9. Auditoría y registro de eventos

Se propone un registro transversal de solo adición para usuarios ordinarios, separado de los datos operativos y del libro mayor. Los eventos relevantes incluirán identificador de evento y operación, usuario y rol efectivos, acción, entidad, módulo, fecha/hora, dispositivo, origen, resultado, motivo, autorización y estado anterior/posterior cuando corresponda.

Se registrarán inicios y cierres de sesión, fallos de autenticación, cambios de permisos, accesos a información especialmente protegida, operaciones económicas confirmadas, aprobaciones, anulaciones, cierres, restauraciones y exportaciones sensibles. Las correcciones serán eventos nuevos; no se borrará silenciosamente un evento confirmado.

Se estudiará el encadenamiento de huellas y secuencias para detectar alteraciones. Esto aporta evidencia, pero no convierte por sí solo un dispositivo local en un registro inmutable frente a un atacante con control total.

Se distinguirán historial de una entidad, eventos de seguridad, auditoría de operaciones, libro mayor, registros de inventario e historial de aprobaciones. Cada capa responde a una pregunta diferente. El acceso a los propios registros de auditoría también será auditable.

### 6R.10. Períodos cerrados y excepciones

Los bloqueos contables y fiscales se integrarán con permisos, pero no se confundirán con ellos. Tener permiso general de edición no permitirá modificar un período cerrado. Toda excepción indicará período, alcance, motivo, autorización y efecto. Las correcciones posteriores conservarán referencia al hecho original y fecha de corrección. Reabrir un período será una acción privilegiada y auditable; el bloqueo abarcará efectos dependientes de otros módulos.

### 6R.11. Respaldos, restauración y continuidad

El respaldo deberá proteger confidencialidad e integridad e incluir datos, archivos, relaciones, configuración y auditoría según el alcance definido. Se estudiarán copias completas e incrementales, cifrado, validación de formato y versión, comprobación de relaciones y huellas, vista previa, restauración de prueba y registro de responsable, fecha, origen y resultado.

Una restauración no será satisfactoria si recupera registros pero deja adjuntos ausentes, relaciones rotas o claves inutilizables. La recuperación deberá prevenir sobrescrituras accidentales y permitir verificar el resultado.

### 6R.12. Importación, exportación y canales de fuga

Se validarán formatos, tamaños, identificadores, relaciones y tipos antes de escribir. La exportación mostrará su alcance, respetará permisos y registrará salidas de datos confidenciales. Una importación no podrá crear usuarios o privilegios por sí misma. Se protegerán archivos temporales y se advertirá cuando se exporten nóminas, documentos personales o datos bancarios. Abrir un archivo en otra aplicación no significa que siga protegido por ContaMovil ++.

### 6R.13. Trabajo offline y seguridad multiusuario

Cada operación local deberá validar permisos antes de guardarse y conservar actor, alcance efectivo, identificador idempotente y estado. Se distinguirán borradores, operaciones pendientes y confirmadas. Se estudiará cómo revalidar permisos tras cambios administrativos, cómo tratar revocaciones mientras el dispositivo está desconectado y cómo evitar que una copia antigua restaure privilegios retirados.

Una revocación remota no puede hacerse efectiva instantáneamente en un dispositivo sin conexión. La política deberá definir límites de uso offline, vencimiento de autorizaciones y acciones prohibidas hasta reconectar.

### 6R.14. Hallazgos de la auditoría de Everything

**Accounting: autenticación y trazabilidad básica**
- La pantalla de acceso delega la autenticación en Puter. El README describe un registro de cambios recientes, cierre de libros por fecha, respaldo y restauración.
- El store inspeccionado conserva marcas de creación y última modificación y permite modificar y eliminar registros; no se encontró un módulo independiente de auditoría inmutable en los archivos revisados.
- El bloqueo por fecha no constituye un modelo de roles, permisos por recurso ni separación de funciones.
- El respaldo valida formato, versión, colecciones, identificadores y algunos tipos antes de restaurar. Las escrituras agrupadas en el store no demuestran atomicidad durable ante fallos de persistencia.

**Property Management: equipo e invitaciones**
- El propietario puede activar acceso de equipo; un worker se despliega en su cuenta y recibe los datos compartidos.
- Cada integrante se autentica con su propia cuenta; el worker identifica al solicitante desde su sesión, no desde el cuerpo de la petición.
- Las invitaciones son de un solo uso, expiran, almacenan el hash del token y permiten retirar integrantes o cambiar roles. Las operaciones se validan en el worker.
- Los roles owner, admin y member distinguen la administración del equipo, pero member puede leer y modificar colecciones generales del negocio. No se encontró una matriz granular por módulo, entidad, sucursal o importe.
- Se validan identificadores, rutas y tamaños de archivos; las pruebas cubren sesiones ausentes, usuarios ajenos, invitaciones, cambios de rol y rutas manipuladas.
- Depende de Puter workers y KV; no es una solución local/offline reutilizable directamente.

**Field Service: acceso de equipo**
- Reutiliza worker, sesión individual, invitaciones de un solo uso y roles owner/admin/member.
- Los miembros pueden operar sobre los datos de la aplicación; owner/admin administran el equipo. No se encontró una matriz granular de permisos de negocio.
- El patrón de validar cada solicitud y rechazar personas ajenas es útil, pero el almacenamiento y despliegue siguen ligados a Puter.

**Fleet: permisos diferenciados**
- Ofrece owner, admin, member y driver.
- Driver puede consultar datos, pero sus escrituras se limitan a inspecciones, combustible, incidencias, medidores y comentarios. Los cambios de vehículo se restringen a lecturas de medidor y fecha.
- Driver no puede cambiar configuración ni administrar el equipo y solo puede eliminar sus propios comentarios. Las pruebas verifican restricciones y campos prohibidos.
- Owner/admin administran miembros, invitaciones y configuración; member tiene permisos operativos más amplios.
- Es el ejemplo más útil para demostrar que los permisos deben comprobarse en el servidor y limitar campos concretos, no solo ocultar controles. Sigue sin ofrecer permisos universales por módulo, importe, sucursal o aprobación.

**Invoicing, Inventory y POS: acceso y respaldos**
- Sus pantallas de acceso también delegan el inicio de sesión en Puter; no se encontró un sistema local común de usuarios y permisos.
- Invoicing valida versión y estructura del respaldo, pero los metadatos de adjuntos viajan en el JSON mientras los archivos permanecen en el sistema de archivos.
- Inventory valida colecciones y conserva actividad, órdenes y ubicaciones en sus respaldos, pero no demuestra una política común de permisos.
- POS valida cuidadosamente las copias y advierte que las fotografías pueden no estar incluidas: referencias o marcas de foto no equivalen a conservar los archivos.
- Los formatos son independientes y no garantizan una recuperación integral del sistema.

**Projects, CRM y otras aplicaciones**
- Projects ofrece miembros y asignaciones por proyecto, no seguridad empresarial general. Su ZIP puede incluir bytes de adjuntos y regenerar identificadores al importar.
- CRM incorpora respaldos automáticos periódicos en la cuenta del usuario, pero no una política central de recuperación.
- Shifts maneja roles laborales para clasificar turnos y empleados; no son roles de seguridad.
- Las demás aplicaciones revisadas suelen apoyarse en autenticación de Puter o controles propios, sin un modelo transversal.

**Conclusión de la auditoría:** Everything aporta patrones de autenticación delegada, invitaciones protegidas, autorización en servidor, permisos funcionales limitados, validación de respaldos y pruebas de acceso denegado. No ofrece un sistema de identidad, permisos, auditoría y recuperación común que podamos trasladar directamente. ContaMovil ++ deberá diseñar esta capacidad desde el núcleo común y mantenerla compatible con el funcionamiento local/offline.

### 6R.15. Criterios de diseño para ContaMovil ++

1. Separar identidad, autenticación, sesión, rol, permiso, alcance y aprobación.
2. Mantener identidad estable por usuario y organización, sin depender de una cuenta externa.
3. Proteger credenciales y no guardar contraseñas en texto claro.
4. Aplicar bloqueo por inactividad, cierre y revocación de sesiones.
5. Comprobar permisos en la capa de dominio antes de cualquier cambio.
6. Definir permisos por acción, recurso y alcance, no por visibilidad de pantalla.
7. Evitar que administrar usuarios conceda automáticamente acceso a datos confidenciales.
8. Aplicar separación de funciones donde el riesgo lo justifique.
9. Vincular aprobaciones al contenido exacto revisado.
10. Mantener auditoría transversal de solo adición para usuarios ordinarios.
11. Diferenciar auditoría, historial de entidad, libro mayor y registros operativos.
12. Proteger base de datos, archivos, miniaturas, OCR, índices, temporales y respaldos.
13. No permitir que importaciones o restauraciones otorguen privilegios.
14. Registrar exportaciones y accesos especialmente sensibles.
15. Coordinar permisos con períodos cerrados y operaciones multi-módulo.
16. Preservar actor, autorización y origen en operaciones offline y sincronizadas.
17. Definir límites reales de revocación mientras un dispositivo está desconectado.
18. Verificar integridad y relaciones de los respaldos antes y después de restaurar.
19. Mantener pruebas negativas de sesiones, roles, campos y operaciones no autorizadas.
20. Mantener el diseño ligero para el Redmi A2 Plus ARM32, sin exigir autenticación repetida para cada acción cotidiana.

### 6R.16. Decisiones pendientes

- Si la primera versión será de un usuario por instalación o permitirá varios usuarios locales.
- Si se permitirá una organización por instalación o varias organizaciones.
- Alta del propietario, creación de usuarios y recuperación de acceso.
- Protección de credenciales, intentos fallidos y política de bloqueo.
- Biometría, PIN y Android Keystore.
- Duración de sesiones y datos visibles en segundo plano.
- Roles predeterminados y roles personalizados.
- Catálogo de permisos por módulo, entidad, acción y alcance.
- Restricciones por sucursal, caja, almacén, proyecto, cuenta y período.
- Umbrales monetarios y reglas de doble aprobación.
- Acciones que exigen motivo, evidencia o autorización adicional.
- Modelo, retención, exportación y verificación del registro de auditoría.
- Protección frente a alteraciones locales y límites de integridad.
- Cifrado de archivos y respaldos, gestión y recuperación de claves.
- Revocación, dispositivos perdidos y trabajo offline.
- Conservación de identidad histórica de cuentas desactivadas.
- Requisitos de privacidad laboral y fiscal según jurisdicción.
- Pruebas de seguridad, revisión de dependencias y análisis de amenazas.
- Alcance administrativo y de auditoría de la primera versión.

## 6S. Diseño integrado de Informes, Estadísticas y Análisis Empresarial

**Estado: propuesta de diseño; catálogo, indicadores oficiales, periodicidad y alcance inicial pendientes de análisis.** Los informes deberán convertir los registros de los módulos en información coherente, verificable y útil para decidir. No serán una segunda contabilidad ni una copia de los datos operativos. Cada cifra deberá tener una fuente identificable, una regla de cálculo, una fecha de referencia y un alcance explícito.

### 6S.1. Objetivos y principios

El sistema deberá ofrecer una visión general de la organización y permitir profundizar hasta los documentos y operaciones que originan cada cifra. Mantendrá coherencia entre paneles, informes, exportaciones, estados contables y registros operativos; distinguirá hechos económicos, movimientos de efectivo, documentos emitidos, cobros, pagos, existencias y estimaciones; permitirá analizar períodos, fechas de corte, unidades, monedas y dimensiones autorizadas; explicará cifras incompletas; y mantendrá cálculos reproducibles compatibles con los cierres contables.

Un panel no podrá presentar una cifra aproximada como si fuera un saldo contable oficial. Los indicadores de gestión y las cifras financieras deberán identificarse por su naturaleza.

### 6S.2. Catálogo común y clasificación de informes

Se propone un catálogo central, organizado por áreas y accesible desde los módulos correspondientes:
- **Financieros y contables:** Estado de Situación, Resultados, Flujo de Efectivo, Balance de Comprobación, Mayor, Diario, saldos y movimientos por cuenta.
- **Ventas y clientes:** ventas por período, cliente, producto, servicio, vendedor, canal y sucursal; documentos emitidos, descuentos, impuestos, devoluciones y márgenes.
- **Cuentas por cobrar:** facturas pendientes, vencimientos, antigüedad de saldos, cobros, anticipos, créditos y concentración de riesgo.
- **Compras y proveedores:** adquisiciones, recepciones, costos, facturas, pagos, saldos pendientes y desempeño de proveedores.
- **Inventario y almacenes:** existencias, valoración, rotación, entradas/salidas, movimientos, artículos sin movimiento, mínimos, faltantes, mermas, lotes y vencimientos.
- **Caja, bancos y tesorería:** movimientos, flujo, saldos, conciliaciones, diferencias, arqueos, liquidaciones y previsiones de efectivo.
- **Gastos y costos:** gastos por categoría, centro, proyecto, actividad, responsable y período; costos directos/indirectos, desviaciones y márgenes.
- **Producción y calidad:** órdenes, consumo, rendimiento, producción en proceso, mermas, lotes, defectos, rechazos, reprocesos y costo de mala calidad.
- **Activos y mantenimiento:** altas, bajas, depreciación, valor neto, mantenimiento, paradas, disponibilidad y costo de ciclo de vida.
- **Personal y nóminas:** asistencia, horas, ausencias, horas extra, costos laborales y obligaciones, con acceso restringido.
- **Proyectos y contratos:** presupuesto, compromisos, costos reales, avances, certificaciones, ingresos, cobros y rentabilidad.
- **Comercio exterior y logística:** operaciones, mercancía en tránsito, costos de importación, entregas, transporte, tiempos y cumplimiento.
- **Calidad y cumplimiento:** inspecciones, no conformidades, acciones correctivas, calibración, reclamaciones y auditorías.
- **Comercial y CRM:** oportunidades, conversión, previsiones, motivos de pérdida y actividad comercial.
- **Administración y auditoría:** actividad, aprobaciones, cambios, accesos, operaciones anuladas y excepciones.

El catálogo diferenciará informes oficiales, operativos, analíticos, previsionales y de auditoría. Incluir un informe en el catálogo no implica que todos los módulos estén aprobados para la primera versión.

### 6S.3. Panel general y paneles especializados

Se estudiará un panel principal compacto con indicadores seleccionables, como ingresos reconocidos, ventas documentadas, cobros recibidos, saldos por cobrar y pagar, gastos, resultado, saldos disponibles de caja/bancos, valor de inventario, alertas, vencimientos y operaciones pendientes. Los indicadores de producción, mantenimiento, calidad y proyectos se incorporarán cuando existan esos módulos.

Cada indicador mostrará fecha de corte, período, moneda, alcance y definición. No se sumarán ventas con cobros, saldos por cobrar con efectivo disponible, ni gastos pagados con costos devengados. Los paneles especializados mostrarán las tareas e indicadores relevantes de cada área sin crear cifras paralelas.

El usuario podrá configurar favoritos, orden y visibilidad dentro de sus permisos. Un panel vacío distinguirá falta de datos de un valor real igual a cero.

### 6S.4. Períodos, fechas y bases de cálculo

Los informes distinguirán fecha del hecho económico, documento, contabilización, vencimiento, cobro/pago, captura/modificación y fecha de corte. Los informes por período usarán intervalos explícitos; los informes de saldos usarán una fecha «a la fecha de». Se contemplarán períodos mensuales, trimestrales, anuales, fiscales, comparativos y rangos personalizados, respetando el calendario de la organización.

Las comparaciones podrán enfrentar período actual con anterior, mismo período del año anterior, presupuesto o meta. Los intervalos deberán alinearse explícitamente para no comparar duraciones distintas como si fueran equivalentes.

Se distinguirán base contable de devengo y base de caja cuando proceda. Ventas emitidas no equivalen a ingresos cobrados. Los cambios posteriores al cierre respetarán la política de períodos y mostrarán la fecha de corte usada para reconstruir el informe.

### 6S.5. Fuente única y definiciones oficiales de indicadores

Cada indicador tendrá nombre, finalidad, módulo y registros fuente, fórmula, unidad, fecha de inclusión, estados incluidos/excluidos, tratamiento de anulaciones/devoluciones/correcciones, moneda, conversión, dimensiones, precisión, redondeo, limitaciones y versión de definición.

Los módulos operativos serán responsables de sus registros de origen. Contabilidad General será la fuente de estados y saldos contables. Los informes transversales consultarán fuentes comunes y reconciliarán cifras, sin volver a contabilizar ni duplicar movimientos.

Ventas facturadas, ingresos reconocidos, cobros recibidos y entradas de caja son métricas relacionadas, pero no intercambiables.

### 6S.6. Dimensiones, filtros y segmentación

Se analizarán dimensiones compartidas: organización, sucursal, establecimiento, período, ejercicio fiscal, cuenta contable, cliente, proveedor, producto, servicio, familia, unidad de medida, almacén, ubicación, lote, caja, cuenta bancaria, medio de pago, moneda, centro de costo, proyecto, contrato, actividad, empleado, equipo, responsable, departamento, canal, vendedor, origen, tipo de documento y estados operativos/financieros.

Los filtros se aplicarán de forma coherente a totales, tablas y gráficos del informe. Los filtros incompatibles se deshabilitarán o explicarán, no se ignorarán silenciosamente. Los datos que el usuario no esté autorizado a consultar tampoco aparecerán en agregados que permitan inferirlos.

### 6S.7. Monedas, cantidades y precisión

No se mezclarán importes de monedas distintas. Se mantendrán totales separados, salvo que el usuario solicite conversión a moneda base y exista una tasa válida para cada registro. La conversión conservará moneda original/destino, tasa, fecha, fuente, tipo y regla de redondeo.

Los importes sin tasa válida se mostrarán como pendientes/no convertidos, con cantidad e impacto; nunca se excluirán silenciosamente de un total consolidado. Los cálculos usarán el modelo decimal definido para ContaMovil ++. La presentación podrá redondear sin alterar valores almacenados ni cálculos intermedios. Cantidades, pesos, volúmenes, horas, porcentajes, tasas y costos unitarios conservarán su precisión pertinente; no se impondrán dos decimales a todos los datos.

### 6S.8. Estados financieros y reportes contables

Contabilidad General será responsable de:
- Estado de Situación Financiera o Balance General.
- Estado de Resultados.
- Estado de Flujos de Efectivo.
- Balance de Comprobación.
- Libro Diario y Libro Mayor.
- Movimientos y saldos por cuenta, tercero y período.
- Comparativos y evolución mensual/anual.
- Conciliación de auxiliares con cuentas de control.
- Informes de ajustes, cierres y operaciones posteriores al cierre.

Los estados deberán reconstruirse desde apuntes contables confirmados y conservar relación con las operaciones de origen. Se identificarán base y período, y se validarán ecuaciones contables, saldos iniciales/finales y consistencia entre informes. Los informes gerenciales podrán agrupar de otra forma, pero no modificarán la fuente contable ni sustituirán estados oficiales.

### 6S.9. Ventas, cobros, clientes y proveedores

Se estudiarán informes de ventas por emisión, reconocimiento, cliente, producto, servicio, vendedor y canal; cantidades, precios, descuentos, impuestos, devoluciones y márgenes; ofertas, conversiones y aceptación; cobros por fecha, medio, caja, cuenta, cliente y documento; saldos abiertos, antigüedad, anticipos y créditos no aplicados; compras por proveedor, producto, orden y recepción; pagos y vencimientos; devoluciones, notas de crédito y diferencias entre orden, recepción y factura.

Se distinguirán documento emitido, entrega, ingreso reconocido, cobro, obligación, pago y saldo pendiente. Las aplicaciones parciales y pagos distribuidos no se contarán dos veces. Los informes por tercero conciliarán con auxiliares y cuentas de control.

### 6S.10. Inventario, logística y producción

Los informes incluirán existencias y valoración a una fecha, entradas, salidas, transferencias, reservas, stock disponible, movimientos por producto/almacén/ubicación/lote, rotación, cobertura, demanda, productos sin movimiento, mínimos, faltantes, exceso, vencimientos, diferencias físicas, mermas y bajas.

Se distinguirán venta, consumo, transferencia, uso interno, daño, vencimiento, pérdida y ajuste. Los registros históricos permitirán conocer cantidad y valoración a una fecha anterior; si el historial no alcanza el período solicitado, se advertirá la limitación.

Producción y calidad agregarán rendimiento, consumo real frente a fórmula, producción en proceso, mermas, reprocesos, lotes, genealogía y costo de mala calidad. No se calculará margen de producción si faltan componentes relevantes del costo.

### 6S.11. Tesorería, gastos, costos y presupuestos

Se estudiarán informes de caja (aperturas, cierres, efectivo esperado, conteo y diferencias), bancos (saldos, extractos, conciliaciones y movimientos pendientes), flujo histórico/previsional, gastos por categoría/tercero/centro/proyecto/responsable, costos directos e indirectos, distribución, costo unitario, presupuestos, revisiones, compromisos, ejecución, desviaciones y rentabilidad por producto, servicio, cliente, proyecto, contrato o unidad.

Se distinguirán presupuesto, compromiso, costo devengado, gasto contabilizado, pago y flujo de efectivo. Una operación no aparecerá como gasto duplicado por estar registrada en un módulo operativo y en Contabilidad.

### 6S.12. Indicadores de personal, activos, mantenimiento y calidad

Se contemplan indicadores de personal (horas planificadas/trabajadas, ausencias, horas extra y costo laboral); activos (altas, bajas, valor bruto, depreciación, valor neto y utilización); mantenimiento (cumplimiento preventivo, paradas, disponibilidad, MTBF, MTTR y costos); calidad (aceptación, rechazo, defectos, reproceso, reclamaciones y costo de mala calidad); proyectos (avance físico/financiero, presupuesto, compromisos, costos y previsión al término); logística (tiempos, entregas e incidencias); CRM (oportunidades, conversión, duración del ciclo y previsión).

Cada indicador dependerá de que el módulo de origen registre datos suficientes. Una medición ausente no se convertirá en cero ni en porcentaje ficticio.

### 6S.13. Análisis comparativo, tendencias y previsiones

Se estudiarán evolución, tendencias, estacionalidad, comparaciones interanuales, concentración de clientes/proveedores, desviaciones y distribución de resultados.

Las previsiones se distinguirán de hechos reales. Cada proyección indicará período futuro, hipótesis, método, fuente, fecha de cálculo y grado de confianza si corresponde. Se podrán analizar escenarios, metas y presupuestos sin presentar estimaciones como resultados contables. Los indicadores de CRM, demanda, costos, mantenimiento y tesorería podrán alimentar proyecciones, pero no sustituirán registros confirmados.

### 6S.14. Navegación, detalle y trazabilidad de cifras

Un usuario autorizado podrá pasar de un indicador agregado a sus componentes y, cuando corresponda, al registro de origen. Un saldo de clientes podrá abrir terceros, documentos pendientes, aplicaciones y cobros; un valor de inventario podrá abrir productos, lotes, ubicaciones y movimientos.

El detalle conservará filtros, período, moneda y fecha de corte. La suma de registros visibles deberá reconciliar con el subtotal o explicar diferencias de redondeo, registros no accesibles o componentes excluidos. El drill-down no revelará datos fuera de los permisos; las consultas sensibles podrán quedar registradas en auditoría.

### 6S.15. Presentación, exportación e impresión

Se estudiará una presentación común con título, descripción, período, fecha de corte, filtros activos, resúmenes, tablas agrupadas, subtotales, totales, gráficos adecuados, notas de alcance y advertencias. Se valorarán búsqueda, ordenación, filtros, favoritos, selección de columnas y navegación al origen.

Las exportaciones reproducirán filtros, moneda, período y definiciones. CSV y PDF son candidatos iniciales; otros formatos se valorarán según necesidad. La impresión conservará títulos, encabezados, subtotales, saltos de página, unidades y notas. El archivo exportado no perderá contexto ni presentará cifras distintas a las mostradas.

### 6S.16. Rendimiento, almacenamiento y actualización

El cálculo de informes será independiente de la interfaz y reutilizable por paneles, tablas, exportaciones y pruebas. Se estudiarán índices, agregaciones derivadas, cachés y resúmenes periódicos cuando el volumen lo justifique.

Los resultados derivados deberán poder reconstruirse desde las fuentes y nunca serán una segunda fuente de verdad. Una modificación, anulación, devolución o restauración invalidará o actualizará los agregados afectados. Se evitará recalcular todo el historial en cada apertura. Los informes pesados podrán ejecutarse bajo demanda, mostrar progreso y permitir cancelar.

Los snapshots históricos tendrán políticas explícitas de retención y no sustituirán el registro detallado de operaciones.

### 6S.17. Hallazgos de la auditoría de Everything

**Accounting: catálogo contable amplio y cálculos desde el libro mayor**
- `src/accounting/src/lib/reports.js` define estados de resultados, situación financiera y flujo de efectivo; comparativos y series mensuales; antigüedad de cuentas por cobrar y pagar; saldos de clientes/proveedores; ventas por cliente/artículo; impuestos; Diario, Mayor, Balance de Comprobación y discrepancias posteriores a conciliación.
- Los informes permiten períodos y fechas de corte, base de caja/devengo, columnas por mes/trimestre/año y comparaciones. Las filas estructuradas admiten subtotales, agrupación y referencias para abrir operaciones.
- La interfaz agrupa y busca informes, guarda favoritos, permite filtros, drill-down, CSV e impresión/PDF.
- `ledger.js` construye un índice de apuntes ordenados por fecha y cuenta para acelerar consultas; declara capacidad para grandes volúmenes. Sin embargo, utiliza arreglos Float64 para importes, lo que no se trasladará como modelo monetario de ContaMovil ++: se mantendrá precisión decimal exacta.
- Los informes se calculan sobre el ledger del propio Accounting; no consolidan automáticamente registros independientes de Inventory, POS, Expense o Invoicing.

**Invoicing: facturación y cobros separados**
- Presenta ventas emitidas y cobros recibidos por período, series mensuales, clientes, impuestos facturados/cobrados, saldos abiertos y cuentas por cobrar envejecidas por vencimiento.
- Los saldos se distribuyen por moneda. La vista consolidada convierte a moneda base con la tasa guardada en cada documento y cuenta importes sin tasa válida en campos de faltantes, en vez de ocultarlos.
- Distingue facturado en devengo de cobrado en caja, excluye borradores, anulaciones y estimaciones según su naturaleza y trata explícitamente deudas castigadas.
- El envejecimiento de pagos fraccionados distribuye cada parte pendiente según su propio vencimiento. El panel usa las mismas funciones de cálculo que los informes para no contradecirlos.
- Son cálculos específicos de Invoicing, no una consolidación contable transversal.

**Inventory: movimiento, valoración y snapshots**
- `src/inventory/src/lib/reports.js` calcula snapshots diarios, movimiento por producto, productos más movidos, stock sin movimiento, mermas, bajas por motivo, ventas estimadas, valor por categoría/ubicación y márgenes.
- Mantiene hasta 400 snapshots diarios y advierte que el movimiento solo puede analizarse hasta donde alcanza el historial de actividad.
- Diferencia demanda de daños, vencimientos, uso interno y pérdidas; no trata toda salida como venta. También separa ventas sin seguimiento suficiente.
- Costos o precios desconocidos se mantienen como desconocidos en vez de transformarse en cero o ventas estimadas ficticias.
- Los informes se exportan e imprimen. Los snapshots ayudan a ver evolución, pero no sustituyen el historial de movimientos ni garantizan reconstrucción completa anterior a su retención.

**POS: margen, impuestos y cierre de caja**
- `profit.js` calcula ingresos netos de impuestos, costo y margen a partir de costos unitarios guardados en la línea de venta. El costo se congela al vender para que cambios posteriores no reescriban la rentabilidad histórica.
- Si el costo no se conoce, la línea queda fuera del margen calculable y se presenta cobertura de costos; desconocido no equivale a cero.
- `tax-report.js` separa tasas positivas, ventas a tasa cero y ventas sin impuesto, y netea devoluciones con el tratamiento fiscal original.
- El informe Z se genera desde la instantánea del cierre de caja; una devolución posterior no modifica el cierre ya firmado. Incluye ventas, impuestos, descuentos, medios de cobro, efectivo esperado, conteo, diferencias y movimientos.
- Estas cifras pertenecen al POS independiente y no están automáticamente conciliadas con el libro mayor de Accounting.

**Expense: gastos por estados y categorías**
- Agrupa gastos por categoría y período, y organiza informes de gastos por estados borrador, presentado, aprobado y reembolsado.
- Calcula totales por moneda, cantidad de gastos, recibos disponibles y gastos conciliados.
- Su conciliación y reportes son propios; no constituyen por sí mismos la clasificación contable ni el gasto consolidado de la organización.

**Property Management: catálogo configurable y reportes operativos/financieros**
- Tiene un catálogo organizado por familias: finanzas, alquileres, arrendamientos, mantenimiento y propietarios.
- Incluye Estado de Resultados, Balance, Flujo de Caja, Balance de Comprobación, antigüedad de saldos, ocupación, vacantes, alquileres, vencimientos, depósitos, mantenimiento y reportes de propietarios.
- Los cálculos centrales son funciones puras que reciben parámetros y contexto; el catálogo define título, descripción, filtros, columnas, resúmenes y construcción de secciones.
- Los parámetros pueden incluir rango, fecha de corte, propiedades, propietario, arrendamiento, cuenta, proveedor, presupuesto, responsable y estado. Se conservan en la URL para reproducir un informe.
- Ofrece búsqueda, categorías, favoritos, tablas, CSV e impresión. Su modelo financiero y de propiedades es independiente del resto de Everything.

**Field Service: actividad comercial y productividad**
- Incluye ingresos por mes, cobros, cuentas por cobrar envejecidas, ingresos por producto/servicio, principales clientes, embudo de ofertas, fuentes de clientes, visitas por miembro y gastos por categoría.
- Sus cálculos son funciones independientes y exporta resultados a CSV.
- El catálogo es más limitado y utiliza sus propios documentos, trabajos, visitas, pagos y gastos; no constituye un sistema gerencial consolidado.

**Fleet: costos y utilización de vehículos**
- Agrupa costos operativos, combustible, mantenimiento, tareas, gastos, utilización, inspecciones, incidencias, cumplimiento, inventario de repuestos y costo total de propiedad.
- Calcula costos por vehículo y unidad de uso, consumo, distancia, horas, fallos, inspecciones fallidas y disponibilidad.
- Los cálculos se prueban como funciones puras y se muestran en tablas y gráficos. La moneda y los costos siguen el modelo independiente de Fleet.

**CRM, Shifts y Time Tracking: indicadores especializados**
- CRM calcula valor de oportunidades, valor ponderado, embudo por etapa, previsiones mensuales, tasa de cierre, motivos de ganancia/pérdida, antigüedad de oportunidades y velocidad del ciclo comercial. La previsión pondera oportunidades por probabilidades configurables de etapa o confianza individual; contempla contratos recurrentes y distribuye sus importes por meses de facturación, en lugar de concentrar automáticamente todo el valor contractual en el mes de cierre. La proyección depende de fechas esperadas, etapas y probabilidades, por lo que debe identificarse como estimación y no como ingreso reconocido.
- Shifts genera reportes de personas, roles, asistencia, cobertura, turnos abiertos y totales, con exportación CSV. Permite comparar rangos de igual duración y conserva en los reportes históricos a empleados archivados o eliminados cuando trabajaron durante el período. Esto evita que la historia laboral cambie al retirar a una persona del catálogo activo.
- Time Tracking presenta horas registradas y facturables, importes por moneda, comparación de períodos, trabajos facturados/no facturados, cuentas pendientes y tendencias mensuales; permite agrupar por cliente, proyecto o tarea y filtrar por estado de facturación. Evita comparar importes de monedas diferentes como si fueran homogéneos. Las horas facturables, el valor facturable y el ingreso efectivamente facturado o cobrado deberán seguir siendo métricas distintas.
- Son indicadores útiles, pero cada módulo trabaja sobre su propio modelo y no consolida automáticamente nómina, contabilidad, proyectos y costos.

**Conclusión de la auditoría:** Everything demuestra que los informes pueden tener cálculos puros, pruebas, catálogos, filtros, favoritos, tablas, gráficos, exportación y navegación al origen. También muestra el riesgo de mantener reportes separados: los módulos calculan sus propias cifras, usan precisiones distintas, conservan historiales de duración diferente y no comparten una definición oficial de indicadores. ContaMovil ++ deberá centralizar las definiciones y reglas transversales sin eliminar la responsabilidad de cada módulo sobre sus datos de origen.

### 6S.18. Criterios de diseño para ContaMovil ++

1. Cada indicador tendrá definición, fórmula, fuente, estados incluidos, fecha, moneda, precisión y versión.
2. Contabilidad General será la fuente de estados y saldos contables oficiales.
3. Los módulos operativos conservarán sus registros fuente e informes especializados.
4. Los informes transversales reutilizarán identidades y operaciones comunes, sin duplicar registros ni contabilizaciones.
5. Diferenciar ventas, ingresos reconocidos, cobros, pagos, gastos, costos y flujos de efectivo.
6. Diferenciar informes de período de informes de saldo a una fecha.
7. Respetar cierres, correcciones, anulaciones y reversiones.
8. No mezclar monedas sin conversión identificada y completa.
9. No convertir datos desconocidos o faltantes en ceros.
10. No presentar estimaciones como hechos contables.
11. Mantener coherencia entre panel, tabla, gráfico, CSV y PDF.
12. Permitir rastrear cifras hasta documentos y operaciones de origen según permisos.
13. Aplicar filtros y restricciones de acceso a totales, búsquedas, exportaciones y detalles.
14. Conservar precisión decimal y redondeo definido por magnitud.
15. Mantener cálculos fuera de la interfaz y cubrirlos con pruebas.
16. Usar cachés y agregados solo como datos derivados reconstruibles.
17. Advertir sobre historial insuficiente, tasas ausentes y costos desconocidos.
18. Diseñar paneles compactos, configurables y eficientes para el dispositivo de referencia.

### 6S.19. Decisiones pendientes

- Catálogo obligatorio de informes para la primera versión.
- Indicadores principales del panel general y de cada módulo.
- Definición de ventas, ingresos, costos, utilidad y flujo según políticas contables.
- Calendarios fiscales, períodos comparativos y fechas de corte.
- Bases de caja/devengo y reportes que admitirán ambas.
- Moneda funcional, tasas y tratamiento de datos sin conversión.
- Dimensiones obligatorias y filtros por sucursal, almacén, proyecto y centro.
- Métodos de valoración y reflejo en informes históricos.
- Reglas de costo y margen cuando falten datos.
- Políticas de presupuestos, previsiones y escenarios.
- Historial, snapshots, retención y reconstrucción a fechas anteriores.
- Exportaciones, impresión y formatos adicionales.
- Límites de tamaño, rendimiento y ejecución de informes extensos.
- Permisos de consulta y trazabilidad del drill-down.
- Indicadores regulatorios o fiscales según jurisdicción.
- Validaciones de conciliación entre auxiliares, inventario, caja, bancos y mayor.
- Prioridad y secuencia de incorporación de informes de módulos futuros.

## 6T. Diseño integrado de Integración Externa, Intercambio de Datos y Migración

### 6T.1. Propósito y límites

Esta área debe permitir incorporar, extraer, trasladar y comunicar información con otros sistemas sin convertir ContaMovil ++ en una aplicación dependiente de servicios remotos. La operación ordinaria seguirá siendo local y offline. Las conexiones externas, cuando se incorporen, serán opcionales, explícitas, configurables y subordinadas a los controles de seguridad, permisos, trazabilidad y consistencia del núcleo.

Se distinguen cinco capacidades que no deben confundirse:

1. **Importación operativa:** incorporar registros que se utilizarán en el trabajo diario, como terceros, productos, saldos, documentos o movimientos.
2. **Migración histórica:** trasladar información de ContaMovil anterior, hojas de cálculo u otros programas, conservando en lo posible identificadores, fechas, referencias, saldos y procedencia.
3. **Intercambio con otros sistemas:** enviar o recibir datos para procesos externos, sin convertir archivos de intercambio en el mecanismo de comunicación entre módulos internos.
4. **Exportación e informes:** producir archivos legibles y reutilizables, diferenciando informes de datos estructurados.
5. **Copia de seguridad y restauración:** conservar y recuperar el estado completo de la aplicación, incluyendo relaciones, configuración, historial y versiones compatibles.

Una exportación no equivale a una copia de seguridad; un archivo CSV no constituye una migración completa; y una importación no debe contabilizar automáticamente hechos cuya naturaleza o estado no estén confirmados.

### 6T.2. Formatos y alcance de los archivos

El sistema deberá evaluar los formatos según el tipo de información y el uso previsto:

- **CSV y TSV:** intercambio tabular de terceros, productos, movimientos, documentos resumidos, saldos e informes. Debe admitir separadores habituales, codificación UTF-8, BOM, comillas, saltos de línea dentro de celdas y convenciones regionales de números y fechas.
- **XLSX:** importación de libros de cálculo cuando aporte valor práctico. Debe distinguir texto, números, fechas, porcentajes y fórmulas; nunca asumir que una fórmula importada es segura o que su resultado almacenado está actualizado.
- **JSON:** formato estructurado para copias de seguridad, migraciones controladas e intercambio de entidades y relaciones. Debe llevar identificación de producto, versión de formato, fecha, alcance y metadatos de procedencia.
- **OFX/QFX/QBO:** formatos a evaluar para extractos bancarios y movimientos financieros. Su compatibilidad no implica que todos los bancos los generen ni que una línea importada deba considerarse conciliada o contabilizada.
- **XML y formatos fiscales/contables:** estudiar según las exigencias reales de la jurisdicción y de los sistemas externos con los que se necesite interoperar. No adoptar un estándar solo por su disponibilidad.
- **PDF:** conservarlo como documento de lectura, impresión o evidencia. No tratarlo como formato primario de intercambio de datos estructurados; la extracción de datos desde PDF requerirá revisión y confirmación.
- **ZIP u otros contenedores:** valorar para paquetes de migración y respaldo que incluyan datos y adjuntos, con límites de tamaño, validación de rutas y protección frente a archivos comprimidos maliciosos.

Cada formato tendrá una especificación de campos, tipos, precisión, fechas, codificación, obligatoriedad y tratamiento de valores vacíos. No se utilizará una interpretación universal de fechas ambiguas como 03/04/2026: la configuración o el usuario deberán determinar el orden aplicable y el sistema señalará los valores que no pueda interpretar con seguridad.

### 6T.3. Importación guiada y mapeo de campos

La importación de datos externos deberá realizarse mediante un flujo controlado:

1. Selección del archivo y detección de formato, codificación y estructura.
2. Identificación del tipo de entidad o conjunto de datos.
3. Detección de encabezados y propuesta de mapeo entre columnas y campos internos.
4. Revisión y corrección manual del mapeo, con muestras de valores.
5. Normalización de fechas, números, monedas, unidades, identificadores y estados.
6. Validación de campos obligatorios, relaciones, referencias y reglas de negocio.
7. Presentación de una vista previa con altas, actualizaciones, coincidencias, duplicados, rechazos y advertencias.
8. Confirmación expresa del usuario y ejecución según la política elegida.
9. Resumen final, errores descargables o consultables y registro de la operación.

El mapeo automático será una sugerencia, nunca una autorización para escribir. Los campos desconocidos no se asignarán por aproximación peligrosa. Debe distinguirse entre columna ausente, celda vacía, valor inválido y valor explícitamente destinado a borrar un dato. Una celda ilegible no se convertirá silenciosamente en cero, fecha actual, valor predeterminado o campo vacío.

El usuario podrá guardar perfiles de importación reutilizables, con versión y ámbito, sin almacenar innecesariamente información sensible del archivo original.

### 6T.4. Duplicados, coincidencias y actualizaciones

La detección de duplicados será específica por entidad y contexto:

- Terceros: identificadores fiscales cuando proceda, correo, teléfono, código externo y coincidencias de nombre, sin fusionar automáticamente personas o empresas por similitud textual.
- Productos: código/SKU, código de barras, identificador externo y unidad de medida.
- Documentos: tipo, serie, número, emisor, fecha, moneda y referencia externa.
- Movimientos bancarios: identificador bancario estable cuando exista; en su ausencia, coincidencia contextual por cuenta, fecha, importe y descripción, con revisión de falsos positivos.
- Saldos y movimientos históricos: entidad, período, documento de origen y clave de migración.

Las coincidencias deben clasificarse como registro nuevo, coincidencia exacta, posible duplicado, actualización propuesta, conflicto o dato insuficiente. Las opciones de insertar, actualizar, omitir, fusionar o rechazar dependerán del tipo de entidad y sus dependencias. Nunca se fusionarán automáticamente registros financieros, documentos contabilizados o movimientos con historia propia.

La importación repetida del mismo archivo debe poder detectarse mediante huella del archivo, identificador de lote y claves de origen. Una segunda ejecución no deberá duplicar efectos ni volver a contabilizar operaciones.

### 6T.5. Ejecución, errores y consistencia

La vista previa deberá representar el mismo plan que se ejecutará. Se distinguirán dos políticas:

- **Lote atómico:** todas las filas y efectos relacionados se confirman juntos o no se confirma ninguno. Será obligatorio cuando el conjunto represente una única operación económica o cuando la consistencia entre módulos lo exija.
- **Lote parcial controlado:** se aceptan registros válidos y se rechazan los inválidos, únicamente cuando el tipo de importación lo permita. Cada fila tendrá resultado individual, motivo y referencia al lote.

Los errores no podrán quedar ocultos en un mensaje genérico. Deben incluir fila o registro, campo, causa y orientación para corregirlo. Se conservará un resumen reproducible del lote sin guardar indefinidamente el archivo original si no es necesario.

Para importaciones que generen efectos en varios módulos, la coordinación utilizará el núcleo común de operaciones: identidad única, idempotencia, validación previa, confirmación coordinada, referencias cruzadas y recuperación. No se harán escrituras independientes que puedan dejar inventario, cuentas por cobrar, caja o contabilidad en estados incompatibles.

Las importaciones extensas deberán poder reanudarse de forma segura, mostrando qué se confirmó y qué falta. Reanudar no equivale a repetir indiscriminadamente el lote.

### 6T.6. Migración desde sistemas anteriores y hojas de cálculo

La migración se tratará como un proyecto controlado, no como una importación ordinaria. Antes de trasladar información deberá definirse:

- Sistema de origen, versión, estructura y alcance temporal.
- Entidades, relaciones, identificadores, documentos y adjuntos disponibles.
- Correspondencia de cuentas, categorías, unidades, almacenes, impuestos, monedas y estados.
- Tratamiento de registros eliminados, anulados, incompletos, duplicados o sin contraparte.
- Fechas de operación, contabilización, vencimiento, pago y corte.
- Saldos iniciales y documentos pendientes a la fecha de transición.
- Datos que se conservarán como historia consultable y datos que se convertirán en registros operativos.
- Diferencias que no puedan reproducirse y decisiones de aceptación de esas diferencias.

La migración contable deberá permitir importar un plan de cuentas mapeado, saldos iniciales por cuenta y dimensión, auxiliares de clientes/proveedores, documentos pendientes, caja/bancos e inventarios según el alcance. Los saldos iniciales no se convertirán en ventas, compras, cobros, pagos ni movimientos de inventario ficticios. Deben identificarse como apertura o migración, con fecha de corte, fuente, responsable y asiento de apertura cuando corresponda.

Se conservarán números y referencias originales como datos históricos, aunque el sistema genere identificadores internos nuevos. La numeración futura se iniciará según reglas aprobadas y no se renumerará silenciosamente el historial importado.

Antes de aceptar una migración se generará un informe de conciliación: conteos por tipo, totales monetarios por moneda, saldos de auxiliares, inventario por ubicación, documentos pendientes y diferencias. La migración solo se considerará terminada tras validar y aprobar las conciliaciones y conservar el paquete de procedencia.

### 6T.7. Exportación, portabilidad y compatibilidad

Las exportaciones deberán responder a finalidades distintas:

- Exportación tabular para análisis y hojas de cálculo.
- Exportación estructurada para migración o intercambio entre aplicaciones.
- Exportación documental para impresión, presentación y archivo.
- Exportación de respaldo integral para recuperación.

Cada archivo incluirá, cuando corresponda, fecha de generación, versión, moneda, período, filtros, zona horaria, unidades, precisión y definiciones relevantes. Los informes exportados deberán coincidir con los valores mostrados en pantalla y respetar los mismos permisos y filtros.

La exportación de entidades relacionadas debe poder incluir identificadores y referencias estables, no solo nombres visibles. Cuando se exporten documentos o movimientos, se distinguirán importes originales, importes convertidos, estados, fechas y referencias de origen. Los datos sensibles se excluirán salvo que el usuario tenga permiso y los seleccione expresamente.

Se estudiará la compatibilidad con otros programas contables, administrativos y hojas de cálculo mediante perfiles o formatos específicos. No se prometerá compatibilidad universal si no existe una especificación comprobada.

### 6T.8. Copias de seguridad, restauración y evolución de esquemas

El respaldo integral deberá ser coherente y autocontenido, con metadatos como producto, versión del formato, versión de esquema, fecha, alcance, moneda o configuración relevante y comprobación de integridad. Cuando incluya archivos adjuntos, estos deberán quedar vinculados y verificados.

Antes de restaurar:
- Validar estructura, versión, integridad, identificadores, referencias y compatibilidad.
- Comprobar que el archivo pertenece a la aplicación o formato esperado.
- Mostrar qué datos serán sustituidos, añadidos o conservados.
- Advertir si el respaldo es más reciente, más antiguo o incompatible.
- Crear, cuando sea viable, un punto de recuperación previo a la sustitución.

La restauración deberá completarse íntegramente o dejar intacto el estado anterior. No podrá reemplazar primero las tablas y descubrir después que los adjuntos o las relaciones no pueden recuperarse.

Las migraciones de esquema de la base de datos se diferenciarán de la importación de archivos. Cada versión deberá contar con migraciones explícitas, pruebas de avance, validación posterior y estrategia de recuperación. No se degradará automáticamente un respaldo de una versión futura ni se descartarán campos desconocidos sin una política documentada.

### 6T.9. Intercambio externo, API y automatización

Se estudiará una capa de integración externa para escenarios justificados: intercambio con sistemas de terceros, dispositivos, herramientas de gestión, servicios fiscales, bancos o aplicaciones complementarias. La existencia de una API, webhook o sincronización no se considera requisito aprobado para la primera versión.

Los criterios serán:
- Interfaces documentadas y versionadas, con contratos de datos explícitos.
- Autenticación, autorización por alcance, revocación y auditoría.
- Idempotencia y claves de correlación para solicitudes repetidas.
- Validación de origen, integridad y permisos antes de aceptar cambios.
- Límites de frecuencia, tamaño, tiempo y concurrencia.
- Registro de intentos, errores, reintentos y resultados.
- Posibilidad de desactivar cada conexión sin afectar el funcionamiento local.
- Sin exponer la base de datos interna ni permitir que una integración omita reglas de dominio.
- No incorporar Puter.js ni depender de una nube externa para el funcionamiento ordinario.

Los webhooks, si se adoptan, deberán ser notificaciones de eventos confirmados y no una vía paralela para modificar directamente el estado interno. Una cola de salida o bandeja de integración deberá registrar eventos pendientes, entregados, fallidos y reintentables sin repetir sus efectos.

### 6T.10. Hardware y aplicaciones del entorno

Se evaluará la interacción local con impresoras, lectores de códigos de barras, escáneres, cámaras, archivos compartidos y otras aplicaciones Android. Se priorizarán mecanismos compatibles con el sistema operativo y formatos estándar, evitando dependencias innecesarias de fabricantes.

Los dispositivos podrán facilitar captura o salida de información, pero no serán autoridad independiente sobre saldos o existencias. La lectura de un código deberá resolverse contra el catálogo compartido; una impresión deberá derivarse de un documento confirmado; y una captura escaneada será evidencia o borrador hasta que sea revisada y aceptada.

La compatibilidad con hardware se validará en el dispositivo de referencia y en versiones Android admitidas. Los controladores o servicios que requieran conexión, permisos especiales o componentes propietarios se documentarán como dependencias opcionales.

### 6T.11. Seguridad y protección de datos

Los archivos importados se considerarán datos no confiables. El sistema deberá protegerse frente a:
- Fórmulas maliciosas en CSV y hojas de cálculo.
- Archivos comprimidos manipulados, rutas de extracción indebidas y bombas de descompresión.
- XML o JSON malformados, estructuras excesivas y referencias circulares.
- Archivos de tamaño desproporcionado o consumo excesivo de memoria.
- Datos diseñados para provocar desbordamientos, errores numéricos o corrupción de registros.
- Sustitución de adjuntos, referencias a rutas ajenas y archivos ejecutables no necesarios.

Se aplicarán límites de tamaño, profundidad, filas, columnas y tiempo; validación estricta; normalización segura; escape de fórmulas en exportaciones; aislamiento de la lectura; y comprobaciones de integridad. Las importaciones, exportaciones, restauraciones y migraciones quedarán registradas con usuario, fecha, tipo, alcance, resultado y autorización, evitando incluir datos sensibles innecesarios en el log.

Los respaldos y archivos exportados con información protegida deberán cifrarse o permitir cifrado antes de salir del dispositivo. La protección de archivos no sustituye la seguridad de la base de datos ni los permisos de acceso.

### 6T.12. Hallazgos de la auditoría de Everything

**Accounting**
- `src/accounting/src/lib/backup.js` implementa respaldo integral en JSON con nombre de formato y versión. Valida el contenido antes de reemplazar colecciones y agrupa las escrituras mediante `store.batch()`; la configuración se guarda después, por lo que el código no demuestra por sí solo una transacción durable única entre colecciones y ajustes.
- `src/accounting/src/lib/bankimport.js` admite CSV con mapeo de columnas y OFX, incluidos nombres QFX y QBO. Normaliza fecha, descripción e importe, contempla débitos/créditos separados, inversión de signo, varias cuentas en un archivo y deduplicación mediante FITID o coincidencias de fecha/importe/descripción.
- `src/accounting/src/lib/csv.js` ofrece lectura y escritura CSV con comillas, delimitadores y saltos de línea. La detección de delimitador se basa en la primera línea, menos robusta que los parsers que analizan el estado de comillas.
- El importador bancario genera líneas normalizadas para revisión/conciliación; importar un extracto no significa que cada movimiento quede contabilizado o conciliado automáticamente.

**Invoicing**
- `src/invoicing/src/lib/import-csv.js` separa lectura y preparación de registros. Incluye mapeo por encabezados, normalización de números y fechas, preparación de clientes y facturas abiertas, detección de conflictos y resumen de importación.
- `src/invoicing/src/ui/import-wizard.js` presenta selección de archivo, mapeo editable y vista previa antes de escribir. Admite CSV, TSV y XLSX.
- `src/invoicing/src/lib/xlsx.js` lee la primera hoja de un libro XLSX, reconoce cadenas, números, booleanos y valores almacenados de fórmulas; interpreta celdas con formato de fecha y porcentaje. No es un lector general de todas las características de Excel y limita el tamaño descomprimido de cada parte.
- El propio asistente advierte que una fila fallida durante la escritura no revierte automáticamente las filas anteriores: informa lo que se escribió y lo que no. Es un ejemplo de lote parcial visible, no de atomicidad.
- `src/invoicing/src/lib/backup.js` valida identidad de aplicación, versión, ajustes, documentos, pagos, líneas, impuestos y adjuntos antes de restaurar. Los metadatos de adjuntos viajan en el respaldo, pero los archivos permanecen en el sistema de archivos; por tanto, no es un paquete autosuficiente de todos los binarios. También retira tokens de páginas compartidas que no pueden restaurarse como archivos.

**Inventory**
- `src/inventory/src/lib/csv.js` importa y exporta productos, unidades, códigos, categorías, ubicaciones, proveedores, existencias, precios y otros campos. Detecta coma, punto y coma, tabulador o barra vertical, maneja BOM, campos entrecomillados y saltos de línea.
- El mapeo de columnas usa alias, y las filas producen borradores y advertencias. Distingue columna ausente de celda vacía; evita borrar datos existentes por valores ilegibles; valida cantidades según unidades; y protege exportaciones frente a fórmulas de hojas de cálculo.
- `src/inventory/src/lib/backup.js` genera respaldo JSON de productos, ubicaciones, proveedores, actividad, órdenes, familias, conteos, snapshots y, cuando se suministran, archivos históricos de actividad. La validación admite algunos formatos antiguos o simplificados, rechaza archivos sin colecciones reconocibles y normaliza registros.
- El CSV de productos no sustituye el respaldo completo: pierde historia, ajustes y configuración. Los dos formatos responden a objetivos diferentes.

**Expense**
- `src/expense/src/lib/csv.js` y `src/expense/src/lib/export.js` permiten exportar gastos en CSV y datos de respaldo en JSON. La exportación tabular incluye comerciante, importe, moneda, categoría, método de pago, estado del informe, conciliación, presencia de recibo y notas.
- La exportación CSV representa datos del módulo, no un archivo de migración empresarial que reconstruya por sí solo pagos, movimientos bancarios y asientos.

**CRM**
- `src/crm/src/lib/csv.js` contiene parser y serializador CSV, detección de separadores, normalización de importes y fechas, especificaciones de campos y protección contra fórmulas. Se utiliza como vía de migración desde hojas de cálculo.
- `src/crm/src/lib/backups.js` realiza respaldos JSON automáticos en el almacenamiento de Puter, conserva un número limitado de copias y programa su creación al abrir la aplicación según la antigüedad. Es un mecanismo remoto propio del módulo, no trasladable como dependencia a ContaMovil ++.

**Contracts**
- `src/contracts/src/lib/csv.js` analiza tablas con separadores habituales, mapea columnas de contratos, interpreta fechas según orden regional y prepara registros para revisión antes de escribir. Confirma el patrón de importadores independientes por módulo.

**Fleet**
- `src/fleet/src/core/csv.js` ofrece parser y serializador CSV con comillas, BOM y protección básica contra fórmulas. `src/fleet/src/views/importers.js` contiene flujos de importación especializados. La auditoría debe conservar esta distinción: que exista un parser común dentro del módulo no implica que Fleet comparta el modelo de Inventory.

**Field Service**
- `src/field-service/src/core/backup.js` valida formato, colecciones, identificadores y ajustes antes de restaurar. Es una validación previa útil, pero cada aplicación define su propio formato y reglas de respaldo.

**Conclusión de la auditoría:** Everything contiene patrones valiosos —formatos versionados, validación previa, importadores puros, mapeo editable, vista previa, errores por fila, detección de duplicados, protección contra fórmulas y respaldo JSON—, pero cada módulo conserva formatos, versiones, criterios de validación y alcances diferentes. No se observa en los componentes estudiados un contrato empresarial común que integre automáticamente los datos importados con los demás módulos. Los respaldos de algunos módulos dependen de Puter o de archivos separados, por lo que no deben copiarse como arquitectura local.

### 6T.13. Criterios de diseño para ContaMovil ++

1. La operación ordinaria será local y no dependerá de conectividad externa.
2. Importación, migración, intercambio, exportación e integridad de respaldo tendrán flujos y contratos diferenciados.
3. Cada formato tendrá versión, esquema, tipos, precisión, codificación y reglas explícitas.
4. El mapeo automático será editable y requerirá revisión antes de escribir.
5. La vista previa y el plan ejecutado deberán ser equivalentes.
6. Los errores se identificarán por fila, campo y causa; no se convertirán silenciosamente en ceros o valores predeterminados.
7. Los duplicados se resolverán mediante claves específicas por entidad y no por similitud indiscriminada.
8. Las operaciones repetidas serán idempotentes y conservarán identificador de lote y procedencia.
9. La atomicidad o aceptación parcial se definirá antes de ejecutar y se mostrará al usuario.
10. Las importaciones multi-módulo utilizarán el núcleo común y no crearán registros aislados.
11. La migración conservará referencias originales, fechas, estados, relaciones y diferencias conocidas.
12. Los saldos de apertura no se transformarán en movimientos operativos ficticios.
13. Las conciliaciones y totales deberán validarse antes de declarar terminada una migración.
14. Los respaldos serán coherentes, cifrados, verificables y restaurables como unidad.
15. Los adjuntos deberán incluirse o identificarse explícitamente como externos al paquete.
16. Las migraciones de esquema de la base de datos serán distintas de la importación de archivos.
17. Las exportaciones respetarán permisos, filtros, monedas, precisión y definiciones oficiales.
18. Los archivos externos se tratarán como no confiables y se limitarán por tamaño y complejidad.
19. Las integraciones externas serán opcionales, versionadas, auditables y desactivables.
20. Los dispositivos de captura e impresión no podrán modificar directamente el estado económico sin pasar por las validaciones del dominio.
21. Los formatos CSV/Excel no se utilizarán como mecanismo de integración interna entre módulos.
22. Los parsers, mapeos, validaciones, deduplicación, migraciones y restauraciones tendrán pruebas automatizadas con archivos válidos, defectuosos, ambiguos y maliciosos.

### 6T.14. Decisiones pendientes

- Entidades y operaciones que admitirán importación en la primera versión.
- Formatos obligatorios iniciales: CSV, XLSX, JSON y formatos bancarios.
- Esquema de intercambio JSON y política de compatibilidad entre versiones.
- Catálogo de perfiles de importación y mapeos guardados.
- Claves de coincidencia y políticas de actualización por entidad.
- Política de lotes atómicos o parciales para cada tipo de importación.
- Límites de filas, tamaño, memoria, adjuntos y tiempo de procesamiento.
- Alcance y prioridad de migración desde ContaMovil anterior.
- Formatos de terceros y programas contables que se necesitará soportar.
- Procedimiento de apertura de saldos, auxiliares, inventario y documentos pendientes.
- Conservación de adjuntos, evidencias y archivos originales.
- Cifrado, contraseña y recuperación de copias exportadas.
- Versionado, validación y compatibilidad de respaldos antiguos y futuros.
- API local o externa, webhooks y automatización, si se justifican.
- Conectividad con bancos, sistemas fiscales y otras aplicaciones.
- Impresoras, lectores, escáneres y compatibilidad de hardware.
- Tratamiento de conflictos y sincronización si en el futuro se incorpora operación multi-dispositivo.
- Retención de archivos, historial de transferencias y protección de datos personales.
- Requisitos legales y formatos oficiales según jurisdicción.
- Orden de implementación y pruebas de aceptación de cada capacidad.

## 6U. Diseño integrado de Gestión de Relaciones con Clientes (CRM) y Seguimiento Comercial

### 6U.1. Propósito y límites del CRM

El CRM organizará la relación comercial con personas y organizaciones desde el primer contacto hasta la conversión, la atención posterior y la continuidad de la relación. Su finalidad será ayudar a conocer al cliente, dar seguimiento a compromisos, gestionar oportunidades y conservar el historial de interacciones.

El CRM no será un segundo sistema de facturación, contabilidad, inventario ni atención técnica. Deberá utilizar las entidades compartidas y enlazar los documentos y operaciones de los módulos propietarios. Una oportunidad ganada no equivale por sí sola a una venta facturada, un ingreso reconocido o un cobro.

Se diferenciarán:
- **Prospecto o lead:** persona u organización con la que existe una posibilidad comercial aún no calificada.
- **Contacto:** persona identificada, con sus medios de comunicación y relación con una o varias organizaciones.
- **Empresa u organización:** tercero con el que se mantiene o se pretende mantener una relación.
- **Cliente:** rol comercial de un tercero, no una copia independiente de su identidad.
- **Oportunidad:** posibilidad de negocio con alcance, valor estimado, etapa, probabilidad y fecha esperada.
- **Actividad:** interacción ocurrida, como llamada, reunión, correo, visita o nota.
- **Seguimiento o tarea:** acción pendiente con responsable y vencimiento.
- **Contrato o acuerdo:** compromiso formal gestionado por el módulo correspondiente y vinculado al CRM.
- **Documento comercial:** oferta, pedido, factura, recibo o devolución mantenidos por sus módulos propietarios.

El CRM podrá ser ligero en su primera incorporación y ampliarse por etapas. No se considerarán aprobados automáticamente marketing masivo, automatización avanzada, inteligencia artificial, campañas ni soporte omnicanal.

### 6U.2. Identidad compartida de personas, organizaciones y clientes

El CRM utilizará una identidad única para cada tercero y contacto. Un tercero podrá asumir uno o varios roles —prospecto, cliente, proveedor, contratista u otros— sin generar fichas paralelas por módulo.

La ficha común deberá contemplar, según el tipo de persona u organización:
- Identificador interno estable y códigos externos cuando existan.
- Nombre legal y nombre comercial, identificación fiscal cuando proceda y datos de registro.
- Personas de contacto, cargos, departamentos y relaciones con la organización.
- Correos, teléfonos, direcciones, sitios web y preferencias de contacto.
- Clasificación, origen, etiquetas, estado y responsable interno.
- Condiciones comerciales y referencias a contratos o documentos, sin duplicar sus importes oficiales.
- Campos adicionales configurables con tipo, validación y significado definidos.

Una persona podrá estar relacionada con más de una organización y una organización podrá tener numerosos contactos. Se admitirán relaciones jerárquicas entre matriz, sucursal, unidad o grupo empresarial cuando sean necesarias, sin confundirlas con sucursales propias de la empresa usuaria.

Los datos de contacto personales y los datos fiscales o legales de la entidad deberán distinguirse. Los cambios conservarán trazabilidad cuando afecten documentos, contratos o relaciones históricas.

### 6U.3. Captación, prospectos y calificación

El sistema podrá registrar prospectos desde captura manual, referencias, visitas, llamadas, importación, formularios u otros canales que se aprueben. Cada prospecto deberá conservar origen, fecha de entrada, responsable y motivo de contacto cuando se conozcan.

La calificación podrá considerar:
- Necesidad o problema que desea resolver.
- Producto, servicio o actividad de interés.
- Capacidad, presupuesto o volumen potencial.
- Plazo y urgencia.
- Autoridad y participantes en la decisión.
- Compatibilidad con la oferta y cobertura de la organización.
- Próximo paso acordado y fecha prevista.

Se diferenciarán prospectos nuevos, en contacto, calificados, convertidos, descartados y reactivables. Los estados serán configurables con transiciones controladas y motivos de descarte. La calificación no se basará exclusivamente en puntuaciones automáticas: el usuario deberá poder conocer los criterios y corregirlos.

Convertir un prospecto no deberá borrar su historia ni crear un segundo tercero. La conversión deberá vincular o crear, con revisión de duplicados, la organización, los contactos y, cuando corresponda, una oportunidad comercial.

### 6U.4. Organizaciones, relaciones y grupos de decisión

La ficha de una organización reunirá sus contactos, oportunidades, actividades, tareas, contratos, ofertas, facturas y demás documentos relacionados mediante referencias a sus módulos de origen.

Una oportunidad podrá incluir varios participantes y asignarles funciones comerciales como decisor, promotor, influenciador, usuario, responsable técnico o posible opositor. La persona principal de contacto no será necesariamente quien autoriza la compra.

Se deberá poder identificar:
- Quién solicita, evalúa, recomienda y autoriza.
- Qué departamentos o unidades participan.
- Qué contactos pertenecen a la organización y cuáles son externos.
- Qué interacciones corresponden a cada oportunidad.
- Qué relaciones han cambiado y cuáles estaban vigentes al ocurrir una operación.

La ausencia de un decisor conocido podrá mostrarse como una advertencia de seguimiento, no como un bloqueo universal.

### 6U.5. Oportunidades y proceso comercial

Una oportunidad representará un negocio potencial, no una factura preliminar. Deberá contener al menos:
- Identificador, nombre y tercero relacionado.
- Contactos participantes y responsable comercial.
- Productos o servicios de interés, cuando se conozcan.
- Importe estimado, moneda y modalidad de negocio.
- Etapa, probabilidad y fecha esperada de cierre.
- Fuente, prioridad, competencia y notas.
- Próxima acción, fecha y estado.
- Motivo y fecha de ganancia, pérdida o cancelación.

El embudo tendrá etapas configurables, ordenadas y con transiciones permitidas. Las etapas terminales de ganada y perdida se distinguirán de las etapas abiertas. El historial de cambios conservará etapa anterior, nueva etapa, fecha, responsable y motivo cuando proceda.

La organización podrá definir procesos diferentes para tipos de venta distintos, siempre que no multiplique innecesariamente los flujos ni haga incompatibles los informes. Los cambios de etapa no modificarán por sí solos facturas, existencias, saldos ni asientos contables.

### 6U.6. Ofertas, pedidos y traspaso a los módulos operativos

Cuando una oportunidad avance a una propuesta formal, el CRM podrá iniciar o enlazar una oferta del módulo de Facturación. La oferta conservará su numeración, estado, líneas, precios, impuestos y condiciones en el módulo propietario.

La aceptación de una oferta podrá originar el pedido, contrato o documento operativo que corresponda, según el flujo aprobado. El CRM conservará la referencia y mostrará el estado real obtenido del módulo de origen, sin mantener una copia editable del documento.

El traspaso comercial deberá:
- Reutilizar el tercero y los contactos existentes.
- Transferir únicamente datos necesarios y validados.
- Evitar crear documentos duplicados si el usuario repite la acción.
- Conservar la oportunidad de origen y el vínculo con la oferta o pedido.
- Diferenciar estimación comercial, oferta emitida, pedido confirmado, factura emitida, ingreso contabilizado y cobro recibido.
- Permitir devolver información de estado al CRM mediante contratos internos, sin sincronizaciones manuales por CSV.

La oportunidad ganada podrá disparar una propuesta de siguiente paso, pero la creación de factura, entrega, contrato o movimiento económico dependerá de la operación confirmada correspondiente.

### 6U.7. Actividades, comunicaciones e historial de relación

El historial comercial permitirá registrar llamadas, reuniones, visitas, correos, mensajes, demostraciones, notas y otras interacciones configurables. Cada actividad podrá relacionarse con una organización, uno o varios contactos y una oportunidad.

Se distinguirán:
- Fecha en que ocurrió la interacción.
- Fecha y hora en que fue registrada.
- Participantes y responsable.
- Canal y dirección de la comunicación.
- Resumen, resultado, acuerdos y compromisos.
- Próximo paso y archivos de evidencia, cuando proceda.

El historial será consultable desde la ficha del tercero, contacto y oportunidad. Una misma interacción no deberá duplicarse en cada vista; las relaciones mostrarán una sola actividad con referencias a todos sus contextos.

El sistema podrá ofrecer plantillas de mensajes y accesos a aplicaciones externas. El envío real de comunicaciones deberá requerir confirmación, mostrar destinatarios y contenido, y registrar el resultado cuando exista integración autorizada. Un borrador generado o un enlace mailto no se considerará un correo enviado.

### 6U.8. Tareas, agenda, recordatorios y cadencias de seguimiento

Las tareas de seguimiento tendrán responsable, fecha, hora opcional, prioridad, estado, relación con tercero u oportunidad y resultado. Se podrán programar llamadas, reuniones, visitas, envío de información, renovaciones y revisiones posteriores.

Las cadencias o playbooks permitirán preparar secuencias reutilizables de acciones con fechas relativas. Su aplicación deberá mostrar una vista previa y permitir confirmar, cancelar o deshacer la creación del conjunto. Las tareas generadas serán registros individuales y editables, no una automatización opaca.

La agenda podrá mostrar vencimientos, reuniones, compromisos y fechas esperadas de cierre. Las integraciones con calendario serán opcionales y deberán conservar un identificador de origen para evitar duplicados. Los recordatorios deberán respetar permisos, preferencias, zona horaria y estado de la tarea.

El sistema podrá señalar prospectos sin actividad reciente, oportunidades estancadas y oportunidades sin próxima acción. Los umbrales serán configurables y no se presentarán como incumplimientos objetivos sin contexto.

### 6U.9. Clientes activos, retención y atención posterior

Tras la primera venta, la relación comercial continuará. La ficha del cliente podrá reunir compras, facturas, cobros, devoluciones, contratos, renovaciones, reclamaciones y actividades, consultando los módulos responsables.

Se estudiarán funciones para:
- Seguimiento posterior a la venta y satisfacción.
- Renovaciones, vencimientos y compromisos periódicos.
- Identificación de clientes inactivos o con reducción de actividad.
- Historial de incidencias y reclamaciones.
- Oportunidades de continuidad, ampliación o venta complementaria.
- Segmentación por comportamiento comercial, tipo de cliente, zona o actividad.

Las solicitudes de soporte, incidencias técnicas, órdenes de servicio y reclamaciones formales deberán conservar su expediente en los módulos especializados cuando existan. El CRM mostrará la relación y el estado, pero no sustituirá Field Service, Calidad ni Mantenimiento.

No se inferirá automáticamente que un cliente está perdido, moroso o insatisfecho por una sola señal. Los indicadores de riesgo serán alertas explicables y revisables.

### 6U.10. Segmentación, etiquetas y campos configurables

Se podrán organizar contactos, organizaciones y oportunidades mediante etiquetas, categorías y campos personalizados. Los campos deberán tener tipo definido —texto, número, fecha, opción o sí/no, entre otros que se aprueben—, reglas de validación, permisos y compatibilidad con búsquedas e informes.

Los filtros guardados serán conjuntos de criterios que se vuelven a evaluar sobre los datos actuales, no copias estáticas de registros. La eliminación o modificación de un campo deberá advertir sobre los datos y filtros afectados; cambiar su tipo no podrá descartar valores sin conversión o confirmación.

La segmentación no deberá crear listas paralelas de clientes ni alterar su identidad compartida. Los segmentos serán vistas sobre entidades existentes y podrán utilizarse en análisis o campañas únicamente si se aprueban esos procesos y sus permisos.

### 6U.11. Previsiones, metas e indicadores comerciales

El CRM podrá ofrecer indicadores de:
- Prospectos captados y calificados por período y fuente.
- Conversión entre etapas y motivos de pérdida.
- Oportunidades abiertas, ganadas y perdidas.
- Duración del ciclo comercial y tiempo por etapa.
- Valor nominal y ponderado del embudo.
- Actividad comercial y cumplimiento de seguimientos.
- Clientes nuevos, recurrentes, inactivos o recuperados.
- Renovaciones y oportunidades futuras.

La previsión ponderada podrá utilizar probabilidades configurables por etapa o confianza individual, siempre identificando el método y los supuestos. Las oportunidades recurrentes podrán expresar periodicidad y duración contractual para distribuir previsiones en el tiempo.

El valor de una oportunidad, el valor total de un contrato, el ingreso facturado, el ingreso reconocido y el dinero cobrado son magnitudes diferentes. Solo los documentos y registros financieros confirmados de sus módulos propietarios alimentarán los resultados contables oficiales. Las previsiones no se sumarán a ventas reales ni a estados financieros.

### 6U.12. Duplicados, fusiones, privacidad y ciclo de vida

La detección de duplicados podrá utilizar identificadores fiscales, códigos externos, correos, teléfonos, nombres normalizados y dominios web, con reglas específicas por entidad. Una coincidencia sugerida requerirá revisión antes de fusionar.

La fusión conservará un registro superviviente, resolverá campos conflictivos, trasladará relaciones, actividades, tareas y adjuntos, y mantendrá una referencia recuperable del registro absorbido. No se fusionarán automáticamente personas distintas por compartir nombre, empresa o teléfono genérico.

La eliminación de un contacto no deberá destruir documentos, operaciones ni historia comercial. Se aplicarán baja lógica, anonimización o eliminación según obligaciones legales y política de conservación, con permisos y trazabilidad.

Los datos de contacto, preferencias, consentimientos y restricciones de comunicación se tratarán con controles de acceso. Se deberá registrar la base o motivo de contacto cuando la normativa aplicable lo exija. Los segmentos y exportaciones no podrán eludir restricciones de privacidad.

### 6U.13. Hallazgos de la auditoría de Everything

**CRM**
- `src/crm/README.md` describe un CRM comercial con leads, empresas, oportunidades, etapas, historial, tareas, recordatorios, pronósticos, plantillas, campos personalizados, vistas guardadas, etiquetas, adjuntos, importación/exportación y papelera recuperable.
- `src/crm/src/lib/store.js` separa colecciones de empresas, contactos, oportunidades, actividades, tareas, plantillas y adjuntos. Las relaciones se conservan por identificadores. Las oportunidades admiten varios contactos participantes y roles dentro del grupo de decisión.
- El historial de etapa permite calcular antigüedad, velocidad del embudo y conversiones sin guardar informes duplicados. Los motivos de ganancia/pérdida y la fuente del lead enriquecen el análisis.
- `src/crm/src/lib/forecast.js`, `funnel.js` y `recurring.js` calculan probabilidades, valor ponderado, ciclo de venta, MRR/ARR y valor contractual. Son proyecciones comerciales, no asientos ni reconocimiento de ingresos.
- `src/crm/src/lib/attention.js` identifica prospectos sin contacto, oportunidades sin siguiente paso y oportunidades sin decisor identificado.
- `src/crm/src/lib/playbooks.js` permite crear secuencias de seguimientos fechados y vincular plantillas de correo. Su aplicación produce tareas y ofrece deshacer el lote recién creado.
- `src/crm/src/lib/dupes.js` detecta coincidencias normalizadas por correo, nombre, teléfono y dominio; `src/crm/src/ui/merge.js` permite revisar campos y fusionar, reubicando relaciones y conservando el registro absorbido en papelera.
- `src/crm/src/lib/outbox.js` mantiene copias locales en IndexedDB y una cola de escrituras para reintentar la sincronización con Puter. Si otra instancia modifica la misma colección, retiene el conflicto para decisión del usuario. Es una referencia de recuperación y detección de conflictos, pero no convierte el módulo en una aplicación local independiente: el almacenamiento principal sigue siendo Puter y el conflicto se detecta a nivel de colección.
- `src/crm/src/lib/files.js` guarda adjuntos en un directorio propio, limita tamaño y valida rutas para impedir que un archivo importado apunte a ubicaciones ajenas.
- La importación CSV permite mapear columnas, revisar resultados y actualizar registros coincidentes por correo o nombre. El JSON exporta el conjunto del CRM y su importación reemplaza colecciones tras crear una copia de seguridad previa. Estos formatos son propios del CRM.
- La etapa ganada/cerrada no crea por sí misma una factura, un cobro ni un asiento contable. El CRM no constituye un módulo comercial-financiero integrado con Accounting o Invoicing.
- La aplicación está orientada a una escala pequeña de contactos y oportunidades; su almacenamiento por colecciones completas no debe trasladarse a una base de datos empresarial de mayor volumen.

**Contacts**
- `src/contacts/README.md`, `src/contacts/src/model.js` y `src/contacts/src/vcard.js` describen una agenda de contactos más general, con varios correos, teléfonos, direcciones, URL, cumpleaños, etiquetas y campos de contacto; permite importar y exportar vCard 3.0.
- Contacts ofrece una API para otras aplicaciones mediante AppConnection y el Calendar la utiliza para sugerir invitados. Esa comunicación depende del entorno Puter y de permisos explícitos; no equivale a un contrato local reutilizable en Android.
- El modelo de Contacts es una agenda personal, mientras que CRM incorpora empresas, oportunidades, actividades y tareas. No deben fusionarse conceptualmente sin definir roles, propiedad y privacidad de los datos.

**Calendar**
- `src/calendar/README.md` describe agenda, eventos recurrentes, invitados, invitaciones, RSVP, reservas y API entre aplicaciones mediante AppConnection.
- `src/calendar/src/js/data-io.js` importa y exporta eventos mediante iCalendar (.ics) o JSON; la importación es aditiva y asigna identificadores nuevos, con reintento de filas fallidas.
- CRM exporta seguimientos abiertos y fechas de cierre a iCalendar para calendarios externos. Es un intercambio de agenda, no una sincronización bidireccional completa de tareas y oportunidades.
- La conexión de Calendar con Contacts y el acceso a correo dependen de servicios Puter y no prueban una integración directa CRM-ERP.

**Conclusión de la auditoría:** Everything ofrece un CRM comercial bastante completo para seguimiento de oportunidades y relaciones, pero lo mantiene como aplicación separada, con entidades, almacenamiento y reglas propias. ContaMovil ++ debe aprovechar sus patrones funcionales —embudo configurable, historial, tareas, cadencias, participantes, motivos de pérdida, detección de duplicados y previsiones—, pero integrarlos con el núcleo de datos maestros, ventas, facturación, contratos, cobros, documentos y auditoría. No debe trasladar su dependencia de Puter ni confundir previsiones comerciales con resultados financieros.

### 6U.14. Criterios de diseño para ContaMovil ++

1. Una identidad compartida de tercero y contacto será utilizada por CRM y los demás módulos.
2. Prospecto, cliente, contacto, organización, oportunidad, contrato y documento serán conceptos diferenciados.
3. Convertir un prospecto conservará su historial y evitará duplicar entidades.
4. Una oportunidad no será una factura, pedido, contrato ni ingreso contable.
5. Las etapas y transiciones del embudo serán configurables y tendrán historial.
6. La actividad comercial se registrará una sola vez y podrá relacionarse con varios contextos.
7. Las tareas y recordatorios tendrán responsables, fechas, estados y trazabilidad.
8. Las cadencias serán visibles, revisables y reversibles.
9. Los traspasos a Facturación, Contratos y otros módulos reutilizarán entidades e identificadores y serán idempotentes.
10. El CRM consultará documentos y saldos en sus módulos propietarios; no los duplicará como datos editables.
11. Las previsiones y probabilidades se identificarán como estimaciones y nunca alterarán resultados contables.
12. El historial comercial sobrevivirá a cambios de estado, fusiones y bajas según las reglas de conservación.
13. Los duplicados requerirán revisión y las fusiones conservarán referencias y posibilidad de recuperación.
14. La comunicación externa requerirá permisos, consentimiento cuando corresponda y confirmación del usuario.
15. Las funciones de marketing, soporte y automatización avanzada se incorporarán solo tras estudio y aprobación propios.
16. Las funciones esenciales de consulta y registro deberán funcionar sin conexión; cualquier sincronización futura será opcional y resolverá conflictos sin sobrescribir silenciosamente.
17. Los campos, filtros, informes y exportaciones respetarán permisos y privacidad.
18. La interfaz será compacta y priorizará búsqueda, historial, próxima acción y acceso rápido a documentos relacionados.
19. Las pruebas cubrirán conversión de prospectos, cambios de etapa, relaciones múltiples, duplicados, fusiones, seguimientos, operaciones repetidas y discrepancias entre previsiones y resultados reales.

### 6U.15. Decisiones pendientes

- Si CRM formará parte del alcance inicial o de una etapa posterior.
- Qué funciones comerciales mínimas se necesitan desde la primera versión.
- Definición de tercero, contacto, organización, sucursal y grupo empresarial.
- Datos obligatorios y campos fiscales/comerciales por jurisdicción.
- Estados y criterios de conversión de prospectos.
- Etapas, tipos de oportunidad, probabilidades y motivos de cierre.
- Reglas para múltiples contactos y grupos de decisión.
- Relación entre oportunidad, oferta, pedido, contrato y facturación.
- Registro de actividades y canales de comunicación.
- Tareas, agenda, recordatorios, cadencias y responsables.
- Política de privacidad, consentimiento y conservación del historial.
- Detección, revisión y fusión de duplicados.
- Segmentación, campos personalizados y vistas guardadas.
- Indicadores y previsiones que se necesitan realmente.
- Relación con servicio posventa, reclamaciones y soporte.
- Importación/exportación y migración de datos comerciales existentes.
- Integración con correo, calendario, contactos y mensajería, si se justifica.
- Funcionamiento offline, sincronización futura y resolución de conflictos.
- Permisos por organización, cartera de clientes, oportunidad y campo.
- Escala esperada de registros y rendimiento de búsquedas e informes.
- Prioridad, etapas de desarrollo y criterios de aceptación.

## 6V. Diseño integrado de Gestión de Servicios, Atención al Cliente y Posventa

### 6V.1. Propósito y límites funcionales

Esta área organizará la atención de solicitudes de clientes y la prestación de servicios, desde el primer contacto operativo hasta la resolución, entrega, facturación cuando corresponda y seguimiento posterior. Su finalidad será ofrecer continuidad y trazabilidad sin crear una segunda fuente de verdad para clientes, contratos, inventarios, documentos o movimientos financieros.

Se distinguirán, al menos, los siguientes conceptos:
- **Consulta:** pregunta o petición de información que puede resolverse sin intervención técnica.
- **Solicitud de servicio:** petición de una prestación, visita, reparación, instalación, evaluación u otro trabajo.
- **Caso de atención:** expediente que agrupa comunicaciones, análisis, decisiones, tareas y resolución de una necesidad del cliente.
- **Incidencia:** hecho que afecta un producto, servicio, instalación, equipo o compromiso y requiere evaluación o respuesta.
- **Reclamación:** manifestación formal de inconformidad, daño, incumplimiento o desacuerdo.
- **Oferta de servicio:** propuesta económica y de alcance que debe aceptarse antes de ejecutar cuando corresponda.
- **Orden de servicio:** autorización y planificación del trabajo que debe realizarse.
- **Visita e intervención:** actividad ejecutada en un lugar, instalación o entorno del cliente.
- **Parte de trabajo:** registro de tareas, tiempos, materiales, gastos, resultados y evidencias de una intervención.
- **Entrega y conformidad:** constancia del resultado presentado y, cuando proceda, aceptación del cliente.
- **Posventa:** seguimiento posterior, garantía, satisfacción, renovación, asistencia o nueva necesidad.

Un caso de atención no será automáticamente una orden de trabajo, una incidencia de calidad, una orden de mantenimiento ni una factura. Podrá originar o relacionarse con esos registros mediante referencias explícitas.

### 6V.2. Registro único de casos y solicitudes

Cada caso tendrá identificador propio, número legible, fecha de apertura, canal de entrada, tercero y contacto relacionados, asunto, descripción, categoría, prioridad, responsable, equipo asignado, ubicación y estado. Podrá relacionarse con productos, servicios, documentos, contratos, activos, lotes, proyectos, facturas y operaciones existentes.

Los canales podrán incluir atención presencial, teléfono, correo, mensajería, formulario, visita técnica y registro interno. La disponibilidad de cada canal dependerá de las capacidades aprobadas; el sistema no supondrá que dispone de integración automática con servicios externos.

El caso conservará su historial de cambios, comunicaciones, asignaciones, plazos, decisiones, adjuntos y vínculos. Una misma necesidad no deberá registrarse varias veces solo porque pase de atención comercial a soporte técnico o a una intervención. Se permitirán casos relacionados o derivados cuando existan problemas distintos, conservando la referencia al expediente principal.

### 6V.3. Clasificación, asignación y ciclo de atención

Las categorías, subcategorías y motivos podrán configurarse según la actividad de la entidad. La prioridad considerará urgencia, impacto, seguridad, alcance y compromisos contractuales; no dependerá únicamente de la opinión del solicitante.

El flujo podrá contemplar estados como recibido, pendiente de clasificación, asignado, en análisis, esperando al cliente, esperando materiales o tercero, autorizado, programado, en ejecución, resuelto, pendiente de conformidad, cerrado y reabierto. No todos los casos necesitarán todos los estados.

Se registrarán responsable actual, equipo, reasignaciones, motivo de transferencia, fecha de cada transición y próxima acción. Las colas de trabajo mostrarán casos vencidos, sin responsable, bloqueados o próximos a incumplir compromisos. El cierre exigirá una causa o resultado y no borrará el historial.

### 6V.4. Niveles de servicio, plazos y escalamiento

Cuando existan contratos o políticas de atención, podrán definirse niveles de servicio (SLA) con tiempos de primera respuesta, diagnóstico, actualización y resolución, horarios de cobertura, calendarios, prioridades y reglas de pausa.

El cálculo distinguirá tiempo natural y tiempo laborable, zona horaria, feriados, horario de atención y períodos en espera que estén autorizados para detener el reloj. Se conservarán los valores y reglas aplicados al caso, aunque el contrato o la política cambien posteriormente.

Los avisos y escalados podrán activarse por vencimiento próximo, incumplimiento, inactividad, prioridad crítica o falta de asignación. Una alerta no resolverá ni cerrará automáticamente el caso. Las excepciones, pausas, cambios de prioridad y reinicios del plazo requerirán motivo y trazabilidad.

### 6V.5. Diagnóstico, evaluación y autorización

El análisis podrá incluir preguntas, síntomas, pruebas, diagnóstico, causa probable, riesgos, recursos necesarios y recomendación. Se diferenciará lo confirmado de lo estimado o pendiente de verificar.

Antes de ejecutar un trabajo sujeto a aprobación se podrá generar una oferta con alcance, exclusiones, materiales, horas, visitas, impuestos, condiciones, vigencia y precio. La aceptación, rechazo o solicitud de cambios quedará registrada con fecha y evidencia disponible.

La autorización podrá provenir del cliente, responsable interno, contrato, garantía o política aprobada. No se considerará que el silencio equivale a aceptación. Los trabajos adicionales requerirán autorización cuando excedan el alcance, costo o riesgo permitido. La urgencia podrá habilitar excepciones configurables, siempre con justificación y revisión posterior.

### 6V.6. Órdenes de servicio y planificación de visitas

Una solicitud aceptada podrá originar una orden de servicio vinculada al caso, o asociarse a una orden ya existente si corresponde. La orden incluirá alcance aprobado, ubicación, fechas previstas, prioridad, responsables, equipo de trabajo, requisitos, tareas y condiciones de finalización.

La agenda podrá considerar disponibilidad de técnicos, turnos, habilidades, certificaciones, zonas, duración estimada, desplazamiento, herramientas, equipos y materiales. Se distinguirán visita planificada, visita confirmada, visita iniciada, visita completada, reprogramada y fallida.

Las visitas podrán ser presenciales o remotas. Una orden podrá requerir varias visitas y una visita podrá ejecutar varias tareas relacionadas, sin duplicar la identidad de cada intervención. Las cancelaciones, ausencias y reprogramaciones conservarán motivo, autor y efecto sobre plazos y compromisos.

### 6V.7. Ejecución, partes de trabajo y evidencias

Cada intervención podrá registrar:
- Personal participante, funciones y tiempos de trabajo.
- Tareas ejecutadas, resultados, lecturas y observaciones.
- Materiales, repuestos y servicios consumidos.
- Herramientas, equipos y activos utilizados.
- Gastos atribuibles, desplazamientos y viáticos.
- Fotografías, archivos, mediciones, documentos y firmas.
- Incidencias encontradas, recomendaciones y trabajo pendiente.

Los tiempos reales no se confundirán con duración planificada ni con horas facturables. El consumo de materiales deberá proceder del Inventario compartido y producir un único movimiento confirmado. Los gastos y servicios externos se vincularán a sus registros propietarios.

El parte podrá guardarse como borrador, enviarse a revisión, aprobarse y cerrarse. Las correcciones posteriores se realizarán mediante cambios trazables o registros compensatorios, sin sobrescribir silenciosamente una intervención aprobada. La evidencia conservará autoría, fecha y vínculo con la orden, visita y caso.

### 6V.8. Contratos, garantías y modalidades de cobertura

Un servicio podrá estar cubierto por contrato, garantía, mantenimiento contratado, paquete de servicios, cortesía autorizada o modalidad facturable. Se consultarán las condiciones desde Contratos y los datos del producto, activo o documento original, sin crear copias editables de esas condiciones.

La evaluación de cobertura considerará vigencia, tercero beneficiario, producto o activo, alcance, exclusiones, límites, franquicias, cantidades, visitas, horas, materiales, territorio y requisitos de autorización. La cobertura se resolverá para cada prestación y quedará congelada como evidencia de la decisión aplicada.

Se distinguirán servicio cubierto, parcialmente cubierto y no cubierto. La parte no cubierta podrá requerir oferta y aceptación. Una garantía no implicará automáticamente que todo gasto sea gratuito ni que toda reclamación sea válida; la evaluación deberá conservar motivo y evidencia.

### 6V.9. Facturación, cobros y rentabilidad del servicio

La facturación podrá basarse en horas, visita, desplazamiento, materiales, tarifa fija, paquete, hito, contrato o combinación de conceptos. La regla dependerá de la oferta aceptada, contrato, política comercial y configuración fiscal.

El sistema distinguirá importes estimados, autorizados, ejecutados, facturables, facturados, cobrados y pendientes. Los materiales, horas y gastos se podrán revisar antes de generar el documento. La factura será creada y mantenida por Facturación; el caso y la orden conservarán referencias, no una factura paralela.

Los anticipos, pagos parciales, saldos, notas de crédito, reembolsos y cuentas por cobrar utilizarán los módulos financieros propietarios. Los trabajos cubiertos por garantía o contrato podrán tener costo interno aunque no generen factura al cliente. La rentabilidad considerará ingresos reconocidos según las reglas contables y costos reales vinculados, sin tratar previsiones como resultados.

### 6V.10. Reclamaciones, retrabajos y cierre de la atención

Una reclamación podrá originar un caso nuevo o relacionarse con el expediente y servicio original. Se registrarán motivo, producto o prestación afectada, alcance, evidencia, impacto, respuesta, responsable y decisión.

El retrabajo se vinculará a la intervención anterior y distinguirá corrección sin cargo, trabajo adicional autorizado, garantía, error interno o nueva prestación. Si existe una no conformidad, Calidad será responsable de su evaluación y acciones correctivas; Atención al Cliente conservará la comunicación y seguimiento del caso.

El cierre podrá requerir solución documentada, comunicación al cliente, conformidad cuando aplique, pendientes transferidos y clasificación final. La reapertura conservará el cierre anterior y exigirá motivo. Los casos no se eliminarán por haber sido convertidos en órdenes, facturas o reclamaciones.

### 6V.11. Posventa, satisfacción y continuidad de la relación

Después de la entrega podrán programarse comprobaciones de satisfacción, instrucciones de uso, recomendaciones, mantenimiento futuro, renovaciones o seguimiento de incidencias recurrentes.

Se podrán registrar evaluaciones y comentarios del cliente, siempre diferenciando opinión subjetiva, resultado técnico y aceptación formal. Los indicadores de satisfacción no sustituirán la evidencia de calidad ni demostrarán por sí solos que un servicio cumplió sus especificaciones.

Las oportunidades comerciales derivadas de una interacción se remitirán al CRM. Las renovaciones y obligaciones contractuales se gestionarán en Contratos. La posventa podrá detectar necesidades, pero no modificará automáticamente oportunidades, contratos o documentos financieros.

### 6V.12. Integración transversal y propiedad de los datos

- **Datos maestros y CRM:** identidad única de terceros y contactos; historial comercial y actividades en CRM; casos y solicitudes en el área de servicios.
- **Contratos:** cobertura, obligaciones, garantías, niveles de servicio, límites y vigencias.
- **Field Service / órdenes de servicio:** planificación, visitas, asignaciones, ejecución y partes de trabajo, como capacidades del flujo integrado y no como almacenamiento independiente.
- **Mantenimiento:** activos, planes, averías, órdenes de mantenimiento y disponibilidad de bienes mantenibles.
- **Calidad:** inspecciones, ensayos, no conformidades, cuarentenas y acciones correctivas.
- **Inventario y Compras:** disponibilidad, reservas, consumos, devoluciones, repuestos y adquisiciones necesarias.
- **Personal y Nóminas:** identidad del trabajador, turnos, competencias, asistencia, horas y costo laboral.
- **Proyectos y Costos:** imputación de recursos, presupuestos, compromisos y costos por proyecto o centro.
- **Facturación, Cuentas por Cobrar, Caja/Bancos y Contabilidad:** documentos, obligaciones, aplicaciones, cobros y resultados financieros.
- **Gestión documental:** expedientes, fotografías, firmas, informes, ofertas, autorizaciones y evidencias.
- **Informes y Auditoría:** indicadores derivados de fuentes propietarias y trazabilidad de cada cambio.

Cada operación conservará identificador, origen y relaciones. La creación de una orden, reserva de materiales, consumo, factura o cobro deberá ser idempotente y coordinada para evitar duplicaciones. Una falla parcial no podrá dejar al usuario con un caso cerrado y sus efectos económicos u operativos incompletos.

### 6V.13. Hallazgos de la auditoría de Everything

**Field Service**
- `src/field-service/README.md` describe un flujo operativo amplio: solicitudes, evaluaciones, ofertas, trabajos, visitas, facturas, pagos, tiempos, gastos, adjuntos, agenda, equipos y reportes.
- Las solicitudes admiten fechas preferidas y evaluación en sitio; pueden convertirse en oferta o trabajo. Las ofertas contemplan líneas, adicionales, descuentos, impuestos, depósitos, términos y aceptación antes de convertirse en trabajo.
- Los trabajos pueden ser recurrentes, asignarse a equipos y registrar visitas. La facturación puede originarse por trabajo completo o por visita.
- Los pagos se aplican a facturas; las hojas de tiempo, gastos y materiales relacionados permiten estimar rentabilidad. Los clientes reúnen historial de trabajo, visitas, facturación, saldo y archivos.
- El flujo funcional es una referencia directa para el ciclo de servicio, pero su backend, almacenamiento y sincronización dependen de Puter y no constituyen una base local integrada con los demás módulos.

**Help Desk**
- `src/help-desk/README.md` confirma un módulo específico de atención mediante tickets: estados, prioridades, tipos, grupos, responsables, seguidores, campos configurables, respuestas públicas, notas internas, adjuntos, fusiones, relaciones entre problemas e incidentes y un historial de eventos.
- Incluye bandeja compartida, vistas, búsquedas, asignación, colaboración entre agentes, perfiles de clientes y organizaciones, centro de ayuda público, base de conocimiento, formularios de solicitud, macros, automatizaciones, objetivos de servicio (SLA), notificaciones y reportes de primera respuesta, resolución, satisfacción y cumplimiento.
- El modelo distingue el espacio de trabajo de agentes y el portal de solicitantes. La réplica local IndexedDB y el registro de cambios aportan patrones de consulta y colaboración; la arquitectura documentada depende de Puter workers, KV y FS, por lo que no debe trasladarse directamente.
- Help Desk es la referencia más específica para tickets, colas, SLA, autoservicio y conocimiento. No sustituye la ejecución de servicios de campo, órdenes de mantenimiento, calidad ni los documentos financieros.

**CRM**
- `src/crm/README.md` reúne empresas, contactos, oportunidades, actividades, reuniones, llamadas, correos, tareas, seguimientos y previsiones. Es útil para la relación comercial y el historial de contacto.
- No gestiona ejecución técnica ni genera por sí mismo órdenes, facturas o asientos. Sus oportunidades ganadas son estados comerciales, no ingresos confirmados.

**Fleet**
- `src/fleet/README.md` aporta incidencias, asignaciones, inspecciones, recordatorios, órdenes de trabajo, técnicos, proveedores, mano de obra, repuestos, costos e historial de servicio.
- Una inspección fallida puede generar una incidencia; una orden completada actualiza el historial, resuelve incidencias relacionadas y descuenta repuestos. Es un patrón útil para servicios técnicos, pero está especializado en flotas y mantiene inventario propio.

**Property Management**
- `src/property-management/README.md` incorpora solicitudes de residentes, tareas, actualizaciones, órdenes de mantenimiento, inspecciones, proveedores, comunicaciones y facturación de trabajos.
- Reúne comunicación y mantenimiento alrededor de propiedades y unidades, pero no constituye un sistema general de atención multiactividad ni una coordinación transaccional común con otros módulos.

**Contracts**
- `src/contracts/README.md` registra contrapartes, términos, obligaciones, fechas de renovación, avisos, documentos y decisiones sobre renovación. Puede orientar la consulta de cobertura y compromisos contractuales.
- No ejecuta órdenes de servicio ni calcula por sí mismo la prestación real y su rentabilidad.

**Projects y Time Tracking**
- `src/projects/README.md` ofrece tareas, hitos, responsables, comentarios, adjuntos, prioridades, fechas y vistas de planificación.
- `src/time-tracking/README.md` registra tiempos por cliente, proyecto o tarea, tarifas heredadas, horas facturables, presupuestos, gastos y facturación del tiempo.
- Ambos aportan patrones para planificar y medir trabajo, pero no sustituyen un expediente de servicio ni una orden operativa integrada.

**Invoicing, Contacts y Calendar**
- `src/invoicing/README.md` cubre ofertas, facturas, recordatorios, recibos, reembolsos, pagos parciales, saldos y adjuntos; sus documentos deben seguir siendo propiedad de Facturación.
- `src/contacts/README.md` proporciona agenda general y datos de contacto; no debe convertirse en una segunda identidad de clientes y proveedores.
- `src/calendar/README.md` ofrece eventos, recurrencias, recordatorios e invitaciones; es una referencia de agenda, no un sistema de asignación y control de órdenes.
- La auditoría del árbol sí identifica un módulo independiente Help Desk. Sus tickets y SLA deben relacionarse con los casos y solicitudes del flujo integrado, evitando crear dos expedientes paralelos. Field Service seguirá siendo referencia para ejecución de visitas y trabajos; CRM para la relación comercial; Fleet y Property Management para contextos especializados.

**Conclusión:** Everything aporta patrones útiles para solicitudes, ofertas, visitas, órdenes, tiempos, gastos, evidencia, reclamaciones y seguimiento. Sus aplicaciones permanecen separadas y varias dependen de Puter; ContaMovil ++ deberá reunir los procesos bajo identidades, operaciones, documentos y módulos propietarios compartidos, sin copiar esa fragmentación ni su infraestructura.

### 6V.14. Criterios de diseño para ContaMovil ++

1. El caso será el expediente de atención y conservará su historial completo.
2. Solicitud, incidencia, reclamación, oferta, orden, visita, intervención, parte, entrega, factura y cobro serán conceptos diferenciados.
3. Cada entidad tendrá un identificador y módulo propietario; las relaciones no crearán copias editables de los registros originales.
4. El CRM conservará la relación comercial; el área de servicios administrará casos y seguimiento operativo.
5. Contratos determinará condiciones, garantías y SLA; la cobertura aplicada quedará documentada en el caso.
6. Mantenimiento y Calidad conservarán sus propios ciclos técnicos y de control.
7. La orden de servicio no será una orden de mantenimiento salvo que exista relación explícita con un activo mantenible.
8. Los tiempos planificados, reales, laborales y facturables se distinguirán.
9. Los consumos de materiales y gastos producirán efectos únicos y trazables.
10. La autorización del cliente y los cambios de alcance se registrarán antes de ejecutar, salvo excepciones expresamente configuradas.
11. La facturación, los cobros y la contabilidad permanecerán en sus módulos propietarios.
12. La cobertura contractual no ocultará costos internos ni convertirá automáticamente prestaciones en gratuitas.
13. El cierre y la reapertura conservarán versiones, motivos, responsables y evidencias.
14. La comunicación externa respetará permisos, privacidad y consentimiento cuando corresponda.
15. Las operaciones entre módulos serán idempotentes, recuperables y coherentes ante fallos.
16. El flujo básico deberá ser útil sin conexión; la sincronización futura no podrá sobrescribir silenciosamente cambios.
17. La interfaz priorizará bandeja de casos, vencimientos, próxima acción, agenda y acceso al expediente relacionado.
18. Las pruebas cubrirán duplicados, reasignaciones, SLA, aceptación, cambios de alcance, visitas múltiples, consumos, cobertura, facturación parcial, reclamaciones, reaperturas y recuperación.

### 6V.15. Decisiones pendientes

- Si la atención de clientes y la gestión de servicios se incorporarán como un módulo común o como capacidades separadas dentro de un mismo flujo.
- Qué tipos de casos y solicitudes son necesarios en la primera etapa.
- Qué canales de entrada se admitirán y cuáles requerirán integración externa.
- Cómo se distinguirán consultas, incidencias, reclamaciones y solicitudes de servicio.
- Qué categorías, prioridades, colas, equipos y reglas de asignación se necesitan.
- Qué niveles de servicio, calendarios, pausas y escalados serán configurables.
- Qué autorizaciones y límites se aplicarán a ofertas y trabajos adicionales.
- Cómo se planificarán técnicos, visitas, zonas, desplazamientos y disponibilidad.
- Qué formularios, partes, evidencias y firmas serán obligatorios.
- Cómo se definirán tarifas, cobertura, garantías, contratos y modalidades de facturación.
- Qué reglas se utilizarán para materiales, gastos, horas y rentabilidad.
- Cómo se gestionarán reclamaciones, retrabajos, conformidad y reaperturas.
- Qué encuestas e indicadores de satisfacción se necesitan.
- Qué datos personales, adjuntos y comunicaciones estarán sujetos a permisos especiales.
- Qué integración de correo, teléfono, mensajería y calendario se justifica.
- Qué funciones deberán operar completamente offline y cómo se recuperarán conflictos.
- Qué informes, métricas de SLA y análisis de rentabilidad serán prioritarios.
- Qué capacidades pertenecen a la primera versión y cuáles deben reservarse para etapas posteriores.

## 6W. Diseño integrado de Gestión Comercial, Canales de Venta y Distribución

### 6W.1. Propósito y límites

Esta área estudiará cómo una entidad comercializa bienes y servicios a través de distintos canales, atiende segmentos de clientes, recibe pedidos, aplica condiciones comerciales y coordina su entrega. Debe conectar la estrategia comercial con las operaciones reales, sin duplicar CRM, Facturación, Inventario, POS, Logística ni Contabilidad.

Se diferenciarán:
- **Canal de venta:** vía por la que se origina o formaliza una oportunidad o pedido.
- **Segmento comercial:** clasificación de clientes por características y condiciones de atención.
- **Punto de venta o sucursal:** establecimiento o unidad operativa desde la que se atiende o despacha.
- **Representante o agente:** persona que desarrolla y gestiona relaciones y ventas.
- **Distribuidor o revendedor:** tercero que compra o comercializa productos bajo acuerdos propios.
- **Lista de precios y condición comercial:** reglas vigentes para determinar precios, descuentos, límites y términos.
- **Pedido de cliente:** compromiso comercial que expresa artículos, cantidades, precios acordados, entrega y condiciones.
- **Preparación y despacho:** procesos logísticos que hacen posible cumplir un pedido.
- **Venta reconocida y cobro:** efectos documentales y financieros que pertenecen a Facturación y a los módulos contables/financieros.

Un canal no será un almacén, una sucursal no será necesariamente una entidad legal y un pedido no será automáticamente una factura ni una salida de inventario.

### 6W.2. Tipos de canales y modelos comerciales

El modelo deberá poder representar, según la actividad y prioridad que se aprueben:
- Venta directa en establecimiento, mostrador o POS.
- Venta presencial asistida por representante.
- Venta mayorista y distribución a revendedores.
- Venta minorista y atención a consumidores finales.
- Venta institucional o empresarial mediante contratos, ofertas y pedidos.
- Venta telefónica o por mensajería, con captura manual o integración autorizada.
- Pedidos recibidos desde portal propio, comercio electrónico o plataforma externa.
- Venta por agentes, comisionistas, sucursales o puntos autorizados.
- Venta recurrente, suscripciones, contratos de suministro o entregas programadas.
- Venta de servicios, proyectos, trabajos o prestaciones combinadas con productos.

No se asumirá que ContaMovil ++ debe incorporar una tienda en línea, marketplace, pasarela de pago o infraestructura de comercio electrónico. Inicialmente podrá registrar pedidos originados fuera del sistema mediante captura controlada e importación validada.

### 6W.3. Clientes, segmentos y relaciones comerciales

Los segmentos podrán clasificar clientes por tipo, actividad, zona, volumen, canal preferido, condiciones de crédito, frecuencia, potencial y acuerdos vigentes. Se evitará duplicar clientes: la identidad procederá de Datos Maestros y las actividades/oportunidades comerciales del CRM.

Una organización podrá comprar por varias sucursales, centros de costo, unidades de entrega o contactos autorizados. Se distinguirán comprador, pagador, receptor, solicitante y beneficiario cuando no sean la misma persona o entidad.

Las relaciones entre empresa matriz, sucursal, distribuidor, revendedor y cliente final deberán expresarse explícitamente. Las ventas a un distribuidor no se confundirán con las ventas posteriores que este realice a sus propios clientes, salvo que exista un mecanismo documentado de consignación o intermediación.

### 6W.4. Catálogo comercial y disponibilidad para venta

El catálogo comercial utilizará productos y servicios compartidos, con códigos, unidades, variantes, presentaciones, atributos, imágenes y condiciones vigentes. Podrá ofrecer vistas o agrupaciones distintas por canal sin crear productos duplicados.

Se distinguirán:
- Producto comercializable, servicio, kit, paquete y producto configurable.
- Producto activo, temporalmente no disponible, discontinuado o restringido.
- Existencia física, existencia disponible, cantidad reservada, comprometida y en tránsito.
- Producto sustituible, equivalente o sujeto a autorización.
- Artículo con lote, serie, caducidad, trazabilidad o condición de conservación.

La disponibilidad deberá consultarse desde Inventario y Logística. Una consulta o cotización no reservará stock por sí sola; la reserva requerirá una acción explícita y reglas de vencimiento. La disponibilidad nunca se calculará sumando existencias de ubicaciones no autorizadas para el canal o destino.

### 6W.5. Listas de precios y condiciones comerciales

Se estudiará un sistema de listas de precios con vigencia, moneda, segmento, canal, sucursal, cliente, producto, unidad, presentación y cantidad. Las reglas podrán incluir:
- Precio general y precios especiales por cliente o grupo.
- Tarifas mayoristas, minoristas e institucionales.
- Escalas por volumen, cajas, paquetes o unidades.
- Descuentos por línea, conjunto, campaña o volumen acumulado.
- Precios promocionales con fechas, límites y condiciones.
- Precios contractuales, recurrentes o negociados.
- Reglas de redondeo y precisión por unidad y moneda.
- Precios con impuestos incluidos o añadidos según configuración fiscal.

Cada documento u oferta conservará una instantánea de precio, descuento, moneda, impuesto y condición aplicada. Cambiar una lista no reescribirá pedidos, ofertas o facturas emitidos. El precio sugerido no sustituirá el precio autorizado ni permitirá vender por debajo de límites sin permiso.

### 6W.6. Descuentos, promociones y campañas

Las promociones podrán definirse por período, canal, producto, categoría, cliente, cantidad, importe, combinación de artículos o forma de pago, siempre que las reglas sean compatibles con la legislación y política comercial aplicable.

Se distinguirán descuento comercial, bonificación en especie, promoción, cupón, incentivo, crédito de cliente y ajuste posterior. Una bonificación de unidades afectará existencias y costo; no se representará simplemente como descuento monetario si su naturaleza es distinta.

Se evitarán acumulaciones no autorizadas de descuentos, promociones vencidas, aplicaciones duplicadas y cambios retroactivos. Cada beneficio conservará su regla, autorización, base de cálculo y efecto en margen e impuestos. Las campañas de CRM generarán actividad u oportunidad, pero no alterarán automáticamente el precio de una venta sin una regla comercial válida.

### 6W.7. Ofertas, pedidos y confirmación de venta

El flujo podrá distinguir consulta, cotización, oferta, pedido recibido, pedido confirmado, preparación, despacho, entrega, factura y cobro. Los estados serán derivados de eventos y condiciones reales, no simples etiquetas editables.

El pedido conservará:
- Cliente comprador, pagador, destinatario y contactos autorizados.
- Canal, sucursal, representante y referencia externa.
- Líneas, cantidades, unidades, precios, descuentos, impuestos estimados y totales.
- Moneda, dirección y modalidad de entrega.
- Fechas solicitadas y comprometidas.
- Condiciones de pago, crédito y autorizaciones.
- Reservas, sustituciones, entregas parciales y cantidades pendientes.
- Versiones, cambios solicitados y aceptación del cliente.

Un pedido podrá ser parcial, dividirse en entregas, combinar entregas desde varios almacenes o quedar pendiente por disponibilidad. La confirmación comercial no equivaldrá necesariamente al reconocimiento contable ni a la emisión fiscal. La conversión a factura deberá conservar referencias y evitar duplicar líneas, impuestos o ingresos.

### 6W.8. Crédito comercial, límites y condiciones de pago

Las condiciones de crédito se consultarán desde el modelo financiero compartido: límite autorizado, saldo, vencimientos, documentos pendientes, anticipos, garantías y bloqueos. La evaluación considerará operaciones registradas, no únicamente el historial comercial.

Se podrán configurar alertas y bloqueos por límite excedido, deuda vencida, documentación incompleta, riesgo aprobado o excepción. Las excepciones requerirán responsable, motivo, alcance y vigencia.

Los anticipos, pagos parciales, aplicaciones y saldos a favor serán gestionados por Cuentas por Cobrar y Caja/Bancos. El pedido podrá mostrar su situación financiera mediante referencias, pero no mantendrá un saldo paralelo.

### 6W.9. Representantes, territorios y comisiones

Se podrá estudiar la asignación de clientes, zonas, rutas comerciales, cuentas y oportunidades a representantes o equipos. Se conservará el historial de cambios de asignación y la regla vigente para atribuir cada operación.

Las comisiones, incentivos y metas comerciales deberán definir base, porcentaje o importe, período, responsable, reparto entre participantes, condiciones de devengo, anulaciones, devoluciones y topes. Se diferenciarán comisión estimada, ganada, aprobada, pagadera y pagada.

Una comisión no se calculará simplemente sobre el importe facturado si la política depende de cobro, margen, entrega o cumplimiento de objetivos. El pago y su contabilización corresponderán a Nóminas, Cuentas por Pagar u otro proceso propietario según la relación jurídica y política aplicable. La fiscalidad y normativa laboral deberán validarse antes de implementar.

### 6W.10. Distribución, cumplimiento y entrega de pedidos

La distribución deberá coordinar pedidos con Inventario y Logística, que conservarán la propiedad de reservas, movimientos, preparación, bultos, transporte y prueba de entrega.

El sistema comercial consultará:
- Cantidad pedida, reservada, preparada, despachada y entregada.
- Entregas parciales, pendientes, rechazadas y devueltas.
- Almacén de origen, destino y modalidad de despacho.
- Fecha prometida, fecha real y causa de retraso.
- Incidencias de transporte y evidencia de recepción.

La entrega podrá ser en establecimiento, recogida por cliente, reparto propio, transportista externo o entrega directa de proveedor. La transferencia de propiedad y el reconocimiento de ingresos no se inferirán solo de la salida física; dependerán de las reglas comerciales, contractuales y contables aprobadas.

### 6W.11. Devoluciones, cambios y garantías comerciales

Las devoluciones se vincularán al pedido, entrega y documento original. Se distinguirán devolución física, cambio, sustitución, rechazo en entrega, bonificación, nota de crédito y reembolso.

El destino del producto —reintegrable, cuarentena, reparación, reproceso, merma o destrucción— lo determinarán Inventario y Calidad. El ajuste financiero será propiedad de Facturación, Cuentas por Cobrar, Caja/Bancos y Contabilidad según corresponda.

Las garantías comerciales y políticas de devolución tendrán vigencia, condiciones, excepciones y evidencia. No se permitirá que una devolución cree automáticamente existencias vendibles sin inspección cuando la naturaleza del producto exija evaluación.

### 6W.12. Integración transversal y propiedad de los datos

- **Datos maestros:** clientes, organizaciones, contactos, productos, servicios, unidades y direcciones con identidad común.
- **CRM:** prospectos, oportunidades, actividades, campañas y previsiones; no sustituye pedidos ni resultados contables.
- **Help Desk y Servicios:** consultas, casos, reclamaciones y seguimiento posventa.
- **Facturación:** ofertas fiscales, facturas, recibos, notas de crédito y documentos emitidos.
- **Inventario:** catálogo maestro, existencias, lotes, series, costos, reservas y movimientos.
- **Logística:** almacenes, preparación, expedición, transporte, entregas y devoluciones físicas.
- **Compras y Proveedores:** abastecimiento y reposición, sin convertir automáticamente una sugerencia de demanda en orden de compra.
- **Caja y Bancos / Cuentas por Cobrar:** pagos, anticipos, crédito, aplicaciones y saldos.
- **Contabilidad General:** ingresos, descuentos, impuestos, costos y demás efectos conforme a reglas de reconocimiento.
- **Contratos:** precios, compromisos, condiciones de suministro, exclusividad, territorios y niveles de servicio.
- **Personal y Nóminas:** representantes, asignaciones, incentivos y comisiones cuando corresponda.
- **Costos y Presupuestos:** márgenes, rentabilidad por canal, producto, cliente y territorio.
- **Informes y Auditoría:** resultados consolidados, trazabilidad y evidencia de autorizaciones.

Cada canal utilizará el mismo núcleo de pedidos y operaciones. POS, ventas asistidas y pedidos importados no mantendrán inventarios, clientes o cajas paralelos. Las integraciones externas deberán validar identidad, origen, duplicados, precios, impuestos y estado antes de confirmar.

### 6W.13. Hallazgos de la auditoría de Everything

**POS**
- `src/pos/README.md` documenta un punto de venta para comercio minorista: catálogo, búsqueda, códigos de barras, opciones, carrito, descuentos, pagos divididos, ventas suspendidas/reanudables, recibos, devoluciones, fidelización, crédito de tienda, caja, arqueos e informes.
- Incluye una bandeja local para completar ventas offline y sincronizarlas exactamente una vez; conserva snapshots de costo y tasa fiscal en líneas de recibo para que cambios posteriores no reescriban resultados históricos.
- El cliente puede asociarse a una venta, acumular sellos o saldo de recompensas y consultar movimientos de crédito. El inventario opcional del POS y sus datos de clientes/caja son propios, no el modelo compartido de Inventory y Accounting.
- Aporta patrones útiles para caja rápida, pagos mixtos, ventas suspendidas, devoluciones, fidelización y continuidad offline; no cubre por sí solo venta mayorista, distribución, pedidos complejos ni integración financiera transversal.

**Inventory**
- `src/inventory/README.md` ofrece productos, variantes, kits, códigos, precios, costos, proveedores múltiples, listas de abastecimiento, mínimos, demanda, stock por ubicación, lotes y movimientos.
- Sus fuentes por producto conservan códigos, precios, tamaños de empaque y plazos por proveedor. Los pedidos sugeridos se revisan antes de emitir y la recepción actualiza existencias y costos.
- Es referencia para disponibilidad y reposición, pero no constituye un motor completo de canales, precios promocionales, pedidos de cliente, crédito comercial o distribución.

**Invoicing**
- `src/invoicing/README.md` gestiona ofertas, facturas, recurrencia, listas de artículos, clientes, pagos y documentos compartibles. Es referencia para cotización y formalización documental, no para el ciclo completo de pedido, reserva, preparación y entrega.

**CRM**
- `src/crm/README.md` proporciona embudo, etapas, cuentas, contactos, oportunidades, previsiones, seguimiento, metas y modelos de suscripción. Es útil para captar y desarrollar demanda, pero una oportunidad ganada no representa automáticamente un pedido entregado, una factura ni un cobro.

**Field Service**
- `src/field-service/README.md` muestra ofertas, trabajos, visitas, materiales, gastos, facturación por trabajo o visita y seguimiento de pagos. Es referencia para comercialización de servicios, no para distribución general de mercancías.

**Contracts**
- `src/contracts/README.md` conserva contrapartes, términos, monedas, obligaciones, renovaciones y documentos. Puede sustentar acuerdos de suministro, territorios y condiciones negociadas, pero no ejecuta pedidos ni despachos.

**Conclusión:** Everything contiene piezas comerciales útiles, sobre todo POS, Inventory, Invoicing, CRM y Field Service, pero no se identifica en el árbol auditado un sistema unificado de canales, pedidos mayoristas, listas de precios multicanal y distribución. Sus aplicaciones tienen modelos separados y dependencias de Puter. ContaMovil ++ deberá integrar el ciclo comercial mediante un único pedido y operaciones trazables, sin trasladar esas separaciones.

### 6W.14. Criterios de diseño para ContaMovil ++

1. Diferenciar canal, segmento, sucursal, representante, distribuidor, pedido, entrega, factura y cobro.
2. Mantener identidad única de clientes, contactos, productos, servicios y ubicaciones.
3. Reutilizar un modelo de pedido común para POS, ventas asistidas, mayoristas y entradas externas.
4. Conservar snapshots de precios, descuentos, impuestos, moneda y condiciones aplicadas.
5. No tratar cotizaciones, previsiones ni pedidos pendientes como ingresos contables.
6. Controlar disponibilidad y reservas desde Inventario/Logística, con vencimiento y liberación explícitos.
7. Admitir entregas parciales, múltiples orígenes y destinos, sustituciones y pendientes.
8. Separar precio, descuento, bonificación, promoción, crédito y comisión.
9. Aplicar límites de descuento y autorización según rol, canal y política.
10. Consultar el crédito del cliente en una fuente financiera única.
11. Vincular cada factura, pago, devolución y entrega al pedido y líneas de origen.
12. No contabilizar dos veces ventas originadas en POS, pedidos externos o facturación.
13. Calcular margen usando costos y descuentos reales, con datos faltantes identificados.
14. Distinguir comisiones estimadas, devengadas, aprobadas y pagadas.
15. Proteger ventas offline con identificadores persistentes, idempotencia y recuperación.
16. Mantener la trazabilidad de cambios, aprobaciones, descuentos y excepciones.
17. No incorporar tienda en línea, marketplace o pasarela de pago sin evaluación y aprobación independientes.
18. Probar duplicados de pedidos, cambios de precio, reservas concurrentes, entregas parciales, devoluciones, pagos divididos, desconexión y sincronización.

### 6W.15. Decisiones pendientes

- Qué canales se necesitan realmente y cuáles pueden quedar representados como origen del pedido.
- Si POS será una interfaz del núcleo de ventas o una experiencia operativa especializada sobre el mismo modelo.
- Qué diferencias funcionales habrá entre venta minorista, mayorista, institucional y de servicios.
- Cómo se organizarán sucursales, puntos de venta, territorios, agentes y distribuidores.
- Qué listas de precios, monedas, unidades y vigencias serán necesarias.
- Qué reglas de descuento, promoción, bonificación y autorización se permitirán.
- Si se requieren precios específicos por cliente, canal, volumen o contrato.
- Cómo se registrarán pedidos externos, portales, comercio electrónico y marketplaces, si se aprueban.
- Qué estados y reservas aplicarán a pedidos y entregas parciales.
- Qué políticas de crédito y bloqueo se consultarán antes de confirmar pedidos.
- Cómo se calcularán y liquidarán comisiones e incentivos.
- Qué modalidades de entrega, recogida y transporte se priorizarán.
- Qué reglas de sustitución, devolución, garantía y rechazo de mercancía se aplicarán.
- Cómo se determinará el momento de facturación y reconocimiento contable.
- Qué indicadores serán prioritarios: ventas, margen, conversión, cumplimiento, rotación, devoluciones y rentabilidad por canal.
- Qué funciones pertenecen a una primera etapa y cuáles son ampliaciones futuras.

## 6X. Diseño integrado de Empresas, Sucursales, Establecimientos y Unidades de Negocio

**Estado: propuesta de diseño; estructura organizativa, alcance multiempresa y prioridad pendientes de decisión.** La aplicación deberá poder comenzar con una sola empresa y crecer hacia varias sucursales o entidades legales sin duplicar los datos ni confundir dimensiones operativas con entidades contables.

### 6X.1. Conceptos que deben mantenerse separados

- **Grupo empresarial:** conjunto de entidades relacionadas bajo control o dirección común. No constituye automáticamente una sola entidad contable.
- **Entidad legal o empresa:** persona jurídica o unidad económica que mantiene obligaciones legales, fiscales y contables propias.
- **Sucursal o establecimiento:** lugar o unidad organizativa donde opera una entidad. No es una empresa distinta por el solo hecho de tener dirección, personal o caja propios.
- **Unidad de negocio:** dimensión gerencial que agrupa actividades, productos, servicios o mercados para analizar resultados; puede atravesar sucursales y no es por sí misma una entidad legal.
- **Departamento o unidad operativa:** estructura funcional de responsabilidad y ejecución.
- **Centro de costo y centro de beneficio:** dimensiones analíticas para atribuir costos e ingresos y medir resultados; no sustituyen cuentas contables.
- **Almacén y ubicación:** espacios físicos o lógicos donde se controla inventario. Pueden depender de una sucursal, servir a varias o estar centralizados.
- **Punto de venta y caja:** lugar o terminal de atención y unidad de custodia de efectivo; no son equivalentes a sucursal, almacén ni cuenta bancaria.
- **Propiedad y unidad inmobiliaria:** activos o unidades administradas; no deben clasificarse automáticamente como establecimientos de la empresa.

### 6X.2. Escenarios organizativos

- Empresa única con una sede y varias sucursales.
- Empresa con establecimientos comerciales, administrativos, productivos y almacenes centrales.
- Grupo con varias entidades legales, cada una con su contabilidad, impuestos, numeración, períodos y cierres.
- Una sucursal con varias cajas y almacenes; un almacén central que abastece a varias sucursales.
- Unidades de negocio transversales a varias ubicaciones.
- Personal, activos, proyectos, gastos y presupuestos asignados a una o varias dimensiones según vigencia y responsabilidad.
- Operaciones internas entre sucursales de una misma entidad y operaciones entre entidades legales diferentes.

### 6X.3. Identidad legal, fiscal y contable

Cada entidad legal deberá conservar sus datos registrales, fiscales, domicilio, moneda funcional, ejercicio, políticas contables, cuentas, impuestos, series documentales y períodos de cierre aplicables. Los datos comunes de terceros, productos y servicios podrán compartirse con referencias explícitas, sin fusionar las obligaciones legales de cada entidad.

Una sucursal no debe crear por defecto otro plan de cuentas, libro mayor o catálogo duplicado. Podrá tener series documentales, cajas, almacenes, responsables y dimensiones propias, siempre bajo la entidad legal a la que pertenece y conforme a las reglas aplicables.

### 6X.4. Estructura organizativa y vigencia

- Mantener jerarquías configurables de grupo, entidad legal, sucursal, establecimiento, departamento y unidad operativa, sin imponer que todas existan.
- Registrar fechas de vigencia, cierres, cambios de responsable, traslados y reorganizaciones.
- Conservar la dimensión y asignación utilizadas por cada operación histórica; una reorganización posterior no debe reescribir informes ya emitidos.
- Permitir que una operación se atribuya a una entidad y, cuando corresponda, a sucursal, unidad de negocio, centro de costo, centro de beneficio, proyecto y almacén.
- Evitar asignaciones ambiguas: cada documento contable debe tener entidad propietaria y reglas claras para las demás dimensiones.

### 6X.5. Inventario, almacenes y transferencias

- El inventario debe tener una única fuente de verdad por entidad, producto, lote/serie, estado y ubicación.
- Un almacén central puede abastecer varias sucursales; una sucursal puede operar con más de un almacén.
- Una transferencia entre almacenes de la misma entidad es un movimiento interno, con origen, destino, tránsito, recepción y diferencias; no es una venta ni genera ingresos.
- Transferencias entre entidades legales requieren un flujo intercompañía explícito cuando exista cambio de propiedad, con documentos, valoración, impuestos y saldos recíprocos según corresponda.
- Separar ubicación física, propiedad del inventario, custodia, disponibilidad, reserva y entidad propietaria.

### 6X.6. Operaciones intercompañía y consolidación

- Diferenciar traslado interno dentro de una entidad, prestación entre sucursales y compraventa o servicio entre entidades legales.
- Las operaciones intercompañía deberán enlazar documentos de ambas entidades, identificar contraparte relacionada, moneda, precios y fechas, y evitar que una misma operación se contabilice dos veces.
- Mantener saldos recíprocos conciliables y reglas de eliminación al consolidar.
- La consolidación de grupo será una capa de informes, no la mezcla de libros legales: conservar libros individuales y convertirlos a moneda de presentación con tasas, fechas y métodos documentados.
- No asumir que toda organización necesita consolidación ni que la legislación permite el mismo tratamiento en todos los países.

### 6X.7. Caja, bancos, ventas y gastos

- Cada caja física o terminal debe pertenecer a una entidad y tener su ubicación, custodio, moneda, sesión y reglas de cierre.
- Las cuentas bancarias pertenecen a la entidad titular; una sucursal puede operar una cuenta compartida solo con permisos y atribución explícitos.
- Las ventas, facturas, cobros, gastos y pagos deben conservar la entidad legal emisora o responsable y las dimensiones operativas de origen.
- Las series de facturas y documentos deben ser independientes cuando la normativa, entidad o política lo requiera; no deben generarse duplicados por sucursal si existe una serie central autorizada.
- Los fondos recibidos por cuenta de otra entidad deben registrarse como tales y liquidarse mediante una operación identificada, no como ingreso propio.

### 6X.8. Personal, activos, proyectos y presupuestos

- El trabajador tendrá una relación laboral con una entidad empleadora, aunque preste servicios en distintas sucursales o proyectos.
- Las asignaciones de tiempo y costo laboral podrán distribuirse con reglas y vigencias, sin duplicar nóminas ni pagos.
- Los activos tendrán entidad propietaria, ubicación física, custodio y centro responsable; estos datos pueden diferir.
- Presupuestos, metas y resultados podrán definirse por entidad, sucursal, unidad de negocio, centro de costo/beneficio y proyecto.
- Las distribuciones deberán conservar su base, porcentaje, período, versión y aprobación para poder reproducirse.

### 6X.9. Permisos y operación local

- Definir alcance de acceso por entidad, sucursal, almacén, caja, cuenta, departamento y función.
- Distinguir permisos de consulta, captura, aprobación, contabilización, cierre, reapertura y administración.
- Restringir la visibilidad de información financiera, personal y comercial según necesidad.
- El funcionamiento local y sin nube obligatoria debe mantenerse; la sincronización futura no puede ser condición para operar en una instalación de una sola entidad.
- Respaldos, restauraciones y migraciones deben preservar la pertenencia legal y las relaciones organizativas.

### 6X.10. Informes y análisis

Los informes deberán permitir filtrar y comparar por entidad legal, grupo, sucursal, establecimiento, unidad de negocio, departamento, centro de costo, centro de beneficio, almacén, proyecto y período. Deben distinguir resultados legales de análisis gerenciales y evitar sumar monedas diferentes sin conversión documentada. Los totales consolidados deben poder rastrearse hasta los registros de cada entidad.

### 6X.11. Hallazgos de la auditoría de Everything

**Property Management**
- Su modelo organiza propiedades, unidades, propietarios con porcentajes, administradores, arrendatarios, contratos, cuentas bancarias, reservas, mantenimiento y libros financieros por propiedad.
- La aplicación tiene empresa/configuración y equipos de trabajo, pero la propiedad inmobiliaria es el eje del modelo; no representa un catálogo general de entidades legales, sucursales y unidades de negocio.
- Su store mantiene colecciones propias y particiona transacciones por mes. La sincronización local-first utiliza caché y backend Puter; no garantiza por sí misma una arquitectura local autónoma para ContaMovil ++.

**Accounting**
- La configuración de empresa contiene nombre legal, identificación fiscal, dirección, moneda, ejercicio y fecha de cierre. El libro mayor se construye desde transacciones y apuntes.
- No se encontró en el README un modelo general de sucursales, unidades de negocio ni consolidación multiempresa. Su configuración corresponde a una compañía por archivo de datos.
- Los informes se calculan sobre su propio ledger; no consolidan otras aplicaciones.

**Inventory**
- Mantiene existencias por ubicación, cantidades, mínimos y códigos de estantería por ubicación. Los movimientos y transferencias son parte del dominio de inventario.
- Las ubicaciones son depósitos/buckets con códigos simples; no hay jerarquía organizativa o de almacén completa ni un modelo de propiedad multiempresa demostrado.

**POS**
- Tiene nombre y dirección de tienda, productos, ventas, clientes, impuestos, cajones, cierres y movimientos de stock propios.
- La tienda y la caja están ligadas a su aplicación, sin identidad compartida con Inventory o Accounting. No constituye un modelo empresarial multi-sucursal integrado.

**Fleet, Contracts, Projects, Field Service y Expense**
- Fleet permite asignaciones, contactos, ubicaciones, vehículos, proveedores y costos por activo; no define estructura legal multiempresa.
- Contracts mantiene contrapartes, monedas, obligaciones y documentos; no representa jerarquía corporativa.
- Projects y Field Service agrupan tareas, recursos, trabajos, visitas, materiales y gastos por proyecto/servicio, no un libro de dimensiones organizativas común.
- Expense clasifica gastos y reportes en su propio almacenamiento y moneda base; no ofrece atribución consolidada con las otras aplicaciones.

**Conclusión:** los módulos de Everything ofrecen conceptos parciales útiles, pero no un modelo común de empresa, sucursal, unidad de negocio y consolidación. ContaMovil ++ deberá definirlo como capacidad transversal y no copiar los almacenes aislados ni la dependencia de Puter.

### 6X.12. Criterios de diseño para ContaMovil ++

1. Toda operación financiera y contable debe pertenecer a una entidad legal identificable.
2. Una sucursal no equivale a una entidad legal ni necesita libros separados por defecto.
3. Mantener datos maestros compartidos con relaciones y permisos por entidad.
4. Separar sucursal, unidad de negocio, departamento, centro de costo, centro de beneficio, almacén, caja y punto de venta.
5. Conservar vigencia e historial de todas las asignaciones organizativas.
6. No duplicar inventario, clientes, productos, cuentas o asientos para simular sucursales.
7. Las transferencias internas no deben convertirse en ventas ficticias.
8. Las operaciones intercompañía deben generar documentos y saldos recíprocos explícitos.
9. La consolidación no reemplaza los libros legales individuales.
10. Mantener snapshots de entidad y dimensiones aplicables en documentos y operaciones históricas.
11. Aplicar permisos y aprobaciones por alcance organizativo.
12. Hacer que informes y cierres puedan filtrarse y reconciliarse por entidad y dimensión.
13. Probar empresa única, múltiples sucursales, almacén compartido, cajas por sucursal, transferencias internas, operaciones intercompañía, cambios de estructura y consolidación.
14. La configuración multiempresa avanzada no debe penalizar el uso sencillo de una sola empresa.

### 6X.13. Decisiones pendientes

- Si la primera versión admitirá una sola entidad legal o varias.
- Qué niveles organizativos serán configurables desde el inicio.
- Si las sucursales tendrán numeración propia y bajo qué reglas.
- Cómo se asignarán almacenes, cajas, cuentas bancarias y puntos de venta.
- Qué dimensiones serán obligatorias en cada operación y cuáles opcionales.
- Si habrá centros de costo y beneficio en la primera etapa.
- Cómo se gestionarán operaciones entre sucursales y entre entidades legales.
- Si se necesita consolidación financiera y qué normas/tasas aplicarán.
- Cómo se compartirán terceros, productos, servicios y catálogos entre entidades.
- Qué permisos y aprobaciones se limitarán por entidad y establecimiento.
- Qué reglas de moneda, impuestos, cierres y series documentales serán configurables.
- Qué capacidades se reservarán para una futura edición multiempresa.

## 6Y. Diseño integrado de Datos Maestros, Catálogos y Referencias Compartidas

**Estado: propuesta de diseño transversal; catálogo inicial, obligatoriedad y gobierno de datos pendientes.** Los módulos deben consultar y referenciar entidades comunes. Un módulo puede mantener atributos especializados, pero no crear una copia independiente de la identidad compartida.

### 6Y.1. Objetivo y alcance
- Establecer identidades estables para personas, organizaciones, clientes, proveedores, trabajadores, contactos, productos, servicios, unidades, monedas, impuestos, cuentas, ubicaciones y activos.
- Diferenciar datos maestros, documentos transaccionales, saldos derivados, catálogos de referencia y preferencias.
- Definir quién crea, modifica, valida, fusiona, inactiva y consulta cada tipo de dato.
- Mantener identificadores internos estables; códigos comerciales, nombres, teléfonos, correos y documentos legales son atributos y no claves universales.
- Evitar que la integración se base en copiar filas o intercambiar archivos entre módulos.

### 6Y.2. Personas, organizaciones y terceros
- Una identidad común podrá desempeñar varios roles: cliente, proveedor, trabajador, propietario, arrendatario, contacto, representante, contratista o transportista.
- Una persona podrá relacionarse con varias organizaciones y una organización podrá tener múltiples contactos con funciones y vigencias distintas.
- Separar persona natural, persona jurídica, unidad institucional y contacto; conservar nombres legales, comerciales e identificadores fiscales según su naturaleza.
- Los roles comerciales y financieros no implican automáticamente que toda persona sea cliente o proveedor.
- Las relaciones entre empresas vinculadas, sucursales, representantes y grupos de decisión serán explícitas y fechadas.

### 6Y.3. Productos, servicios y catálogo comercial
- Mantener identidad única de producto o servicio con códigos internos, SKU, códigos alternativos, códigos de barras, descripción, categoría, estado y atributos.
- Separar producto genérico, variante, presentación, empaque y unidad de medida.
- Una variante podrá tener SKU, código de barras, costo, precio, lote y existencia propios, vinculados a una familia.
- Kits, paquetes comerciales, fórmulas de producción y listas de materiales no deben confundirse: representan reglas distintas.
- El catálogo de servicios podrá compartirse entre Ventas, CRM, Proyectos y Servicios, sin duplicar tarifas históricas de contratos u órdenes.

### 6Y.4. Unidades de medida y conversiones
- Definir unidades por magnitud y dimensión: masa, volumen, longitud, superficie, tiempo, cantidad, energía y otras necesarias.
- Distinguir unidad base, unidad de compra, almacenamiento, venta y consumo.
- Las conversiones serán explícitas, válidas por producto cuando corresponda y conservarán cantidad y unidad aplicadas en cada documento.
- No convertir magnitudes incompatibles ni asumir que todas las conversiones son exactas.
- Los productos contables por unidad pueden requerir cantidades enteras; los productos medidos admiten decimales con precisión configurable.
- Las conversiones de empaque, peso variable, rendimiento, humedad y producción conservarán la regla utilizada.

### 6Y.5. Catálogos de referencia y clasificación
- Centralizar monedas, países, territorios, idiomas, calendarios, tipos de documento, estados, motivos, formas de pago, bancos, unidades, categorías, métodos de valoración y otros catálogos.
- Permitir catálogos configurables por entidad y jurisdicción cuando no sean universales.
- Separar código técnico estable, etiqueta visible, descripción, orden, vigencia y traducciones.
- No borrar valores usados históricamente: inactivar, sustituir o marcar como obsoletos conservando referencias.
- Evitar listas de texto libre para estados, unidades, impuestos y métodos donde la consistencia afecte cálculos o informes.

### 6Y.6. Precios, costos y atributos históricos
- El dato maestro no debe sobrescribir el precio, costo, descripción, impuesto, unidad o cuenta aplicados a un documento emitido.
- Listas de precios, acuerdos, costos estándar, tarifas y condiciones tendrán moneda, entidad, vigencia, unidad, ámbito y fuente.
- Distinguir costo de adquisición, promedio/FIFO, costo estándar, costo de reposición, precio de venta, precio de lista y tarifa facturable.
- Las modificaciones que afecten transacciones crearán historial o snapshots, no reescribirán documentos cerrados.
- Las reglas fiscales, cuentas por defecto, categorías y conversiones aplicadas deberán reconstruirse a fecha de operación.

### 6Y.7. Calidad, duplicados y fusión
- Detectar posibles duplicados por varios atributos y mostrar coincidencias para revisión; no fusionar automáticamente por nombre parecido.
- Priorizar identificadores oficiales cuando existan y sean confiables; correo, teléfono y código comercial pueden repetirse o cambiar.
- La fusión seleccionará identidad superviviente, trasladará referencias, resolverá conflictos campo a campo, preservará alias y registrará autorización.
- La fusión no cambiará el tercero de documentos históricos ni combinará saldos de entidades distintas sin operación formal.
- Importaciones ofrecerán vista previa, mapeo, detección de duplicados, decisiones por registro y resultado verificable.

### 6Y.8. Propiedad, permisos y ciclo de vida
- Cada entidad maestra tendrá propietario funcional y reglas de acceso; los datos compartidos podrán estar disponibles en varias entidades legales con restricciones.
- Diferenciar activo, inactivo, bloqueado, archivado, fusionado y eliminado de forma recuperable.
- Las bajas no romperán referencias históricas ni impedirán informes antiguos.
- Registrar origen de alta, fecha, usuario, fuente de importación y motivo de cambios críticos.
- Los datos personales y fiscales se limitarán a lo necesario, con acceso según función y conservación.

### 6Y.9. Integración con los módulos
- Contabilidad consulta terceros, cuentas, monedas, impuestos y dimensiones; conserva snapshots y referencias contables.
- Compras, Ventas, Inventario y Producción comparten productos, servicios, unidades, proveedores, clientes, lotes y almacenes, pero mantienen sus documentos y reglas.
- CRM, Help Desk, Servicios y Contratos comparten identidades y relaciones, sin duplicar expedientes financieros.
- Personal, Nóminas, Mantenimiento y Proyectos comparten trabajadores, activos, ubicaciones y centros, con datos privados protegidos.
- Informes utiliza definiciones y catálogos comunes para no sumar categorías con significados distintos.

### 6Y.10. Hallazgos de la auditoría de Everything

**Contacts**
- El modelo separa nombre, alias, empresa, puesto, múltiples correos, teléfonos, direcciones estructuradas, URL, cumpleaños, etiquetas, foto y notas.
- Normaliza direcciones antiguas y entradas; valida correo; detecta duplicados por correo, nombre+teléfono y, en último término, nombre.
- La libreta se almacena como registros individuales en Puter KV; AppConnection permite que otras apps consulten o creen contactos dentro del ecosistema Puter.
- Es referencia para contacto y normalización, no un maestro empresarial de clientes/proveedores ni una identidad compartida local-first.

**Accounting, Inventory, Invoicing y POS**
- Cada aplicación conserva catálogos propios de contactos, artículos, unidades, precios, impuestos y clientes/productos; sus estructuras y reglas no son intercambiables.
- Inventory aporta SKU, variantes, códigos de barras, kits, unidades, costos, proveedores y ubicaciones.
- Accounting separa contactos, artículos, cuentas, impuestos y tasas; congela valores antiguos cuando cambian cuentas o tasas.
- POS mantiene catálogo, impuestos, descuentos y clientes propios, con límites de tamaño en colecciones calientes.
- La separación confirma que ContaMovil ++ necesita contratos de datos comunes, no replicar los catálogos de cada app.

**CRM, Contracts, Fleet, Projects y Property Management**
- CRM distingue personas, empresas, contactos y grupos de decisión; Contracts relaciona contrapartes con acuerdos y obligaciones.
- Fleet añade roles y datos especializados de contactos, como licencias y tarifas laborales.
- Projects maneja miembros y etiquetas locales por proyecto; Property Management distingue propietarios, inquilinos, proveedores y unidades.
- Estas relaciones deben convertirse en roles y extensiones sobre identidades comunes, no en registros duplicados.

**Conclusión:** Everything ofrece modelos parciales y patrones de normalización, deduplicación, etiquetas y relaciones, pero no un registro maestro común y autónomo entre sus aplicaciones. ContaMovil ++ deberá definir una capa transversal con identidad, roles, propiedad, vigencia, permisos e historial.

### 6Y.11. Criterios de diseño para ContaMovil ++
1. Cada entidad compartida tendrá identificador interno estable y una única fuente de verdad.
2. Los roles se asignarán a identidades existentes; no crear contactos paralelos por módulo.
3. Los documentos históricos conservarán snapshots de los datos relevantes.
4. Los códigos externos y alias serán múltiples y podrán tener vigencia.
5. Las unidades y conversiones respetarán magnitudes, precisión y reglas del producto.
6. Los catálogos compartidos permitirán configuración por entidad y jurisdicción cuando proceda.
7. Duplicados y fusiones serán revisables, auditables y reversibles cuando sea posible.
8. Las bajas no borrarán referencias ni datos necesarios para reconstruir operaciones.
9. Los módulos podrán añadir extensiones propias sin apropiarse de atributos de otros dominios.
10. Las importaciones preservarán origen, mapeo, conflictos y resultados.
11. Las pruebas cubrirán referencias cruzadas, fusiones, cambios de código, unidades, precios históricos y permisos.

### 6Y.12. Decisiones pendientes
- Qué entidades maestras serán obligatorias desde la primera versión.
- Si cliente y proveedor serán roles de una entidad común o perfiles con extensiones específicas.
- Qué identificadores oficiales se admitirán por jurisdicción.
- Cómo se resolverán duplicados y quién autoriza fusiones.
- Qué unidades y conversiones serán configurables por producto.
- Qué catálogos serán globales, por entidad o por usuario.
- Cómo se versionarán precios, costos, tasas, impuestos y atributos.
- Qué atributos personales se almacenarán y durante cuánto tiempo.
- Qué extensiones podrán definir los módulos sin duplicar la identidad.
- Qué herramientas de importación y limpieza se incluirán inicialmente.

## 7. Requisitos de importes y cálculos

- **Definido:** no imponer dos decimales como escala global para todos los valores.
- **Definido:** utilizar aritmética decimal exacta para importes y cantidades; la base inicial contempla `BigDecimal` mediante `DecimalAmount`.
- **Definido:** admitir hasta cinco decimales donde la naturaleza del dato lo requiera, por ejemplo precios o cantidades.
- **Pendiente de análisis:** establecer escalas, precisión y reglas de redondeo por tipo de dato y operación: cantidades, precios, importes, tasas, impuestos, costos y totales.
- **Pendiente de análisis:** documentar el tratamiento de monedas, conversiones y diferencias por redondeo.

No se debe copiar sin adaptación el modelo de Everything que almacena todo el dinero en centavos enteros y presupone dos decimales.

## 7A. Diseño integrado de Selección, Contratación e Incorporación de Personal

**Estado: propuesta de ampliación del ciclo de Personal; alcance y relación con el expediente laboral pendientes.** La selección precede a la relación laboral y no debe mezclarse con asistencia, nómina ni pagos.

### 7A.1. Alcance
- Registrar necesidades de personal, vacantes, puestos, departamentos, ubicación, modalidad, jornada, requisitos, rango de remuneración y aprobación de la plaza.
- Gestionar candidatos, fuentes de captación, solicitudes, documentos, evaluaciones, entrevistas, referencias y decisiones.
- Diferenciar candidato, postulante, empleado, contratista, proveedor y persona de contacto.
- Convertir una oferta aceptada en proceso de incorporación, no en nómina ni pago automático.
- Conservar candidatos rechazados o retirados según política de retención, privacidad y eliminación.

### 7A.2. Flujo de selección
- Estados configurables desde solicitud hasta publicación, recepción, preselección, entrevistas, evaluación, oferta, aceptación, rechazo, retiro y cierre.
- Historial de cambios de etapa, responsables, motivos y comunicaciones.
- Entrevistas con participantes, horarios, zona horaria, modalidad, notas y formularios de evaluación.
- Scorecards estructurados con criterios y escalas comparables; comentarios subjetivos separados de evaluaciones verificables.
- Evitar decisiones automáticas basadas únicamente en puntuaciones o datos sensibles.
- Advertencias de conflictos de agenda sin bloquear injustificadamente reservas.

### 7A.3. Oferta y contratación
- Oferta versionada con puesto, remuneración, moneda, beneficios, jornada, ubicación, fecha prevista de inicio, expiración y condiciones.
- Estados explícitos: borrador, aprobada, enviada, aceptada, rechazada, retirada, vencida y sustituida.
- Firma y aceptación conservadas como evidencia, con versión exacta del documento y del consentimiento.
- La aceptación inicia un expediente de incorporación; el alta laboral efectiva requiere validaciones y fecha de inicio.
- Las condiciones aceptadas se transfieren al expediente laboral como snapshot y no se cambian retroactivamente.

### 7A.4. Incorporación y salida
- Plantillas de incorporación por puesto, departamento o entidad, con tareas responsables y vencimientos relativos a la fecha de ingreso.
- Documentos, formación inicial, entrega de equipos, accesos, permisos y confirmaciones.
- Checklist de salida: devolución de activos, revocación de accesos, cierre de anticipos, documentación y obligaciones pendientes.
- La incorporación no sustituye la administración del personal activo ni el cálculo de nómina.

### 7A.5. Privacidad, permisos y métricas
- Restringir datos de candidatos, evaluaciones, salarios y documentos a usuarios autorizados.
- Registrar acceso, cambios, exportaciones, decisiones y motivos.
- Definir retención de expedientes no contratados y derecho de rectificación o eliminación conforme a la jurisdicción.
- Medir tiempo de cobertura, conversión por etapa, fuentes, vacantes abiertas y aceptación de ofertas sin convertir pronósticos en gastos o compromisos contables.

### 7A.6. Hallazgos de Everything
- Hiring mantiene puestos, candidatos, etapas, fuentes, entrevistas, paneles, scorecards, ofertas y onboarding con plantillas y tareas relativas al inicio.
- Las entrevistas contemplan zonas horarias, múltiples horarios propuestos, alertas de doble reserva y exportación iCalendar.
- La oferta usa una máquina de estados validada; la firma registrada puede activar el plan de incorporación.
- Sus colecciones de trabajos, candidatos, entrevistas, evaluaciones, ofertas y onboarding viven en el backend Puter del usuario, con respaldos propios; no están integradas con Personal/Nóminas ni con los datos maestros de ContaMovil ++.
- El proceso ofrece patrones reutilizables, pero debe adaptarse a normas laborales locales y a los permisos definidos para el expediente personal.

### 7A.7. Criterios y decisiones pendientes
- La selección será una capacidad del módulo Personal o un módulo separado según volumen y necesidad.
- Vacantes aprobadas, candidatos, entrevistas, ofertas y expediente laboral conservarán identidades y estados distintos.
- No crear empleado activo ni obligación salarial antes de la fecha y validación correspondientes.
- Definir quién autoriza plazas, ofertas, remuneraciones y contrataciones.
- Determinar campos, documentos, evaluaciones, retención, permisos, integraciones y alcance inicial.

## 7B. Diseño de Gobierno Corporativo, Participaciones y Capital Empresarial

**Estado: capacidad especializada futura; no se propone como parte obligatoria del núcleo contable.** La propiedad de una empresa, sus participaciones y sus instrumentos de capital son distintos de las cuentas contables y de los saldos de terceros.

### 7B.1. Alcance conceptual
- Registrar socios, accionistas, titulares, clases de participación, aportaciones, porcentajes, derechos, restricciones y fechas de vigencia cuando la forma jurídica lo requiera.
- Diferenciar capital autorizado, suscrito, emitido, pagado, pendiente de desembolso, reservas, primas y patrimonio contable.
- Mantener libro histórico de emisiones, transferencias, cancelaciones, recompras, ampliaciones, reducciones y cambios de titular.
- Distinguir titular legal, beneficiario efectivo, representante y custodio cuando la normativa lo requiera.
- Asociar documentos de constitución, acuerdos, certificados, actas, valoraciones y aprobaciones.

### 7B.2. Instrumentos y eventos
- Si se aprueba un alcance avanzado, estudiar participaciones ordinarias/preferentes, opciones, incentivos, warrants, convertibles y acuerdos de inversión.
- Conservar condiciones, derechos, vencimientos, calendarios de adquisición, restricciones y eventos de conversión.
- Simular escenarios de financiación, dilución y salida sin confundir proyecciones con asientos o movimientos reales.
- El cierre de una operación societaria deberá validar límites, autorizaciones, documentos y efectos sobre el registro de titularidad.

### 7B.3. Relación con contabilidad y estructura empresarial
- La contabilidad registrará los efectos económicos y patrimoniales que correspondan según el marco aplicable; el registro societario conservará titularidad y derechos.
- Las participaciones en subsidiarias, asociadas o negocios conjuntos requieren clasificación contable y fiscal separada.
- La consolidación financiera no se calcula a partir de porcentajes de propiedad de forma simplista: deben considerarse control, influencia, acuerdos y normas aplicables.
- No equiparar participación accionarial, porcentaje de propiedad de un inmueble, saldo de capital ni porcentaje de distribución de utilidades.
- La valoración de participaciones y empresas puede requerir peritos y criterios externos; la aplicación no debe presentarse como tasador certificado.

### 7B.4. Hallazgos de Everything
- CapTable administra titulares, clases, certificados, opciones, RSU, warrants, SAFEs, notas convertibles, vesting, planes de incentivos, rondas, escenarios de dilución, cascadas de salida e historial atribuido a actores.
- Conserva fechas efectivas y de registro, snapshots históricos, operaciones durables recuperables y exportación; permite cerrar una ronda con múltiples registros relacionados en un único compromiso de escritura.
- Registra valoraciones externas (por ejemplo, 409A en el contexto estadounidense), pero no calcula por sí mismo la valoración.
- Sus reglas incluyen referencias específicas de legislación estadounidense (ISO/NSO, 83(b), Rule 701, ASC 718, formularios fiscales); no deben copiarse como reglas universales.
- CapTable es una aplicación independiente sobre Puter, no un subregistro integrado con Accounting ni un modelo general de consolidación empresarial.

### 7B.5. Criterios y decisiones pendientes
- Determinar si ContaMovil ++ atenderá sociedades con participaciones simples o si este ámbito quedará fuera del producto general.
- Identificar jurisdicciones y formas jurídicas que se desean soportar.
- Separar libro societario, patrimonio contable, titularidad de activos y consolidación.
- Definir permisos, evidencia, auditoría, fechas efectivas, importación y respaldo.
- Mantener escenarios y proyecciones claramente separados de operaciones aprobadas.

## 7C. Gestión Legal Especializada y Expedientes de Asuntos

**Estado: referencia sectorial; no se propone como módulo general de primera línea.** Las funciones de asesoría jurídica, litigios y administración de despachos solo deben incorporarse si existe una necesidad empresarial concreta.

### 7C.1. Capacidades observadas
- Expedientes o asuntos numerados con cliente, responsables, equipo, área de práctica, etapa, estado, fechas y contactos relacionados.
- Control de conflictos de interés entre clientes y partes vinculadas.
- Registro de tiempo, gastos, tarifas, presupuestos y facturación por hora, tarifa fija o contingencia.
- Cuentas fiduciarias o fondos de terceros con movimientos, saldos por asunto y conciliación específica.
- Agenda de audiencias y plazos, tareas, comunicaciones, documentos, plantillas y reportes de productividad.

### 7C.2. Límites y riesgos
- Los fondos de clientes o fiduciarios no son caja empresarial disponible ni deben mezclarse con tesorería ordinaria.
- Los asuntos legales requieren confidencialidad, segregación de acceso, retención y controles específicos.
- Tarifas facturables y tiempos profesionales no son nómina ni costo laboral necesariamente.
- Conflictos de interés, privilegio profesional y conservación documental dependen de normas y jurisdicción.
- No trasladar automáticamente el modelo de despacho a contratos, reclamaciones, casos de soporte o proyectos generales.

### 7C.3. Hallazgos de Everything
- Legal reúne asuntos, contactos y partes relacionadas, control de conflictos, actividades, calendario, tiempo, gastos, facturación, cuentas fiduciarias, tareas, documentos, comunicaciones y reportes.
- Incluye flujos de aprobación y roles de firma, pero se declara en etapa alpha para uso real de asuntos, fondos fiduciarios y facturación.
- Su modelo y backend son propios y dependen de Puter; no es un ERP general ni debe copiarse como módulo transversal.

### 7C.4. Criterios y decisiones pendientes
- Priorizar contratos, obligaciones, reclamaciones, evidencias y aprobaciones empresariales ya cubiertos por otros dominios.
- Evaluar un paquete legal sectorial solo si se define público objetivo y marco regulatorio.
- Si se incorpora, aislar fondos de terceros, expedientes confidenciales y permisos especializados.

## 7D. Diseño integrado de Comunicación Interna, Agenda y Colaboración

**Estado: capacidades de apoyo propuestas; alcance y prioridad pendientes.** La comunicación y la coordinación deben acompañar las operaciones empresariales, pero no convertirse en una segunda fuente de verdad para tareas, documentos, contratos o movimientos económicos.

### 7D.1. Comunicación interna
- Mensajería entre usuarios, equipos, departamentos, sucursales y proyectos.
- Conversaciones directas, canales públicos o privados, hilos, menciones, reacciones y archivos adjuntos.
- Avisos oficiales y anuncios restringidos a usuarios autorizados.
- Borradores, mensajes programados, historial y búsqueda, con estados de entrega cuando sean verificables.
- Vincular conversaciones con registros de negocio mediante referencias, sin duplicar el documento o expediente original.
- Diferenciar mensajes internos, comunicaciones con clientes, notificaciones automáticas y correos externos.

### 7D.2. Agenda y calendario compartido
- Eventos, reuniones, visitas, turnos, plazos, vencimientos, inspecciones, mantenimientos y fechas de entrega.
- Vistas diaria, semanal, mensual y agenda; eventos de día completo, recurrencia, excepciones y recordatorios.
- Invitados, responsables, ubicación, enlaces de reunión, disponibilidad y zonas horarias.
- La agenda debe consultar eventos generados por los módulos propietarios; no duplicar contratos, órdenes, turnos ni vencimientos como registros independientes.
- Importación y exportación iCalendar/ICS con identificadores estables, actualización y cancelación de eventos.
- Distinguir evento planificado, evento confirmado, asistencia real y resultado de una actividad.

### 7D.3. Tareas y flujos de trabajo
- Tareas con responsable, participantes, fecha de inicio y vencimiento, prioridad, estado, dependencias, checklist, comentarios y evidencias.
- Listas y plantillas por proceso, proyecto, departamento o tipo de operación.
- Repeticiones, recordatorios, agenda personal y vistas transversales.
- Asignación de tareas desde casos, contratos, proyectos, mantenimiento, calidad, cierres y onboarding.
- Las tareas son compromisos de trabajo, no reemplazan la entidad de negocio que las origina.
- El cierre de una tarea no debe cerrar automáticamente una obligación, factura, orden o caso sin validar su condición de negocio.

### 7D.4. Reuniones y reservas
- Crear reuniones, proponer franjas, registrar asistentes, agenda, acuerdos y tareas derivadas.
- Reservar recursos compartidos (salas, equipos, vehículos) con disponibilidad y reglas de conflicto.
- Enlaces de videoconferencia como integración opcional; no exigir servicios externos para el funcionamiento principal.
- Registrar actas y decisiones con acceso, fecha, versión y relación con el proyecto o expediente.
- Evitar que una invitación enviada se considere aceptación o asistencia confirmada.

### 7D.5. Notificaciones y preferencias
- Notificaciones dentro de la aplicación para vencimientos, aprobaciones, excepciones, errores de sincronización y actividades asignadas.
- Configurar canales, prioridad, frecuencia, horarios silenciosos y destinatarios.
- Agrupar avisos repetidos, permitir marcarlos atendidos y enlazarlos al registro de origen.
- Mantener una bandeja de pendientes y alertas sin convertirla en sustituto de los estados reales.
- En modo local, las notificaciones deberán funcionar con las capacidades del dispositivo y sin dependencia obligatoria de push remoto.

### 7D.6. Hallazgos de Everything

**Calendar**
- Ofrece vistas mes/semana/día/lista, recurrencias complejas, excepciones por ocurrencia, recordatorios, festivos, zonas horarias, invitaciones con RSVP, enlaces de reserva y reuniones.
- Importa/exporta ICS y JSON y ofrece AppConnection para otras aplicaciones, pero sus datos pertenecen a su propio calendario Puter.

**Tasks**
- Gestiona listas, prioridades, subtareas, etiquetas, recurrencias, recordatorios, tareas compartidas, colaboración y feed ICS.
- Tiene operaciones offline con espejo local y cola de escritura, además de archivo mensual de completados.
- Las listas compartidas dependen de capacidades de intercambio KV/archivos y servicios de Puter; no son un flujo empresarial multi-módulo.

**Projects**
- Incluye tableros, tareas, hitos, cronología, vistas, dependencias limitadas, plantillas, comentarios, adjuntos, recordatorios, importación y exportación.
- Sus miembros y etiquetas son propios de cada proyecto; no hay una estructura de personal/roles empresariales compartida.

**Teamchat**
- Ofrece espacios, canales públicos/privados, mensajes directos, hilos, menciones, adjuntos, roles, invitados y permisos por canal.
- El control de acceso se aplica en un worker del propietario y la colaboración depende del backend Puter; no equivale a una bitácora transaccional ni a un expediente documental.

**Meetings**
- Proporciona salas de video, enlaces persistentes, participantes invitados, chat, compartir pantalla, audio/video y reuniones grupales.
- Depende de WebRTC, señalización, relays y servicios de Puter; no es necesario reproducirlo dentro del núcleo contable. Un enlace de reunión puede ser una integración opcional.

**Email**
- Es un cliente de correo para buzones Puter; recibe mensajes desde extensiones específicas y envía mediante otra extensión.
- Sirve como referencia de comunicación, pero no es un motor de correo universal ni una integración local autónoma. La aplicación deberá poder abrir el cliente de correo del dispositivo o preparar mensajes sin depender de ese servicio.

**Conclusión:** Everything dispone de herramientas maduras de agenda, tareas, colaboración y comunicación, pero están separadas y dependen de Puter. ContaMovil ++ debe priorizar agenda, tareas y notificaciones vinculadas a operaciones propias; mensajería y videoconferencia completas pueden ser opcionales o futuras.

### 7D.7. Criterios y decisiones pendientes
- Mantener un registro propietario para cada tarea, evento y obligación de negocio.
- Permitir que varios módulos publiquen eventos en una agenda común mediante referencias.
- Definir qué tareas son personales, compartidas o generadas por procesos.
- Resolver recurrencias, zonas horarias, conflictos y recordatorios en modo offline.
- Establecer permisos de canales, mensajes, actas y archivos.
- Decidir si mensajería interna se incluye o se deja para una ampliación.
- No implementar videoconferencia propia en la primera etapa sin necesidad demostrada.
- Definir exportación ICS, notificaciones locales, sincronización y retención.

## 7E. Diseño integrado de Creación Documental, Formularios y Firma Electrónica

**Estado: capacidades transversales propuestas; formatos, validez jurídica y alcance pendientes.** La gestión documental del apartado 6Q trata el expediente y el archivo; esta sección aborda la creación, cumplimentación, revisión y firma de documentos.

### 7E.1. Creación y plantillas
- Plantillas para facturas, ofertas, contratos, órdenes, informes, certificados, cartas, actas, recibos y formularios.
- Campos dinámicos procedentes de registros autorizados, con vista previa antes de generar.
- Versiones de plantillas y registro de qué versión produjo cada documento.
- Exportación a PDF y formatos editables cuando corresponda; preservar texto seleccionable, tablas, imágenes, encabezados, pies, numeración y metadatos.
- Evitar que un documento generado se convierta en la fuente de verdad del dato financiero u operativo que representa.
- Compatibilidad gradual con formatos externos; no prometer edición perfecta de todos los DOCX/PDF.

### 7E.2. Formularios operativos
- Formularios configurables para inspecciones, recepción, calidad, mantenimiento, solicitudes, encuestas, autorizaciones y captura de datos.
- Tipos de campo, obligatoriedad, validación, rangos, opciones, lógica condicional, adjuntos y firma de responsable.
- Versionar el formulario y conservar la versión aplicada a cada respuesta.
- Formularios offline, borradores, validación al confirmar y recuperación de datos.
- Distinguir formulario, respuesta, inspección formal, evidencia y aprobación.

### 7E.3. Firma electrónica y consentimiento
- Flujo de preparación, asignación de firmantes, orden, campos, envío, acceso, revisión, firma, rechazo, vencimiento, revocación y finalización.
- Registrar identidad declarada, método de autenticación, consentimiento, versión de divulgación, fecha, evidencia técnica y documento exacto firmado, según marco jurídico.
- Los enlaces de firma deberán ser difíciles de adivinar, revocables y protegidos por expiración y, cuando proceda, código de acceso.
- Una firma dibujada o escrita no equivale automáticamente a una firma electrónica cualificada ni garantiza validez legal en toda jurisdicción.
- Conservar original, copia final, certificado de evidencias y huellas de integridad; una modificación posterior deberá crear una nueva versión o flujo.
- El envío externo y la firma de terceros requieren confirmación y trazabilidad.

### 7E.4. Revisión y control de cambios
- Comentarios, revisión, aceptación/rechazo de cambios, comparación de versiones y estados de aprobación.
- Diferenciar borrador, documento aprobado, emitido, firmado, sustituido, anulado y archivado.
- El control de cambios de texto no sustituye la auditoría de operaciones contables.
- La generación masiva debe validar datos y registrar errores por documento.

### 7E.5. Hallazgos de Everything

**Documents**
- Es un editor de documentos con canvas, DOCX, estilos, tablas, imágenes, comentarios, control de cambios, referencias, encabezados y pies, búsqueda/reemplazo, importación y exportación.
- El README describe un subconjunto de compatibilidad: documentos con estructuras no soportadas pueden abrirse solo en lectura y descargarse sin alteración.
- La rama auditada prohíbe introducir código y dependencias AGPL; el motor es un prototipo de editor y no debe copiarse sin revisión de licencia y compatibilidad.
- No sustituye un sistema de expedientes ni la generación controlada de documentos comerciales.

**Signatures**
- Prepara PDF, combina archivos e imágenes, coloca campos y firmantes, ordena firmas, envía enlaces, admite códigos de acceso, expiración, recordatorios, revocación y reemisión.
- Conserva consentimiento, disclosure, evidencia de sesión, estados, actividad y PDF final con certificado.
- Depende de workers desplegados en cuentas Puter y de un worker de correo; los enlaces son capacidades externas.
- Sus controles son patrones útiles, pero no certifican por sí solos cumplimiento jurídico en todas las jurisdicciones.

**Survey**
- Crea formularios con distintos tipos de pregunta, lógica condicional, validaciones, páginas, publicación, enlaces diferenciados, QR, respuestas y análisis.
- Un worker recolector recibe respuestas de participantes sin cuenta, con límites y validación del lado servidor.
- Es referencia para formularios y encuestas, no para sustituir inspecciones, auditorías o controles de calidad con reglas de negocio.

**Notes y Wiki**
- Ofrecen notas, páginas, bloques, bases de datos sencillas, comentarios, historial, búsqueda, enlaces y colaboración.
- Son herramientas de conocimiento y edición, no un archivo empresarial con retención legal ni un motor de registros financieros.
- Wiki incorpora colaboración y sincronización Yjs en su backend; Notes ofrece versiones y secciones protegidas, pero ambas dependen de almacenamiento propio de Puter.

### 7E.6. Criterios y decisiones pendientes
- Priorizar generación de PDF a partir de plantillas controladas y formularios operativos.
- Separar documentos originales, versiones generadas, firmas y evidencias.
- Definir formatos editables que realmente se soportarán y sus límites.
- Evaluar firma electrónica según jurisdicción, consentimiento, identificación y requisitos de conservación.
- Definir si se necesita un editor completo o basta con generar y previsualizar documentos.
- Determinar si encuestas genéricas serán necesarias o si los formularios de cada módulo cubren el alcance.
- Revisar licencias de motores y dependencias antes de cualquier reutilización.

## 7F. Evaluación de Módulos Sectoriales y Capacidades Especializadas

**Estado: cartera de investigación futura; ninguna de estas verticales queda aprobada por esta sección.** La auditoría del repositorio debe distinguir las capacidades empresariales reutilizables de aplicaciones destinadas a sectores concretos o a creación de contenido.

### 7F.1. Agricultura y agroindustria
- No se identificó en el árbol de aplicaciones auditado un módulo agrícola integral.
- Para una futura vertical agropecuaria se deberán estudiar parcelas, fincas, lotes de cultivo, ciclos, variedades, semillas, labores, insumos, riego, fertilización, sanidad vegetal, clima, cosecha, rendimiento, costos por cultivo, trazabilidad, almacenamiento y comercialización.
- La actividad pecuaria requeriría animales o lotes, reproducción, alimentación, tratamientos, movimientos, producción, mortalidad, trazabilidad y costos.
- La producción agrícola debe integrarse con Inventario, Compras, Personal, Maquinaria/Mantenimiento, Calidad, Producción, Costos, Logística, Ventas y Contabilidad.
- Diferenciar activo biológico, inventario cosechado, cultivo en desarrollo, gasto de campaña y activo fijo; el tratamiento contable dependerá del marco y jurisdicción.
- No asumir que una finca, parcela, lote de cultivo, almacén y sucursal son la misma entidad organizativa.
- El diseño debe contemplar unidades agrarias, conversiones, mediciones, rendimientos, mermas, campañas y trabajo offline en campo.

### 7F.2. Otros sectores observados
- **Childcare:** gestión de centros, niños, tutores, inscripciones, asistencia, grupos, personal, pagos y comunicaciones; es una vertical con datos personales especialmente protegidos, no un módulo genérico de ERP.
- **Building Design, CAD, 3D, Parametric y Circuits:** herramientas de diseño, modelado o ingeniería. Pueden producir archivos vinculables a proyectos y activos, pero no son funciones del núcleo empresarial.
- **Spreadsheet:** hoja de cálculo con capacidades de edición y fórmulas. Su licencia AGPL-3.0-only exige especial cautela; no se reutilizará código sin evaluación legal. La interoperabilidad con XLSX/CSV puede estudiarse de forma independiente.
- **Presentation, PDF, Notes, Wiki y Whiteboard:** herramientas de productividad y contenido que pueden aportar patrones de exportación o documentación, pero no justifican duplicar editores completos dentro del ERP.
- **Audio Studio, Music Studio, Photo Studio, Video Studio y Vector Studio:** herramientas creativas ajenas al ciclo económico principal.
- **Backgammon, Checkers, Chess, Solitaire y Sudoku:** juegos sin pertinencia funcional para ContaMovil ++.

### 7F.3. Criterios de selección
1. Priorizar capacidades que resuelvan operaciones económicas reales y compartidas.
2. Incorporar una vertical solo si existe un público y flujo de trabajo definidos.
3. No convertir cada aplicación de Everything en un módulo.
4. Mantener el núcleo común y permitir extensiones especializadas.
5. Evaluar licencias, dependencias, tamaño, rendimiento y funcionamiento offline.
6. Separar datos sensibles de cada sector y aplicar controles de acceso específicos.
7. Documentar los módulos descartados y la razón, para evitar reabrir continuamente el mismo análisis.

## 7G. Diseño de Automatización Empresarial, Reglas y Flujos Configurables

**Estado: capacidad transversal propuesta; alcance, editor y permisos pendientes.** Las automatizaciones deben reducir tareas repetitivas sin ocultar decisiones ni producir efectos contables u operativos no autorizados.

### 7G.1. Alcance
- Automatizar recordatorios, vencimientos, creación de tareas, avisos, recurrencias, validaciones y propuestas de acción.
- Permitir reglas por evento, condición, período, entidad, responsable y estado.
- Separar automatización informativa, asignación de trabajo, aprobación y ejecución de operaciones económicas.
- Las acciones con efectos financieros, inventario, nómina, impuestos o documentos legales requerirán reglas explícitas, validación y autorización.
- No incorporar un motor de automatización genérico complejo antes de demostrar necesidades repetidas entre módulos.

### 7G.2. Reglas y disparadores
- Eventos de negocio: documento creado/aprobado, saldo vencido, existencia bajo mínimo, orden recibida, inspección fallida, contrato próximo a vencer, tarea vencida, cierre pendiente.
- Condiciones combinables y tipadas, con límites para evitar expresiones inseguras.
- Acciones posibles: notificar, asignar tarea, solicitar aprobación, cambiar estado permitido, generar borrador o ejecutar una acción de dominio validada.
- Diferenciar evento ocurrido, condición cumplida, regla evaluada, acción propuesta, acción aprobada y acción ejecutada.
- Prevenir ciclos entre reglas y duplicaciones por reintentos o sincronización.

### 7G.3. Recurrencias y programación
- Plantillas de operaciones periódicas, recordatorios, cargos recurrentes, tareas, inspecciones, mantenimiento y obligaciones.
- Calendarios, frecuencia, fecha de inicio/fin, zona horaria, regla de vencimiento y política de recuperación tras interrupciones.
- Identificador idempotente por ocurrencia y origen; no generar dos veces el mismo período.
- Distinguir una plantilla de una operación ya materializada; cambios en la plantilla no reescriben ocurrencias cerradas.
- Permitir pausa, cancelación, reanudación y vista previa de próximas ejecuciones.

### 7G.4. Aprobaciones y segregación
- Flujos de uno o varios niveles, responsables, suplentes, límites por importe y separación de funciones.
- Estados pendientes, aprobados, rechazados, devueltos, vencidos, cancelados y escalados.
- Capturar versión de la regla y datos evaluados en el momento de aprobación.
- La persona que prepara una operación no debe poder aprobarla cuando la política exija separación.
- Una aprobación no debe modificar silenciosamente importes, fechas o terceros; cualquier cambio relevante invalida o renueva la aprobación.

### 7G.5. Ejecución, errores y auditoría
- Cada ejecución conserva regla y versión, disparador, contexto, hora, usuario/sistema, resultado y errores.
- Reintentos limitados, cola de pendientes, backoff y revisión manual de fallos.
- Idempotencia persistente para que reintentar no duplique asientos, cobros, movimientos, notificaciones o documentos.
- Vista previa y simulación antes de activar reglas que generen efectos.
- Permitir desactivar una regla sin borrar historial ni las operaciones ya ejecutadas.
- Las operaciones automáticas usan las mismas validaciones y servicios de dominio que las manuales.

### 7G.6. Hallazgos de Everything
- Accounting ofrece transacciones recurrentes, recordatorios, reglas bancarias y conciliación; la ejecución de cargos periódicos usa identificadores derivados de origen y fecha para evitar duplicados.
- CRM contiene playbooks, recordatorios y acciones de seguimiento; no crea por sí solo asientos o facturas cuando una oportunidad cambia de etapa.
- Help Desk ofrece macros, automatizaciones, SLA, notificaciones y reglas sobre tickets.
- Contracts mantiene obligaciones recurrentes con una ocurrencia activa y el historial de las completadas.
- Projects y Tasks materializan recurrencias y recordatorios, con estados y archivos de completados.
- Fleet genera recordatorios por fecha o lectura y actualiza incidencias al completar órdenes.
- Property Management publica cargos de arrendamiento y recargos vencidos con identificadores deterministas.
- Los patrones se encuentran dispersos entre aplicaciones; sus backends Puter y escrituras multi-colección no garantizan la atomicidad duradera requerida por ContaMovil ++.

### 7G.7. Criterios y decisiones pendientes
- Definir catálogo inicial de eventos y acciones permitidas.
- Comenzar por recordatorios, tareas, recurrencias y aprobaciones sencillas.
- No ofrecer scripting libre ni ejecución de código arbitrario por usuarios.
- Centralizar idempotencia, registro de ejecución, permisos y recuperación.
- Definir quién crea, prueba, activa y desactiva reglas.
- Establecer límites de frecuencia, volumen, reintentos y notificaciones.
- Decidir qué procesos admiten ejecución automática y cuáles requieren aprobación humana.
- Probar ciclos, reintentos, operación offline, cambios de regla y restauración de respaldos.

## 7H. Datos Configurables, Bases Relacionales Auxiliares e Interoperabilidad Analítica

**Estado: capacidad complementaria futura; alcance y límites de personalización pendientes.** La flexibilidad de los registros configurables puede ampliar el sistema, pero no debe permitir que se creen sustitutos de entidades financieras u operativas oficiales.

### 7H.1. Registros configurables
- Evaluar tablas auxiliares para datos no cubiertos por módulos formales: catálogos internos, listas de inspección simples, registros de seguimiento y metadatos.
- Admitir campos tipados, relaciones, vistas, filtros, agrupaciones, formularios y fórmulas controladas.
- Vincular registros auxiliares con entidades oficiales mediante referencias estables.
- Mantener historial, autoría, permisos, exportación y validación.
- No permitir que una tabla libre sustituya facturas, asientos, inventarios, nóminas, saldos, contratos o expedientes que requieren reglas de dominio.
- No permitir fórmulas personalizadas que contabilicen, alteren existencias o creen obligaciones sin pasar por operaciones oficiales.

### 7H.2. Fórmulas y campos calculados
- Definir un lenguaje limitado, tipado y seguro, con funciones documentadas y referencias por identificador estable.
- Distinguir valor almacenado, fórmula, lookup, agregado y snapshot.
- Evitar ciclos de dependencias, divisiones inválidas, desbordamientos y cambios retroactivos de resultados.
- Los cálculos financieros oficiales seguirán las reglas de precisión y redondeo del dominio; no dependerán de fórmulas visuales de una tabla auxiliar.

### 7H.3. Interoperabilidad con hojas de cálculo
- Importar/exportar CSV, TSV y XLSX mediante mapeo, vista previa, validación y reporte de errores.
- Proteger exportaciones contra fórmulas maliciosas y controlar tipos, fechas, decimales, identificadores y codificación.
- Mantener los datos de negocio en la base local; la hoja de cálculo será formato de intercambio y análisis, no la fuente de verdad.
- Evaluar exportaciones específicas y plantillas antes de implementar un editor de hojas de cálculo propio.
- No reutilizar código de Spreadsheet sin resolver su licencia AGPL-3.0-only y las obligaciones derivadas; el root MIT no elimina las licencias particulares.

### 7H.4. Hallazgos de Everything
- Records permite bases, tablas relacionadas, 27 tipos de campo, relaciones bidireccionales, lookups, rollups, fórmulas, vistas grid/board/calendar/gallery/timeline/list/form, importación, exportación y comentarios.
- Su estructura de registros y adjuntos se particiona en archivos; conserva un diario local de cambios y sincroniza con el backend Puter.
- La aplicación se encuentra en alpha y su modelo es deliberadamente flexible; no proporciona por sí mismo las invariantes contables y operativas que necesita un ERP.
- Spreadsheet dispone de una amplia biblioteca de fórmulas y edición XLSX, pero tiene licencia AGPL-3.0-only y su arquitectura es una aplicación independiente.
- API Client permite construir y probar solicitudes HTTP, entornos, variables, scripts y colecciones; es una herramienta de desarrollo, no un módulo de negocio ni una integración que deba instalar el usuario final.
- La interoperabilidad de Calendar, Contacts y otras apps usa APIs AppConnection específicas del entorno Puter, no un contrato universal transferible a Android.

### 7H.5. Criterios y decisiones pendientes
- Determinar si se ofrecerán tablas auxiliares y para qué tipos de datos.
- Definir límites de campos, registros, relaciones, fórmulas y adjuntos para dispositivos modestos.
- Establecer permisos, auditoría, respaldo, migración y exportación.
- Prohibir que registros libres modifiquen directamente saldos o existencias oficiales.
- Definir formatos de intercambio y controles de seguridad.
- Revisar licencias de cada biblioteca antes de reutilizar componentes.
- Evaluar si una futura API local permitirá extensiones externas sin introducir dependencia de nube.

## 7I. Auditoría de Cobertura del Repositorio Everything y Clasificación de Reutilización

**Estado: revisión de alcance documental.** La presencia de una aplicación en Everything no constituye una obligación de replicarla. La clasificación siguiente permite cerrar la auditoría funcional sin perder de vista herramientas que puedan ser útiles más adelante.

### 7I.1. Aplicaciones y capacidades empresariales estudiadas

- **Contabilidad y finanzas:** Accounting, Expense, Invoicing, POS y los componentes contables de Property Management.
- **Operaciones y abastecimiento:** Inventory, Fleet, Field Service, Property Management y módulos de mantenimiento.
- **Relación comercial y atención:** CRM, Help Desk, Contacts, Contracts y gestión de servicios.
- **Trabajo y organización:** Projects, Tasks, Shifts, Time Tracking, Hiring, Calendar y Meetings.
- **Documentos y comunicación:** Documents, Signatures, PDF, Email, Notes, Wiki, Teamchat y Survey.
- **Datos y análisis:** Records, Spreadsheet, reportes de los módulos, importación/exportación y API Client.
- **Gestión especializada:** Legal, CapTable y Childcare.
- **Diseño técnico y activos digitales:** CAD, 3D, Building Design, Parametric y Circuits; pueden generar archivos o referencias para proyectos, pero no constituyen módulos empresariales generales.

### 7I.2. Aplicaciones de productividad o entretenimiento no candidatas a módulos del ERP

Audio Studio, Music Studio, Photo Studio, Video Studio, Vector Studio, Presentation, Whiteboard, Backgammon, Checkers, Chess, Solitaire y Sudoku no justifican módulos propios del núcleo empresarial. Sus resultados podrán adjuntarse o enlazarse a documentos y proyectos cuando exista una necesidad concreta.

### 7I.3. Límites de la auditoría y reutilización
- La revisión se basa en el repositorio fork DenovanHS09/everything y sus archivos disponibles en la rama auditada; el contenido puede cambiar.
- Los README describen funcionalidades y arquitectura declaradas, pero no sustituyen auditoría de código, pruebas, seguridad ni validación de uso real.
- Las aplicaciones independientes no forman un ERP integrado: conservan catálogos, documentos, saldos, inventarios y permisos propios.
- La mayoría depende de Puter.js, KV, FS, workers o APIs propias; esos servicios no se trasladarán como requisito de ContaMovil ++.
- La licencia MIT del repositorio raíz no autoriza ignorar licencias de subproyectos o dependencias. Spreadsheet declara AGPL-3.0-only y Documents mantiene restricciones específicas sobre código y dependencias AGPL.
- Toda reutilización futura exige revisar licencia, cabeceras, procedencia, versión, dependencias y compatibilidad Android/ARM32.
- El resultado de esta auditoría es una referencia funcional; no implica que el código de Everything haya sido incorporado a ContaMovil ++.

## 7J. Diseño integrado de Riesgos, Seguros, Siniestros y Garantías

**Estado: capacidad transversal futura; necesidad, productos asegurables y jurisdicción pendientes.** La gestión de riesgos no debe confundirse con el registro contable de primas, indemnizaciones o provisiones.

### 7J.1. Registro de riesgos
- Identificar riesgos operativos, financieros, comerciales, laborales, tecnológicos, ambientales, de seguridad, continuidad y cumplimiento.
- Registrar causa, evento potencial, probabilidad, impacto, nivel inherente, controles existentes, riesgo residual, responsable y fecha de revisión.
- Mantener matriz de riesgos por entidad, sucursal, proceso, activo, proyecto, contrato o proveedor.
- Registrar incidentes y pérdidas reales por separado de riesgos hipotéticos.
- Definir planes de mitigación, responsables, plazos, evidencia y evaluación de eficacia.

### 7J.2. Seguros y coberturas
- Registrar pólizas, aseguradora, intermediario, tomador, beneficiarios, activos/personas/actividades cubiertas, vigencia, moneda, prima, franquicia, límites, exclusiones y condiciones.
- Asociar pólizas a vehículos, inmuebles, equipos, inventarios, transporte, responsabilidad, personal y otros bienes o riesgos cuando corresponda.
- Controlar renovaciones, vencimientos, pagos, cambios, certificados, anexos y documentos.
- Diferenciar póliza, cobertura, certificado, pago de prima, siniestro y reclamación.
- Evitar asumir que una póliza cubre un activo por similitud de nombre; las relaciones y límites deben quedar expresos.

### 7J.3. Siniestros y reclamaciones
- Registrar incidente, fecha, lugar, activos/personas afectados, descripción, evidencia, testigos, estimación de pérdida y medidas inmediatas.
- Enlazar el siniestro con póliza, cobertura, aseguradora, peritaje, expediente y reclamación.
- Registrar notificación, documentos requeridos, inspección, reserva estimada, oferta, aceptación, rechazo, pago y cierre.
- Separar daño físico, reparación, pérdida contable, indemnización y recuperación de terceros.
- La indemnización no debe reducir automáticamente el costo de reparación ni reconocerse antes de que proceda según política contable.

### 7J.4. Integración y controles
- Activos y Mantenimiento aportan fichas, daños, reparaciones y disponibilidad.
- Inventario y Logística aportan pérdidas, mercancías en tránsito, transporte y evidencias.
- Compras y Contratos aportan aseguradoras, proveedores, servicios y obligaciones.
- Contabilidad, Caja/Bancos y CxP/CxC registran primas, pagos, indemnizaciones y saldos según su naturaleza.
- Auditoría conserva cambios, documentos, autorizaciones y conciliación entre estimaciones y pagos.

### 7J.5. Hallazgos de Everything
- Fleet registra seguro y renovación de vehículos, documentos, gastos de seguro, inspecciones, incidencias y costos operativos.
- Property Management contempla seguimiento de seguros de proveedores y documentación asociada a mantenimiento.
- Contracts conserva acuerdos, obligaciones, vencimientos y documentos.
- No se identificó un registro transversal de riesgos, pólizas multi-activo, siniestros, reclamaciones y recuperación integrado con Contabilidad, Activos y Tesorería.
- Los datos de Fleet/Property Management viven en aplicaciones propias y dependen de Puter; no son un registro central de pólizas.

### 7J.6. Criterios y decisiones pendientes
- Definir si se necesita un registro de pólizas y vencimientos sencillo antes de un módulo completo.
- Determinar riesgos y coberturas que realmente se gestionarán.
- Definir campos, evidencia, permisos, aprobaciones, retención y responsables.
- Establecer criterios contables para pérdidas, provisiones, recuperaciones e indemnizaciones según jurisdicción.
- Evaluar integración con activos, mantenimiento, transporte y contratos.

## 7K. Diseño integrado de Servicios, Suministros, Energía y Consumos Operativos

**Estado: capacidad de control propuesta; alcance, medidores y prioridades pendientes.** Esta área permite conocer y controlar consumos y servicios que afectan costos, activos y operaciones, sin convertir cada factura de suministro en un subsistema independiente.

### 7K.1. Catálogo de servicios y suministros
- Registrar servicios de electricidad, agua, gas, combustible, telecomunicaciones, conectividad, residuos, alquileres, mantenimiento contratado y otros suministros.
- Identificar proveedor, contrato, punto de suministro, entidad responsable, ubicación, tarifa, moneda, ciclo de facturación y condiciones.
- Diferenciar suministro continuo, servicio por evento, consumo medido, cuota fija y servicio por contrato.
- Vincular cada punto de suministro con uno o varios inmuebles, instalaciones, equipos o centros de costo.

### 7K.2. Medidores y lecturas
- Registrar medidor, número/serie, magnitud, unidad, ubicación, proveedor, fecha de instalación, calibración y estado.
- Capturar lecturas iniciales/finales, lectura real/estimada, fecha, fuente, evidencia y usuario.
- Detectar lecturas invertidas, saltos atípicos, períodos duplicados, consumos negativos y estimaciones.
- Calcular consumo a partir de lecturas compatibles, conservando factores, multiplicadores y unidades.
- Permitir medidores principales y submedidores, sin sumar dos veces un mismo consumo.
- Mantener historial de sustitución, reinicio, rollover y corrección de medidor.

### 7K.3. Facturas, tarifas y costos
- Enlazar factura de suministro con período de consumo, lecturas, tarifa, impuestos, cargos fijos, penalizaciones y ajustes.
- Separar importe facturado, importe estimado, importe disputado, importe aprobado y pago.
- Distribuir costos entre sucursales, departamentos, proyectos, equipos o centros según lectura real, superficie, tiempo, potencia u otra regla aprobada.
- Versionar tarifas y contratos; no recalcular facturas históricas con precios actuales.
- Evitar distribuir dos veces cargos compartidos y conservar la base de prorrateo y su aprobación.

### 7K.4. Indicadores y eficiencia
- Consumo por unidad de producción, superficie, equipo, vehículo, sucursal o período.
- Costos unitarios, picos, desviaciones, intensidad energética, pérdidas y tendencias.
- Alertas por consumo inusual, medidor detenido, vencimiento de contrato o factura pendiente.
- Metas de ahorro y proyectos de eficiencia con costo, inversión, beneficio estimado y resultado real.
- Diferenciar consumo medido, estimado y proyectado.

### 7K.5. Integración y hallazgos de Everything
- Expense permite clasificar gastos, adjuntar recibos, extraer datos por OCR y conciliar con extractos, pero no gestiona medidores ni consumo por instalación.
- Accounting registra facturas, gastos, pagos y proveedores; no ofrece medición operativa de energía/agua.
- Fleet registra combustible y consumo por vehículo a partir de llenados y lecturas de odómetro; calcula economía y costo por distancia, pero no es un sistema general de suministros.
- Property Management contempla servicios y gastos por propiedad, pero no un subregistro general de medidores y consumos.
- No se identificó una aplicación específica de gestión energética o de servicios medidos en el árbol auditado.

### 7K.6. Criterios y decisiones pendientes
- Decidir si basta con registrar facturas y gastos por ubicación o si se necesitan lecturas y medidores.
- Identificar suministros y unidades prioritarias.
- Definir frecuencia, lectura real/estimada, tolerancias y evidencias.
- Establecer reglas de prorrateo y dimensiones de costo.
- Determinar qué indicadores y alertas justifican el esfuerzo.
- No incluir gestión energética avanzada, telemetría o IoT en la primera versión sin necesidad y hardware definidos.

## 7L. Diseño integrado de Gestión Agrícola, Producción Agropecuaria y Activos Biológicos

**Estado: vertical sectorial en estudio; público objetivo, marco contable y alcance pendientes.** No se identificó en Everything un módulo agrícola integral, por lo que el diseño debe basarse en procesos del sector y conectarse con el núcleo empresarial ya documentado. No se aprueba todavía una vertical agrícola para la primera versión.

### 7L.1. Estructura de explotación y unidades productivas
- Registrar empresa, finca, unidad productiva, parcela, lote de cultivo, potrero, invernadero, instalación, almacén y ubicación geográfica.
- Diferenciar propiedad, arrendamiento, usufructo, administración y explotación de tierras.
- Conservar superficie total, superficie útil, área sembrada, pendiente, tipo de suelo, límites, uso y vigencia.
- Asociar parcelas a campañas, cultivos, rotaciones y responsables; una parcela puede cambiar de cultivo entre campañas sin perder historial.
- La finca y la parcela no son automáticamente sucursales, almacenes ni activos fijos.

### 7L.2. Campañas, cultivos y ciclos
- Definir campaña agrícola, ciclo, cultivo, variedad, semilla, fecha prevista/real de siembra, cosecha y cierre.
- Registrar lotes de cultivo con superficie, densidad, marco de plantación, procedencia de semillas, germinación y objetivo de rendimiento.
- Planificar rotaciones, asociaciones, sucesión de cultivos y períodos de descanso.
- Diferenciar planificación, ejecución, observación y cierre de campaña.
- Conservar datos de cada ciclo para comparar rendimientos y costos entre parcelas, variedades y temporadas.

### 7L.3. Labores y operaciones de campo
- Planificar y registrar preparación de suelo, siembra, trasplante, riego, fertilización, poda, deshierbe, protección fitosanitaria, cosecha y otras labores.
- Asociar fecha, parcela, cultivo, superficie, responsable, cuadrilla, maquinaria, insumos, dosis, unidad, tiempo y evidencia.
- Registrar labores planificadas frente a ejecutadas, retrasos, causas, condiciones y resultados.
- Gestionar partes de trabajo y asignar mano de obra a campañas y centros de costo.
- Evitar que una labor planificada consuma existencias o genere costos reales antes de su confirmación.

### 7L.4. Insumos, semillas y productos fitosanitarios
- Mantener catálogo de semillas, fertilizantes, enmiendas, productos fitosanitarios, materiales, agua y combustibles.
- Registrar lote, proveedor, fabricante, formulación, concentración, unidad, caducidad, condiciones de almacenamiento y documentación.
- Controlar dosis autorizadas, período de seguridad, restricciones, compatibilidad y registro de aplicaciones según legislación local.
- Vincular cada aplicación con parcela, cultivo, fecha, lote de insumo, cantidad, responsable y condiciones.
- Reservar y consumir insumos desde Inventario común; registrar sobrantes, envases, devoluciones, derrames y mermas.
- Las recomendaciones agronómicas no deben generarse automáticamente sin datos, validación técnica y normativa.

### 7L.5. Suelo, agua, riego y clima
- Registrar análisis de suelo, textura, pH, materia orgánica, nutrientes, salinidad y resultados de laboratorio.
- Registrar fuentes de agua, derechos/condiciones de uso, calidad, disponibilidad, sistema de riego, sectores y caudales.
- Programar riegos y registrar duración, volumen estimado/medido, método y consumo energético.
- Incorporar observaciones climáticas, lluvia, temperatura, humedad, viento y eventos extremos mediante captura manual o fuente externa opcional.
- Distinguir medición, observación, estimación y pronóstico; conservar procedencia y hora.

### 7L.6. Sanidad vegetal, plagas y enfermedades
- Registrar monitoreos, plagas, enfermedades, malezas, síntomas, severidad, incidencia, distribución y diagnóstico.
- Mantener umbrales y criterios de intervención configurables según cultivo y jurisdicción.
- Vincular tratamientos, productos, dosis, responsable, fecha, lote y período de seguridad.
- Registrar eficacia, resistencia, reinfestación, daños, restricciones y evidencia.
- Integrar alertas y no conformidades con Calidad, pero conservar la identidad del evento fitosanitario.

### 7L.7. Cosecha, producción y trazabilidad
- Planificar cosechas por parcela, variedad, lote, fecha, madurez, rendimiento y destino.
- Registrar cantidades recolectadas, clasificación, calidad, humedad, rechazo, pérdidas y mano de obra.
- Crear lotes de producto cosechado con genealogía hacia parcela, campaña, insumos, labores y tratamientos.
- Coordinar pesaje, recepción, secado, limpieza, selección, empaque, transformación, almacenamiento y despacho.
- Controlar productos frescos, semielaborados, subproductos, residuos y mermas.
- Mantener trazabilidad desde el lote de insumo hasta la cosecha y desde el producto vendido hasta las parcelas y campañas de origen.

### 7L.8. Ganadería y producción pecuaria
- Evaluar animales individuales o lotes, especies, razas, identificación, origen, edad, sexo, estado, ubicación y movimientos.
- Registrar reproducción, partos, crías, alimentación, tratamientos, vacunación, pesajes, producción, mortalidad y bajas.
- Gestionar pastos, potreros, rotación, carga animal, agua, instalaciones y alimentación.
- Registrar leche, carne, huevos, lana u otros productos, con calidad, lotes y trazabilidad.
- Controlar costos de alimentación, medicamentos, mano de obra, servicios y reproducción.
- Diferenciar animal como activo biológico, producto cosechado, inventario, animal para venta y activo de trabajo según finalidad y política contable.

### 7L.9. Maquinaria, instalaciones y mantenimiento
- Asociar tractores, implementos, sistemas de riego, bombas, invernaderos, cercas y equipos con fincas y parcelas.
- Registrar uso por horas, superficie o labor, combustible, mantenimiento, repuestos, averías y disponibilidad.
- Compartir Mantenimiento, Activos Fijos, Fleet, Personal y Costos, sin crear inventarios de repuestos separados.
- Distribuir costo de maquinaria entre campañas y cultivos mediante horas, hectáreas u otra base documentada.

### 7L.10. Costos, presupuestos y rendimiento
- Presupuestar por finca, parcela, campaña, cultivo, lote y actividad.
- Registrar costos de semillas, fertilizantes, productos fitosanitarios, agua, energía, combustible, mano de obra, maquinaria, servicios y almacenamiento.
- Diferenciar costos planificados, comprometidos, consumidos, devengados y pagados.
- Calcular costo por hectárea, tonelada, unidad, lote, animal y producto.
- Analizar rendimiento, productividad, mermas, calidad, margen y rentabilidad por cultivo, parcela, campaña y destino.
- Definir tratamiento de costos de cultivos en desarrollo y activos biológicos conforme al marco contable aplicable; no asumir una regla universal.

### 7L.11. Comercialización y cumplimiento
- Vincular cosechas y productos con pedidos, contratos, listas de precios, compradores, entregas y facturas.
- Gestionar contratos de producción, entregas programadas, cupos, certificaciones, inspecciones y documentación de origen.
- Controlar calidad, clasificación, rechazo, devolución, cadena de frío y condiciones de almacenamiento cuando aplique.
- Registrar certificaciones de buenas prácticas, producción orgánica u otras únicamente cuando existan requisitos y evidencias verificables.

### 7L.12. Integración transversal
- Datos Maestros: personas, proveedores, clientes, productos, unidades y ubicaciones.
- Compras/Inventario: insumos, repuestos, lotes, reservas, consumos y existencias.
- Producción: transformación, productos terminados, subproductos y costos en proceso.
- Calidad: análisis, inspecciones, liberación, no conformidades y trazabilidad.
- Personal: cuadrillas, asistencia, partes de tiempo y remuneraciones.
- Mantenimiento/Activos: maquinaria, equipos, instalaciones y depreciación.
- Costos/Presupuestos: campañas, parcelas, centros, costos reales y desviaciones.
- Logística/Ventas: almacenamiento, distribución, pedidos, entregas y devoluciones.
- Contabilidad/Impuestos/Caja: reconocimiento, activos biológicos, inventarios, obligaciones, pagos y cierres.

### 7L.13. Hallazgos y ausencia de referencia directa en Everything
- Inventory aporta productos, lotes, vencimientos, FEFO, kits, ubicaciones, costos, movimientos y conteos; no representa campañas, parcelas ni labores agrícolas.
- Fleet aporta vehículos, medidores, combustible, mantenimiento, inspecciones y costos; puede apoyar maquinaria, pero no la gestión agronómica.
- Field Service y Projects aportan órdenes, tareas, recursos, tiempos, materiales y gastos; no modelan ciclos de cultivo ni producción agropecuaria.
- Quality, Documents, Records y Reports aportan patrones auxiliares para formularios, evidencias, lotes, inspecciones y análisis, pero no un dominio agrícola completo.
- No se identificó en el árbol de Everything un módulo de agricultura, gestión de fincas, cultivos, ganadería o activos biológicos.

### 7L.14. Criterios de diseño para ContaMovil ++
1. La vertical agrícola reutilizará identidades, inventarios, operaciones, costos, personal, activos, calidad y contabilidad comunes.
2. Campaña, parcela, lote de cultivo, lote de cosecha, animal y lote pecuario serán conceptos distintos.
3. Cada consumo real de insumos generará un único movimiento de inventario y una atribución de costo trazable.
4. Las labores planificadas no se contabilizarán como consumos ejecutados.
5. La trazabilidad conservará origen, insumos, aplicaciones, responsables, fechas y destinos.
6. Los datos de medición y pronóstico mostrarán fuente, precisión y momento de captura.
7. Las reglas agronómicas y fitosanitarias serán configurables por cultivo, zona y jurisdicción y requerirán validación especializada.
8. El trabajo de campo deberá soportar captura offline, sincronización posterior y resolución de conflictos.
9. Los informes distinguirán rendimiento físico, valor económico y tratamiento contable.
10. La vertical se construirá por fases y solo tras definir público, procesos y datos prioritarios.

### 7L.15. Decisiones pendientes
- Si la primera vertical será agrícola, pecuaria o agroindustrial, y qué tipo de explotación se atenderá.
- Si se gestionarán fincas propias, arrendadas, administradas o de terceros.
- Qué mapas, coordenadas y captura geográfica se necesitan.
- Qué cultivos, especies, campañas, labores e insumos se soportarán primero.
- Qué unidades, mediciones, conversiones y precisiones se requieren.
- Qué datos climáticos y agronómicos se capturarán manualmente o mediante integraciones.
- Qué reglas de sanidad vegetal y trazabilidad serán obligatorias.
- Qué métodos de costeo y tratamiento contable/fiscal aplican.
- Qué procesos de cosecha, transformación y comercialización entrarán en el alcance.
- Qué informes y alertas son prioritarios.
- Qué capacidades deben operar offline y qué hardware de campo se contempla.

## 7M. Diseño integrado de Planificación de Demanda, Abastecimiento y Reposición

**Estado: capacidad transversal propuesta; métodos, datos y alcance inicial pendientes.** La reposición no debe limitarse a avisar que un producto está bajo mínimo; debe considerar demanda, existencias utilizables, compromisos, plazos y capacidad de suministro.

### 7M.1. Planificación de demanda
- Consolidar demanda histórica, pedidos confirmados, reservas, previsiones comerciales, consumo productivo, estacionalidad y campañas.
- Diferenciar demanda real, comprometida, prevista y escenario hipotético.
- Permitir previsiones manuales y modelos simples configurables; no presentar predicciones como certezas.
- Identificar datos insuficientes, productos nuevos, estacionalidad, promociones y cambios estructurales.
- Mantener horizonte, versión, fecha de cálculo, fuente y supuestos.

### 7M.2. Disponibilidad y necesidades netas
- Calcular disponibilidad a partir de existencias utilizables, reservas, pedidos confirmados, transferencias, recepciones previstas, cuarentenas y stock en tránsito.
- Separar demanda bruta, demanda neta, stock de seguridad y cantidad a reponer.
- Evitar que una misma existencia se prometa a varios pedidos, sucursales o planes.
- Permitir escenarios por almacén, entidad, ubicación, producto, lote y fecha.
- Mostrar causas de faltantes y excedentes.

### 7M.3. Reposición y abastecimiento
- Políticas mínimo/máximo, punto de pedido, stock de seguridad, cobertura por días y reposición por calendario.
- Considerar proveedor preferente, alternativas, plazos, pedido mínimo, múltiplos, empaque, costo, moneda y capacidad.
- Consolidar necesidades compatibles sin perder el detalle de demanda y destino.
- Generar propuestas de compra o transferencia interna; la propuesta no se convierte en orden hasta autorización.
- Evaluar redistribución de excedentes entre almacenes antes de comprar cuando sea procedente.

### 7M.4. Integración con producción y compras
- Para fabricación, calcular necesidades de materiales a partir de fórmulas/BOM, órdenes, rendimiento, mermas y fechas.
- Considerar capacidad de producción, tiempos de preparación, mantenimiento y disponibilidad de mano de obra.
- Diferenciar orden planificada, orden liberada, compra solicitada, compra confirmada y recepción real.
- Mantener vínculos entre necesidad, propuesta, orden, recepción y consumo.

### 7M.5. Hallazgos de Everything
- Inventory ofrece mínimos por ubicación, alertas, proveedores múltiples por producto, plazos, pedido mínimo, órdenes, recepción parcial y propuestas de reposición.
- Su módulo de reposición calcula faltantes y reserva excedentes para no prometer el mismo stock a varios destinos.
- Inventory no presenta un motor integral de previsión de demanda, planificación de materiales multinivel, capacidad y abastecimiento coordinado con producción.
- POS aporta ventas y cola offline, pero su catálogo y stock están separados de Inventory.
- Projects, Fleet y Field Service aportan planificación de tareas/recursos, no planificación de suministro empresarial.
- Los datos y las propuestas viven en aplicaciones propias dependientes de Puter; no forman una planificación común.

### 7M.6. Criterios y decisiones pendientes
- Comenzar con mínimos, máximos, plazos y propuestas de reposición explicables.
- Definir si se necesita previsión estadística o basta con planificación manual al inicio.
- Establecer políticas por producto, ubicación y temporada.
- Determinar cómo se calculará stock de seguridad y cobertura.
- Definir proveedores alternativos, lotes de compra y consolidación de órdenes.
- Decidir cuándo proponer transferencia interna frente a compra.
- Evaluar MRP y planificación de capacidad como ampliaciones posteriores.
- Probar demanda variable, pedidos simultáneos, plazos vencidos, recepciones parciales y desconexión.

## 7N. Consolidación del Modelo de Dominio y Contratos entre Módulos

**Estado: diseño conceptual propuesto; contratos definitivos y especificaciones técnicas pendientes.** Esta sección consolida los estudios funcionales anteriores y define qué debe compartir el sistema sin convertir cada módulo en propietario de todos los datos.

### 7N.1. Propiedad de los datos
- Datos Maestros es responsable de identidades, terceros, productos, servicios, unidades y catálogos compartidos.
- Contabilidad General es responsable del plan de cuentas, asientos, apuntes, períodos y estados financieros.
- Inventario es responsable de existencias, lotes, ubicaciones, reservas y movimientos físicos.
- Compras es responsable de solicitudes, órdenes y recepción comercial/física; Proveedores y CxP conservan sus perfiles, documentos y saldos financieros.
- Ventas/Facturación es responsable de ofertas, pedidos, entregas comerciales, facturas, notas de crédito y documentos de venta.
- Caja/Bancos es responsable de cuentas financieras, sesiones, movimientos, extractos y conciliaciones.
- Personal/Nóminas es responsable de expedientes laborales, asistencia, nóminas y obligaciones salariales.
- Activos/Mantenimiento es responsable de fichas, intervenciones, lecturas, planes, órdenes y ciclo de vida operativo.
- Los módulos CRM, Help Desk, Servicios, Proyectos, Calidad, Logística, Agricultura y otros conservarán sus expedientes especializados, referenciando identidades y efectos de los módulos propietarios.
- Ningún módulo podrá modificar directamente colecciones o saldos pertenecientes a otro dominio; utilizará operaciones y contratos publicados por su propietario.

### 7N.2. Contrato de operación común
Cada operación coordinada deberá poder identificar:
- Identificador único persistente y tipo de operación.
- Entidad legal propietaria y dimensiones organizativas aplicables.
- Documento o evento de origen y referencias a documentos relacionados.
- Fecha del hecho, fecha documental, fecha de registro, fecha contable y fecha valor cuando correspondan.
- Usuario, dispositivo, origen, autorizaciones y versión de reglas.
- Estado, efectos solicitados, efectos confirmados y resultado de recuperación.
- Clave de idempotencia, versión de datos y relación con reversos o compensaciones.
- Evidencias, archivos y eventos de auditoría asociados.

### 7N.3. Efectos de dominio y coordinación
- Separar documento comercial, movimiento físico, obligación financiera, movimiento de dinero y asiento contable.
- Un pedido no es una factura; una factura no es una entrega; una entrega no es un cobro; un cobro no es un ingreso nuevo.
- Una recepción no es una factura de proveedor; el pago no modifica la cantidad recibida.
- Una reserva no descuenta existencias físicas; una salida confirmada sí debe generar el movimiento correspondiente.
- Una nómina calculada no equivale a nómina aprobada ni a pago.
- Una orden de mantenimiento no equivale a gasto ni a mejora capitalizable.
- Los efectos se generan mediante servicios del dominio propietario y se enlazan a la operación común.

### 7N.4. Atomicidad, idempotencia y recuperación
- Cuando los efectos viven en la misma base local, confirmar una operación multi-módulo dentro de una transacción durable que incluya sus registros esenciales.
- Si existen efectos que no pueden ejecutarse en una única transacción, utilizar una coordinación persistente con pasos, estados, reintentos, compensaciones y recuperación tras cierre inesperado.
- Registrar intención antes de realizar efectos externos o diferidos.
- Una repetición de solicitud con la misma clave no debe volver a contabilizar, descontar stock, crear documentos o enviar comunicaciones duplicadas.
- No confiar en una cola en memoria, un debounce o un batch de escrituras como garantía de atomicidad durable.
- Los errores deben dejar la operación en estado identificable y recuperable; no mostrar éxito si faltan efectos esenciales.
- Los reversos deben referenciar la operación original y no borrar su historial.

### 7N.5. Eventos, consultas y proyecciones
- Los módulos pueden publicar eventos de dominio después de confirmar operaciones.
- Las vistas y paneles podrán utilizar proyecciones o resúmenes derivados, pero el dato oficial permanece en el dominio propietario.
- Las proyecciones deben poder reconstruirse desde registros oficiales y detectar desfases.
- Las notificaciones y automatizaciones no deben ser el mecanismo que garantiza integridad financiera.
- Las consultas transversales deben mostrar el origen y permitir navegar hasta el registro propietario.

### 7N.6. Versiones y compatibilidad
- Versionar esquemas, catálogos, reglas y contratos de operación.
- Las migraciones deben ser repetibles, verificables y recuperables.
- Los documentos emitidos conservarán snapshots de datos y reglas utilizados.
- La restauración debe recuperar una base coherente y no ejecutar de nuevo operaciones ya confirmadas.
- La integración externa se hará mediante adaptadores opcionales y contratos explícitos, nunca mediante dependencia de Puter.

### 7N.7. Criterios y decisiones pendientes
- Definir contratos y eventos por dominio.
- Seleccionar límites de transacción y estrategia de coordinación local.
- Determinar cuándo usar reverso, compensación o reapertura.
- Definir estados comunes y estados propios de cada módulo.
- Establecer versionado, migraciones y compatibilidad de respaldos.
- Diseñar pruebas de idempotencia, concurrencia, cierre inesperado y reconstrucción de proyecciones.

## 7O. Catálogo de Políticas y Reglas de Negocio Configurables

**Estado: marco propuesto; decisiones contables, fiscales y operativas requieren validación y aprobación.** Las políticas deben ser explícitas, versionadas y aplicables por entidad, período y tipo de operación.

### 7O.1. Políticas contables
- Método contable y reglas de reconocimiento de ingresos y gastos.
- Plan de cuentas, cuentas por defecto y reglas de contabilización por operación.
- Tratamiento de anticipos, descuentos, notas de crédito, diferencias, provisiones y castigos.
- Métodos de valoración de inventario, costo de ventas, mercancía en tránsito y recepción pendiente de factura.
- Umbrales, métodos y calendarios de depreciación de activos.
- Tratamiento de activos biológicos, producción en proceso, subproductos y mermas cuando aplique.
- Cierres, ajustes, reaperturas y fechas de bloqueo.

### 7O.2. Políticas fiscales y legales
- Jurisdicción, tributos, tasas, bases, exenciones, créditos, retenciones y obligaciones.
- Numeración, documentos válidos, conservación, firma y evidencia.
- Reglas laborales, jornada, horas extra, vacaciones, deducciones y nóminas.
- Tratamiento de moneda extranjera, tipos de cambio y diferencias.
- Ninguna política se considerará legalmente válida por estar configurable; debe verificarse con la normativa aplicable y especialistas.

### 7O.3. Políticas comerciales y operativas
- Precios, descuentos, promociones, límites de crédito y autorizaciones.
- Reservas, stock de seguridad, cantidades mínimas, sustituciones y existencias negativas.
- Recepciones, tolerancias, cuarentena, inspecciones, devoluciones y garantías.
- Planificación de producción, fórmulas, rendimiento, mermas y calidad.
- Asignación de costos, centros, presupuestos, comisiones y distribución.
- Aprobaciones por importe, tipo de operación, entidad, sucursal y rol.

### 7O.4. Fechas, monedas y precisión
- Diferenciar fecha del hecho, fecha de documento, fecha de registro, fecha contable, vencimiento y fecha valor.
- Mantener moneda original y moneda funcional; registrar tasa, fecha, fuente, sentido y método de conversión.
- Definir escala y redondeo por cantidad, precio, tasa, impuesto, costo, importe y total.
- No imponer dos decimales globales; el diseño base permite precisión decimal y hasta cinco decimales cuando aplique.
- Documentar diferencias de redondeo y evitar repartirlas arbitrariamente.

### 7O.5. Configuración y versionado
- Las políticas tendrán propietario, ámbito, fecha de vigencia, versión, aprobación y motivo.
- Una modificación futura no reescribe documentos ni períodos cerrados.
- La vista previa debe mostrar efectos antes de activar cambios sensibles.
- Deben existir valores predeterminados seguros para una empresa pequeña, sin impedir configuración avanzada.
- Las reglas se probarán con ejemplos y casos límite antes de su uso.

### 7O.6. Decisiones pendientes
- Definir jurisdicción inicial y marcos contables/fiscales aplicables.
- Elegir métodos de inventario y depreciación.
- Definir reglas de ingresos, impuestos, moneda y cierres.
- Establecer límites, tolerancias y niveles de autorización.
- Determinar qué reglas serán globales y cuáles configurables por entidad.
- Crear una matriz de reglas, ejemplos, casos límite y responsables de validación.

## 7P. Diseño de Experiencia de Usuario y Navegación Global

**Estado: dirección visual definida; arquitectura de navegación, pantallas y patrones funcionales pendientes de diseño y validación.**

### 7P.1. Principios de experiencia
- Material You / Material 3 como base visual.
- Tabler Icons como sistema de iconografía.
- Interfaces compactas, legibles, accesibles y fluidas.
- Priorizar el uso con una mano, pantallas pequeñas y recursos limitados.
- Evitar animaciones, gráficos y cargas innecesarias.
- Mantener coherencia entre módulos sin forzar que todos tengan formularios idénticos cuando el proceso sea diferente.

### 7P.2. Estructura global propuesta
- Inicio como centro de operaciones, no como lista interminable de accesos.
- Catálogo de módulos agrupado por áreas funcionales, con búsqueda, favoritos y accesos recientes.
- Navegación escalable sin depender de una barra inferior con pocos espacios.
- Contexto visible de entidad, sucursal, período y usuario cuando afecten la operación.
- Accesos rápidos configurables según permisos y frecuencia de uso.
- Bandeja de tareas, aprobaciones, vencimientos y alertas enlazada a registros de origen.

### 7P.3. Patrones de consulta y captura
- Listados compactos con búsqueda, filtros, orden, agrupación, selección múltiple y acciones por contexto.
- Formularios por secciones, validación inmediata y mensajes comprensibles.
- Selectores compartidos de terceros, productos, unidades, cuentas, almacenes, fechas y dimensiones.
- Edición de líneas y totales con precisión visible, sin ocultar reglas de redondeo.
- Estados de borrador, pendiente, confirmado, contabilizado, anulado y recuperable claramente diferenciados.
- Confirmación explícita para operaciones irreversibles, aprobaciones, envíos externos y cambios críticos.

### 7P.4. Navegación transversal
- Desde una factura, acceder a pedido, entrega, cobros, devoluciones, cliente y asientos relacionados.
- Desde un producto, consultar stock, lotes, movimientos, compras, ventas y costos.
- Desde un tercero, consultar documentos, saldos, comunicaciones y contratos autorizados.
- Desde una operación, mostrar todos sus efectos coordinados y su estado de integridad.
- Mantener filtros y contexto sin perder al usuario al entrar y regresar de registros relacionados.

### 7P.5. Estado offline y errores
- Mostrar claramente si la base local está disponible, si existen operaciones pendientes de confirmar y si hay errores recuperables.
- No presentar una operación como finalizada hasta que sus efectos locales esenciales estén confirmados.
- Distinguir error de validación, falta de permiso, conflicto, indisponibilidad y fallo de almacenamiento.
- Ofrecer recuperación guiada y conservar el trabajo no confirmado.
- No mostrar indicadores de sincronización remota si la operación es completamente local.

### 7P.6. Accesibilidad y rendimiento
- Contraste, escalado de texto, navegación por teclado donde corresponda, etiquetas accesibles y objetivos táctiles adecuados.
- Evitar tablas excesivamente anchas; permitir vistas adaptadas y detalle progresivo.
- Cargar bajo demanda pantallas, reportes pesados y documentos.
- Paginar o virtualizar listas extensas y calcular informes sin bloquear la interfaz.
- Probar el consumo de memoria y fluidez en el Redmi A2 Plus de referencia.

### 7P.7. Decisiones pendientes
- Definir mapa de navegación, categorías y menú global.
- Diseñar inicio, catálogo de módulos, buscador global y bandeja de pendientes.
- Establecer patrones para listas, formularios, documentos, dashboards y flujos largos.
- Definir selector de entidad/sucursal/período y persistencia de contexto.
- Validar con prototipos y pruebas de usabilidad en pantallas pequeñas.
- Determinar qué componentes se compartirán y cuáles serán especializados.

## 7Q. Plan de Implementación por Dependencias y Entregas

**Estado: secuencia propuesta; alcance de versiones y fechas no aprobados.** La implementación debe seguir dependencias funcionales, no la cantidad de módulos ni el orden de aparición en el mapa.

### 7Q.1. Etapa 0: Fundación y preparación
- Consolidar la PR de fundación Android y sus verificaciones.
- Revisar dependencias, licencias, arquitectura, compatibilidad ARM32 y rendimiento.
- Definir convenciones de código, módulos, pruebas, documentación y CI.
- No iniciar pantallas empresariales hasta cerrar el modelo funcional mínimo.

### 7Q.2. Etapa 1: Núcleo común
- Identidades y datos maestros mínimos.
- Entidad legal inicial y configuración de período/moneda.
- Contratos de dominio, operaciones, estados e idempotencia.
- Persistencia local cifrada, migraciones, auditoría y backup.
- Sistema de permisos y aprobaciones básicas.
- Diseño visual y navegación base.

### 7Q.3. Etapa 2: Núcleo contable
- Plan de cuentas, períodos, comprobantes, asientos y apuntes.
- Libro mayor, balances, diario, balance de comprobación y resultados.
- Reglas de contabilización y validaciones de partida doble.
- Cierres, ajustes, reversos y reportes básicos.

### 7Q.4. Etapa 3: Operaciones financieras esenciales
- Terceros, facturación y documentos de venta.
- Cuentas por cobrar y cobros.
- Caja, bancos y conciliación.
- Compras, proveedores, cuentas por pagar y pagos.
- Inventario básico y movimientos coordinados.
- Pruebas integrales de venta, cobro, compra, recepción, pago y devolución.

### 7Q.5. Etapa 4: Gestión empresarial ampliada
- Gastos, activos fijos, costos y presupuestos.
- Impuestos según jurisdicción inicial validada.
- CRM, contratos, documentos y servicios según prioridad.
- Sucursales, centros y dimensiones organizativas según necesidad confirmada.

### 7Q.6. Etapa 5: Operaciones especializadas
- Producción, calidad, logística avanzada, mantenimiento, proyectos, personal y nóminas.
- Planificación de demanda, automatización, gestión de riesgos y suministros.
- Agricultura/agroindustria u otras verticales solo si se aprueban.
- Cada capacidad se integra con datos y operaciones existentes, no mediante un sub-sistema aislado.

### 7Q.7. Etapa 6: Consolidación y ampliación
- Informes transversales, migración de datos, restauración y rendimiento.
- Pruebas de volumen, seguridad, permisos y recuperación.
- Validación prolongada en dispositivo real.
- Publicación de versiones Android.
- Evaluación de Windows cuando Android esté consolidado.

### 7Q.8. Criterios para avanzar entre etapas
- Dependencias funcionales satisfechas.
- CI y pruebas automáticas verdes.
- Criterios de aceptación cumplidos.
- Integridad de datos, backup y restauración verificados.
- Rendimiento aceptable en dispositivo de referencia.
- Documentación y migración actualizadas.
- No fusionar PRs ni publicar versiones sin autorización del usuario.

## 7R. Estrategia de Pruebas, Calidad y Aceptación

**Estado: estrategia propuesta; catálogo de casos y umbrales cuantitativos pendientes.** La calidad se medirá por la corrección de los procesos completos, no solo por compilación o apertura de pantallas.

### 7R.1. Pruebas por niveles
- Unitarias para cálculos, validaciones, estados, impuestos, cantidades, conversiones y reglas.
- Integración para persistencia, transacciones, relaciones, migraciones y contratos entre módulos.
- Pruebas de flujo completo desde documento de origen hasta inventario, tesorería y contabilidad.
- Pruebas de interfaz para formularios, navegación, accesibilidad y estados.
- Pruebas de regresión para errores corregidos y funciones existentes.
- Pruebas de migración y restauración con versiones antiguas y nuevas.

### 7R.2. Integridad financiera y operativa
- Toda póliza contable debe cuadrar según reglas de partida doble.
- Saldos por cobrar/pagar deben reconstruirse desde documentos y aplicaciones.
- Existencias deben coincidir con movimientos, reservas, lotes y ubicaciones.
- Caja/bancos deben reconciliarse con movimientos y extractos.
- Subregistros de activos, impuestos, nóminas y costos deben reconciliarse con sus cuentas.
- Ningún flujo puede duplicar efectos al reintentar o reabrir una operación.

### 7R.3. Fallos, concurrencia y recuperación
- Simular cierre forzado durante cada etapa de una operación multi-módulo.
- Simular falta de espacio, base bloqueada, escritura fallida y migración interrumpida.
- Ejecutar acciones repetidas, simultáneas y fuera de orden.
- Probar restauración, claves incorrectas, archivo dañado y versiones incompatibles.
- Verificar que las operaciones pendientes se recuperen o queden en estado de error explícito.
- Comprobar que reversos y compensaciones no borren el historial.

### 7R.4. Seguridad y privacidad
- Pruebas negativas de permisos por entidad, sucursal, caja, almacén y función.
- Acceso a archivos cifrados, backups y exportaciones.
- Protección frente a importaciones maliciosas, rutas inválidas, fórmulas ejecutables y adjuntos no permitidos.
- No revelar información personal o financiera en notificaciones o registros no autorizados.
- Auditoría de acciones críticas y separación de funciones.

### 7R.5. Rendimiento y compatibilidad
- Probar en Android 13 ARM32, 3 GB RAM y almacenamiento de referencia.
- Medir arranque, navegación, consultas, edición, reportes, importación, exportación y restauración.
- Probar bases pequeñas, medianas y grandes; no basarse solo en datos de demostración.
- Medir memoria, bloqueos, ANR, consumo de batería y tamaño del APK.
- Probar offline prolongado y reanudación de operaciones locales.

### 7R.6. Aceptación y publicación
- Cada flujo tendrá precondiciones, pasos, resultados esperados y datos de prueba.
- Las pruebas manuales en dispositivo complementarán CI; no se considerarán realizadas si no se ejecutaron.
- Una versión no se publicará con fallos críticos abiertos o migraciones sin verificar.
- Mantener changelog, notas de versión, manuales y compatibilidad documentada.
- Preparar instalación, actualización, recuperación y soporte de usuario.

### 7R.7. Decisiones pendientes
- Definir cobertura mínima de pruebas por dominio.
- Establecer umbrales de rendimiento y tamaño.
- Preparar datos de prueba realistas sin información privada.
- Determinar matriz de dispositivos Android y versiones.
- Definir criterios de bloqueo de publicación y tratamiento de incidencias.

## 8. Persistencia, seguridad y continuidad

- **Definido:** base de datos local cifrada como fuente de verdad.
- **Definido en la base inicial:** Room y SQLCipher forman parte de la solución técnica de partida.
- **Pendiente de análisis:** completar el diseño de migraciones, integridad referencial, auditoría, recuperación y copias de seguridad.
- **Pendiente de análisis:** definir el formato de backup, validación, restauración segura y compatibilidad entre versiones.
- **Definido:** no depender de Puter.js ni de almacenamiento remoto para que funcionen las operaciones principales.

## 9. Diseño y navegación

Criterios ya establecidos:

- Material You / Material 3.
- Tabler Icons.
- Interfaces ligeras y compactas.
- Adaptación a tamaños de pantalla y recursos limitados.
- Contabilidad General como núcleo principal.
- Catálogo de módulos escalable, en lugar de limitar el acceso a unos pocos módulos fijos en una barra inferior.

Propuesta inicial para estudiar, todavía no aprobada como diseño definitivo:

- Inicio como resumen y centro de operaciones.
- Acceso principal a **Módulos**.
- Catálogo por categorías, con búsqueda y favoritos.
- Accesos rápidos configurables a operaciones frecuentes.
- Indicadores de pendientes, vencimientos y alertas relevantes.

No implementar la navegación definitiva hasta cerrar el mapa funcional y los flujos entre módulos.

## 10. Aprendizajes de la auditoría de Everything

El repositorio de referencia es `DenovanHS09/everything`, un fork de `HeyPuter/everything`. Los hallazgos deben contrastarse siempre con el fork exacto y con la versión de los archivos.

### Accounting

- Referencia útil para partida doble, libro mayor, contabilización por tipo de operación, conciliación e informes derivados de apuntes.
- Estudiar el vínculo entre transacciones, cuentas y documentos de origen.
- No copiar su limitación monetaria de centavos enteros como regla global.

### Inventory

- Referencia útil para movimientos, ubicaciones, lotes, vencimientos, conteos físicos, transferencias, kits y costos.
- Las existencias deben poder reconstruirse y explicarse a partir de operaciones, sin perder el historial.
- Revisar y sustituir cualquier dependencia de persistencia remota por un diseño local.

### Invoicing

- Referencia útil para presupuestos, facturas, pagos parciales, planes de pago, vencimientos, devoluciones, notas de crédito y cuentas por cobrar.
- Sus mecanismos de exportación/importación entre aplicaciones no representan la integración transversal deseada para ContaMovil ++.

### Compras y proveedores

La revisión de `src/accounting` y `src/inventory` muestra dos conjuntos de funciones relacionados, pero no integrados entre sí:

- Inventory mantiene proveedores, varios proveedores por producto, códigos y precios por proveedor, plazos de entrega, mínimos de pedido y comparación de precios.
- Sus órdenes de compra conservan una instantánea de los datos del producto y del precio acordado. Admiten recepción por líneas, recepciones parciales, actualización del costo promedio, cierre de faltantes y cancelación con historial.
- La recepción de una orden de Inventory actualiza las existencias y el costo del producto, pero no crea por sí misma una factura de proveedor, una cuenta por pagar ni un movimiento de caja/banco en Accounting.
- Accounting contempla facturas de proveedores, vencimientos, pagos parciales, aplicación de pagos y créditos de proveedor. Sus órdenes de compra son documentos no contabilizables; al guardar una factura vinculada mediante `poId`, el formulario puede cerrar la orden, pero no se encontró una recepción de inventario coordinada con ella.
- Los datos de proveedor tampoco forman un maestro compartido: Inventory mantiene su propia colección de proveedores y Accounting usa contactos del tipo proveedor.

**Conclusión:** son referencias útiles para diseñar el ciclo completo, pero la separación es precisamente lo que ContaMovil ++ debe corregir. En nuestro sistema, orden, recepción, factura, obligación, pago, existencias, costo y asiento contable deberán compartir referencias y coordinar sus efectos cuando corresponda.

### Fleet: compras de piezas y mantenimiento

- Fleet mantiene proveedores, piezas, órdenes de compra de piezas, ubicaciones, cantidades recibidas y costos.
- La recepción parcial añade las piezas al inventario y actualiza su costo unitario.
- Las órdenes de trabajo pueden convertirse en registros del historial de servicio, resolver incidencias y recordatorios, y descontar las piezas utilizadas.
- El módulo ofrece trazabilidad entre proveedor, orden, vehículo, servicio y piezas, pero es una gestión especializada de flota, no un registro general de activos fijos.
- Las operaciones se realizan mediante varias escrituras de registros; no se debe asumir atomicidad entre orden, existencias, servicio y mantenimiento.

### Expense y POS

- Expense aporta ideas para estados de revisión, clasificación y relación de gastos con cuentas y reembolsos.
- POS aporta escenarios de caja, pagos divididos, operaciones pendientes, devoluciones y actualización de existencias.
- Debe evaluarse su alcance real antes de decidir si serán módulos iniciales o posteriores.

### Records, CRM y otras áreas

- Records puede aportar ideas sobre relaciones entre registros y campos configurables, pero no debe sustituir entidades de dominio contable bien definidas.
- CRM puede inspirar el historial y seguimiento de clientes.
- Property Management aporta patrones para un libro mayor central y trazabilidad por dimensiones.
- Field Service aporta flujos de solicitud, oferta, trabajo, factura y cobro, así como referencias cruzadas entre documentos.

### Activos y mantenimiento

- Fleet ofrece un modelo especializado de vehículos, piezas, ubicaciones, proveedores, lecturas de kilometraje, inspecciones, incidencias, programas de servicio, recordatorios, órdenes de trabajo e historial de costos.
- Los programas pueden generar recordatorios por tiempo o por lectura del medidor, aplicando el vencimiento que ocurra primero.
- Completar una orden de trabajo crea o actualiza una entrada de servicio, resuelve incidencias y recordatorios relacionados y descuenta las piezas utilizadas.
- Property Management aporta órdenes de mantenimiento vinculadas a propiedades/unidades, proveedores, responsables, presupuestos de piezas y mano de obra, documentos y facturas.
- En Property Management, una orden de trabajo puede originar una factura de proveedor vinculada a la orden, con gastos asociados a la propiedad o unidad. Los pagos posteriores se aplican a las facturas y conservan esas dimensiones.
- Accounting permite clasificar ciertas líneas de compra en cuentas de tipo activo fijo, pero en los módulos revisados no se identificó un registro general completo de activos fijos con ciclo de alta, depreciación, revalorización y baja. Esta capacidad requiere estudio específico; no debe darse por cubierta por una cuenta contable ni por el módulo Fleet.
- Las operaciones de Fleet que actualizan varias colecciones se realizan mediante escrituras sucesivas. No constituyen garantía de atomicidad multi-registro y deben mejorarse si se adaptan al núcleo integrado de ContaMovil ++.

### Conciliación y control interno

- Accounting permite importar extractos bancarios CSV y OFX, detectar duplicados y revisar cada línea antes de incorporarla, vincularla a una operación existente o excluirla.
- Las reglas pueden clasificar movimientos por cuenta, dirección, descripción e importe. Las sugerencias de coincidencia consideran cuenta, importe, fecha y documentos pendientes.
- La conciliación bancaria guarda qué operaciones fueron conciliadas y el importe que tenían en ese momento. Si una operación se modifica después, la diferencia puede aparecer como discrepancia en lugar de alterar silenciosamente el cierre histórico.
- La conciliación puede guardarse como borrador, finalizarse y deshacerse en la conciliación más reciente. Si existe una diferencia, el usuario puede seguir investigando o registrar un ajuste contable explícito.
- En los flujos revisados, algunas acciones crean primero una transacción o modifican un gasto y después guardan el vínculo con la línea del extracto o el registro de conciliación. Si el segundo guardado falla, puede quedar un efecto parcial. ContaMovil ++ debe coordinar estos cambios en una única operación persistente.
- POS aporta apertura y cierre diario de caja, fondo inicial, entradas y salidas, ventas en efectivo, pagos divididos, propinas, devoluciones, aperturas de cajón sin venta y conteo final. El cierre conserva una instantánea del resumen esperado y de la diferencia entre efectivo contado y esperado.
- Los errores de caja se corrigen con movimientos compensatorios, no modificando silenciosamente el historial.
- Expense tiene una conciliación independiente que sugiere emparejamientos entre gastos y líneas de extracto según moneda, importe, fecha y comerciante. Cada línea y gasto solo se empareja una vez.
- La conciliación de Expense no es la misma que la conciliación bancaria de Accounting y no comparte su libro mayor; ContaMovil ++ debe evitar esa separación.
- POS y Expense mantienen sus propios datos y flujos de persistencia; no se deben copiar sus dependencias de nube ni convertir sus mecanismos separados en la integración interna del nuevo sistema.

### Límites de reutilización

- Everything contiene aplicaciones separadas y no constituye por sí mismo un sistema empresarial con un único modelo de datos compartido.
- No copiar su separación de datos ni sus dependencias de nube como arquitectura de ContaMovil ++.
- No trasladar su interfaz web ni su stack como sustituto de una aplicación Android nativa.
- Antes de reutilizar código, comprobar licencia, avisos de copyright, dependencias y diferencias entre el fork y el proyecto original.
- La licencia MIT identificada en la raíz del repositorio no debe interpretarse como autorización automática para ignorar licencias particulares de componentes o dependencias.

## 11. Etapas de trabajo propuestas

La secuencia se organiza por dependencias y se detalla en la sección 7Q. No representa un calendario ni aprueba automáticamente todos los módulos.

1. **Fundación Android:** consolidar la base técnica, compatibilidad, CI y seguridad inicial.
2. **Cierre del análisis funcional:** completar mapa, datos maestros, procesos, reglas, jurisdicción y prioridades.
3. **Núcleo común:** identidad, entidades, operaciones, contratos de dominio, auditoría, permisos, idempotencia y recuperación.
4. **Contabilidad General:** plan de cuentas, asientos, mayor, períodos, cierres e informes.
5. **Operaciones esenciales:** ventas, compras, inventario, CxC/CxP, caja y bancos, coordinados de extremo a extremo.
6. **Ampliaciones empresariales:** gastos, activos, costos, impuestos, personal y otras áreas priorizadas.
7. **Capacidades especializadas:** producción, logística, calidad, mantenimiento, CRM, servicios, proyectos, agricultura y otras verticales aprobadas.
8. **Consolidación:** rendimiento, seguridad, migraciones, backups, pruebas integrales, documentación y publicación.
9. **Expansión de plataforma:** evaluar Windows cuando Android esté suficientemente avanzado y consolidado.

Cada etapa requiere criterios de aceptación, pruebas y autorización antes de pasar a una entrega. La lista definitiva de funciones iniciales y futuras permanece pendiente de priorización.

## 12. Estado de la investigación y asuntos pendientes

La auditoría funcional amplia de Everything y el diseño conceptual de áreas sin referencia directa han avanzado. Las áreas estudiadas se documentan en las secciones 6B–6Y y 7A–7R. Esto no significa que todas las funciones estén aprobadas para desarrollo ni que las reglas contables, fiscales o legales estén validadas.

### 12.1. Estudios funcionales documentados
- Compras e Inventario, Ventas y Devoluciones, CxC/CxP, Cierres, Caja/Bancos, Activos, Costos, Personal/Nóminas e Impuestos.
- Comercio exterior, Producción, Logística, Mantenimiento, Proyectos/Contratos, Calidad, Documentos, Seguridad, Informes, Migración, CRM, Servicios y Canales Comerciales.
- Empresas/Sucursales, Datos Maestros, Selección de Personal, Gobierno Corporativo, Gestión Legal sectorial, Comunicación/Agenda, Creación Documental/Firma, Automatización, Registros Configurables, Riesgos/Seguros, Suministros/Energía, Agricultura y Planificación de Demanda.
- Auditoría de cobertura del árbol de aplicaciones de Everything, clasificación de herramientas no empresariales y advertencias de licencias.

### 12.2. Validaciones y decisiones todavía necesarias
1. Definir jurisdicción inicial y validar con especialistas las políticas contables, fiscales, laborales y documentales.
2. Elegir métodos de valoración de inventario, costeo, depreciación y reconocimiento de ingresos.
3. Definir escalas, precisión y redondeo por tipo de dato y operación.
4. Determinar si la primera versión soportará una entidad legal o varias y qué dimensiones organizativas serán obligatorias.
5. Aprobar el catálogo inicial de datos maestros, roles, unidades, conversiones y reglas de deduplicación.
6. Establecer permisos, segregación de funciones, aprobaciones, auditoría, retención y recuperación.
7. Definir períodos, cierres, ajustes, reaperturas y tratamiento de operaciones posteriores al cierre.
8. Decidir el alcance inicial de compras, POS, gastos, activos, impuestos, nóminas y módulos ampliados.
9. Priorizar capacidades de producción, logística, calidad, mantenimiento, CRM, servicios, agricultura y demás verticales según público objetivo.
10. Definir la estructura de navegación, pantallas, formularios, filtros, paneles y pruebas de usabilidad.
11. Cerrar los contratos de dominio, coordinación multi-módulo, idempotencia, atomicidad local y recuperación.
12. Definir formato de backup, migraciones, compatibilidad entre versiones y procedimientos de restauración.
13. Revisar licencias y procedencia de cada dependencia o fragmento de código antes de reutilizarlo.
14. Establecer criterios cuantitativos de rendimiento y matriz de dispositivos Android.
15. Elaborar especificaciones y criterios de aceptación para cada flujo prioritario.

### 12.3. Entregables necesarios antes de la implementación funcional amplia
- Mapa de módulos aprobado, con funciones iniciales, posteriores y futuras.
- Matriz de propiedad de datos y responsabilidades por dominio.
- Matriz de operaciones y efectos entre módulos.
- Catálogo de reglas contables, fiscales, operativas y de autorización.
- Especificación del núcleo común y contratos de dominio.
- Arquitectura de persistencia, seguridad, auditoría, backup y recuperación.
- Arquitectura de navegación y sistema de diseño aplicado.
- Plan de implementación priorizado y plan de pruebas.
- Lista de licencias y dependencias autorizadas.

### 12.4. Estado real del trabajo
- La PR de fundación Android establece una base inicial; no significa que los módulos funcionales estén implementados ni probados en un dispositivo real.
- La documentación funcional es una propuesta de diseño y estudio, no una especificación aprobada de cada módulo.
- No se ha autorizado fusionar las PRs documentales ni la PR de fundación.
- Los temas marcados como pendientes deben resolverse antes de convertirlos en compromisos de una versión.

## 13. Registro de decisiones

| Tema | Decisión o criterio vigente | Estado |
|---|---|---|
| Plataforma inicial | Android primero; Windows más adelante | Definido |
| Funcionamiento | Local, sin dependencia obligatoria de nube | Definido |
| Seguridad e identidad | Base de datos y archivos cifrados, usuarios, sesiones, roles, permisos, aprobaciones, auditoría y recuperación | Cifrado de base de datos definido; resto propuesto y pendiente de especificación |
| Informes y análisis empresarial | Catálogo común, estados financieros, paneles, indicadores operativos, comparativos, previsiones, filtros y exportaciones trazables | Núcleo contable definido; consolidación transversal propuesta y pendiente de especificación |
| Integración, intercambio y migración | Formatos versionados, importación revisada, portabilidad, respaldos verificables y operación local independiente | Propuesta de estudio; alcance y formatos iniciales pendientes |
| CRM y seguimiento comercial | Identidad compartida, oportunidades trazables, actividades, seguimiento y previsiones separadas de los resultados contables | Propuesta de estudio; alcance inicial pendiente |
| Servicios, atención al cliente y posventa | Expediente único de atención, órdenes y visitas trazables, cobertura contractual y efectos operativos/financieros en módulos propietarios | Propuesta de estudio; alcance inicial y separación funcional pendientes |
| Gestión comercial, canales y distribución | Pedido único multicanal, condiciones comerciales versionadas, disponibilidad compartida y entregas trazables | Propuesta de estudio; canales, reglas de precios y alcance inicial pendientes |
| Estructura empresarial y organizativa | Entidad legal como propietaria contable; sucursales y unidades de negocio como dimensiones coordinadas; operaciones intercompañía y consolidación explícitas | Propuesta de estudio; alcance multiempresa pendiente |
| Datos maestros y catálogos | Identidad compartida, roles múltiples, unidades normalizadas, historial de atributos y fusiones auditables | Propuesta de estudio; gobierno de datos pendiente |
| Selección de personal | Proceso trazable desde vacante hasta oferta e incorporación, separado de nómina y expediente laboral | Propuesta de estudio; alcance pendiente |
| Gobierno corporativo | Registro societario y de participaciones separado del patrimonio contable y de la consolidación | Capacidad futura; necesidad y jurisdicción pendientes |
| Comunicación y colaboración | Agenda y tareas vinculadas a registros propietarios; mensajería y reuniones como capacidades opcionales | Propuesta; alcance pendiente |
| Creación documental y firma | Plantillas y formularios versionados; firma con evidencia y validez dependiente de jurisdicción | Propuesta; requisitos jurídicos pendientes |
| Verticales sectoriales | Extensiones agrícolas u otras solo con procesos y público definidos | Investigación futura; sin aprobación de alcance |
| Automatización | Reglas y recurrencias con idempotencia, aprobaciones y registro de ejecución | Propuesta; catálogo y límites pendientes |
| Registros configurables | Tablas auxiliares relacionadas, sin sustituir documentos ni saldos oficiales | Capacidad futura; límites y permisos pendientes |
| Riesgos y seguros | Pólizas, coberturas, siniestros y reclamaciones enlazados con activos y finanzas | Capacidad futura; necesidad pendiente |
| Suministros y energía | Consumos medidos, facturas, distribución de costos e indicadores | Propuesta; alcance pendiente |
| Agricultura y agroindustria | Campañas, parcelas, cultivos, labores, cosecha, trazabilidad y costos | Vertical sectorial; público y alcance pendientes |
| Planificación y reposición | Necesidades netas, políticas de stock y propuestas de abastecimiento | Propuesta; métodos y prioridades pendientes |
| Reutilización de Everything | Aprovechar patrones funcionales y revisar licencias por componente; no trasladar Puter como dependencia | Criterio de auditoría |
| Diseño | Material You / Material 3 | Definido |
| Iconografía | Tabler Icons | Definido |
| Arquitectura funcional | Sistema modular integrado | Definido |
| Contabilidad General | Núcleo contable principal | Definido |
| Navegación | Catálogo de módulos por diseñar; no fijar módulos en una barra inferior limitada | Definido como criterio |
| Datos maestros comunes | Identidad compartida entre módulos | Propuesto como diseño |
| Coordinación multi-módulo | Operaciones coherentes, trazables y protegidas contra duplicados | Definido como requisito |
| Precisión decimal | No imponer dos decimales globales; precisión según el dato | Definido |
| Compras | Evaluar como módulo, sin asumir su inclusión inicial | Pendiente de análisis |
| Costos y presupuestos | Modelo integrado de costos, dimensiones analíticas y presupuestos por definir | Propuesto como diseño; alcance pendiente |
| Personal y Nóminas | Gestión de personal, asistencia, tiempo, nómina y costos laborales coordinados | Propuesto como diseño; alcance pendiente |
| Impuestos y obligaciones fiscales | Modelo tributario común para operaciones, créditos, retenciones, declaraciones y pagos | Propuesto como diseño; jurisdicción y alcance pendientes |
| Comercio exterior | Importaciones/exportaciones, monedas, tipos de cambio y costos puestos en almacén | Propuesta de estudio; necesidad y alcance pendientes |
| Producción y trazabilidad | Fórmulas, órdenes, consumos, lotes, calidad, costos y producto terminado | Propuesta de estudio; actividad y alcance pendientes |
| Logística y gestión de almacenes | Recepción, ubicaciones, reservas, movimientos, preparación, despacho, transporte y devoluciones | Propuesta de estudio; complejidad y alcance pendientes |
| Mantenimiento de activos y equipos | Solicitudes, inspecciones, planes preventivos, averías, órdenes de trabajo, repuestos, costos y ciclo de vida | Propuesta de estudio; alcance y prioridad pendientes |
| Gestión de calidad y control de procesos | Inspecciones, criterios de aceptación, no conformidades, acciones correctivas, trazabilidad y mejora continua | Propuesta de estudio; alcance y prioridad pendientes |
| Gestión documental y archivo empresarial | Expedientes, documentos, versiones, evidencias, búsqueda, conservación y trazabilidad transversal | Propuesta de estudio; alcance y prioridad pendientes |
| Gestión de Proyectos y Contratos | Proyectos, fases, tareas, hitos, entregables, presupuestos, recursos, contratos, obligaciones, certificaciones y rentabilidad | Propuesta de estudio; alcance y prioridad pendientes |
| Gestión de proyectos y contratos | Proyectos, fases, hitos, contratos, recursos, presupuestos, compromisos, avances, certificaciones y rentabilidad | Propuesta de estudio; alcance y prioridad pendientes |

## 14. Mantenimiento del documento

- Actualizar este plan cuando se tome una decisión relevante o concluya una ronda de investigación.
- Mantener separados los acuerdos, las propuestas y los asuntos pendientes.
- Al aprobar una funcionalidad para una versión, trasladar su definición detallada a una especificación propia cuando sea necesario.
- No utilizar este documento como sustituto de pruebas, decisiones técnicas documentadas o criterios de aceptación.
- Registrar los cambios importantes para que la evolución del proyecto pueda entenderse sin depender del historial del chat.
## 15. Matriz preliminar de alcance funcional por versiones

**Estado: propuesta de priorización para discusión; no constituye aprobación definitiva del alcance de la primera versión.** La matriz traduce los estudios funcionales en una secuencia viable, manteniendo desde el inicio la arquitectura integrada y evitando construir módulos aislados.

### 15.1. Criterios para priorizar

La clasificación debe considerar conjuntamente:

- **Valor operativo:** si la capacidad permite registrar y completar una actividad empresarial real.
- **Dependencias:** si otras funciones necesitan sus datos, reglas o servicios.
- **Integridad económica:** si omitirla produciría saldos, existencias o informes incoherentes.
- **Complejidad y riesgo:** esfuerzo de implementación, validación contable/legal, rendimiento y recuperación.
- **Utilidad transversal:** cuántos módulos se benefician de una capacidad compartida.
- **Viabilidad Android:** operación local, consumo moderado de recursos y compatibilidad con el dispositivo de referencia.
- **Evolución segura:** posibilidad de ampliar la función sin migraciones destructivas ni duplicación de datos.

Una capacidad no debe aplazarse únicamente porque su interfaz pueda desarrollarse más tarde. Si constituye una dependencia del modelo de datos, del registro económico o de la seguridad, su fundamento debe diseñarse desde el núcleo.

### 15.2. Primera versión funcional — propuesta

El objetivo sería entregar una solución Android local que permita administrar operaciones esenciales y reflejar sus consecuencias en una contabilidad coherente. No se pretende reproducir en la primera entrega todas las funciones avanzadas descritas en este documento.

| Área | Capacidades mínimas propuestas | Dependencias y límites iniciales |
|---|---|---|
| Fundación y configuración | Inicio, configuración general, identidad de la entidad, preferencias regionales y parámetros básicos | Una configuración inicial sencilla; multiempresa y consolidación no se presuponen |
| Datos maestros | Terceros con roles de cliente/proveedor, productos y servicios, unidades, cuentas, categorías y medios de pago | Identidad compartida; evitar catálogos independientes por módulo |
| Contabilidad General | Plan de cuentas, comprobantes, asientos, partida doble, diario, mayor, balance de comprobación y estados básicos | Fuente oficial de saldos contables; reglas y reportes sujetos a validación de jurisdicción |
| Períodos y control | Fechas contables, períodos, bloqueo básico de períodos cerrados, ajustes y reversos trazables | Cierre avanzado, expedientes y doble aprobación quedan para una ampliación |
| Ventas y facturación | Clientes, documentos de venta, líneas, descuentos, impuestos configurables básicos, vencimientos y estados | No implica POS ni gestión multicanal avanzada |
| Cuentas por cobrar | Saldos, cobros parciales, aplicaciones a documentos, anticipos y créditos no aplicados | Un cobro debe afectar documento, tesorería y contabilidad sin duplicarse |
| Inventario esencial | Catálogo de artículos inventariables, existencias por almacén, entradas, salidas, ajustes y consulta de movimientos | Sin WMS avanzado, planificación MRP ni producción industrial |
| Compras y recepción esenciales | Registro de compras/recepciones y vínculo con proveedor, existencias, costo y obligación cuando corresponda | Se propone solo el flujo mínimo que haga coherente el abastecimiento; no aprobar todavía un módulo de Compras completo |
| Cuentas por pagar | Obligaciones de proveedor, vencimientos, pagos parciales y aplicaciones | Vinculadas a facturas y documentos de origen |
| Caja y Bancos | Cuentas financieras, cobros, pagos, transferencias, movimientos y saldos | Arqueo avanzado, extractos automáticos y conciliación bancaria avanzada pueden esperar |
| Gastos | Registro y clasificación de gastos, vínculo con medio de pago y cuenta contable | Flujos complejos de reembolso y aprobación para etapas posteriores |
| Auditoría operativa | Historial de operaciones, referencias de origen, anulaciones, correcciones e identificación de duplicados | Registro central desde el inicio; controles avanzados de gobierno para etapas posteriores |
| Informes esenciales | Diario, mayor, balance de comprobación, saldos por cobrar/pagar, ventas, compras básicas y existencias | Informes reproducibles desde los registros oficiales; no mantener totales paralelos |
| Seguridad y continuidad | Cifrado, bloqueo de acceso, respaldo/restauración verificados y migraciones de esquema | Usuarios múltiples, permisos granulares y aprobaciones avanzadas según diseño y validación |
| Experiencia Android | Material You, navegación global, búsqueda, formularios, listados, filtros y estados claros | Interfaz compacta y optimizada para dispositivos modestos; sin diseñar todavía una plataforma Windows paralela |

**Condición de integridad:** una venta de artículos no se considerará terminada si actualiza la factura pero deja sin resolver los efectos de inventario, cobro/cuenta por cobrar y contabilidad que correspondan. La misma regla se aplicará a compras, recepciones, pagos, gastos, devoluciones y correcciones.

### 15.3. Ampliación posterior — propuesta

Estas capacidades se incorporarían después de que los flujos esenciales funcionen de extremo a extremo y existan pruebas de integridad, rendimiento y recuperación.

| Área | Ampliaciones previstas | Requisito previo |
|---|---|---|
| Tesorería avanzada | Arqueos y sesiones de caja, extractos, reglas de conciliación, coincidencias, conciliaciones guardadas y reversión controlada | Movimientos financieros y referencias de origen consolidados |
| Ventas avanzadas | Pedidos, entregas, listas de precios, promociones, devoluciones complejas, crédito comercial y canales | Venta, inventario, cobros e impuestos básicos estables |
| Compras ampliadas | Solicitudes, órdenes, comparaciones, recepciones parciales, mercancía en tránsito, discrepancias y devoluciones a proveedor | Flujo básico de proveedor, recepción, inventario y CxP |
| Inventario avanzado | Lotes, vencimientos, números de serie, transferencias detalladas, reservas, conteos avanzados y valoración configurable | Movimientos y costos esenciales confiables |
| Activos fijos | Registro de activos, componentes, altas, depreciación, deterioro, bajas y conciliación contable | Compras, contabilidad, costos y políticas de depreciación definidos |
| Costos y presupuestos | Centros de costo, distribución indirecta, presupuestos versionados, ejecución y desviaciones | Dimensiones y fuentes de costos estables |
| Impuestos ampliados | Créditos fiscales, retenciones, libros, declaraciones, rectificaciones y calendario | Jurisdicción, normativa y reglas validadas |
| Seguridad organizativa | Usuarios, roles configurables, permisos por alcance, separación de funciones y aprobaciones | Modelo de entidad, sucursal y auditoría consolidado |
| Informes ampliados | Paneles, comparaciones, antigüedad, análisis por dimensiones, tendencias y exportación | Definiciones oficiales de indicadores y datos confiables |
| CRM y seguimiento comercial | Prospectos, oportunidades, actividades, tareas, previsiones y posventa | Terceros compartidos y ciclo comercial estable |
| Documentos y expedientes | Plantillas, adjuntos, versiones, evidencias, búsqueda y archivo | Identidad documental, permisos y respaldo |
| Automatización | Recordatorios, recurrencias, reglas, aprobaciones y acciones controladas | Eventos, estados, idempotencia y auditoría |
| Sucursales y unidades operativas | Asignación de operaciones, almacenes, cajas, permisos e informes por dimensión | Modelo organizativo y reglas contables definidas |

### 15.4. Capacidades futuras o especializadas

No deben condicionar la primera versión ni introducir complejidad en el núcleo antes de demostrar una necesidad concreta:

- Punto de Venta especializado y operación de múltiples terminales.
- Producción industrial, fórmulas multinivel, planificación de capacidad y producción en proceso.
- Logística avanzada, WMS, picking, packing, transporte y prueba de entrega.
- Gestión de calidad industrial, muestreo, no conformidades y acciones correctivas avanzadas.
- Mantenimiento preventivo/predictivo de equipos e instalaciones.
- Gestión integral de proyectos, contratos, certificaciones y recursos.
- Nóminas completas y gestión laboral sujeta a normativa.
- Comercio exterior, importaciones, exportaciones y expedientes aduaneros.
- Agricultura, agroindustria, campañas, parcelas, cultivos, ganadería y activos biológicos.
- Gestión de riesgos, pólizas, siniestros, suministros y consumos especializados.
- Gobierno corporativo, participaciones y gestión legal sectorial.
- Integraciones externas, API, conectores bancarios y automatizaciones externas.
- Plataforma Windows, a evaluar después de consolidar Android.

Que una capacidad aparezca aquí no significa que se descarte: significa que su desarrollo dependerá de prioridades, usuarios objetivo, validación normativa y madurez de sus dependencias.

### 15.5. Dependencias funcionales que no se deben romper

La secuencia de implementación debe respetar, como mínimo, estas relaciones:

1. **Datos maestros → operaciones:** clientes, proveedores, productos, unidades, cuentas y medios de pago deben tener identidades comunes antes de que los módulos creen sus propios documentos.
2. **Núcleo de operaciones → módulos:** toda operación relevante debe disponer de identidad, origen, estado, validaciones, trazabilidad, idempotencia y mecanismo de recuperación.
3. **Contabilidad → efectos económicos:** las reglas de contabilización deben recibir hechos confirmados de los módulos propietarios, sin volver a registrar la misma operación.
4. **Ventas → inventario / CxC / tesorería / contabilidad:** cada efecto debe originarse en la venta y coordinarse según el tipo de operación.
5. **Compras y recepción → inventario / CxP / costos / contabilidad:** recepción física, factura, obligación y pago son hechos distintos, relacionados por referencias.
6. **Cobros y pagos → documentos / caja-bancos / contabilidad:** la aplicación financiera y el movimiento de tesorería deben conservar vínculo y evitar duplicidad.
7. **Devoluciones y correcciones → operación original:** conservar el documento inicial, las cantidades/importes revertidos y el historial.
8. **Informes → registros oficiales:** los informes deben derivarse de fuentes propietarias y mostrar el origen de sus cifras.
9. **Cierres → todos los módulos afectados:** el control de períodos debe considerar las operaciones y efectos coordinados, no solo el asiento.
10. **Seguridad y auditoría → toda operación sensible:** no deben añadirse al final como una capa aislada.

### 15.6. Límites y supuestos que requieren aprobación

Antes de congelar el alcance inicial deben resolverse explícitamente:

- **Jurisdicción inicial definida:** Cuba. La primera versión se orientará a la actividad económica y empresarial cubana; las normas contables, fiscales, documentales y operativas concretas deberán investigarse y validarse antes de implementarse.
- **Expansión futura:** otros países y jurisdicciones podrán incorporarse posteriormente, sin asumir que sus reglas son equivalentes a las cubanas.
- Si la primera versión atenderá una sola entidad legal o varias.
- Si se necesita operar con sucursales desde la primera entrega o basta con preparar el modelo para incorporarlas después.
- Qué documentos de venta, compra y cobro son obligatorios y qué numeraciones requieren.
- Método de valoración de inventario y tratamiento de costos.
- Impuestos, tasas, exenciones, retenciones y reglas de redondeo.
- Tratamiento de operaciones en efectivo, banco, crédito, anticipos y saldos no aplicados.
- Alcance mínimo de devoluciones, anulaciones, ajustes y cierres.
- Qué datos y saldos históricos deben poder migrarse.
- Modelo de usuarios: uso individual inicial o varios usuarios/dispositivos.
- Necesidad real de impresión, PDF, escáner, lector de códigos y periféricos en la primera entrega.
- Criterios medibles de rendimiento y aceptación en el dispositivo de referencia.

No se debe resolver ninguno de estos puntos mediante supuestos ocultos. Si una decisión depende de normativa local, se documentará y validará antes de implementarla.

### 15.7. Puertas de aprobación para congelar la primera versión

La matriz solo podrá convertirse en alcance aprobado cuando:

1. Se confirme el público y tipo de entidad al que se dirige la primera versión, tomando Cuba como jurisdicción inicial ya definida.
2. Se acuerden jurisdicción, documentos y políticas contables esenciales.
3. Se revisen los flujos completos de venta, compra/recepción, cobro, pago, gasto, devolución y cierre.
4. Se compruebe que cada flujo tiene propietario de datos, efectos, referencias y reglas de reversión.
5. Se establezcan las capacidades obligatorias de seguridad, respaldo y recuperación.
6. Se estimen las dependencias y el tamaño de cada entrega.
7. El usuario apruebe expresamente la clasificación definitiva.

Hasta superar estas puertas, las tablas de esta sección deben leerse como una recomendación estructurada para decidir, no como una promesa de implementación ni como autorización para empezar todos los módulos.

### 15.8. Enfoque jurisdiccional: Cuba primero, expansión posterior

**Definido:** la primera etapa comercial y funcional estará enfocada en la actividad económica y empresarial en Cuba. La expansión a otros países se contempla como una etapa posterior, no como parte del alcance inmediato.

Este enfoque debe reflejarse en el producto de la siguiente manera:

- **Adaptación inicial a Cuba:** investigar y documentar el marco contable, tributario, laboral, monetario, documental y de funcionamiento empresarial aplicable al público objetivo. No se incorporarán reglas legales por intuición ni se tratarán ejemplos como normas oficiales.
- **Validación normativa:** antes de implementar cálculos, libros, declaraciones, numeraciones o documentos con efectos legales, verificar las disposiciones vigentes y sus fuentes oficiales, registrar fecha de consulta, ámbito de aplicación y versión normativa.
- **Núcleo común separado de las reglas locales:** mantener las operaciones, identidades, saldos, trazabilidad y coordinación entre módulos en un modelo común; las particularidades de cada jurisdicción deben residir en reglas y configuraciones identificables, no dispersarse como condiciones rígidas por toda la aplicación.
- **Perfil jurisdiccional:** preparar una estructura versionada para parámetros locales, como moneda y precisión, calendario y períodos, impuestos, documentos y numeraciones, cuentas/reglas contables, reportes y formatos. Su contenido inicial se definirá con el estudio de Cuba.
- **Sin anticipar complejidad innecesaria:** diseñar puntos de extensión y evitar dependencias rígidas de una sola jurisdicción, pero no desarrollar ahora paquetes fiscales de otros países ni retrasar la primera versión por requisitos internacionales todavía desconocidos.
- **Expansión controlada:** cada nuevo país requerirá un estudio propio, fuentes oficiales, reglas versionadas, pruebas específicas y validación de sus documentos e informes. No se copiará automáticamente la configuración cubana ni se mezclará la normativa de distintas jurisdicciones.
- **Compatibilidad histórica:** los documentos y operaciones confirmados deberán conservar el perfil y la versión de reglas con que fueron registrados, para que una actualización normativa no altere silenciosamente los resultados históricos.

La arquitectura debe ser suficientemente flexible para crecer, pero la primera entrega debe resolver de forma fiable el contexto cubano definido como objetivo inicial.


### 15.9. Nomencladores contables configurables e intercambio CSV

**Definido como requisito funcional:** ContaMovil ++ permitirá importar y exportar nomencladores de cuentas mediante archivos CSV, con compatibilidad orientada a ContaMovil. Esta capacidad busca facilitar la migración y reutilización de planes de cuentas y evitar que la aplicación obligue a todas las entidades a utilizar un catálogo único preinstalado.

#### Principios

- **El nomenclador pertenece a la entidad:** cada entidad podrá adoptar, adaptar y mantener su propio plan de cuentas, dentro de las disposiciones que le resulten aplicables.
- **Catálogo de referencia, no imposición:** el sistema podrá ofrecer nomencladores de referencia por actividad o régimen, pero serán opcionales y no reemplazarán la configuración adoptada por la entidad.
- **Compatibilidad con ContaMovil:** estudiar y documentar el formato CSV real que utilice ContaMovil cuando exista o se confirme. No declarar compatibilidad exacta de columnas, separadores o codificación hasta contrastarla con archivos reales de exportación/importación. Mientras tanto, diseñar un formato CSV documentado de ContaMovil ++ y un mecanismo de correspondencia de campos.
- **Intercambio portable:** exportar las cuentas y sus relaciones de forma que puedan volver a importarse, conservando códigos, nombres, jerarquía y atributos relevantes.
- **No confundir intercambio con integración interna:** CSV será un medio de migración, respaldo selectivo e interoperabilidad externa; no será el mecanismo por el que se comuniquen los módulos dentro de la aplicación.

#### Datos que debe poder representar el intercambio

Como mínimo, estudiar la correspondencia de estos campos, según estén disponibles en el formato de origen:

- Código de cuenta, conservado como texto para no perder ceros iniciales ni formatos como cuenta.subcuenta.
- Nombre o denominación.
- Tipo y naturaleza contable.
- Nivel jerárquico y código de la cuenta padre.
- Indicador de aceptación de movimientos.
- Estado activa/inactiva.
- Límite superior de rango, cuando la cuenta represente un rango normativo.
- Identificador o referencia de origen y metadatos de norma/versión, cuando proceda.

La identidad local de la cuenta no deberá depender de un ID numérico interno del archivo de origen. Se estudiará el código como clave de correspondencia, con controles de unicidad y tratamiento de cambios de código.

#### Flujo de importación propuesto

1. Seleccionar el archivo CSV y detectar su formato, codificación, delimitador y encabezados.
2. Mostrar una vista previa de las filas y permitir asignar columnas cuando el formato no sea reconocido.
3. Validar campos obligatorios, códigos duplicados, tipos/naturalezas incompatibles, jerarquía, ciclos, cuentas padre inexistentes y reglas de movimientos.
4. Clasificar el resultado por altas, actualizaciones, coincidencias sin cambios, conflictos y filas rechazadas.
5. Permitir elegir una política explícita para conflictos; nunca sobrescribir de manera silenciosa.
6. Confirmar la importación como una operación controlada y dejar constancia de su resultado.
7. Ofrecer un informe de errores que permita corregir el archivo y repetir el proceso.

#### Protección de la contabilidad existente

- No eliminar cuentas con asientos o movimientos asociados.
- No cambiar silenciosamente códigos, jerarquías, naturaleza ni atributos que alteren la interpretación de registros históricos.
- Si una cuenta ya tiene movimientos, los cambios incompatibles deberán bloquearse o resolverse mediante una operación explícita y trazable, conservando la referencia histórica.
- La importación deberá ser transaccional: ante un fallo que impida completar la operación, no dejar el nomenclador parcialmente aplicado.
- La repetición del mismo archivo no deberá duplicar cuentas; se definirá una política idempotente y un resumen de diferencias.
- La exportación no incluirá saldos ni movimientos como si fueran atributos del nomenclador, salvo que un formato separado lo requiera expresamente.

#### Compatibilidad y pruebas pendientes

- Obtener y analizar archivos CSV reales de ContaMovil, si el proyecto ofrece esa función, para confirmar columnas, orden, separador, codificación, comillas, saltos de línea y representación de valores vacíos.
- Contrastar el modelo de datos de ContaMovil con el modelo común de ContaMovil ++. La entidad actual de cuenta contempla código, nombre, tipo, naturaleza, nivel, cuenta padre, aceptación de movimientos, estado y límite de rango; la correspondencia exacta deberá validarse.
- Probar importación y exportación de ida y vuelta, incluyendo acentos, comas, comillas, ceros iniciales, códigos con subcuentas, rangos, jerarquías y archivos grandes.
- Definir cómo se representarán extensiones propias de cada entidad sin perderlas al exportar a un formato más limitado.
- Mantener un formato versionado y documentado para ContaMovil ++, sin impedir la lectura de variantes compatibles futuras.

**Hallazgo de compatibilidad con ContaMovil (revisión del repositorio original):** el código consultado contiene `PlanBase.kt`, con nomencladores iniciales estatal y no estatal, y `CuentaEntity`, con código, nombre, tipo, naturaleza, nivel, cuenta padre, aceptación de movimientos, estado y rango. También existen CSV de investigación normativa bajo `docs/datos/`, pero no se encontró una función de la aplicación que exporte o importe el plan de cuentas en CSV. Por tanto, esos archivos documentales no se deben presentar como formato de intercambio oficial de ContaMovil. La compatibilidad deberá basarse inicialmente en la correspondencia con el modelo de cuentas y confirmarse cuando se disponga de un archivo de intercambio real producido por ContaMovil. Si no existe tal formato, ContaMovil ++ ofrecerá un perfil de importación compatible con sus campos y documentará claramente sus límites.

**Estado:** requisito funcional definido; formato exacto, reglas de correspondencia y experiencia de importación/exportación pendientes de análisis. No implica implementar ahora la función ni aprobar un nomenclador cubano único para todas las entidades.


### 15.10. Segmentación preliminar del marco contable cubano por tipo de entidad

**Estado: investigación preliminar; requiere validación jurídica y delimitación del público inicial.** El producto no debe asumir que todas las organizaciones cubanas comparten un único nomenclador o el mismo conjunto de obligaciones.

| Segmento / régimen | Referencia normativa identificada | Implicación preliminar para ContaMovil ++ |
|---|---|---|
| Actividad empresarial y sector cooperativo agropecuario/no agropecuario | Resolución 494/2016, modificada por la Resolución 407/2019 | Es una base de referencia para el perfil empresarial cubano, sujeta a comprobar modificaciones y ámbito vigente antes de publicar un catálogo normativo dentro de la app. |
| MIPYMES | Resolución 351/2021, que remite a las NCIF y al nomenclador de la actividad empresarial y autoriza el uso de la cuenta 600 Patrimonio para determinados movimientos de aportaciones de socios | Requiere un perfil que contemple sus particularidades y la evolución posterior de su marco legal; no basta con asumir que toda entidad no estatal tiene idéntico régimen. |
| Trabajadores por cuenta propia | Resolución 272/2024, que diferencia obligaciones según ingresos anuales y deroga la Resolución 346/2021 | No se debe asignar automáticamente el nomenclador empresarial. El diseño deberá contemplar un régimen basado en registros de ingresos y gastos para los casos previstos y un tratamiento contable sujeto a las especificidades aplicables para los demás. |
| Unidades presupuestadas y contabilidad gubernamental | Sección VI del Manual de NCIF y disposiciones específicas, incluida la Resolución 39/2023 sobre Clasificador por Objeto del Gasto | Mantener separados el nomenclador de cuentas y los clasificadores presupuestarios; no mezclarlos en un único catálogo de cuentas empresariales. |
| Otros sectores y regímenes especiales | Disposiciones sectoriales y excepciones propias | No incorporar plantillas hasta identificar usuarios, normas, autorizaciones y alcance real. |

#### Consecuencias para el diseño

- La configuración inicial deberá identificar la naturaleza y el régimen de la entidad antes de proponer un nomenclador, reglas de contabilización o informes.
- Los perfiles normativos serán seleccionables y versionados; una plantilla no se presentará como legalmente válida para una entidad sin comprobar su ámbito.
- El usuario podrá importar su propio nomenclador y adaptar las cuentas permitidas, manteniendo controles y trazabilidad.
- Las reglas obligatorias, cuentas de uso restringido, subcuentas obligatorias y formatos de informes deberán distinguirse de las cuentas auxiliares que la entidad puede abrir.
- Los clasificadores presupuestarios, centros de costo y dimensiones analíticas no deben confundirse con el código de cuenta contable.
- La aplicación no debe certificar por sí sola el cumplimiento normativo ni afirmar que un sistema está certificado cuando no exista evidencia de esa certificación.

#### Fuentes iniciales para continuar la validación

- Resolución 494/2016, GOC-2016-977-EX39: https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf
- Resolución 407/2019, GOC-2019-871-O78: https://www.cibercuba.com/s/gacetaoficial/resolucion-407-de-2019-de-ministerio-de-finanzas-y-precios
- Resolución 351/2021, GOC-2021-794-O94: https://www.cibercuba.com/s/gacetaoficial/resolucion-351-de-2021-de-ministerio-de-finanzas-y-precios
- Resolución 272/2024, GOC-2024-454-O78: https://www.cibercuba.com/s/gacetaoficial/resolucion-272-de-2024-de-ministerio-de-finanzas-y-precios
- Resolución 39/2023, GOC-2023-270-EX20: https://www.cibercuba.com/s/gacetaoficial/resolucion-39-de-2023-de-ministerio-de-finanzas-y-precios

Estas referencias permiten orientar la investigación, pero antes de convertirlas en reglas de producto se debe verificar el texto íntegro, las modificaciones posteriores, la vigencia, el ámbito subjetivo y las disposiciones complementarias en la Gaceta Oficial y, cuando proceda, mediante criterio de la autoridad competente.

### 15.11. Perfil de referencia para la investigación inicial: empresa estatal y UEB

**Decisión de planificación:** comenzar la validación funcional y normativa tomando como primer caso de referencia una empresa estatal cubana y sus Unidades Empresariales de Base (UEB). Esta prioridad permite estudiar un entorno empresarial concreto y contrastar los flujos integrados con operaciones reales.

**Límite de esta decisión:** seleccionar este perfil como primer caso de estudio no significa excluir a las MIPYMES, cooperativas u otras entidades, ni aprobar que la primera versión atienda exclusivamente a empresas estatales. El público definitivo y el alcance de lanzamiento deberán aprobarse después de comparar necesidades, normativa, complejidad y reutilización del núcleo común.

#### Objetivos del caso de referencia

- Comprender la relación entre la empresa, sus UEB, establecimientos, almacenes, cajas, bancos y centros de costo.
- Determinar qué operaciones se registran en la empresa y cuáles se originan o ejecutan en una UEB, conservando la responsabilidad y trazabilidad.
- Estudiar cómo se consolidan los registros y reportes sin duplicar operaciones ni perder el detalle por unidad.
- Identificar qué datos maestros y nomencladores son comunes y cuáles pueden requerir adaptación por entidad o unidad.
- Comprobar cómo se aplican los documentos, numeraciones, períodos, autorizaciones y cierres en una estructura con varias unidades.
- Validar los flujos de ventas, servicios, inventario, recepción, cobros, pagos, gastos y contabilización según las actividades que efectivamente realice la entidad.

#### Preguntas de investigación pendientes

1. ¿Qué alcance de registros auxiliares o contabilidad descentralizada puede asignarse a cada UEB sin confundirla con una persona jurídica ni presumir que emite estados financieros propios? La posibilidad y sus límites deben validarse con las normas contables vigentes.
2. ¿Qué operaciones puede iniciar, aprobar, contabilizar o anular cada UEB y cuáles requieren autorización central?
3. ¿Cómo se identifican los documentos: numeración única empresarial, series por unidad o combinación configurable?
4. ¿Qué cuentas y subcuentas son comunes y cuáles se habilitan según actividad, unidad o necesidad de análisis?
5. ¿Cómo se manejan las transferencias internas, entregas entre almacenes, servicios entre unidades y saldos recíprocos?
6. ¿Qué reportes se requieren por UEB, por empresa y consolidados, y cómo se reconcilian?
7. ¿Qué períodos, cierres y ajustes son centrales y cuáles pueden gestionarse por unidad?
8. ¿Qué requisitos de conectividad, trabajo sin conexión, intercambio y sincronización existen si varias unidades utilizan dispositivos distintos?

#### Criterios de diseño que se deben preservar

- El modelo común debe distinguir entidad legal, unidad organizativa, establecimiento, almacén, caja/banco y centro de costo; no deben tratarse como conceptos intercambiables.
- Cada operación tendrá un propietario y una unidad de origen cuando corresponda, además de las referencias necesarias para consolidar sin duplicar.
- Los permisos y responsabilidades podrán asignarse por entidad, unidad y función, sin convertir cada UEB en una base de datos aislada por defecto.
- El nomenclador podrá compartirse, especializarse o asignarse según reglas explícitas; las cuentas y sus códigos no se impondrán de forma universal.
- La consolidación deberá respetar las reglas contables aplicables y distinguir movimientos internos de operaciones con terceros.
- La arquitectura no debe exigir conectividad permanente ni asumir sincronización multiusuario antes de que se estudien sus riesgos y necesidades.

**Estado:** caso de referencia seleccionado para la siguiente fase de investigación. Modelo organizativo, reglas normativas, alcance multi-UEB y prioridad definitiva de lanzamiento continúan pendientes de validación.

### 15.12. Actualización normativa del sistema empresarial estatal cubano (corte: 28/12/2026)

**Hallazgo normativo de alta prioridad:** la investigación identificó el Decreto-Ley 120/2026 “Del Sistema Empresarial Estatal Cubano”, publicado en la Gaceta Oficial No. 72 Ordinaria de 2 de septiembre de 2026 (GOC-2026-479-O72). Entró en vigor a los siete días de su publicación y derogó expresamente el Decreto-Ley 34/2021, además de otras disposiciones anteriores del sistema empresarial. Por tanto, el Decreto-Ley 34/2021 no debe tratarse como marco vigente para definir la organización de las empresas estatales y sus UEB.

#### Implicaciones organizativas para el modelo del producto

- La empresa es el sujeto con personalidad jurídica propia, adquirida mediante la inscripción correspondiente, y responde por sus obligaciones con su patrimonio conforme a la legislación.
- La empresa puede crear unidades empresariales de base como unidades organizativas internas sin personalidad jurídica propia.
- La empresa determina las funciones, facultades y límites de actuación de cada UEB.
- El sistema debe representar la empresa como entidad jurídica y las UEB como unidades organizativas subordinadas, sin convertirlas automáticamente en empresas, sucursales jurídicas o contribuyentes independientes.
- Se podrán estudiar registros auxiliares, centros de responsabilidad, almacenes, cajas, presupuestos y dimensiones por UEB, pero no se presumirá que una UEB tiene contabilidad legal independiente, emite estados financieros propios o cumple obligaciones tributarias separadas.
- Las empresas y grupos empresariales deben poder representarse sin confundir grupo empresarial, empresa, filial, sociedad mercantil y unidad organizativa sin personalidad jurídica.
- El artículo 39 exige a la empresa garantizar su contabilidad, registrar las operaciones económicas y financieras, emitir estados financieros conforme a las NCIF, conservar documentos primarios y registros contables y entregar la información exigida.

#### Normativa complementaria identificada en la misma Gaceta

La Gaceta Oficial No. 72 Ordinaria de 2 de septiembre de 2026 incluye, además del Decreto-Ley 120/2026:

- **Resolución 170/2026 del Ministerio de Finanzas y Precios (GOC-2026-480-O72):** aprueba el procedimiento financiero y tributario para el sistema empresarial estatal. Su ámbito comprende empresas estatales, filiales, sociedades mercantiles, MIPYMES estatales y grupos empresariales.
- **Resolución 1/2026 del Instituto Nacional de Activos Empresariales Estatales (GOC-2026-481-O72):** regula movimientos organizativos y objeto social en el sistema empresarial estatal.
- **Resolución 2/2026 del mismo Instituto (GOC-2026-482-O72):** regula el sistema de relaciones financieras del sistema empresarial estatal con el Estado.
- **Resolución 3/2026 (GOC-2026-483-O72):** regula la organización, integración y funcionamiento de las Juntas de Gobierno como órganos auxiliares ejecutivos del INAEE y del representante del propietario territorial.

La Resolución 170/2026 establece, entre otros asuntos, provisiones obligatorias y voluntarias, provisión para cuentas incobrables, reserva para pérdidas y contingencias, aportes por rendimiento de la inversión estatal, dividendos, financiamiento de inversiones, política de depreciación y amortización y declaración jurada de ingresos no tributarios. Estas reglas requieren traducirse en capacidades y controles configurables, no en cálculos dispersos dentro de módulos.

**Vigencia diferenciada:** la Resolución 170/2026 entra en vigor el 1 de enero de 2027. La propia norma establece un tratamiento transitorio para el cierre de las operaciones fiscales del año 2026, que se realiza conforme al procedimiento anterior indicado en su disposición transitoria. ContaMovil ++ deberá poder distinguir la versión normativa aplicable al período y evitar aplicar anticipadamente la nueva regla a períodos anteriores.

#### Relación con la contabilidad descentralizada y las UEB

La Norma Cubana de Contabilidad No. 11 “Estados Financieros Consolidados”, aprobada por la Resolución 120/2021, contempla empresas estatales y sociedades mercantiles de capital 100 % cubano que hayan optado por descentralizar su contabilidad hacia UEB subordinadas, así como OSDE con UEB subordinadas y contabilidad descentralizada. La norma incluye requisitos para consolidación y eliminación de operaciones recíprocas.

El nuevo Decreto-Ley 120/2026 modifica el marco organizativo y deroga el Decreto-Ley 34/2021. Por ello, antes de reutilizar sin cambios las reglas de la NCC No. 11, debe verificarse su vigencia, compatibilidad y aplicación tras la reforma de 2026, especialmente en cuanto a la autorización de las UEB para emitir estados financieros y a la transición de unidades que tenían facultades concedidas bajo el régimen anterior.

La disposición transitoria tercera del Decreto-Ley 120/2026 establece un plazo de 180 días, contado desde su entrada en vigor, para que las empresas que poseen unidades organizativas sin personalidad jurídica autorizadas a pagar impuesto sobre utilidades y distribuir utilidades las transformen en empresa filial o MIPYME; una vez transcurrido el plazo, quedan sin efecto las facultades concedidas en virtud del Decreto-Ley 34/2021. No se debe extrapolar esta regla a todas las UEB: su supuesto es específico y debe comprobarse caso por caso.

#### Consecuencias funcionales para ContaMovil ++

1. Incorporar una estructura organizativa jerárquica: grupo empresarial (cuando corresponda) → empresa → UEB y otras unidades internas.
2. Separar claramente identidad jurídica, unidad organizativa, centro de costo/responsabilidad, almacén, caja, cuenta bancaria y establecimiento.
3. Permitir asignar operaciones a una UEB y consultar resultados por unidad, manteniendo la titularidad legal y contable de la empresa cuando corresponda.
4. Configurar facultades delegadas y límites de autorización por unidad, usuario, importe, tipo de operación y período.
5. Mantener trazabilidad de operaciones internas entre unidades y distinguirlas de operaciones con terceros.
6. Diseñar informes por UEB y consolidados a nivel de empresa, con reglas de conciliación y eliminación de operaciones recíprocas cuando sean legalmente aplicables.
7. Versionar las reglas financieras y tributarias por fecha de vigencia, entidad y régimen.
8. Mantener como pendiente el modelo exacto de contabilidad descentralizada y emisión de estados financieros por UEB hasta validar las normas complementarias.

9. Incorporar, cuando corresponda, el seguimiento de movimientos organizativos que impliquen traspasos de unidades, activos, derechos y obligaciones, con fecha efectiva, documentos de aprobación y saldos de apertura/cierre.
10. Estudiar el soporte de reservas, aportes, financiamiento común, distribución de utilidades y anticipos a trabajadores como procesos financieros sujetos a aprobación y normativa específica; no deben confundirse con gastos ordinarios ni automatizarse sin parámetros y autorizaciones.
11. Mantener el gobierno corporativo y las Juntas de Gobierno como conceptos de organización y aprobación, diferenciados de los roles operativos y permisos cotidianos de la empresa.



#### Lectura funcional de las normas complementarias

- La **Resolución 1/2026** exige tratar los movimientos organizativos como eventos formales: creación, fusión, traspaso, traslado de actividades, transformación, escisión, extinción y cambios de objeto social. Los traspasos pueden incluir recursos, derechos y obligaciones; por tanto, el sistema debe conservar balances, documentos de aprobación, inventarios de activos y fecha de vigencia del movimiento.
- La **Resolución 2/2026** desarrolla las relaciones financieras con el Estado, la distribución de utilidades después de impuestos, reservas voluntarias y fondos de financiamiento común, entre otros aspectos. Su Anexo I enumera destinos posibles de reservas y sus anexos incluyen modelos e información de distribución de utilidades. Son procesos de período, aprobación y rendición de cuentas, no simples campos de configuración.
- La **Resolución 3/2026** regula las Juntas de Gobierno: su composición, designación, funciones, acuerdos, actas y rendición de cuentas. Para ContaMovil ++, esto es referencia para capacidades futuras de gobierno, expediente de acuerdos y flujos de aprobación; no implica que el producto deba implementar un módulo de Junta de Gobierno en la primera versión.

La Resolución 170/2026 y la Resolución 2/2026 establecen que sus disposiciones entran en vigor el 1 de enero de 2027. La Resolución 3/2026 entra en vigor a los siete días de su publicación. Las fechas de vigencia deben mantenerse separadas por norma.

#### Fuentes normativas para la siguiente revisión

- Gaceta Oficial No. 72 Ordinaria, 2 de septiembre de 2026, que contiene el Decreto-Ley 120/2026 y las Resoluciones 170/2026, 1/2026, 2/2026 y 3/2026: https://www.cibercuba.com/s/gacetaoficial/pdf/goc-2026-o72.pdf
- Decreto-Ley 120/2026, ficha y texto: https://www.cibercuba.com/s/gacetaoficial/decreto-ley-120-de-2026-de-consejo-de-estado
- Resolución 120/2021, Norma Cubana de Contabilidad No. 11: https://www.cibercuba.com/s/gacetaoficial/resolucion-120-de-2021-de-ministerio-de-finanzas-y-precios

**Estado:** el Decreto-Ley 120/2026 y la Resolución 170/2026 han sido localizados y revisados en el texto de la Gaceta Oficial. La Resolución 170/2026 tiene vigencia desde el 1 de enero de 2027. La compatibilidad de las normas contables previas, especialmente la NCC No. 11, las disposiciones complementarias posteriores y los detalles de los clasificadores y nomencladores contables continúan pendientes de validación. Este estudio no constituye dictamen jurídico ni certificación de cumplimiento.

### 15.13. Hallazgos del modelo de cuentas de ContaMovil y criterios de interoperabilidad

**Fuente examinada:** repositorio público `DenovanHS09/ContaMovil`, rama principal consultada durante esta revisión. Se estudiaron la entidad `CuentaEntity`, el DAO, el repositorio, `PlanBase.kt`, la entidad de versiones normativas y los documentos del nomenclador.

#### 15.13.1. Modelo de cuenta identificado

El modelo de ContaMovil representa, entre otros, estos atributos:

| Atributo | Uso observado | Tratamiento propuesto en ContaMovil ++ |
|---|---|---|
| Código | Identificador contable visible | Texto obligatorio; preservar ceros iniciales, puntos y formato |
| Nombre | Denominación de la cuenta | Texto obligatorio, independiente del nombre normativo de referencia |
| Tipo | Clasificación general (activo, pasivo, patrimonio, ingreso, gasto, producción, cierre) | Campo explícito o clasificación de dominio equivalente; no inferirlo solo del código |
| Naturaleza | Deudora, acreedora o mixta | Campo explícito y validado según perfil/regla |
| Nivel | Profundidad del árbol | Puede calcularse a partir de la jerarquía; validar consistencia |
| Cuenta padre | Relación jerárquica mediante ID local | En intercambio usar código del padre, nunca el ID interno |
| Acepta movimientos | Distingue cuentas de registro y cuentas agrupadoras | Conservar como regla contable explícita |
| Activa | Estado de uso | Conservar; desactivar no equivale a eliminar |
| Código hasta | Límite superior de rangos normativos | Campo opcional de rango, separado del código real de la cuenta |

La entidad original usa un identificador numérico local y relaciones por ID. Esos valores no son portables entre instalaciones. La interoperabilidad debe reconstruir las relaciones mediante códigos y generar identificadores internos nuevos al importar.

#### 15.13.2. Nomenclador de referencia frente al plan adoptado por la entidad

El código original construye planes iniciales mediante `PlanBase.kt` y ofrece variantes `ESTATAL` y `NO_ESTATAL`. El repositorio también mantiene información de versiones normativas y archivos de investigación del nomenclador.

ContaMovil ++ deberá separar explícitamente:

1. **Catálogo normativo:** referencia versionada de cuentas, códigos, denominaciones, naturaleza, ámbito, norma de origen y vigencia.
2. **Plan de cuentas de la entidad:** conjunto realmente adoptado, con sus códigos, nombres, jerarquías, cuentas auxiliares, estados y configuraciones.
3. **Reglas de contabilización:** asociación de operaciones y hechos económicos con cuentas y dimensiones, según el perfil y la política aprobada.
4. **Historial de cambios:** versiones, equivalencias, reclasificaciones, sustituciones y fechas de aplicación.

La plantilla inicial podrá copiarse o adaptarse, pero después el plan de la entidad será independiente. Una actualización del catálogo normativo no deberá modificar silenciosamente el plan activo ni los asientos históricos.

#### 15.13.3. Formatos CSV y compatibilidad

La investigación no encontró en la aplicación ContaMovil una función de importación/exportación CSV del plan de cuentas. Los archivos CSV localizados en `docs/datos/` forman parte de la investigación documental del nomenclador y no prueban que exista un formato CSV de intercambio de la aplicación.

Por tanto, se adoptará esta estrategia:

- **Perfil de importación ContaMovil:** aceptar la estructura de campos que representa el modelo de cuenta original, con un asistente de correspondencia de columnas y validación. No se afirmará que reproduce un formato oficial de exportación de la aplicación hasta obtener un archivo real.
- **Formato nativo ContaMovil ++:** definir un CSV versionado y documentado que preserve todos los atributos portables, relaciones por código y metadatos de perfil cuando proceda.
- **Exportación de compatibilidad:** permitir generar un CSV simplificado con los campos que el modelo original pueda representar, advirtiendo qué metadatos no viajan en ese formato.
- **Compatibilidad de ida y vuelta:** probar importación → exportación → reimportación, incluyendo códigos con ceros iniciales, subcuentas, rangos, jerarquías y caracteres acentuados.
- **Separación de datos:** el CSV del nomenclador no incluirá asientos, saldos ni movimientos. La migración de comprobantes y saldos iniciales será un proceso diferente, con sus propias validaciones y conciliación.

#### 15.13.4. Reglas de seguridad para importar y actualizar

- El código se tratará como texto, nunca como número, para no perder ceros iniciales ni separadores.
- Los códigos duplicados, padres inexistentes, ciclos jerárquicos y combinaciones incompatibles se informarán antes de aplicar cambios.
- Una coincidencia por código no autoriza a reemplazar automáticamente el nombre, la naturaleza, el tipo ni la jerarquía.
- La importación distinguirá altas, coincidencias, actualizaciones seguras, conflictos y registros rechazados.
- Las cuentas con movimientos no se eliminarán ni se reclasificarán silenciosamente. Los cambios sensibles requerirán un procedimiento explícito, trazable y con tratamiento de los registros históricos.
- Los códigos que cambien deberán conservar una tabla de equivalencias entre código anterior y nuevo, con motivo, fecha efectiva y aprobación.
- La operación de importación será transaccional y repetible sin duplicar cuentas.
- La exportación deberá poder generar una copia del plan de cuentas de la entidad sin exponer movimientos ni información financiera ajena al catálogo.

#### 15.13.5. Decisiones funcionales resultantes

- **Definido:** cada entidad tendrá un plan de cuentas propio y editable; no estará obligada a utilizar permanentemente una plantilla predefinida.
- **Definido:** los catálogos normativos serán referencias versionadas y seleccionables, no sustitutos automáticos del plan adoptado.
- **Definido:** importación y exportación CSV serán funciones de intercambio, no mecanismos de integración interna entre módulos.
- **Propuesto:** mantener perfiles de importación para ContaMovil y para el CSV nativo de ContaMovil ++.
- **Pendiente:** conseguir un archivo real exportado por ContaMovil, si existe una vía o versión que lo produzca, para confirmar encabezados, codificación, delimitadores y semántica exacta.
- **Pendiente:** definir si el CSV de compatibilidad debe incluir campos adicionales mediante columnas opcionales o si se ofrecerá un segundo archivo de metadatos para evitar pérdida de información.
- **Pendiente:** validar la correspondencia entre variantes estatal/no estatal del modelo original y los perfiles normativos vigentes, sin asumir que esos dos nombres cubren todos los regímenes.

**Estado:** análisis del modelo original completado a nivel de código consultado; diseño funcional de interoperabilidad definido como dirección; formato real de intercambio CSV de ContaMovil no localizado y pendiente de confirmación.

### 15.14. Certificación y condiciones de utilización del sistema contable-financiero en Cuba

**Hallazgo normativo crítico:** la Resolución 351/2021 del Ministerio de Finanzas y Precios dispone que los sistemas contables-financieros soportados sobre tecnologías de la información y las comunicaciones utilizados por las MIPYMES para procesar su contabilidad tienen que estar certificados. Por tanto, la compatibilidad contable y la calidad técnica del producto no bastan, por sí solas, para afirmar que ContaMovil ++ está habilitado para su explotación por ese segmento.

La investigación preliminar del procedimiento de certificación identifica la Resolución 166/2017 del Ministerio de Comunicaciones y los requisitos de seguridad, calidad y adaptación a las normas contables cubanas. La información pública de CubaTrámite describe dictámenes especializados de seguridad, calidad y adaptación contable, evaluación por una comisión interministerial y emisión del certificado. Sin embargo, antes de establecer el procedimiento aplicable al proyecto deberán verificarse en fuentes oficiales la vigencia de estas disposiciones, las autoridades actualmente competentes, los formularios, requisitos técnicos, plazos y condiciones para un producto Android local/offline.

#### Consecuencias para el proyecto

- No presentar el producto como sistema contable certificado ni afirmar que puede utilizarse legalmente por MIPYMES para procesar su contabilidad hasta obtener evidencia formal de la certificación aplicable.
- Incorporar desde el diseño requisitos verificables de seguridad, trazabilidad, control de acceso, protección de datos, auditoría, respaldo, recuperación, calidad, documentación y correspondencia con las NCIF.
- Mantener manual de usuario, manual de explotación, documentación de arquitectura, datos de prueba y registro de versiones como entregables del ciclo de desarrollo.
- Evaluar la posibilidad de auditoría técnica y dictámenes externos antes de decidir el modelo de distribución y comercialización.
- Determinar si la certificación se exige de igual manera a cada modalidad de distribución, instalación y actualización; no asumir que el funcionamiento local/offline exime del requisito.
- Mantener separada la obligación normativa del segmento MIPYME de las condiciones aplicables a empresas estatales y otros actores; el ámbito debe comprobarse para cada perfil.
- Incluir la certificación como puerta de lanzamiento para los segmentos donde sea exigible, no como una tarea documental que pueda posponerse después de publicar el sistema.

#### Preguntas pendientes de validación oficial

1. ¿La Resolución 166/2017 y sus anexos continúan vigentes sin modificaciones relevantes?
2. ¿Qué organismo y comisión son actualmente competentes para recibir y emitir la certificación?
3. ¿Qué entidades están autorizadas a emitir los dictámenes de seguridad, calidad y adaptación contable?
4. ¿Qué exigencias actuales aplican a una aplicación Android local, cifrada y sin servidor central?
5. ¿Cómo se clasifican las versiones mayores, menores y correctivas a efectos de certificación o renovación?
6. ¿Qué condiciones se aplican a la distribución gratuita, de código abierto o sin comercialización directa?
7. ¿Qué obligaciones de impresión anual, conservación de registros y soporte electrónico resultan aplicables al tipo de entidad y modalidad de explotación?

**Estado:** requisito de certificación para MIPYMES identificado en la Resolución 351/2021; procedimiento técnico y jurídico actual pendiente de confirmación oficial. No constituye dictamen jurídico ni afirmación de certificación del producto.


### 15.15. Estudio del uso y contenido de las cuentas: criterios funcionales y reglas de contabilización

**Fuentes principales examinadas:** Anexo No. 2 de la Resolución 494/2016 del Ministerio de Finanzas y Precios, publicado en la Gaceta Oficial No. 39 Extraordinaria de 5 de diciembre de 2016; modificaciones incorporadas por la Resolución 407/2019, publicada en la Gaceta Oficial No. 78 Ordinaria de 11 de octubre de 2019.

El Anexo No. 2 desarrolla el significado económico de las cuentas y describe, para cada grupo o cuenta, los hechos que producen débitos y créditos, así como los análisis auxiliares que deben mantenerse. La propia Resolución 494/2016 advierte que las exigencias de revelación de las Normas Cubanas de Contabilidad prevalecen sobre el uso y contenido descritos en el nomenclador. En consecuencia, las reglas aquí estudiadas deben interpretarse junto con las NCIF aplicables y la versión normativa correspondiente al período.

#### 15.15.1. Estructura general del clasificador y grupos estudiados

El clasificador diferencia, entre otros, los siguientes grandes grupos funcionales:

- Activos, incluidos activos circulantes, de largo plazo, activos fijos, otros activos y cuentas reguladoras.
- Pasivos, separados en circulantes y de largo plazo.
- Patrimonio o capital contable, con tratamientos que varían según el tipo de entidad.
- Gastos de producción y otras cuentas relacionadas con costos.
- Cuentas nominales deudoras y acreedoras, que recogen gastos, costos, ingresos, devoluciones y otros resultados del período.
- Cuentas de orden y cuentas de carácter transitorio o regulador, cuyo uso depende de su finalidad y de las reglas aplicables.

La estructura no debe confundirse con un plan universal que todas las entidades deban utilizar sin adaptación. El catálogo normativo y el plan realmente adoptado por cada entidad deben permanecer diferenciados.

#### 15.15.2. Activos: representación y seguimiento

El Anexo contempla efectivo en caja, efectivo en bancos y otras instituciones, inversiones temporales, efectos y cuentas por cobrar, anticipos, adeudos de organismos y del Presupuesto del Estado, inventarios, producción terminada, producción para insumo o autoconsumo, activos fijos y otros recursos.

Los ejemplos estudiados muestran reglas de movimiento distintas según la naturaleza del activo:

- **Efectivo en caja:** se debita al crear o aumentar fondos y al recibir cobros; se acredita por utilización, disminución o cancelación de fondos y por depósitos bancarios.
- **Efectivo en bancos:** se debita por depósitos y se acredita por extracciones y pagos. Su análisis se realiza por cuentas bancarias.
- **Cuentas por cobrar a corto plazo:** se debitan por facturas o certificaciones emitidas y se acreditan por cobros, cancelaciones y reclasificaciones previstas.
- **Anticipos a justificar:** se debitan al conceder anticipos y se acreditan al liquidarlos.
- **Ingresos acumulados por cobrar:** se debitan por ingresos devengados pendientes de cobro al cierre del período y se acreditan al cobrarlos.
- **Inventarios:** sus movimientos dependen de la clase de recurso; entradas, sobrantes, consumos, ventas, bajas, mermas, roturas y traspasos no deben tratarse como un único movimiento genérico.

**Consecuencias funcionales:**

1. Caja y bancos necesitan cuentas y fondos diferenciados, conciliación, arqueo, movimientos vinculados y seguimiento por moneda y cuenta bancaria.
2. Clientes y cobros necesitan relacionar cada saldo con tercero, factura/documento, vencimiento, cobros parciales, cancelaciones y litigios cuando proceda.
3. Inventarios necesita identificar producto, almacén, ubicación, unidad de medida, cantidad, costo, tipo de movimiento y documento de origen.
4. Los anticipos deben tener responsable, finalidad, importe entregado, comprobantes y liquidación; no se deben confundir automáticamente con gastos definitivos.
5. Los ingresos devengados aún no facturados requieren un proceso distinto de la factura emitida y de la cuenta por cobrar comercial ordinaria.

#### 15.15.3. Pasivos: obligaciones y estados documentales

El clasificador distingue sobregiros, efectos por pagar, cuentas por pagar a corto y largo plazo, cobros anticipados, depósitos recibidos, obligaciones con el Presupuesto del Estado, nóminas, retenciones, préstamos, gastos acumulados y provisiones.

La regla funcional debe reconocer que una obligación puede atravesar diferentes estados sin dejar de ser la misma obligación económica. Por ello:

- El pasivo debe vincularse al proveedor, beneficiario o tercero correspondiente.
- Debe conservarse el documento que origina la obligación, su importe, vencimiento, pagos parciales y saldo.
- Los anticipos recibidos de clientes y los cobros por cuenta de terceros no deben confundirse con ingresos realizados.
- Las nóminas y retenciones necesitan desglose por trabajador, concepto y beneficiario, además de su posterior liquidación.
- Los préstamos requieren seguimiento por contrato, calendario, vencimiento, intereses y pagos.
- Las provisiones requieren método, fundamento, período, cálculo, revisión y reversión o aplicación documentada.

#### 15.15.4. Dimensiones auxiliares exigidas por el contenido de las cuentas

El estudio confirma que el análisis auxiliar no es idéntico para todas las cuentas. Según el caso, el nomenclador exige o describe análisis por:

- Cliente y documento de obligación.
- Proveedor, beneficiario o tercero.
- Cuenta bancaria.
- Contrato o asociación económica.
- Documento emitido, cobrado o pendiente.
- Clasificación del recurso o concepto tributario.
- Unidad, órgano, organismo, grupo empresarial, sector cooperativo o persona natural.
- Sistema Armonizado de Clasificación de Productos (SACLAP), en la cuenta de ventas de bienes con destino a la exportación.

**Criterio de diseño propuesto:** cada cuenta o regla de contabilización podrá declarar dimensiones auxiliares obligatorias, opcionales y no aplicables. La validación se realizará al registrar el hecho económico, evitando tanto la ausencia de datos requeridos como la imposición indiscriminada de campos que no corresponden a esa cuenta.

Las dimensiones organizativas —empresa, UEB, centro de costo, almacén, caja o establecimiento— deberán mantenerse separadas de las dimensiones de terceros y documentos. Una dimensión organizativa no sustituye el análisis por cliente o contrato cuando la norma lo exige.

#### 15.15.5. Cuentas reguladoras, provisiones y reclasificaciones

El clasificador incluye cuentas reguladoras de activos y provisiones, por ejemplo, provisiones para cuentas incobrables y cuentas relacionadas con depreciación, desgaste o amortización. Su función puede ser minorar o ajustar el valor presentado de un activo sin borrar el costo o saldo bruto que lo originó.

Por tanto, el sistema debe diferenciar:

- Valor bruto del activo o derecho.
- Cuenta reguladora asociada.
- Importe de depreciación, amortización, desgaste o provisión acumulado.
- Gasto o efecto del período.
- Reversión, baja o aplicación de la provisión.
- Valor neto que se presenta en los estados financieros.

No se debe implementar la provisión como una simple edición del saldo de la cuenta por cobrar ni reducir el costo histórico del activo sin conservar su trazabilidad.

#### 15.15.6. Costos, producción y resultado

El clasificador contempla cuentas de producción en proceso, producción propia para insumos, reparaciones e inversiones con medios propios, gastos asociados a la producción, costo de ventas de la producción y costo de ventas de mercancías.

Las reglas estudiadas indican que determinados costos pueden registrarse provisionalmente durante el mes a costo planificado o precio fijo de registro, siempre que se efectúen los ajustes necesarios al cierre para reflejar el costo real. Los saldos de cuentas nominales de costo se cancelan al final del ejercicio contra la cuenta de resultado, conforme al tratamiento aplicable.

**Consecuencias funcionales:**

1. Distinguir inventario de materiales, producción en proceso, producción terminada y mercancías para la venta.
2. Mantener trazabilidad desde el consumo de materiales y otros costos hasta la producción obtenida y su posterior salida.
3. Permitir métodos y bases de costo compatibles con la normativa y la política autorizada de la entidad.
4. Diferenciar costo planificado, costo provisional y costo real, con ajustes identificables y auditables.
5. No calcular el costo de ventas como una simple resta de existencias cuando el método aplicable exige acumulación y distribución de costos.
6. Mantener las reglas de cierre y transferencia de saldos en procesos controlados, fechados y reversibles mediante asientos correctivos.

#### 15.15.7. Patrimonio y particularidades por tipo de entidad

El clasificador incluye cuentas de inversión estatal y otras cuentas patrimoniales para determinados perfiles, así como un grupo de capital contable indicado expresamente para entidades no estatales, sociedades mercantiles, entidades cooperativas y sector privado.

Esto refuerza que el sistema no debe presentar una estructura patrimonial idéntica para todos los perfiles. El plan de cuentas, los formularios, los procesos de distribución de utilidades, reservas y aportaciones deben seleccionarse según la forma organizativa, el régimen y la normativa vigente.

Las operaciones entre dependencias y las cuentas transitorias requieren tratamiento especial: deben permitir identificar la operación interna, su contraparte, su posterior conciliación y el cierre de saldos cuando corresponda. No deben utilizarse como cuentas genéricas para ocultar diferencias sin resolver.

#### 15.15.8. Modificación de 2019: litigios, sentencias firmes y exportaciones

La Resolución 407/2019 modificó los anexos de la Resolución 494/2016 e incorporó, entre otras, las siguientes cuentas:

- **350 — Cuentas por Cobrar con Sentencia Firme:** se reconoce cuando existe sentencia firme y el importe no ha podido cobrarse; se analiza por cliente y documento de obligación.
- **576 — Efectos por Pagar en Litigio:** recoge efectos por pagar en fase de reclamación o litigio entre entidades sin trámite ante tribunales.
- **577 — Cuentas por Pagar en Litigio:** cuenta incorporada en el nomenclador para obligaciones reclamadas en litigio.
- **578 — Efectos por Pagar Protestados.**
- **579 — Cuentas por Pagar en Proceso Judicial:** recoge obligaciones cuyo proceso reclamatorio se encuentra ante tribunal.
- **580 — Cuentas por Pagar con Sentencia Firme:** obligaciones reconocidas por sentencia firme que aún no han podido pagarse.
- **914 — Ventas de Bienes con destino a la Exportación:** se analiza por SACLAP, cliente y documento, con subcuentas para productores y exportadores.

La modificación establece además el desglose de los saldos de estas cuentas en las notas a los estados financieros y su presentación en las partidas correspondientes de la proforma del Estado de Situación.

**Consecuencia funcional:** el sistema debe distinguir reclamación extrajudicial, litigio, proceso judicial y sentencia firme como estados documentados, no como simples etiquetas intercambiables. Las reclasificaciones deben conservar la cuenta anterior, la nueva, el documento que justifica el cambio, la fecha efectiva y el historial. La resolución de un litigio o el cobro/pago posterior debe actualizar la obligación o derecho sin perder el expediente de origen.

#### 15.15.9. Reglas automatizables y reglas configurables

**Candidatas a validación automática:**

- Naturaleza deudora, acreedora o mixta y sentido ordinario de los movimientos.
- Exigencia de tercero, documento, contrato u otra dimensión declarada obligatoria.
- Jerarquía y aceptación de movimientos de las cuentas.
- Coherencia entre cuenta, perfil de entidad y período de vigencia.
- Integridad de los vínculos entre documento de origen, movimiento auxiliar y asiento.
- Control de saldos, duplicación, reversos y reclasificaciones.
- Cierre de cuentas nominales y verificación de cuentas transitorias cuando proceda.

**Aspectos que requieren configuración o decisión de la entidad:**

- Plan de cuentas realmente adoptado y sus subcuentas internas.
- Correspondencia entre productos, servicios, operaciones y cuentas.
- Centros de costo, unidades y dimensiones adicionales aplicables.
- Método de costo, depreciación, amortización y provisiones dentro del marco permitido.
- Reglas de autorización, materialidad y tratamiento de operaciones especiales.
- Perfil contable, régimen y normas aplicables a cada entidad y período.

La automatización no debe sustituir el juicio contable cuando la norma exige estimación, evaluación, autorización o revelación.

#### 15.15.10. Requisitos funcionales derivados para el núcleo contable

1. Mantener un catálogo normativo versionado, separado del plan de cuentas adoptado.
2. Permitir que cada cuenta defina naturaleza, tipo, jerarquía, aceptación de movimientos, vigencia y dimensiones auxiliares requeridas.
3. Mantener reglas de contabilización vinculadas a eventos económicos y documentos de origen, no únicamente a pantallas o módulos.
4. Permitir que una misma operación genere varios asientos o efectos coordinados cuando corresponda, sin duplicar el hecho económico.
5. Conservar el detalle auxiliar y la trazabilidad necesaria para explicar cada saldo.
6. Gestionar reclasificaciones y correcciones mediante operaciones documentadas, sin modificar silenciosamente asientos históricos.
7. Generar informes y estados financieros desde los saldos y dimensiones verificables, respetando la norma vigente del período.
8. Mantener notas y desgloses requeridos por las normas, incluyendo saldos litigiosos y otras revelaciones específicas.
9. Aplicar reglas distintas según perfil de entidad, sin convertir las particularidades de una forma organizativa en reglas universales.
10. Permitir auditoría desde el saldo presentado hasta el asiento, documento, operación y módulo de origen.

#### 15.15.11. Límites del estudio y asuntos pendientes

- El análisis realizado constituye una primera lectura funcional de grupos y ejemplos de cuentas; no representa todavía una transcripción ni una validación exhaustiva de las 85 páginas del Anexo No. 2.
- Debe completarse el examen cuenta por cuenta, incluyendo activos fijos, pasivos, patrimonio, cuentas de orden, cuentas nominales, cierres y particularidades sectoriales.
- Deben verificarse todas las modificaciones posteriores a 2019 y las normas que alteren uso, contenido, clasificación o revelación de las cuentas.
- Debe revisarse la compatibilidad del clasificador de 2016 y sus modificaciones con el marco normativo cubano vigente a partir de 2026/2027, especialmente para el sistema empresarial estatal.
- Las reglas contables concretas deberán validarse frente a las NCIF y proformas de estados financieros aplicables al perfil y período; no se debe implementar basándose exclusivamente en la descripción aislada de una cuenta.
- La configuración de reglas y dimensiones no implica que el producto esté certificado ni sustituye el proceso de certificación identificado en la sección 15.14.

**Estado:** primera fase del estudio funcional del Anexo No. 2 completada a nivel de estructura, grupos y criterios transversales. Los requisitos derivados se incorporan como dirección de diseño; no se consideran implementación ni aprobación automática del alcance de la primera versión.

#### Fuentes normativas consultadas

- Resolución 494/2016 del MFP, Gaceta Oficial No. 39 Extraordinaria, 5 de diciembre de 2016, GOC-2016-977-EX39. PDF de la Gaceta: https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf
- Resolución 407/2019 del MFP, Gaceta Oficial No. 78 Ordinaria, 11 de octubre de 2019, GOC-2019-871-O78. Texto de consulta: https://www.cibercuba.com/s/gacetaoficial/resolucion-407-de-2019-de-ministerio-de-finanzas-y-precios


### 15.16. Matriz funcional detallada de activos circulantes: tesorería, derechos de cobro y existencias

**Base normativa:** Anexo No. 2 de la Resolución 494/2016 del MFP, en particular las cuentas 101–119, 120–149, 146–163, 173–180 y 183–209. Esta matriz constituye una descomposición funcional inicial; la aplicación definitiva de cada cuenta y subcuenta deberá contrastarse con las modificaciones normativas, las NCIF y el perfil de entidad correspondiente.

#### 15.16.1. Caja: cuentas 101 a 108

El Anexo describe el efectivo y valores mantenidos en las cajas de la entidad, incluidos fondos para pagos menores, cambios, fondos fijos y cobros pendientes de depósito. También contempla determinados valores y medios prepagados que la norma incluye en estas cuentas.

**Requisitos funcionales derivados:**

- Cada caja tendrá identidad, ubicación, moneda, responsable, estado y, cuando proceda, fondo fijo autorizado.
- Los movimientos deberán clasificarse como apertura/aumento de fondo, cobro, pago, devolución, depósito bancario, transferencia, ajuste autorizado u otro tipo permitido.
- El saldo se derivará de movimientos confirmados; no se editará directamente.
- El arqueo comparará saldo teórico con efectivo y valores contados, registrando diferencias, explicación, responsable y aprobación.
- Un depósito bancario deberá relacionar la salida de caja con el ingreso bancario, conservando un único identificador de operación.
- Los cheques, sellos, tarjetas prepagadas y bonos que se mantengan bajo este tratamiento deberán distinguirse del efectivo físico mediante tipos de instrumento y cantidades/valores específicos.

#### 15.16.2. Bancos y otras instituciones: cuentas 109 a 119

El clasificador incluye fondos depositados en cuentas bancarias en moneda nacional o extranjera y otros recursos depositados en instituciones autorizadas, excluidas las inversiones temporales. El análisis debe realizarse por cuentas bancarias.

**Requisitos funcionales derivados:**

- Catálogo de cuentas bancarias por entidad, institución, moneda, titularidad, destino y estado.
- Registro de depósitos, transferencias, extracciones, pagos, comisiones, intereses y ajustes, conforme al marco aplicable.
- Importación o captura de extractos bancarios, conciliación por fecha, importe, referencia y cuenta.
- Identificación de movimientos pendientes, duplicados, no identificados y diferencias de conciliación.
- Transferencias entre cuentas propias como operación única con movimientos vinculados de salida y entrada; no tratarlas como ingreso y gasto.
- Conservación del documento bancario y del vínculo con el comprobante contable.

#### 15.16.3. Inversiones temporales: cuentas 120 a 129

Representan la utilización temporal de efectivo libre en instrumentos negociables y disponibles para atender pasivos circulantes, incluyendo depósitos a plazo y valores negociables conforme a la normativa aplicable.

**Requisitos funcionales derivados:**

- Registrar instrumento, entidad emisora/depositaria, contrato, fecha de adquisición, vencimiento, importe, moneda y condiciones.
- Diferenciar inversión temporal de efectivo disponible y de inversión permanente.
- Controlar vencimientos, cobros, renovaciones, ventas y documentación de respaldo.
- No presumir que todo depósito o valor financiero es una inversión temporal: la clasificación dependerá de sus características y finalidad.

#### 15.16.4. Efectos por cobrar: cuentas 130 a 133

Incluyen documentos mercantiles de crédito pendientes de cobro, como letras de cambio y pagarés aceptados. Se analizan por las subcuentas obligatorias y por cliente. El débito corresponde a la recepción del documento; el crédito, al cobro, cancelación o reclasificación por litigio/protesto según proceda.

**Requisitos funcionales derivados:**

- Expediente del efecto: tipo, número, librador, aceptante, cliente, importe, moneda, emisión, vencimiento, endosos y estado.
- Seguimiento de cartera, vencimientos, cobros, protestos, litigios y cancelaciones.
- Relación con la factura u obligación que dio origen al efecto, evitando duplicar el derecho de cobro.
- Reclasificación documentada cuando el estado jurídico cambie.

#### 15.16.5. Cuentas por cobrar a corto plazo: cuentas 135 a 139

Registran importes facturados por ventas de productos y mercancías, servicios prestados, trabajos ejecutados y certificaciones de avance de obras. Deben analizarse por clientes y por cada documento emitido y cobrado. El débito corresponde a la factura/certificación; el crédito, al cobro, cancelación o reclasificación prevista.

**Requisitos funcionales derivados:**

- Auxiliar por tercero y documento individual, no solo por saldo total de cliente.
- Aplicación de cobros completos y parciales a uno o varios documentos, con saldo pendiente calculado.
- Gestión de vencimientos, antigüedad, acuerdos de pago, notas de crédito y cancelaciones.
- Relación con facturación, servicios, obras y cobros mediante referencias estables.
- Clasificación de la subcuenta obligatoria según la contraparte (por ejemplo, dentro/fuera del órgano u organismo, grupo empresarial, sector cooperativo o persona natural) cuando el perfil y nomenclador aplicables lo exijan.
- La condición de litigio, protesto o sentencia debe quedar documentada y provocar el tratamiento contable autorizado; no basta una etiqueta libre.

#### 15.16.6. Pagos por cuenta de terceros: cuenta 140

Recoge pagos realizados por la entidad a cuenta de terceros según la legislación vigente. Se analiza por cliente y documento; se debita al recibirse las facturas/certificaciones y se acredita al refacturarse, cancelarse o reclasificarse conforme a las reglas aplicables.

**Requisito funcional:** mantener tercero beneficiario, tercero al que se repercute el pago, documento original, comprobante de pago, documento de refacturación y saldo pendiente de recuperar. No clasificar automáticamente estos importes como gasto propio.

#### 15.16.7. Anticipos a suministradores: cuentas 146 a 149

Representan pagos a proveedores por productos, mercancías, trabajos o servicios que se recibirán posteriormente, respaldados por contratos o pactos aceptados. Se debitan al pagar anticipadamente y se acreditan al recibir bienes/servicios o al obtener reintegros.

**Requisitos funcionales derivados:**

- Registrar anticipo por proveedor, contrato, orden/documento, importe, moneda, fecha y finalidad.
- Aplicar anticipos total o parcialmente a recepciones y facturas posteriores.
- Mantener saldo no aplicado y controlar reintegros, vencimientos y diferencias.
- Evitar que el anticipo se convierta automáticamente en inventario, gasto o cuenta por pagar antes de que ocurra el hecho económico correspondiente.
- Separar anticipos ordinarios a proveedores de anticipos específicos del proceso inversionista (cuentas 150–152) y materiales anticipados (153).

#### 15.16.8. Anticipos a justificar: cuentas 161 a 163

Recogen anticipos entregados a trabajadores para financiar gastos administrativos u operacionales durante comisiones de servicio. Se debitan al concederlos y se acreditan al liquidarlos.

**Requisitos funcionales derivados:**

- Responsable, motivo, comisión/actividad, importe, moneda, fecha de entrega y plazo de liquidación.
- Registro de comprobantes, gastos aceptados, devolución de sobrantes y saldos pendientes.
- Flujo de revisión y aprobación de la liquidación.
- Seguimiento de anticipos vencidos y prohibición de cerrar el expediente sin justificar o documentar el saldo.

#### 15.16.9. Ingresos acumulados por cobrar: cuentas 173 a 180

Recogen ingresos devengados pendientes de cobro al cierre del período, incluidos intereses, rentas, almacenaje, comisiones y servicios prestados pendientes de facturación. Se debitan por el devengo pendiente y se acreditan por el cobro.

**Requisito funcional:** permitir un proceso de devengo y cierre que identifique servicio/contrato, período, cálculo, evidencia de prestación, importe, tercero y posterior facturación o cobro. Debe distinguirse del registro de una factura ya emitida.

#### 15.16.10. Inventarios: cuentas 183 a 209

El Anexo diferencia materias primas y materiales (183), combustibles y lubricantes (184), partes y piezas de repuesto (185), envases y embalajes (186), útiles y herramientas (187), producción terminada (188), mercancías para la venta (189), categorías especializadas (190–195), producción para insumo o autoconsumo (196), otros inventarios (205–207), inventarios ociosos (208) e inventarios de lento movimiento (209).

**Requisitos funcionales comunes:**

- Existencias por artículo, unidad de medida, almacén/ubicación, lote o serie cuando corresponda, moneda y costo.
- Movimientos con documento de origen, fecha efectiva, responsable, cantidad, valoración y motivo.
- Entradas, salidas, devoluciones, transferencias, sobrantes, faltantes, mermas, roturas, deterioro, bajas y ajustes aprobados.
- Diferenciar existencias físicas, existencias en tránsito y bienes bajo custodia de terceros.
- Conciliar auxiliares de inventario con cuentas de control contable.
- Preservar el historial de costo y de cada movimiento; nunca corregir existencias mediante edición silenciosa del saldo.

**Particularidades identificadas:**

- **183 Materias primas y materiales:** incluye recursos para la actividad, materiales de oficina, limpieza, ferretería, eléctricos y semielaborados. Las salidas pueden destinarse a producción, servicios, administración, ventas o bajas; el motivo de consumo determina el tratamiento contable.
- **184 Combustibles y lubricantes:** requiere tipo de combustible, unidad, almacenamiento, destino/consumo y controles de deterioro, mermas y faltantes.
- **185 Partes y piezas de repuesto:** debe relacionarse con mantenimiento, reparación, activos y, cuando corresponda, fabricación o recuperación de piezas.
- **186 Envases y embalajes:** puede requerir control de envases retornables entregados a clientes y su devolución contractual.
- **187 Útiles y herramientas:** el Anexo requiere diferenciar los que permanecen en almacén de los que están en uso y contempla métodos de desgaste; el sistema debe vincular entrega, custodio, ubicación, puesta en uso y baja.
- **188 Producción terminada:** registra productos elaborados por la entidad y entregados al almacén de terminados; debe enlazarse con órdenes/lotes de producción, costo, recepción de producción, venta y traslado interno.
- **189 Mercancías para la venta:** pueden controlarse a precio de adquisición o de venta; cuando se utilice precio de venta, el Anexo indica el uso de la cuenta reguladora de descuentos comerciales e impuestos. El método elegido debe afectar de forma coherente valoración, recargos, descuentos y costo de ventas.
- **190–195:** categorías sectoriales o de destino específico (medicamentos, materiales de estudio, vestuario y lencería, alimentos, mercancías de importación y exportación). No deben imponerse a entidades para las que no correspondan.
- **196 Producción para insumo o autoconsumo:** requiere identificar producción propia destinada a consumo interno y su transferencia a procesos o actividades de apoyo.
- **208–209:** requieren identificar bienes ociosos y de lento movimiento, con informes y decisiones de disposición, traslado o recuperación; no deben confundirse con una baja automática del inventario.

#### 15.16.11. Separación entre auxiliar operativo y mayor contable

Se establece como criterio de diseño que los módulos operativos mantienen el detalle que necesitan —movimientos de caja/banco, documentos por cobrar, anticipos, artículos y movimientos de almacén— mientras el mayor contable conserva los asientos y saldos de las cuentas. Ambos niveles se relacionan mediante identificadores de operación, documento y asiento.

El saldo de una cuenta de control deberá poder conciliarse con su auxiliar. Una diferencia no se resolverá alterando uno de los saldos, sino mediante un proceso de investigación, ajuste autorizado y trazabilidad.

#### 15.16.12. Escenarios mínimos de aceptación funcional

1. Crear un fondo de caja, registrar un cobro, efectuar un pago y comprobar el saldo y el arqueo.
2. Depositar efectivo en banco y comprobar que caja disminuye y banco aumenta mediante una operación vinculada.
3. Registrar una transferencia entre dos cuentas bancarias propias y comprobar que no genera ingreso ni gasto.
4. Emitir una factura a crédito, registrar dos cobros parciales y comprobar el saldo pendiente por documento y cliente.
5. Recibir un efecto por cobrar y seguir su vencimiento, cobro o reclasificación.
6. Pagar un anticipo a proveedor, recibir parcialmente la mercancía y aplicar solo la parte correspondiente del anticipo.
7. Entregar un anticipo a justificar, registrar comprobantes y devolver el sobrante.
8. Registrar una recepción de inventario, transferencia entre almacenes, consumo, devolución y ajuste por conteo físico.
9. Mantener envases retornables entregados a clientes y controlar su devolución o pérdida según contrato.
10. Registrar producción terminada y su posterior venta, conservando el enlace con el costo y el movimiento de almacén.
11. Conciliar el auxiliar de clientes y el auxiliar de inventario con sus respectivas cuentas de control.
12. Repetir solicitudes o importaciones de documentos sin duplicar movimientos ni asientos.

#### 15.16.13. Pendientes de validación

- Confirmar todas las modificaciones posteriores a la Resolución 407/2019 y la vigencia actual de cada cuenta y subcuenta.
- Verificar los perfiles normativos aplicables a empresa estatal/UEB y las variantes no estatales, cooperativas y otras entidades.
- Completar las reglas de moneda extranjera, tasas de cambio, valoración, deterioro, costo de inventario y reconocimiento de ingresos mediante las NCIF específicas.
- Determinar qué categorías de inventario, instrumentos financieros y operaciones especiales quedan fuera del alcance inicial de ContaMovil ++.
- Obtener ejemplos de comprobantes y auxiliares reales autorizados para validar los flujos sin utilizar datos personales o empresariales confidenciales.
- Revisar en una fase posterior el tratamiento detallado de las cuentas 164–170, 181–182 y las cuentas de inventarios ociosos/lento movimiento, así como sus vínculos con los clasificadores auxiliares.

**Estado:** matriz funcional de primera fase elaborada para tesorería, derechos de cobro, anticipos e inventarios. Se considera material de diseño y análisis, no implementación aprobada ni dictamen contable definitivo.

#### Fuente normativa consultada

- Gaceta Oficial de la República de Cuba, No. 39 Extraordinaria, 5 de diciembre de 2016, Resolución 494/2016, Anexo No. 2, especialmente páginas 508–515 y concordantes: https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf


### 15.17. Matriz funcional de activos a largo plazo, activos fijos e inversiones

#### 15.17.1. Objetivo y alcance del estudio

Esta matriz amplía el estudio de las cuentas de activo circulante de la sección 15.16 hacia los activos a largo plazo, las inversiones financieras permanentes, los activos fijos tangibles e intangibles, las inversiones en proceso y sus cuentas reguladoras. Se utiliza como referencia inicial el Anexo No. 2 de la Resolución 494/2016, contrastándolo con la Norma Cubana de Contabilidad No. 7 sobre Activos Fijos Tangibles, aprobada por la Resolución 1038/2017, y con las disposiciones financieras publicadas posteriormente.

El contenido describe necesidades funcionales y controles candidatos para ContaMovil ++. No constituye dictamen contable, confirmación de vigencia integral de cada cuenta ni aprobación de implementación o alcance de primera versión. Antes de parametrizar reglas definitivas deberá verificarse el texto oficial vigente, sus modificaciones y las normas específicas de cada perfil de entidad.

#### 15.17.2. Derechos de cobro y préstamos a largo plazo: cuentas 215–224

El clasificador distingue efectos por cobrar, cuentas por cobrar y préstamos concedidos cuyo vencimiento excede un año. Cada saldo debe conservar su naturaleza documental y su relación con el tercero:

- **215–217, efectos por cobrar a largo plazo:** documento mercantil de crédito, cliente, fecha de emisión, vencimiento, importe, moneda, garantías y estado de cobro. Al aproximarse el vencimiento, el sistema debe permitir reclasificar la parte correspondiente a corto plazo sin perder el documento ni duplicar el derecho.
- **218–220, cuentas por cobrar a largo plazo:** facturas, certificaciones de avance de obra y demás documentos emitidos por ventas o servicios con vencimiento superior a un año. Se requiere auxiliar por cliente y documento, con cobros parciales, vencimientos, saldos pendientes y reclasificaciones.
- **221–224, préstamos concedidos a largo plazo:** contrato o documento de respaldo, prestatario, principal, calendario de amortización, intereses cuando correspondan, cuotas vencidas, cobros y reclasificación de vencimientos.

La clasificación temporal no debe depender de una etiqueta manual aislada: debe derivarse de las fechas y condiciones del documento, admitir ajustes autorizados y conservar el historial de reclasificaciones. Un cobro debe reducir el documento y el saldo auxiliar y producir los efectos de tesorería y contabilidad que correspondan, mediante una única operación vinculada.

#### 15.17.3. Inversiones financieras permanentes: cuentas 225–234

Estas cuentas representan inversiones mantenidas como fuente de ingresos futuros y no como disponibilidad para atender pasivos u operaciones corrientes. El sistema debe diferenciarlas de efectivo, inversiones temporales, préstamos por cobrar y activos utilizados directamente en la actividad.

Datos funcionales candidatos:

- Tipo de instrumento o inversión; entidad emisora o participada; contrato, título o certificado.
- Fecha de adquisición, importe, moneda, participación o nominal, vencimiento si existe y finalidad.
- Derechos económicos, ingresos devengados, cobros, ventas, liquidaciones y documentos de respaldo.
- Valor contable, criterios de valoración aplicables y ajustes autorizados.
- Vínculos con la entidad participada y operaciones relacionadas, sin confundir inversión financiera con control operativo de sus activos.

Las reglas de reconocimiento, valoración, deterioro, presentación y revelación deben quedar asociadas al perfil normativo aplicable. No se impondrá un tratamiento universal a acciones, bonos, propiedades no operativas y fondos con fines específicos.

#### 15.17.4. Activos fijos tangibles: cuentas 240–251

Se consideran bienes físicos de uso duradero en las operaciones, normalmente no adquiridos para la venta. El clasificador menciona, entre otros, terrenos cuando proceda legalmente, plantaciones permanentes, animales productivos y de trabajo, edificios, construcciones, maquinaria, equipos, transporte, mobiliario, laboratorio y determinados desarrollos.

El registro auxiliar debe identificar cada activo individual o componente significativo, según la política de la entidad, y conservar como mínimo:

- Código patrimonial único, descripción, clase, marca/modelo, número de serie o identificación física cuando exista.
- Entidad propietaria, unidad organizativa/UEB, establecimiento, ubicación, centro de costo y responsable o custodio.
- Documento de adquisición, construcción, donación, asignación o transferencia; proveedor/contraparte y expediente.
- Fecha de adquisición, fecha de recepción, fecha de disponibilidad para el uso y fecha de alta contable, que no deben confundirse.
- Costo inicial y componentes del costo; moneda y soporte de valoración; valor residual, vida útil y método de depreciación adoptados.
- Estado físico y operativo: en recepción, pendiente de instalación, disponible, en uso, temporalmente fuera de servicio, en reparación, transferido, en proceso de baja o dado de baja.
- Depreciación acumulada, deterioro reconocido, importe en libros y movimientos posteriores.

El costo debe recoger las erogaciones que, de acuerdo con la norma aplicable, sean necesarias para situar el activo en el lugar y condiciones para operar, como transporte, instalación y montaje. La Norma Cubana de Contabilidad No. 7 establece criterios de reconocimiento basados en beneficios económicos futuros probables y medición fiable; también define vida útil, valor residual, importe depreciable e importe recuperable.

El sistema debe distinguir adquisición directa de activo listo para uso, adquisición que requiere montaje, construcción con medios propios, recepción por donación y activos provenientes de una inversión en proceso. No debe activar automáticamente como activo fijo todo desembolso relacionado con una reparación: la distinción entre mantenimiento/gasto y mejora o sustitución capitalizable requiere reglas normativas, evidencia y autorización.

#### 15.17.5. Clases especiales y controles patrimoniales

El nomenclador identifica también cuentas específicas que requieren tratamiento diferenciado:

- **252, fondos bibliotecarios:** control de dotaciones y adquisiciones, ubicación y estado; el texto del clasificador indica que estos fondos no se deprecian. Debe evitarse aplicarles automáticamente el cálculo general.
- **253, medios y equipos para alquilar:** inventario patrimonial por unidad, estado disponible/en alquiler, contrato, cliente, entrega, devolución, daños y baja. El clasificador contempla análisis separado de bienes alquilados y disponibles.
- **254, monumentos y obras de arte:** identificación, procedencia, valoración documentada, ubicación, custodia, conservación y baja conforme a las disposiciones aplicables.
- **Plantaciones permanentes y animales productivos:** requieren una ficha sectorial y reglas diferenciadas, no una ficha genérica de maquinaria.

La custodia física y el registro contable deben ser auxiliares relacionados, pero no equivalentes. Los traslados entre UEB, almacenes, centros de costo o responsables deben generar documentos, autorizaciones y trazabilidad; no deben crear una nueva adquisición ni alterar el costo histórico por el mero cambio de ubicación.

#### 15.17.6. Activos fijos intangibles y derechos: cuentas 255–264 y 292

Los intangibles se apoyan en derechos o instrumentos jurídicos y no tienen forma física. El clasificador menciona patentes, marcas, nombres comerciales, franquicias, propiedad intelectual, derechos de superficie y ciertas mejoras en propiedades arrendadas, entre otros. También contempla intangibles en proceso y cuentas de adquisición.

La ficha debe contener:

- Tipo de derecho o activo, titular, documento legal, número de registro o contrato.
- Fecha de adquisición/desarrollo, inicio y vencimiento del derecho, territorio y alcance de uso.
- Costo de adquisición o desarrollo, pagos asociados y evidencia de titularidad.
- Vida útil o plazo contractual, método y calendario de amortización cuando proceda.
- Restricciones, renovaciones, licencias, cesiones, litigios, pérdida de derechos y baja.

No todo software, marca, gasto de investigación o desarrollo debe capitalizarse por defecto. La elegibilidad, medición y amortización dependen de la norma contable específica, de la titularidad demostrable y de los criterios de reconocimiento. La cuenta 264 debe mantener separados los costos de intangibles en desarrollo de los derechos ya obtenidos; la transferencia a activo intangible exige evidencia de que se obtuvo la titularidad o el derecho correspondiente.

#### 15.17.7. Inversiones en proceso y preparación de inversiones: cuentas 265–279

Las inversiones en proceso acumulan gastos de inversiones materiales ejecutadas con medios propios o por terceros, incluyendo certificaciones de avance, equipos instalados, materiales utilizados y estimaciones de trabajos ejecutados pendientes de facturar. El clasificador exige análisis por componentes de la inversión.

El expediente de cada proyecto debe contemplar:

- Código único de inversión, denominación, objeto, ubicación, entidad/UEB responsable y autoridad que la aprueba.
- Estudio, proyecto, factibilidad, presupuesto, plan anual, fuente de financiamiento y cronograma.
- Contratos, contratistas, certificaciones de avance, facturas, recepción de materiales, equipos y actas.
- Componentes de construcción y montaje, equipos, otros gastos y componentes sectoriales cuando correspondan.
- Costos acumulados, compromisos, pagos, anticipos, estimaciones pendientes de facturar y desviaciones.
- Estado: preparación, aprobado, ejecución, suspendido, terminado, liquidado o cancelado, con motivo y autorización.
- Acta de puesta en marcha, recepción, disponibilidad para uso y transferencia final al activo correspondiente.

La cuenta 279 de preparación de inversiones debe mantenerse separada de la inversión en ejecución: estudios y proyectos previos no deben mezclarse sin control con componentes ya aprobados y ejecutados. Al aprobarse el paso a ejecución, los importes se incorporan al componente correspondiente conforme a la norma aplicable.

Las cuentas 280–289 registran equipos por instalar y materiales destinados al proceso inversionista. Se requiere control de recepción, almacén, identificación del proyecto, entrega para montaje/contratista, consumo, devolución y conciliación con el costo de la obra. Las cuentas 290–292 contemplan adquisiciones de activos tangibles e intangibles; sus saldos transitorios deben liquidarse hacia el activo definitivo de acuerdo con el clasificador y el período de registro.

La terminación del proyecto no debe ser una simple acción de cambiar su estado. Debe exigir conciliación de costos, documentos de recepción, componentes activables, aprobación, fecha de disponibilidad para uso y generación coordinada del alta patrimonial y del asiento contable. Las obras parciales o componentes utilizables de forma independiente requerirán evaluación específica y no se activarán por una regla automática general.

#### 15.17.8. Depreciación, amortización y deterioro: cuentas 375–399

El clasificador separa la depreciación de activos fijos tangibles (375–388), el desgaste de medios y equipos para alquilar (389, con carácter opcional según el propio texto) y la amortización de activos fijos intangibles (390–399).

El módulo debe permitir una política de depreciación/amortización por entidad y perfil, con parámetros por activo o clase:

- Método de cálculo, tasa, vida útil y período de aplicación.
- Base depreciable/amortizable y valor residual cuando proceda.
- Fecha de inicio, pausas o situaciones especiales autorizadas y fecha final.
- Distribución del cargo a costo, gasto, centro de costo, unidad o actividad.
- Calendario, cálculo periódico, asiento generado, acumulado, saldo pendiente y reversos autorizados.
- Cambios de estimación, método, tasa o vida útil con fecha de vigencia, motivo, autorización y efecto prospectivo o tratamiento que establezca la norma.

La Resolución 332/2025, publicada en la Gaceta Oficial No. 95 Ordinaria de 2025, establece para los sujetos comprendidos en su procedimiento que la política de depreciación y amortización se adopta descentralizadamente por cada entidad y que debe incluir, como mínimo, método, tasas vinculadas a vida útil y características productivas o de servicio, y años a depreciar o amortizar. La aplicación concreta debe validarse por tipo de entidad y por las reglas tributarias vigentes; no se debe convertir una política contable en una regla fiscal universal.

El deterioro debe ser un proceso diferenciado de la depreciación ordinaria. Se requiere registrar indicios, evaluación, importe recuperable cuando corresponda, evidencia, aprobación, pérdida reconocida y reversiones permitidas. No debe reducirse el costo histórico ni confundirse con faltantes físicos, mantenimiento o depreciación acumulada.

La baja debe retirar costo y depreciación/amortización acumulada, reconocer el resultado y los importes pendientes que correspondan, documentar la causa y conservar la ficha histórica. Motivos diferenciados: venta, donación, transferencia, desmantelamiento, obsolescencia, pérdida, siniestro, deterioro irreversible u otra causa autorizada. Una baja no debe borrar el historial ni los documentos del activo.

#### 15.17.9. Particularidad agropecuaria: plantas productoras y activos biológicos

La NCC No. 7 incluye las plantas productoras permanentes dentro de su definición de activo fijo tangible, pero excluye de su alcance los activos biológicos relacionados con la actividad agropecuaria que no sean plantas productoras permanentes, así como los productos obtenidos de estas. Por tanto, ContaMovil ++ no debe registrar automáticamente cultivos, animales, cosechas y plantaciones bajo un único esquema de activo fijo.

Se requiere estudiar y aplicar las normas cubanas específicas de agricultura y activos biológicos antes de diseñar su contabilización. Como mínimo, la arquitectura debe poder distinguir:
- Plantas productoras permanentes utilizadas para producir durante más de un período.
- Activos biológicos destinados a transformación o venta.
- Productos agrícolas en el punto de cosecha.
- Activos fijos rurales, instalaciones, maquinaria, sistemas de riego y equipos.
- Fomentos agrícolas, forestales y ganaderos acumulados en inversiones en proceso.

Este apartado es una previsión de arquitectura y estudio sectorial; no define todavía el tratamiento contable completo de activos biológicos ni aprueba un módulo agropecuario.

#### 15.17.10. Integración con los demás módulos y núcleo común

Los activos e inversiones deben integrarse con Compras/Recepción, Inventarios, Proveedores, Tesorería, Contabilidad General, Presupuestos/Planificación, Mantenimiento y Auditoría, en la medida en que esos módulos se incorporen y se aprueben.

Ejemplos de operaciones coordinadas:
1. Compra directa de una máquina: documento de adquisición, recepción, alta patrimonial, obligación con proveedor o pago, y asiento contable.
2. Compra de un equipo que requiere montaje: recepción en equipos por instalar, asignación a proyecto, instalación, acta de puesta en marcha y alta definitiva.
3. Obra ejecutada por contratista: contrato, certificaciones de avance, cuentas por pagar, acumulación por componente y liquidación final.
4. Construcción con medios propios: materiales, mano de obra y costos atribuibles vinculados al proyecto, sin duplicar consumos ni costos.
5. Depreciación mensual: cálculo por activo, distribución a centros de costo y asiento único, con posibilidad de revisar y revertir mediante operación autorizada.
6. Traslado entre UEB o centros: documento de movimiento, actualización de ubicación y custodio, sin alterar el valor contable salvo que exista otro hecho económico.
7. Venta o baja: autorización, documento de salida, cobro o deuda cuando corresponda, baja patrimonial, cancelación de depreciación acumulada y resultado contable.
8. Deterioro o siniestro: expediente, investigación y aprobación, efecto patrimonial y contable coordinado.

Cada operación tendrá identificador único, referencias a documentos de origen, estado, fecha efectiva, actor responsable y trazabilidad de sus efectos. Reintentos no deben duplicar activos, costos, pagos ni asientos. Las correcciones deben conservar el original y generar movimientos compensatorios o de ajuste.

#### 15.17.11. Informes y conciliaciones

Informes candidatos:
- Registro de activos por clase, unidad, ubicación, responsable y estado.
- Altas, bajas, transferencias y cambios de valor del período.
- Costo histórico, depreciación/amortización acumulada, deterioro e importe en libros.
- Depreciación/amortización mensual, anual, planificada y ejecutada.
- Activos totalmente depreciados que continúan en uso, sin asumir que deban darse de baja automáticamente.
- Activos sin custodio, ubicación o documento suficiente.
- Inventario físico patrimonial y diferencias con el auxiliar contable.
- Inversiones aprobadas, ejecutadas, pendientes, desviaciones, fuentes de financiamiento y certificaciones.
- Equipos por instalar, materiales asignados y pendientes de entregar/consumir.
- Cuentas por cobrar y préstamos a largo plazo, con vencimientos y reclasificaciones.
- Conciliación entre auxiliares patrimoniales, proyectos y cuentas de mayor.

El sistema debe permitir informes por empresa, UEB, establecimiento y centro de costo, así como consolidación de la entidad cuando corresponda, sin atribuir personalidad jurídica propia a una UEB por el mero hecho de disponer de auxiliares o facultades delegadas.

#### 15.17.12. Escenarios mínimos de aceptación funcional

1. Registrar una factura de adquisición de un activo listo para uso y generar su alta con vínculo al proveedor y al pago o deuda.
2. Recibir un equipo que requiere montaje, mantenerlo en equipos por instalar y transferirlo al proyecto correcto.
3. Registrar una certificación de avance de obra y conciliarla con contrato, proveedor, componente y cuenta de inversión.
4. Incorporar materiales de almacén a una inversión sin duplicar existencias ni costo.
5. Finalizar una inversión, conciliar su costo y dar de alta los componentes aceptados con fecha de disponibilidad para uso.
6. Registrar una donación de activo con soporte y valoración autorizada.
7. Transferir un activo entre UEB, ubicaciones o custodios conservando costo, depreciación e historial.
8. Calcular depreciación con política vigente y generar una sola contabilización por período.
9. Modificar una estimación de vida útil con autorización, fecha de vigencia e historial de cálculo.
10. Registrar deterioro, venta, siniestro o baja, cancelar los saldos relacionados y conservar el expediente.
11. Reclasificar a corto plazo una cuenta por cobrar o préstamo al aproximarse el vencimiento, sin duplicar el derecho.
12. Gestionar un intangible con documento de titularidad, vigencia, amortización y baja.
13. Conciliar registro físico, auxiliar patrimonial y mayor contable, identificando diferencias sin corregirlas silenciosamente.
14. Gestionar una plantación productora y un activo biológico no productor mediante tratamientos diferenciados, una vez validadas las normas sectoriales.
15. Repetir la importación o recepción de un mismo documento sin duplicar el activo, el costo, el pago ni el asiento.

#### 15.17.13. Pendientes de validación normativa y funcional

- Verificar vigencia, modificaciones y ámbito de aplicación de la Resolución 494/2016, la Resolución 1038/2017 y la Resolución 332/2025, así como de las NCIF y normas complementarias aplicables al cierre de 2026 y ejercicio 2027.
- Obtener y estudiar el texto íntegro oficial de la NCC No. 7 y las normas específicas de intangibles, deterioro, instrumentos financieros, inversiones y agricultura.
- Confirmar el tratamiento de activos fijos y políticas de depreciación para empresa estatal, UEB autorizadas, MIPYMES, cooperativas y otros perfiles; no trasladar automáticamente una regla entre segmentos.
- Precisar reglas fiscales de depreciación y amortización, tasas autorizadas, documentación, conciliación contable-fiscal y tratamiento de cambios de estimación.
- Validar el reconocimiento de reparaciones capitales, componentes, mejoras, sustituciones, activos recibidos sin contraprestación y activos totalmente depreciados en uso.
- Completar el estudio de cuentas 225–234, 252–254, 279–292 y 375–399, incluidas sus subcuentas obligatorias y cuentas de orden relacionadas.
- Investigar normas y procedimientos de inversiones materiales, aprobación de proyectos, recepción de obras, certificaciones y liquidación.
- Estudiar el marco específico de activos biológicos, productos agrícolas y plantas productoras permanentes.
- Validar documentos reales no confidenciales: modelos de alta, tarjeta de responsabilidad, actas de recepción, traslado, inventario físico, puesta en marcha, depreciación, inversión y baja.
- Determinar qué funciones pertenecen a la primera versión y cuáles deben quedar como ampliaciones, sin convertir esta matriz en aprobación automática de módulos.

**Estado:** matriz funcional inicial elaborada para derechos de cobro a largo plazo, inversiones financieras permanentes, activos tangibles e intangibles, inversiones en proceso, depreciación/amortización y bajas. Es material de análisis y diseño, no implementación aprobada ni dictamen contable definitivo.

#### Fuente normativa consultada

- Gaceta Oficial de la República de Cuba, No. 39 Extraordinaria, 5 de diciembre de 2016, Resolución 494/2016, Anexos Nos. 1 y 2, cuentas 215–399: https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf
- Resolución 1038/2017, que aprueba la Norma Cubana de Contabilidad No. 7, Activos Fijos Tangibles (GOC-2018-120-O6): https://cuba.vlex.com/vid/resolucion-no-1038-2017-706215177
- Gaceta Oficial de la República de Cuba, No. 95 Ordinaria, 20 de diciembre de 2025, Resolución 332/2025, procedimiento para el sistema de relaciones financieras: https://www.directoriocubano.com/servicios/gaceta-oficial/2025/ordinaria/95/


### 15.18. Matriz funcional de pasivos, obligaciones laborales y fiscales, provisiones y patrimonio

#### 15.18.1. Objetivo y criterios de interpretación

Esta matriz estudia el grupo 20 (pasivos), sus subdivisiones de corto y largo plazo, pasivos diferidos y otros pasivos, así como el grupo 30 (patrimonio neto/capital contable) del Anexo No. 2 de la Resolución 494/2016. Se consideran además los vínculos operativos con proveedores, compras, inventarios, nóminas, tesorería, activos, inversiones, contabilidad y cierre.

El clasificador de 2016 se aprobó para la actividad empresarial, unidades presupuestadas de tratamiento especial y sector cooperativo agropecuario y no agropecuario. Sus cuentas y descripciones son una referencia inicial, no un catálogo universal para cualquier entidad ni una confirmación de que todas las subcuentas sigan vigentes sin modificaciones. El propio texto establece que las exigencias de revelación de las Normas Cubanas de Contabilidad prevalecen sobre el uso y contenido definido para las cuentas.

Por tanto, el diseño debe separar:
1. La naturaleza económica y jurídica de la obligación o partida patrimonial.
2. El documento que la origina y sus partes relacionadas.
3. La cuenta y subcuenta del plan adoptado por la entidad.
4. La regla contable, tributaria, laboral o financiera vigente en la fecha del hecho.
5. El vencimiento, liquidación, conciliación y evidencia de cumplimiento.
6. El efecto coordinado sobre tesorería, inventarios, activos, nóminas, resultados y estados financieros.

#### 15.18.2. Obligaciones comerciales corrientes: cuentas 400–415

El clasificador diferencia sobregiros bancarios, efectos por pagar y cuentas por pagar a proveedores:

- **400, sobregiro bancario:** solo debe reconocerse como tal cuando exista un contrato que autorice al banco a entregar fondos por encima de la disponibilidad. El sistema debe almacenar el contrato, límite, banco, cuenta, moneda, período y saldo utilizado. Un saldo bancario negativo no debe convertirse automáticamente en sobregiro si no existe acuerdo que lo respalde.
- **401–404, efectos por pagar a corto plazo:** letras de cambio, pagarés y otros documentos de crédito aceptados. Cada efecto debe enlazarse con proveedor, documento de origen, fecha de emisión, aceptación, vencimiento, moneda, importe, endosos, renovaciones y pagos. Debe distinguirse la obligación comercial original del efecto formal que la documenta, evitando duplicar la deuda.
- **405–415, cuentas por pagar a corto plazo:** obligaciones con proveedores por mercancías, materiales y servicios recibidos o aceptados. Se requiere auxiliar por proveedor y por cada documento recibido, elaborado y pagado, con recepción, factura, vencimiento, notas de crédito, pagos parciales, retenciones y saldo.

La conciliación proveedor–recepción–factura debe permitir detectar mercancía recibida sin factura, factura sin recepción cuando esta sea exigible, diferencias de cantidades/precios, facturas duplicadas, pagos no aplicados y notas de crédito pendientes. El sistema no debe liquidar una deuda solo porque se haya registrado una transferencia bancaria: debe identificar el documento y el importe al que se aplica.

#### 15.18.3. Obligaciones vinculadas a operaciones especiales: cuentas 416–439

- **416, cobros por cuenta de terceros:** el dinero recibido no es ingreso propio por defecto. Debe identificarse el tercero beneficiario, servicio o venta que originó el cobro, documento, importe recaudado, comisión si procede, fecha de liquidación y pago al beneficiario.
- **417, dividendos y participaciones por pagar:** registrar la decisión formal de distribución, beneficiario, participación, importe, fecha de exigibilidad, pagos y retenciones aplicables. La declaración del dividendo y su pago son hechos distintos.
- **418–420, cuentas en participación:** auxiliar por contrato o asociación, aportes de cada participante, ingresos, gastos, tributos, obligaciones, resultados, liquidaciones y devolución de aportes. No se debe confundir con una cuenta corriente ordinaria de proveedor.
- **421–424, cuentas por pagar por activos fijos tangibles:** obligaciones con suministradores de activos fijos. Deben vincularse con expediente de adquisición, recepción patrimonial, activo individual, factura, proveedor y pago.
- **425–429, cuentas por pagar del proceso inversionista:** obligaciones de contratistas y proveedores relacionadas con obras, equipos y demás componentes de la inversión. Deben conciliarse con contratos, certificaciones, actas de recepción, proyecto y componente de costo.
- **430–433, cobros anticipados:** importes recibidos antes de entregar bienes, mercancías o servicios. Deben asociarse a contrato, cliente, pedido, factura futura, calendario de cumplimiento y aplicaciones parciales. El anticipo no se reconocerá automáticamente como venta o ingreso devengado.
- **434, materiales recibidos de forma anticipada:** recursos materiales recibidos de clientes antes de la contraprestación o entrega comprometida. Controlar propiedad, custodia, cantidades, calidad, documento, obligación de uso/devolución y aplicación posterior.
- **435–439, depósitos recibidos:** garantías y fondos recibidos para efectuar pagos por cuenta del depositante. Diferenciarlos de anticipos de clientes. Deben registrarse depositante, propósito, condiciones de devolución, fecha, moneda, aplicación autorizada y saldo pendiente.

Estas categorías muestran que el sistema necesita un subregistro de obligaciones por contrato y documento, no solamente una lista de saldos por proveedor.

#### 15.18.4. Obligaciones tributarias y financieras con el Estado: cuentas 440–449

El clasificador define estas cuentas como importes pendientes de aportar directamente al Presupuesto del Estado, incluyendo impuestos, tasas y contribuciones, y exige análisis por subcuentas de uso obligatorio en correspondencia con el Clasificador de Recursos Financieros.

Requisitos funcionales:
- Catálogo de obligaciones fiscales por entidad, actividad, régimen, jurisdicción y período de vigencia.
- Identificación del concepto tributario, base, tasa o fórmula, período de liquidación, vencimiento, declaración, documento de cálculo y referencia normativa.
- Diferenciar obligación calculada, declarada, exigible, pagada, compensada, impugnada y pendiente de conciliación.
- Controlar pagos a cuenta, retenciones, créditos fiscales, reintegros y ajustes cuando la normativa los permita.
- Mantener historial de declaraciones y rectificaciones, sin sobrescribir el original.
- Conciliar la obligación contable con la declaración, el pago bancario y la cuenta de mayor.

No codificar tasas, bases ni calendarios fiscales como constantes universales. Las reglas deben tener vigencia desde/hasta, ámbito de entidad, actividad y tipo de obligación. La normativa tributaria cubana cambia y debe verificarse para el ejercicio correspondiente; los datos del clasificador 2016 no sustituyen la legislación fiscal vigente.

#### 15.18.5. Obligaciones con órganos, nóminas y retenciones: cuentas 450–469

- **450–453, obligaciones con el órgano u organismo:** importes pendientes de transferir a órganos, organismos o uniones conforme a la regulación financiera. En determinados esquemas, pueden incluir utilidades de unidades que se liquidan centralizadamente. El sistema debe registrar origen, unidad, concepto, autorización, beneficiario institucional y fecha de transferencia.
- **455–459, nóminas por pagar:** salarios, vacaciones, estipendios autorizados, subsidios de seguridad social a corto plazo y salarios no reclamados. La nómina debe conservar el detalle por trabajador, período, concepto, devengo, deducciones, neto, forma de pago y comprobante.
- **460–469, retenciones por pagar:** importes descontados de nóminas para beneficiarios o entidades, como pensiones alimenticias, pagos de vivienda, créditos personales y embargos judiciales, según los supuestos legales aplicables. Deben existir auxiliares por trabajador, concepto, beneficiario, mandato o documento legal, importe retenido, pago y saldo.

La nómina no puede tratarse como un único asiento global sin detalle recuperable. Debe separar salario bruto, deducciones, retenciones de terceros, contribuciones y neto a pagar. El pago al trabajador y el pago de las retenciones a sus beneficiarios son liquidaciones diferentes. Una nómina rectificada debe conservar el cálculo previo, el motivo del ajuste y los efectos contables y de tesorería.

La incorporación futura de un módulo completo de Recursos Humanos/Nóminas requerirá estudiar por separado legislación laboral, seguridad social, tributación del trabajo, escalas, modalidades de pago, contratación y particularidades sectoriales. Esta matriz solo define las conexiones contables mínimas y no aprueba todavía ese módulo.

#### 15.18.6. Préstamos y gastos acumulados: cuentas 470–489

- **470–479, préstamos recibidos y otras operaciones crediticias por pagar:** préstamos bancarios y otras operaciones financieras, incluidas las modalidades mencionadas por el clasificador. Deben analizarse por acreedor y contrato, con principal, moneda, fecha de desembolso, tasa y método de interés, calendario, comisiones, garantías, covenants si proceden, cuotas, vencimientos, pagos, refinanciaciones y saldo.
- **480–489, gastos acumulados por pagar:** gastos incurridos en el período que están pendientes de pago, como rentas, intereses, comisiones, fletes, almacenaje, seguros y servicios públicos. Debe conservarse el período de devengo, proveedor/beneficiario, cálculo real o estimado, base documental, centro de costo, vencimiento, factura posterior y ajuste.

El reconocimiento de un gasto acumulado no debe esperar necesariamente a que llegue la factura o se pague, si el hecho económico y la norma aplicable exigen reconocerlo en el período. El sistema debe diferenciar estimación de importe definitivo y registrar la regularización cuando se recibe el documento real.

Para préstamos, el pago de una cuota debe desglosarse entre principal, intereses, comisiones y otros conceptos según contrato y norma. No debe reducirse todo el pago al saldo de principal ni contabilizarse nuevamente el interés si ya se devengó y acumuló.

#### 15.18.7. Provisiones y fondos específicos de corto plazo: cuentas 492–501

- **492, provisión para vacaciones:** acumulación de importes para vacaciones devengadas, con base en salarios y reglas laborales vigentes. Debe conciliarse por trabajador y período con vacaciones disfrutadas, saldo pendiente y pago.
- **493–499, otras provisiones operacionales:** importes acumulados con destinos específicos y fuentes de gastos autorizadas. Deben analizarse por tipo de provisión y moneda, conservando fundamento normativo, cálculo, evento que la origina, responsable, saldo, utilización y reversión.
- **500, provisión para subsidios de seguridad social a corto plazo:** control de importes destinados a financiar subsidios, con origen, período, beneficiarios, autorización y pagos.
- **501, fondo de compensación para desbalances financieros:** el clasificador lo identifica como uso exclusivo de la OSDE. No debe habilitarse a todas las entidades como cuenta ordinaria.

Una provisión no es una reserva libre de fondos ni un gasto genérico que pueda utilizarse para cuadrar resultados. Su reconocimiento, estimación, uso y reversión requieren fundamento, documentación, autorización y reglas específicas. El sistema debe impedir consumos ajenos a su finalidad y mostrar los movimientos que expliquen cada saldo.

#### 15.18.8. Pasivos a largo plazo: cuentas 510–541

El clasificador diferencia:
- **510–514, efectos por pagar a largo plazo:** obligaciones formalizadas mediante documentos de crédito con vencimiento superior a un año.
- **515–518, cuentas por pagar a largo plazo:** obligaciones comerciales respaldadas por facturas u otros documentos cuyo vencimiento excede un año.
- **520–524, préstamos recibidos por pagar a largo plazo:** préstamos y sus condiciones contractuales. El clasificador prevé reclasificar al corto plazo, al cierre del año, la parte que corresponda.
- **525–532, obligaciones a largo plazo:** compromisos destinados a incrementar recursos operacionales o capital de trabajo, refinanciar deudas u otras finalidades descritas en el clasificador. Deben desglosarse por acreedor y subcuenta obligatoria.
- **533–539, otras provisiones a largo plazo:** obligaciones estimadas o compromisos con vencimiento superior a un año, según fundamento aplicable.
- **540–541, bonos por pagar y bonos suscritos:** control de emisión, suscripción, tenedores, nominal, condiciones, vencimientos, intereses, amortizaciones y cancelación.

Cada obligación de largo plazo debe contar con contrato o título, acreedor, importe inicial, moneda, vencimiento, calendario, intereses, garantías, condiciones y modificaciones. El sistema debe calcular vencimientos corrientes y no corrientes a partir de la fecha de cierre y las condiciones contractuales, permitiendo reclasificación automática propuesta y validación contable. Refinanciar, prorrogar o novar una obligación debe generar trazabilidad entre el contrato anterior y el nuevo, sin borrar el historial.

#### 15.18.9. Pasivos diferidos y otros pasivos: cuentas 545–575

- **545–548, ingresos diferidos:** importes cuyo reconocimiento como ingreso corresponde a períodos posteriores. Deben vincularse a contrato, cliente, hecho generador, período de prestación/entrega y calendario de reconocimiento.
- **549, ingresos diferidos por donaciones recibidas:** recursos recibidos cuyo tratamiento debe seguir las condiciones de la donación y las normas aplicables. No confundir recepción de efectivo o bienes con reconocimiento inmediato e incondicional de ingreso.
- **555–564, sobrantes en investigación:** diferencias positivas detectadas en activos, inventarios, medios monetarios o bienes del proceso inversionista mientras se investiga su causa. Debe mantenerse expediente, bien, fecha, conteo, custodio, evidencia, responsables, resultado de investigación y decisión aprobada.
- **565–568, cuentas por pagar diversas:** reclamaciones aceptadas, indemnizaciones, alquileres, consignaciones y otros conceptos no clasificados en cuentas comerciales específicas. Deben analizarse por concepto, acreedor, documento, fecha y moneda.
- **569, cuentas por pagar por compra de monedas:** operación de compraventa de monedas, importe pendiente, monedas de origen/destino, tasa y fecha de operación, contraparte, instrumento de pago y liquidación.
- **570–574, ingresos de períodos futuros:** derechos o conceptos cuyo reconocimiento se produce en períodos posteriores, según el contenido del clasificador. Debe verificarse su naturaleza concreta y no confundirlos automáticamente con anticipos de clientes ni con ingresos diferidos.
- **575, obligación con el Presupuesto del Estado por garantía activada:** obligación derivada de una garantía presupuestaria activada, con expediente, importe, beneficiario, fecha, amortizaciones y saldo.

Las cuentas transitorias o en investigación deben tener responsables, plazos de seguimiento, estados y alertas. No deben convertirse en saldos permanentes sin explicación. La investigación debe finalizar con una decisión respaldada: reclasificación, reconocimiento, cobro, pago, ajuste, recuperación o baja conforme a la normativa.

#### 15.18.10. Patrimonio de entidades estatales: cuentas 600–699

El clasificador de 2016 presenta un bloque de patrimonio neto para entidades estatales, con cuentas específicas:
- **600–612, inversión estatal:** recursos asignados por el Estado a la entidad para desarrollar sus actividades. El clasificador contempla movimientos por asignaciones, recepción autorizada de activos, inventarios, reservas utilizadas y otros conceptos, y exige análisis que identifique claramente el origen de los movimientos.
- **613–615, revalorización de activos fijos tangibles:** movimientos de revalorización conforme a avalúos y reglas aplicables. No habilitar ajustes libres de valor ni sustituir el costo histórico por decisiones no autorizadas.
- **617–618, recursos recibidos; 619, recursos entregados:** fondos para gastos de capital y su transferencia/entrega, con liquidación y cierre según las reglas aplicables.
- **620–621, donaciones recibidas nacionales y del exterior; 626–627, donaciones entregadas:** distinguir origen, destino, naturaleza monetaria o en especie, beneficiario, proyecto, restricciones y autorización.
- **630–634, utilidades retenidas; 635–639, subvención por pérdida; 640–644, pérdidas:** conservar el vínculo con el resultado aprobado, su destino, financiación, compensación y distribución.
- **645, reservas para contingencias; 646–654, otras reservas patrimoniales:** cada reserva necesita fuente legal o autorización, finalidad, cálculo, movimientos, uso y saldo.
- **688, fondo de contravalor para proyectos de inversión:** vincular a proyecto, fuente y destino.
- **690–691, pagos a cuenta de utilidades/dividendos:** controlar importes anticipados, beneficiarios, períodos, aprobación y compensación con la distribución definitiva.
- **696–699, operaciones entre dependencias, revaluación de inventarios, ganancias o pérdidas no realizadas y cuenta transitoria del sistema automatizado:** son conceptos con condiciones específicas; no tratarlos como cuentas generales para resolver diferencias.

La cuenta 600–612 no debe modelarse como un capital social genérico. Su significado corresponde al marco de entidades estatales descrito por el clasificador y debe revisarse frente a la normativa empresarial estatal vigente, incluyendo el Decreto-Ley 120/2026 y sus disposiciones complementarias.

#### 15.18.11. Capital contable de entidades no estatales, sociedades mercantiles y cooperativas

El mismo clasificador presenta un bloque separado de capital contable para entidades no estatales, sociedades mercantiles, entidades cooperativas y sector privado. Incluye:
- **600, patrimonio y fondo común.**
- **601–603, capital social autorizado.**
- **604–606, acciones por emitir; 607–609, acciones suscritas; 610, suscriptores de acciones; 611–612, acciones en tesorería.**
- **613–615, revalorización de activos fijos tangibles; 616–619, otras operaciones de capital.**
- Cuentas de donaciones recibidas/entregadas, utilidades retenidas, subvención por pérdida, pérdidas, reservas y pagos a cuenta.
- **693, pagos a cuenta de utilidades del sector cooperativo**, con desgloses para anticipos a cooperativistas, pagos de tributos y otros conceptos.
- **696, operaciones entre dependencias**, identificada para el sector cooperativo en este bloque.

No se debe aplicar el esquema estatal de inversión estatal a una sociedad mercantil o cooperativa ni imponer el esquema de capital social a una empresa estatal. El modelo de patrimonio debe seleccionar un perfil normativo y una estructura jurídica, y conservar la trazabilidad de aportes, acciones/participaciones, modificaciones de capital, distribuciones, reservas y pérdidas.

#### 15.18.12. Reglas comunes para el módulo de obligaciones y patrimonio

Cada obligación debe disponer, según corresponda, de:
- Identificador interno único y tipo de obligación.
- Acreedor, trabajador, beneficiario, organismo, socio o tercero relacionado.
- Contrato, factura, efecto, nómina, declaración, resolución, acta u otro documento de origen.
- Fecha del hecho económico, fecha de reconocimiento, fecha de emisión y vencimiento.
- Importe original, moneda, tasa aplicada, importe pendiente, intereses, recargos, retenciones y pagos.
- Clasificación corto/largo plazo y calendario de vencimientos.
- Unidad organizativa/UEB, centro de costo, proyecto y actividad que originan el compromiso.
- Estado: pendiente de validar, reconocida, declarada, exigible, vencida, parcialmente pagada, pagada, refinanciada, litigiosa, cancelada o en investigación.
- Responsable, autorizaciones, evidencias, modificaciones y auditoría.

Las cuentas de patrimonio necesitan un auxiliar de movimientos patrimoniales, con concepto, fuente, órgano de aprobación, beneficiario/destino, fecha efectiva, período, cuenta y documento. Los saldos deben derivarse de operaciones registradas, no de edición directa de cifras acumuladas.

#### 15.18.13. Integración con los módulos y el núcleo común

Las obligaciones y el patrimonio conectan múltiples áreas:
1. **Compras y proveedores:** recepción y factura reconocen deuda; una nota de crédito ajusta el documento; el pago liquida el saldo correspondiente.
2. **Inventarios:** la recepción de mercancías puede crear obligación comercial; devoluciones y diferencias ajustan inventario y deuda mediante documentos vinculados.
3. **Activos e inversiones:** adquisición de activos e inversiones crea cuentas por pagar específicas y movimientos patrimoniales o de financiación según la fuente.
4. **Ventas y clientes:** cobros anticipados, cobros por cuenta de terceros y depósitos deben distinguirse del ingreso propio y del derecho de cobro.
5. **Nóminas:** cálculo genera salario neto, retenciones y contribuciones; pagos al trabajador y a beneficiarios liquidan obligaciones separadas.
6. **Tesorería:** cada pago debe aplicarse a una o varias obligaciones identificadas; cada cobro recibido por cuenta de terceros debe generar la obligación de liquidar al beneficiario.
7. **Contabilidad General:** asientos automáticos propuestos desde eventos confirmados, con reglas versionadas y trazabilidad al documento original.
8. **Presupuestos/planificación:** compromisos, vencimientos y recursos asignados se comparan con presupuesto y autorizaciones sin confundir ejecución presupuestaria con reconocimiento contable.
9. **Auditoría:** historial de cambios, anulaciones, pagos, rectificaciones, aprobaciones y conciliaciones.

La integración debe usar una operación económica identificable, con efectos coordinados e idempotentes. Un pago parcial reduce el saldo del documento, el auxiliar del tercero y el medio de pago; no crea una nueva deuda ni altera la factura original. Una anulación debe generar la reversión correspondiente y mantener el rastro del hecho inicial.

#### 15.18.14. Informes, controles y alertas

Informes candidatos:
- Antigüedad de saldos por proveedor, acreedor, trabajador, organismo y beneficiario.
- Obligaciones por vencer, vencidas, en litigio, refinanciadas o pendientes de conciliación.
- Estado de cuentas por pagar por documento, recepción, factura, contrato y moneda.
- Efectos por pagar, letras y pagarés con vencimientos, renovaciones y protestos.
- Anticipos de clientes pendientes de aplicar y depósitos pendientes de devolver.
- Obligaciones fiscales por concepto, período, declaración, vencimiento y pago.
- Nóminas pendientes, retenciones por beneficiario y subsidios pendientes.
- Préstamos por contrato, principal, intereses devengados, pagos y vencimientos.
- Provisiones por tipo, fundamento, importe inicial, utilización, reversión y saldo.
- Pasivos corrientes/no corrientes y reclasificaciones del cierre.
- Sobrantes y cuentas diversas en investigación, con antigüedad y responsable.
- Movimientos de inversión estatal, capital social, donaciones, reservas, utilidades y pérdidas.
- Distribución de utilidades/dividendos aprobada, pagada y pendiente.
- Conciliación de auxiliares de terceros y cuentas de mayor.
- Informe de operaciones entre empresa y UEB, sin confundir movimientos internos con obligaciones frente a terceros.

Controles:
- No permitir saldos negativos o pagos superiores sin justificación y autorización.
- Detectar facturas y documentos duplicados por tercero, número, fecha, moneda e importe.
- Impedir que un anticipo se reconozca como ingreso automáticamente.
- Impedir que una retención salarial se liquide al trabajador en vez de al beneficiario correspondiente.
- Alertar vencimientos fiscales y contractuales con calendario configurable.
- Exigir conciliación y documentación para reclasificaciones y refinanciaciones.
- Evitar que cuentas exclusivas o subcuentas obligatorias se utilicen fuera del perfil correspondiente.
- No permitir edición directa de saldos históricos; usar ajustes documentados.
- Mantener segregación de funciones entre quien registra, aprueba y paga cuando el tamaño de la entidad lo permita y la política lo exija.

#### 15.18.15. Escenarios mínimos de aceptación funcional

1. Registrar recepción y factura de proveedor, crear obligación y pagarla parcialmente en dos fechas diferentes.
2. Registrar letra o pagaré de proveedor sin duplicar la deuda comercial que sustituye.
3. Registrar una factura de activo fijo y vincular la deuda con el activo recibido.
4. Registrar certificación de obra y obligación con contratista vinculada al proyecto.
5. Registrar un anticipo de cliente, entregar parcialmente mercancías y aplicar solo el importe correspondiente.
6. Recibir un depósito en garantía y devolverlo, diferenciándolo de un anticipo de venta.
7. Cobrar por cuenta de un tercero, reconocer el importe que debe liquidársele y registrar el pago.
8. Declarar una obligación tributaria, efectuar pago parcial, rectificar la declaración y conservar ambos estados.
9. Calcular nómina, reconocer salario y retenciones, pagar al trabajador y liquidar las retenciones a sus beneficiarios.
10. Reconocer intereses de préstamo devengados y después pagar una cuota separando principal e intereses.
11. Acumular un servicio recibido sin factura, recibirla después y ajustar la estimación sin duplicar gasto ni deuda.
12. Crear una provisión con fundamento y autorización, utilizar una parte y revertir el saldo no necesario.
13. Reclasificar al corto plazo la parte de un préstamo de largo plazo que vence en el próximo período.
14. Registrar una obligación en investigación, documentar el resultado y reclasificarla con autorización.
15. Registrar una asignación de recursos a una empresa estatal y distinguirla de un aporte de capital social de una entidad no estatal.
16. Aprobar distribución de utilidades/dividendos, registrar pagos a cuenta y liquidar el saldo pendiente.
17. Registrar una donación recibida con destino específico y demostrar su aplicación sin reconocerla dos veces.
18. Conciliar saldos de proveedores, nóminas, tributos y préstamos con el mayor contable.
19. Repetir una solicitud de pago o importación de nómina sin duplicar movimientos ni asientos.
20. Generar informes consolidados de empresa y desglosados por UEB, conservando la naturaleza jurídica de cada registro.

#### 15.18.16. Pendientes de validación normativa y funcional

- Verificar modificaciones y vigencia actual de la Resolución 494/2016 y de las cuentas 400–699; identificar normas posteriores que hayan sustituido, renombrado o restringido cuentas y subcuentas.
- Contrastar la clasificación de pasivos y patrimonio con el Decreto-Ley 120/2026 y las resoluciones financieras del sistema empresarial estatal que entran en vigor en 2027; no asumir que las reglas de 2016 describen íntegramente el marco actualizado.
- Revisar las NCIF vigentes para reconocimiento de pasivos, provisiones, ingresos diferidos, instrumentos financieros, beneficios a empleados, patrimonio, donaciones y presentación de estados financieros.
- Confirmar el Clasificador de Recursos Financieros vigente y su correspondencia con las subcuentas tributarias de 440–449.
- Estudiar legislación laboral, seguridad social y tributaria aplicable a nóminas, retenciones, vacaciones y subsidios.
- Verificar contratos y normativa bancaria para sobregiros, préstamos, efectos de pago, factoraje, garantías y operaciones en monedas.
- Precisar la estructura patrimonial y los movimientos admitidos para empresa estatal, sociedad mercantil, cooperativa, MIPYME, trabajador por cuenta propia y otros perfiles.
- Confirmar el alcance y uso actual de las cuentas exclusivas de OSDE, seguro, cooperativas y otras entidades.
- Estudiar los procesos de distribución de utilidades, dividendos, reservas, aportes, pagos a cuenta y relaciones financieras con el Estado en el marco vigente de 2027.
- Obtener modelos no confidenciales de facturas, efectos, contratos, declaraciones, nóminas, comprobantes de retención, actas de distribución, pagos y conciliaciones.
- Determinar qué funciones requieren módulos propios y cuáles pueden ser servicios compartidos del núcleo, sin aprobar todavía la implementación de nóminas, recursos humanos, fiscalidad avanzada o tesorería bancaria integrada.
- Confirmar controles, permisos, conservación documental y requisitos de certificación aplicables a cada segmento.

**Estado:** matriz funcional inicial elaborada para obligaciones comerciales, fiscales, laborales, financieras, provisiones, pasivos de largo plazo, patrimonio estatal y capital contable no estatal. Es material de estudio y diseño; no constituye dictamen contable, implementación aprobada ni confirmación de vigencia integral del clasificador de 2016.

#### Fuente normativa consultada

- Gaceta Oficial de la República de Cuba, No. 39 Extraordinaria, 5 de diciembre de 2016, Resolución 494/2016, Anexos Nos. 1 y 2, grupo 20 (pasivos) y grupo 30 (patrimonio/capital contable), páginas 500–534 y concordantes: https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf
- Resolución 494/2016, ficha normativa y ámbito de aplicación: https://www.cibercuba.com/s/gacetaoficial/resolucion-494-de-2016-de-ministerio-de-finanzas-y-precios
- Decreto-Ley 120/2026, del Sistema Empresarial Estatal Cubano, Gaceta Oficial No. 72 Ordinaria de 2 de septiembre de 2026: https://www.cibercuba.com/s/gacetaoficial/decreto-ley-120-de-2026-de-consejo-de-estado



### 15.19. Matriz funcional de costos, gastos, ingresos, ventas y determinación del resultado

#### 15.19.1. Objetivo y marco del estudio

Esta matriz aborda el ciclo económico que transforma recursos en productos y servicios, registra los ingresos derivados de su entrega y determina el resultado del período. Comprende las cuentas de producción (700–739), las cuentas nominales deudoras (800–873), las cuentas nominales acreedoras (900–953) y la cuenta de cierre 999 del Anexo No. 2 de la Resolución 494/2016.

La referencia normativa complementaria principal es la Norma Específica de Contabilidad No. 12, «Contabilidad de Gestión», aprobada por la Resolución 935/2018. Esta norma define el sistema de costos como un conjunto de métodos, normas y procedimientos de planificación, determinación, análisis y registro de gastos interrelacionados con los subsistemas de producción y control de recursos. Se aplica a entidades productivas y de servicios, incluyendo comercializadoras mayoristas y minoristas, instituciones financieras y entidades de seguro.

La Resolución 494/2016 excluye expresamente impuestos, tasas y contribuciones del costo de producción, y la NEC 12 precisa otros conceptos que no deben incorporarse al costo. Por tanto, ContaMovil ++ debe separar los conceptos que forman costo, los gastos del período, las partidas de presentación y los importes que constituyen obligaciones o ingresos de otra naturaleza.

Este documento es una matriz de análisis y diseño. No sustituye la revisión de modificaciones normativas posteriores ni define por sí solo la política de costos de una entidad concreta.

#### 15.19.2. Principios estructurales: elementos, partidas, centros y objetos de costo

La NEC 12 exige clasificar los gastos por elementos según su naturaleza económica y agrupar por partidas los que forman parte del costo, atendiendo a su origen y destino. El centro de costo es la unidad mínima de recopilación de gastos; el objeto de costo puede ser un producto, servicio, actividad, área o cualquier unidad sobre la que la entidad necesita calcular costos.

El sistema debe mantener dimensiones distintas, relacionadas pero no confundidas:

1. **Cuenta contable:** clasificación del hecho económico en el plan de cuentas adoptado.
2. **Elemento de gasto:** naturaleza económica del consumo.
3. **Partida/subpartida de costo:** origen, destino y forma directa o indirecta en que el consumo se incorpora al costo.
4. **Centro de costo:** unidad mínima de acumulación y análisis.
5. **Área de responsabilidad:** unidad organizativa o funcional con responsable facultado para actuar sobre los gastos.
6. **Actividad/proceso:** proceso productivo, auxiliar, de servicio, comercial o administrativo.
7. **Objeto de costo:** producto, lote, servicio, pedido, proyecto, cultivo, actividad o agrupación cuyo costo se desea calcular.
8. **Período y versión de política:** fecha de vigencia de la ficha, norma, presupuesto, método y parámetros aplicados.

La entidad determina el nivel de análisis que mejor responda a su organización y sistema productivo. La NEC 12 permite que el orden de desglose sea primero por centro de costo y luego por elemento, o a la inversa, y que la codificación de partidas/subpartidas se determine por cada entidad. ContaMovil ++ debe soportar ambas presentaciones sin duplicar el gasto original.

#### 15.19.3. Elementos obligatorios de gasto

La NEC 12 establece seis elementos obligatorios:

- Materias primas y materiales.
- Combustibles y lubricantes.
- Energía.
- Gasto de personal, incluyendo salario y acumulación de vacaciones según legislación laboral.
- Depreciación y amortización.
- Otros gastos monetarios.

Dentro de otros gastos monetarios se desglosan servicios comprados entre entidades, incluyendo mantenimiento y reparación constructivos, reparación y mantenimiento de viales, otros mantenimientos y reparaciones corrientes, importación de servicios y viáticos.

La aplicación debe permitir configurar subelementos adicionales para el análisis interno, sin romper la agregación a los seis elementos exigidos. Cada apunte de gasto debe conservar cuenta, importe, moneda, fecha, documento, tercero, centro de costo, elemento y demás dimensiones aplicables. Si una operación se distribuye entre centros o productos, el desglose debe conservar la suma exacta del documento fuente.

#### 15.19.4. Partidas de costo y distinción entre directo e indirecto

La norma permite que cada entidad establezca las partidas y subpartidas necesarias según su proceso y la significación de cada grupo de gastos. Sin embargo, la agregación debe permitir identificar como mínimo:

- Materias primas y materiales.
- Gastos de personal.
- Otros gastos directos.
- Gastos indirectos de producción.

Los gastos directos son identificables con un producto o servicio específico: materias primas, materiales directos, combustible, energía, salarios directos, servicios productivos y depreciación de activos que intervienen directamente. Los indirectos no se identifican con un producto o servicio particular y deben asignarse mediante bases razonables: mantenimiento general, depreciación de equipos compartidos, dirección y servicios auxiliares, entre otros.

El sistema debe permitir:
- Crear partidas/subpartidas por entidad y período.
- Declarar su naturaleza directa o indirecta y los objetos a los que se aplica.
- Definir bases de distribución por tipo de gasto.
- Documentar el origen de cada cuota o porcentaje de reparto.
- Versionar la regla y la fecha de vigencia.
- Ejecutar una simulación antes de contabilizar la distribución.
- Conservar el detalle original y el cálculo resultante.
- Revertir una distribución errónea mediante un movimiento compensatorio autorizado.

No debe existir una única base universal de prorrateo. La NEC 12 indica que las bases deben definirse por la entidad según el tipo de gasto y su afinidad; menciona como base habitual el salario de trabajadores directos, pero no lo impone para todos los gastos.

#### 15.19.5. Planificación de costos, presupuestos y fichas de costo

La planificación del costo debe apoyarse en normas de consumo, series históricas, capacidades utilizadas, medidas de eficiencia y análisis por unidad organizativa. La norma destaca el método normativo, mediante presupuestos de gastos por área de responsabilidad, y admite el método analítico cuando existan datos históricos y condiciones suficientes.

ContaMovil ++ debe prever:
- Presupuesto de compras y abastecimiento.
- Presupuesto de ventas y entregas.
- Presupuesto de costo de producción o bienes vendidos.
- Presupuesto de gastos de operación.
- Presupuesto del estado de rendimiento financiero.
- Presupuesto de gastos por elementos.
- Presupuesto de capital y efectivo, vinculados con el resto del sistema.
- Fichas de costo planificado por producto, servicio o grupo homogéneo.
- Historial de costos planificados y reales por período.

La ficha de costo debe permitir expresar cantidades y normas de consumo, mano de obra, tarifas, cuotas de gastos indirectos y costo unitario por partidas. Debe poder confeccionarse para productos/servicios finales e intermedios. Los presupuestos y fichas se aprueban por responsables facultados y se versionan: una modificación no debe alterar retroactivamente la base con la que se evaluó un período anterior.

La comparación plan-real debe identificar desviaciones por cantidad, precio, rendimiento, eficiencia, capacidad, tiempo, consumo y asignación de gastos indirectos cuando los datos permitan separarlas.

#### 15.19.6. Registro de gastos y acumulación de producción: cuentas 700–739

El grupo 700–724 recoge la producción en proceso: gastos que se incluyen directamente en el costo de producciones y servicios ejecutados por la entidad, incluyendo actividades principales, auxiliares, agrícolas y cría/desarrollo/ceba de animales en desarrollo. La producción en proceso debe analizarse por las subcuentas obligatorias y por las dimensiones del sistema de costos.

La cuenta 725 recoge producción propia para insumo. Las cuentas 726–728 registran gastos de reparaciones capitales e inversiones ejecutadas con medios propios, que se trasladan a inversiones en proceso según avance y componente. Las cuentas 731–739 acumulan gastos asociados a la producción que no son identificables con un producto o servicio específico y se distribuyen conforme al sistema de costos.

El modelo funcional debe permitir:
- Orden de producción, lote, servicio, proyecto o actividad.
- Producto y variante, cantidad planificada, iniciada, terminada, transferida y pendiente.
- Receta, norma de consumo, materiales reales y devoluciones.
- Mano de obra directa, tiempo, tarifa y acumulación laboral.
- Maquinaria, equipos, horas de uso, depreciación y consumo energético.
- Servicios auxiliares y gastos indirectos.
- Centro de costo emisor y receptor.
- Fases, operaciones y transferencias entre departamentos.
- Producción defectuosa, reprocesos, mermas dentro de norma y pérdidas extraordinarias.
- Unidades equivalentes y porcentaje de avance cuando corresponda.
- Costos acumulados, costo unitario y conciliación con inventarios.

Los costos de producción en proceso y de producción propia para insumo pueden permanecer como activo al cierre del período cuando representen inventario final de producción en proceso o producción propia pendiente de consumo. No se deben llevar automáticamente a gasto por el mero cierre mensual.

#### 15.19.7. Cálculo de costos reales, planificados, estimados y estándares

La NEC 12 distingue costos reales y predeterminados; estos últimos pueden ser estimados o estándares. Los costos estimados se basan en experiencia y conocimiento; los estándares requieren normas rigurosamente fundamentadas de materiales, tiempo, fuerza de trabajo y gastos indirectos.

El sistema debe permitir diferentes técnicas de valoración según las condiciones de la entidad:
- Costo real.
- Costo predeterminado/estimado.
- Costo estándar, cuando se haya adoptado y se cumplan las condiciones.
- Costo planificado o precio fijo de registro durante el período, con ajuste al real cuando proceda.

La norma dispone que las existencias de producción en proceso, producción propia para insumo y producción terminada se valoren al costo real, con ajustes al final de cada mes, salvo cuando se aplique costo estándar. En entidades con muchos surtidos, el cálculo puede realizarse por grupos homogéneos o familias cuando el cálculo por cada surtido no resulte práctico, manteniendo un criterio consistente entre planificación, registro, valoración y cálculo.

El motor de costos debe conservar:
- Valor inicial y movimientos de costos por objeto.
- Costo planificado/estimado/estándar vigente.
- Costo real calculado y diferencia.
- Método y versión de reglas aplicadas.
- Distribuciones de gastos indirectos.
- Ajustes de cierre y motivos.
- Costo unitario por unidad de medida y unidades equivalentes.
- Evidencia de cálculo y detalle de los componentes.

No se debe imponer costo estándar a una entidad que no dispone de normas técnicas suficientes. Tampoco se debe permitir que un costo planificado permanezca como valoración final cuando la política exige ajuste a costo real.

#### 15.19.8. Producción equivalente, procesos por etapas y productos intermedios

En producciones con unidades incompletas al cierre, la producción equivalente permite expresar el trabajo incorporado como unidades terminadas equivalentes. Debe calcularse cuando proceda y según el grado de avance de cada componente de costo, pues materiales, mano de obra y gastos indirectos pueden incorporarse en etapas diferentes.

Cuando un producto o servicio pasa de un departamento a otro, debe trasladarse con sus costos unitarios directos correctamente calculados. El sistema debe registrar:
- Cantidad recibida y entregada por etapa.
- Unidades iniciadas, terminadas y en proceso.
- Porcentaje de terminación por elemento o componente.
- Costo transferido desde la etapa anterior.
- Costos agregados en la etapa actual.
- Pérdidas normales y anormales.
- Producción equivalente y método utilizado.
- Conciliación entre unidades físicas y costos.

La agregación por genéricos, subgenéricos o familias debe ser consistente a lo largo del tiempo. El sistema no debe combinar en una misma unidad productos con diferencias significativas de costo sin una regla de agrupación documentada.

#### 15.19.9. Costos agrícolas, pecuarios y agroindustriales

La NEC 12 contempla explícitamente actividad agrícola y gastos de cría, desarrollo y ceba de animales en desarrollo dentro del análisis de producción en proceso. Por ello, el diseño debe permitir objetos de costo adaptados al ciclo biológico y productivo, sin pretender resolver con una ficha industrial genérica todas las particularidades del sector.

Dimensiones sectoriales que deberán poder configurarse:
- Campaña, finca, unidad productiva, campo, parcela, lote o área de cultivo.
- Cultivo, variedad, ciclo, fecha de siembra, cosecha y rendimiento.
- Preparación del suelo, semillas, fertilizantes, fitosanitarios, combustible, riego, labores y servicios contratados.
- Mano de obra por actividad y etapa.
- Maquinaria, equipos y horas de uso.
- Producción agrícola en proceso, cosechada, almacenada y transferida.
- Ganado por especie, categoría, lote o unidad productiva; nacimientos, desarrollo, ceba, alimentación, atención veterinaria, mortalidad y transferencias.
- Productos agrícolas, subproductos, residuos recuperables y mermas.
- Costos por hectárea, unidad animal, tonelada, quintal u otra unidad técnica pertinente.
- Costos de transformación agroindustrial y productos intermedios.

Debe distinguirse el costo acumulado de producción del tratamiento contable de activos biológicos y productos agrícolas, que requiere normas específicas y fue señalado como pendiente en la sección 15.17. Los datos físicos de producción y rendimiento son necesarios para el cálculo, pero no sustituyen el reconocimiento contable definido por la norma aplicable.

#### 15.19.10. Gastos que no se incorporan al costo de producción

La NEC 12 excluye del costo, entre otros, impuestos, tasas y contribuciones; multas, sanciones, morosidad e indemnizaciones por incumplimiento; pérdidas por variación de tasas de cambio; gastos por estadía; gastos financieros; gastos generales y de administración; gastos de distribución y ventas; gastos de capacitación; faltantes y pérdidas de bienes; pérdidas por desastres y determinadas paralizaciones.

El sistema debe disponer de reglas de clasificación y validación para evitar que estos conceptos se incorporen a la producción por error. No obstante, excluir un gasto del costo no significa omitir su registro: debe clasificarse en la cuenta y categoría de gasto que corresponda, conservar documento y centro/área responsable y reflejarse correctamente en el resultado.

Las reglas deben ser configurables y versionadas según perfil y normativa vigente. No se debe inferir la clasificación únicamente por el nombre de una factura o proveedor: debe atenderse a la naturaleza real del hecho económico, su destino y la política contable aprobada.

#### 15.19.11. Costos de calidad y gastos medioambientales

La NEC 12 incorpora apartados específicos para costos de calidad y gastos medioambientales. ContaMovil ++ debe permitir su identificación analítica sin convertirlos automáticamente en un tipo de costo capitalizable.

Para calidad, pueden requerirse registros de prevención, evaluación, inspección, ensayos, fallos internos, reprocesos, devoluciones y fallos externos. Para medioambiente, pueden requerirse gastos de prevención, control, tratamiento, recuperación, cumplimiento y contingencias. Cada entidad debe definir los elementos, partidas y centros pertinentes y determinar el tratamiento contable de acuerdo con las normas aplicables.

Estos datos pueden apoyar informes de eficiencia, calidad, sostenibilidad y cumplimiento, pero no deben alterar la clasificación contable ni los estados financieros sin una regla aprobada.

#### 15.19.12. Costo de ventas y salida de inventario: cuentas 810–818

El clasificador diferencia:
- 810–813: costo de ventas de la producción.
- 814–817: costo de ventas de mercancías.
- 818: costo por exportación de servicios.

El costo de ventas debe vincularse con la entrega real al cliente, la salida del inventario o la prestación del servicio. El documento de venta no debe reconocer únicamente el ingreso: cuando se produce la entrega, el sistema debe reconocer también la salida de existencias y el costo correspondiente, según el método de valoración adoptado.

La Resolución 494/2016 admite que durante el mes las entregas se registren a costo planificado o precio fijo de registro, con los ajustes necesarios al final del mes para reflejar el costo real. Para mercancías controladas a precio de venta a la población, el clasificador describe un tratamiento particular de descuentos comerciales e impuesto de circulación, que debe validarse con las normas y el perfil vigentes antes de parametrizarlo.

El sistema debe asegurar:
- Vínculo entre factura/entrega y salida de inventario.
- Cantidad, lote, almacén, unidad de medida y costo de salida.
- Costo unitario aplicado y método de valoración.
- Ajuste de costo planificado a real.
- Devolución del cliente con reintegro físico y reversión del costo, cuando proceda.
- Rebaja comercial diferenciada de devolución física.
- Prohibición de duplicar costo de ventas por reintentos o reemisión documental.
- Conciliación entre inventario auxiliar, costo de ventas y mayor contable.

#### 15.19.13. Gastos de distribución, administración, operación y otros: cuentas 819–873

El clasificador diferencia:
- **819–821, distribución y ventas:** gastos posteriores a la terminación del proceso productivo vinculados al almacenamiento, entrega y distribución de la producción terminada.
- **822–824, generales y administración:** gastos administrativos y generales, excluyendo los del personal de dirección vinculado a la producción cuando corresponda.
- **825, gastos de proyectos:** proyectos en los que no existe producción en proceso.
- **826–833, gastos de operación:** actividades sin producción en proceso ni cálculo de costo por producto/servicio, como comercio, gastronomía y determinados servicios.
- **834, administración de OSDE:** cuenta de uso específico.
- **835–838, gastos financieros:** intereses, comisiones y otros conceptos definidos por el clasificador.
- **839, pérdidas por tasas de cambio.**
- **840, financiamiento entregado a OSDE:** uso específico.
- **841 y 843, gastos por estadía:** con análisis por hechos causantes y responsabilidades.
- **845–848, pérdidas; 849, pérdidas por desastres; 850–854, faltantes de bienes.**
- **855–864, otros impuestos, tasas y contribuciones.**
- **865–866, otros gastos; 867, gastos de eventos; 873, recuperación de desastres.**

El sistema debe conservar la causa, responsable, documento, área, proyecto, tercero y autorización de estos gastos. Los conceptos específicos de OSDE, importadores, seguros u otros segmentos deben habilitarse solo en el perfil aplicable. Los gastos de distribución y administración no deben incorporarse al costo fabril por una regla automática general.

#### 15.19.14. Reconocimiento de ingresos, ventas y subvenciones: cuentas 900–953

El clasificador contempla:
- **900–913, ventas:** entregas a clientes de productos terminados, trabajos, servicios y mercancías.
- **914, ventas de bienes destinados a exportación:** análisis por el sistema armonizado de clasificación de productos vigente.
- **915, exportación de servicios:** análisis por el Clasificador de Productos de Cuba vigente.
- **916–919, subvenciones:** ingresos a recibir del Presupuesto del Estado por conceptos aprobados, excluyendo la subvención por pérdida.
- **920–922, ingresos financieros:** intereses, multas e indemnizaciones a terceros, ganancias financieras y otros conceptos.
- **923, financiamiento recibido por OSDE:** uso exclusivo.
- **924, ingresos por variación de tasas de cambio.**
- **925, dividendos ganados.**
- **926–927, ingresos por estadía de navieras y operadores; 928–929, recobros de estadía.**
- **930–939, ingresos por sobrantes una vez investigados y asumidos.**
- **950–952, otros ingresos.**
- **953, donaciones recibidas**, con excepción de recursos destinados a financiar adquisición de activos fijos tangibles, que el clasificador trata en patrimonio/capital contable.

El sistema debe separar el hecho de facturar, la entrega o prestación, el devengo, el cobro y la liquidación fiscal. No debe reconocer ingreso únicamente porque se emitió una proforma, oferta o anticipo, ni posponerlo automáticamente hasta el cobro. La regla de reconocimiento depende del hecho económico y la norma aplicable.

Cada ingreso debe relacionarse con cliente/contraparte, contrato, pedido, entrega, aceptación del servicio, factura, moneda, precio, descuentos, impuestos, vencimiento y cobro. Las subvenciones, donaciones y financiamientos deben conservar su fundamento, entidad otorgante, destino, condiciones y cumplimiento, evitando tratarlos como ventas ordinarias.

#### 15.19.15. Devoluciones, rebajas, impuestos incluidos en ventas y notas de crédito: cuentas 800–809

Las cuentas 800–804 registran devoluciones, rebajas y bonificaciones sobre ventas previamente reconocidas. Las cuentas 805–809 recogen los impuestos incluidos en precios de venta conforme a las disposiciones financieras vigentes.

El flujo debe diferenciar:
- Devolución física de mercancía/producto.
- Reintegro de inventario y reversión del costo de ventas.
- Nota de crédito sin devolución física.
- Rebaja o bonificación comercial.
- Corrección de precio o cantidad.
- Anulación total o parcial de la operación.
- Impuesto incluido en precio y obligación fiscal asociada.

Una nota de crédito debe referenciar el documento original, motivo, artículos/cantidades, importes, impuestos, costo y autorización. No debe borrar ni reescribir la factura original. Las reglas de impuesto por ventas requieren validación de vigencia y perfil; el sistema debe evitar asumir que todos los precios o actividades utilizan el mismo tratamiento.

#### 15.19.16. Cierre contable y determinación del resultado: cuenta 999

La cuenta 999 refleja al cierre el resultado obtenido por la entidad, utilidad o pérdida, derivado del cierre de los saldos de cuentas nominales. El clasificador dispone que, una vez efectuado el cierre, el saldo positivo se transfiera a utilidades retenidas y el negativo a pérdidas, según corresponda al perfil.

El cierre debe ser un proceso controlado, no una acción irreversible:
1. Verificar que los documentos del período estén registrados o identificados como pendientes.
2. Conciliar caja, bancos, clientes, proveedores, inventarios, activos, pasivos, nóminas, impuestos y auxiliares.
3. Completar costeo, ajustes de inventarios y producción en proceso.
4. Calcular costo real y costo de ventas, registrar ajustes de costos planificados/estándar cuando proceda.
5. Registrar depreciación, amortización, provisiones, devengos, diferencias de cambio y otros ajustes de cierre.
6. Revisar ingresos, devoluciones, subvenciones, gastos y clasificación de partidas.
7. Generar balance de comprobación y estados financieros preliminares.
8. Ejecutar validaciones y aprobar el cierre por persona facultada.
9. Cerrar cuentas nominales contra la cuenta de resultado y transferir el saldo conforme al perfil.
10. Bloquear modificaciones ordinarias del período cerrado, permitiendo reapertura o ajustes posteriores únicamente con autorización, motivo y trazabilidad.

El sistema debe distinguir cierre mensual/intermedio de cierre anual y conservar el detalle de asientos y cálculos. El cierre de un período no debe borrar datos auxiliares ni impedir consultas históricas. Debe poder reproducirse el resultado a partir de operaciones, reglas y versiones vigentes en ese período.

#### 15.19.17. Estado de rendimiento financiero e informes de gestión

La Resolución 498/2016 aprueba la Norma Específica de Contabilidad No. 5 sobre proformas de estados financieros. La estructura de rendimiento recoge, entre otras líneas, ventas, devoluciones y rebajas, impuestos por ventas, ventas netas, costo de producción y mercancías, utilidad bruta, gastos de distribución y ventas, gastos generales y administrativos, gastos de operación, gastos financieros y resultado.

ContaMovil ++ debe generar informes a partir de cuentas y movimientos, no de cifras digitadas manualmente. Se requiere:
- Estado de rendimiento financiero por período.
- Comparativo real/plan y período actual/anterior.
- Ventas brutas, devoluciones, rebajas, impuestos y ventas netas.
- Costo de producción/servicios y costo de mercancías.
- Margen o resultado bruto.
- Distribución/ventas, administración, operación y gastos financieros.
- Resultado antes/después de conceptos que exijan presentación separada.
- Análisis por producto, servicio, cliente, actividad, centro de costo y UEB cuando proceda.
- Fichas de costo y márgenes por producto/servicio.
- Ejecución presupuestaria y desviaciones.
- Indicadores de productividad, rendimiento, consumo, costo unitario y eficiencia.
- Exportación e impresión de estados con notas y desgloses exigidos por las normas.

Las líneas y fórmulas deben asociarse a la proforma y versión normativa aplicable, no codificarse como un informe inmutable. La Resolución 498/2016 y sus modelos requieren revisión de vigencia y cambios antes de cerrar el diseño de los estados.

#### 15.19.18. Integración transversal de operaciones: desde el recurso hasta el resultado

Los procesos deben conectar módulos sin duplicar datos:

1. **Compra de insumos:** Compras crea el documento, recepción aumenta inventario, Proveedores registra deuda y Contabilidad reconoce el hecho.
2. **Consumo productivo:** Orden de producción solicita materiales, Inventario entrega, el costo acumula consumo en el objeto y centro de costo.
3. **Nómina productiva:** el gasto de personal se distribuye a centros/órdenes conforme al tiempo y función, generando obligaciones laborales y costos.
4. **Depreciación productiva:** el cálculo del activo genera gasto distribuible al centro/objeto según uso; no se vuelve a registrar manualmente.
5. **Gastos indirectos:** se acumulan por centro y se distribuyen con base aprobada y versionada.
6. **Terminación:** se calcula costo de producción, se transfiere a inventario de productos terminados y se concilia cantidad/costo.
7. **Venta:** se reconoce ingreso y obligación fiscal que corresponda; la entrega reduce inventario y reconoce costo de ventas.
8. **Devolución:** se emite nota de crédito, se ajusta cuenta por cobrar/ingreso/impuesto y se reintegra inventario/revierte costo cuando la mercancía retorna.
9. **Cobro:** se liquida el documento por cobrar y se actualiza caja/bancos; no se vuelve a reconocer ingreso.
10. **Cierre:** se completan costos, conciliaciones, ajustes y resultado del período.

Cada operación económica debe tener identificador único, documentos de origen, estado, fecha efectiva, actor, reglas aplicadas y relaciones con los efectos secundarios. La ejecución repetida debe ser idempotente. Las correcciones deben conservar el registro original y generar movimientos compensatorios autorizados.

#### 15.19.19. Reglas de validación y controles de integridad

- No permitir imputar el mismo gasto simultáneamente como costo directo y como gasto indirecto.
- No distribuir gastos indirectos sin una base, período y regla aprobados.
- No cambiar una ficha de costo histórica sin crear una nueva versión.
- Detectar consumo de materiales superior a existencias o normas, con flujo de autorización para excepciones.
- Conciliar cantidades físicas con costos acumulados.
- Detectar producción terminada sin transferencia de costo o inventario.
- Impedir costo de ventas sin documento de entrega/servicio o excepción autorizada.
- Impedir una devolución superior a cantidades o importes efectivamente vendidos, salvo ajuste justificado.
- Evitar que el cobro duplique el ingreso ya devengado.
- Evitar que anticipos, depósitos, préstamos o donaciones se registren como ventas sin fundamento.
- Alertar gastos potencialmente excluidos del costo por su naturaleza.
- Mantener separación de funciones entre registro, distribución, aprobación y cierre.
- Bloquear el cierre con conciliaciones críticas pendientes, salvo excepción documentada y autorizada.
- Mantener balance de comprobación y ecuación contable coherentes después de cada operación y al cierre.

#### 15.19.20. Escenarios mínimos de aceptación funcional

1. Registrar el consumo de materiales, salario y energía en una orden de producción y acumularlos en su centro de costo.
2. Distribuir gastos indirectos entre dos productos utilizando bases diferentes, con trazabilidad de la regla.
3. Calcular una ficha de costo planificado y compararla con el costo real.
4. Registrar producción en proceso al cierre de mes y calcular unidades equivalentes cuando proceda.
5. Transferir producción entre dos etapas productivas conservando el costo acumulado.
6. Registrar producción agrícola por parcela/campaña, consumo de insumos, labores y cosecha.
7. Registrar cría y desarrollo de animales con costos por categoría/lote y movimientos físicos.
8. Registrar producción terminada y transferir su costo al inventario.
9. Vender mercancías, reducir inventario y reconocer el costo de ventas asociado a la entrega.
10. Registrar una venta con costo planificado durante el mes y ajustar al costo real al cierre.
11. Registrar una devolución parcial, nota de crédito, reintegro de inventario y reversión de costo.
12. Registrar una rebaja comercial sin devolución física y conservar el vínculo con la factura original.
13. Registrar un servicio prestado, devengar el ingreso y después cobrarlo sin duplicar ingresos.
14. Clasificar un gasto administrativo y comprobar que no se incorpora al costo de producción.
15. Registrar impuestos, sanciones o gastos financieros sin distribuirlos indebidamente al costo.
16. Registrar depreciación de maquinaria productiva y distribuirla al centro/objeto que corresponda.
17. Comparar presupuesto de gastos con ejecución real y explicar desviaciones.
18. Generar el estado de rendimiento financiero con datos contables y proforma vigente.
19. Ejecutar cierre mensual con conciliación de producción en proceso, inventario y costo de ventas.
20. Ejecutar cierre anual, transferir cuentas nominales a resultado y conservar el detalle del período.
21. Repetir una entrega, consumo o cierre sin duplicar movimientos ni asientos.
22. Reabrir un período cerrado mediante autorización, motivo, auditoría y asiento de ajuste, sin borrar el cierre original.

#### 15.19.21. Pendientes de validación normativa y funcional

- Confirmar vigencia, modificaciones y ámbito de aplicación de la Resolución 494/2016 y de la NEC 12 aprobada por Resolución 935/2018.
- Verificar las actualizaciones posteriores de las Normas Cubanas de Información Financiera, modelos de estados y proformas, especialmente la Resolución 498/2016 y cualquier sustitución o modificación.
- Revisar los cambios de marco financiero y empresarial que entran en vigor en 2027 y su repercusión en cuentas de ingresos, gastos, subvenciones, financiamiento y resultado.
- Obtener y estudiar los textos oficiales completos de las normas de ingresos, inventarios, instrumentos financieros, subvenciones, agricultura, activos biológicos y presentación de estados financieros.
- Confirmar el tratamiento vigente de precios fijos de registro, costo planificado, costo real, costo estándar y mercancías a precio de venta a la población.
- Validar los elementos obligatorios de gastos y partidas por perfil de entidad y las reglas de exclusión del costo.
- Investigar sistemas de costos aplicables a empresas agrícolas, pecuarias, agroindustriales, comerciales, gastronómicas y de servicios.
- Precisar la integración entre costo contable, presupuestos, plan económico, formación de precios y obligaciones fiscales.
- Estudiar modelos reales no confidenciales de órdenes de producción, vales de salida, partes de producción, nóminas, fichas de costo, hojas de cálculo de costo, entregas, devoluciones y cierres.
- Determinar las capacidades mínimas de costeo para primera versión y separar las técnicas avanzadas (costeo por procesos complejo, coproductos/subproductos, producción conjunta, estándares avanzados, calidad y medioambiente) para etapas posteriores.
- Definir los requisitos de rendimiento en Android ARM32 para cálculos por lotes y cierres de períodos extensos, manteniendo cálculos decimales exactos y procesos reanudables.

**Estado:** matriz funcional inicial elaborada para contabilidad de gestión, costos, producción, gastos, ventas, ingresos y resultado. Establece dimensiones y flujos que deberán integrarse con inventarios, nóminas, activos, compras, ventas, tesorería y Contabilidad General. Es material de estudio y diseño, no implementación aprobada ni dictamen contable definitivo.

#### Fuente normativa consultada

- Gaceta Oficial de la República de Cuba, No. 39 Extraordinaria, 5 de diciembre de 2016, Resolución 494/2016, Anexo No. 2, cuentas 700–953 y cuenta 999: https://api-gaceta.eltoque.com/files/goc-2016-ex39.pdf
- Gaceta Oficial de la República de Cuba, No. 15 Ordinaria, 21 de febrero de 2019, Resolución 935/2018, que aprueba la Norma Específica de Contabilidad No. 12 «Contabilidad de Gestión»: https://www.cibercuba.com/s/gacetaoficial/resolucion-935-de-2018-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, Resolución 498/2016, que aprueba la Norma Específica de Contabilidad No. 5 sobre proformas de los Estados Financieros: https://www.cibercuba.com/s/gacetaoficial/resolucion-498-de-2016-de-ministerio-de-finanzas-y-precios


#### 15.20. Matriz funcional de estados financieros, presentación, notas, consolidación y cierre

##### 15.20.1. Objetivo y alcance

Esta matriz define cómo ContaMovil ++ transforma los registros contables y auxiliares en información financiera verificable, comparable y presentable. Los estados no deben construirse como documentos aislados ni mediante captura manual de totales: cada importe debe proceder de saldos, movimientos, ajustes y reglas identificables del sistema contable.

El diseño debe distinguir cuatro productos relacionados, pero no equivalentes:

1. **Estados financieros de propósito general y proformas normativas:** documentos preparados conforme a las Normas Cubanas de Información Financiera (NCIF), las proformas aplicables y el perfil de entidad.
2. **Información financiera intermedia:** estados y notas preparados para períodos mensuales u otros períodos exigidos, con el nivel de detalle que corresponda.
3. **Informes de gestión:** análisis por UEB, establecimiento, centro de costo, actividad, producto, proyecto, campaña agrícola, responsable o cualquier dimensión autorizada. Pueden ser más detallados que los estados oficiales, pero no deben presentarse como sustitutos de estos.
4. **Información consolidada o agregada:** información de varias unidades o entidades, preparada únicamente cuando exista fundamento organizativo, contable y normativo para ello.

La aplicación inicial se orienta a la actividad económica cubana. La arquitectura debe permitir perfiles jurisdiccionales posteriores sin convertir las proformas cubanas en estructuras universales e inmutables.

##### 15.20.2. Marco normativo de referencia y cautelas de vigencia

- La Resolución 235/2005 del Ministerio de Finanzas y Precios puso en vigor las NCIF y la Norma Cubana de Contabilidad No. 1 (NCC 1), relativa a la presentación de estados financieros. La Resolución ha recibido modificaciones posteriores; por tanto, el sistema debe identificar la versión normativa aplicable a cada período y no tratar el texto inicial como una norma congelada.
- La Resolución 498/2016 aprobó la Norma Específica de Contabilidad No. 5 (NEC 5), modificación No. 4, con proformas para la actividad empresarial, unidades presupuestadas de tratamiento especial y sector cooperativo agropecuario y no agropecuario. Establece que los estados financieros son registros oficiales y que deben acompañarse de las notas o memorias correspondientes.
- La Resolución 224/2021 modificó el anexo de la Resolución 498/2016 e incorporó la proforma EFE 5927-00, relativa a pagos a personas naturales y otras formas de gestión no estatal. No debe confundirse esta modificación puntual con una sustitución integral de la NEC 5.
- La Resolución 120/2021 aprobó la NCC 11 sobre Estados Financieros Consolidados. Su ámbito incluye empresas estatales y sociedades mercantiles de capital 100 % cubano que descentralicen su contabilidad hacia UEB subordinadas, así como OSDE con UEB subordinadas directamente y contabilidad descentralizada.
- La Resolución 381/2019 modificó los plazos de emisión de estados financieros intermedios y anuales. Los plazos deben mantenerse como parámetros normativos versionados y configurables por tipo de entidad y nivel informante, sujetos a verificación de modificaciones posteriores.
- El Decreto-Ley 120/2026 establece obligaciones contables para la empresa estatal, entre ellas registrar las operaciones, emitir estados financieros según las NCIF y conservar documentos primarios y registros. Su relación con las normas anteriores, con la autonomía de la empresa y con las UEB debe reflejarse en el perfil estatal.

**Cautela:** las fuentes consultadas permiten identificar estas normas y sus contenidos, pero no constituyen por sí solas una certificación de vigencia integral a la fecha de implementación. Antes de habilitar una salida como «modelo oficial vigente» deberá verificarse la cadena completa de modificaciones, derogaciones, disposiciones transitorias y normas complementarias aplicables al período y al tipo de entidad.

##### 15.20.3. Catálogo de estados, proformas e informes

El catálogo debe mantener separadas la denominación contable, el código oficial de proforma, su versión, el perfil de aplicación, periodicidad, unidad de medida, fecha de vigencia, estructura, reglas de cálculo y notas asociadas.

Como referencias identificadas en la NEC 5 se encuentran:

- EFE 5920-04: Estado de Situación.
- EFE 5921-04: Estado de Rendimiento Financiero.
- EFE 5922-04: Estado de Rendimiento Financiero para la actividad de seguro y reaseguro.
- EFE 5924-04: Estado de Gastos por Elementos.
- EFE 5925-04: Estado de Inversiones.
- EFE 5926-04: Estado de Valor Agregado Bruto.
- EFE 5927-00: Estado de Pagos a Personas Naturales y Otras Formas de Gestión no Estatal, incorporado por la Resolución 224/2021.

No todas las proformas corresponden a todos los perfiles. El sistema debe filtrar por actividad, naturaleza jurídica, régimen contable y norma vigente, sin ofrecer como obligatorio un modelo que no aplique a la entidad.

La NCC 1 contempla un conjunto completo de estados que incluye Estado de Situación, Estado de Resultado o Rendimiento, información sobre cambios en la situación financiera, Estado de Flujos de Efectivo, cambios en el patrimonio y notas. La relación exacta entre esos componentes generales y las proformas específicas exigibles a cada perfil debe validarse con el Manual de NCIF y las disposiciones vigentes. No se debe inferir que la ausencia de una proforma específica en el listado de la NEC 5 elimina la obligación de revelar la información que corresponda según la NCC 1.

##### 15.20.4. Estado de Situación y balance de comprobación

El Estado de Situación debe generarse desde los saldos contables a la fecha de corte, con clasificación y agrupación según la proforma aplicable. Debe contemplar, entre otros:

- Activos circulantes y no circulantes.
- Pasivos circulantes y no circulantes.
- Patrimonio neto o capital contable, según el perfil de entidad.
- Cuentas reguladoras, provisiones y deterioros presentados conforme a las reglas aplicables.
- Notas vinculadas a las partidas que requieren desglose o explicación.

El sistema debe ofrecer un balance de comprobación previo y posterior a los ajustes, con saldos iniciales, débitos, créditos y saldos finales por cuenta. Debe permitir consultar el detalle desde cada cifra agregada hasta la cuenta, asiento, documento primario y operación de origen.

Controles esenciales:

- Total de débitos y créditos del mayor equilibrados.
- Coherencia de la ecuación contable y de los subtotales de la proforma.
- Conciliación entre auxiliares y cuentas de control: caja, bancos, clientes, proveedores, inventarios, activos fijos, nóminas, impuestos y otras cuentas con auxiliares.
- Separación de saldos deudores y acreedores cuando la norma o la naturaleza de la cuenta lo requiera.
- Identificación de saldos anormales, cuentas sin movimiento, cuentas inactivas con saldo y partidas pendientes de clasificación.
- Comparación entre apertura, plan y real acumulado cuando la proforma lo solicite.

El balance de comprobación es una herramienta de control y no sustituye al Estado de Situación ni certifica por sí solo que todas las operaciones estén correctamente clasificadas.

##### 15.20.5. Estado de Rendimiento Financiero y estados complementarios

El Estado de Rendimiento Financiero se construye a partir de las cuentas de ingresos, costos y gastos, considerando las reclasificaciones y ajustes aprobados. Debe conservar la relación con la matriz de costos, gastos, ventas, ingresos y resultado de la sección 15.19.

Los informes complementarios deben incluir, cuando correspondan al perfil y a la norma:

- Estado de Gastos por Elementos.
- Estado de Inversiones.
- Estado de Valor Agregado Bruto.
- Proformas sectoriales, incluidas las de seguro y reaseguro.
- Información de pagos a personas naturales y otras formas de gestión no estatal.
- Otros modelos exigidos por el organismo rector o por el marco aplicable.

Las cifras deben derivarse de cuentas y dimensiones analíticas. No se deben sumar categorías incompatibles ni duplicar importes por utilizar simultáneamente el mayor y los auxiliares como fuentes independientes.

##### 15.20.6. Estado de Flujos de Efectivo

El módulo debe producir información sobre flujos de efectivo clasificados en actividades de operación, inversión y financiación, de acuerdo con la NCC aplicable.

La NCC 1 contempla los métodos directo e indirecto para informar los flujos de operación y aconseja el método directo. Por ello, el diseño debe prever ambos métodos cuando sean admisibles, sin asumir que una preferencia metodológica equivale a una obligación universal.

Requisitos funcionales:

- Identificar cobros y pagos reales a partir de caja, bancos y equivalentes de efectivo.
- Clasificar cada flujo por actividad y concepto, con reglas configurables y trazables.
- Diferenciar el cobro de una venta del reconocimiento contable del ingreso; el pago de una deuda del reconocimiento del gasto; y la adquisición de activos del gasto corriente.
- Excluir del flujo los movimientos internos entre componentes que constituyen efectivo y equivalentes, evitando presentarlos como cobros o pagos externos.
- Desglosar los componentes de operaciones mixtas, por ejemplo, principal e intereses de un préstamo, según el tratamiento normativo.
- Conciliar efectivo y equivalentes al inicio y al final del período con los saldos contables correspondientes.
- Permitir explicación de diferencias por moneda, conversión, reclasificación o partidas pendientes, según las reglas vigentes.

El método directo debe apoyarse en movimientos efectivamente cobrados y pagados. El indirecto debe partir del resultado y ajustar partidas no monetarias, devengos y operaciones cuyos flujos se clasifican como inversión o financiación. El sistema no debe fabricar un flujo de caja a partir del resultado neto.

##### 15.20.7. Estado de Cambios en el Patrimonio y movimientos de inversión estatal

Debe existir un registro de movimientos por componente patrimonial, distinguiendo los perfiles que utilizan patrimonio neto, capital contable o inversión estatal. El estado debe explicar el saldo inicial, movimientos del período y saldo final, incluyendo cuando proceda:

- Resultado del período.
- Aportes, aplicaciones, devoluciones o modificaciones de capital.
- Reservas y destinos de utilidades.
- Distribuciones, dividendos y aportes por rendimiento de la inversión estatal.
- Donaciones, subvenciones u otros movimientos reconocidos directamente en patrimonio cuando la norma lo permita.
- Correcciones de errores y cambios de políticas contables con el tratamiento correspondiente.
- Participaciones no controladoras en estados consolidados, cuando proceda.

Para entidades estatales, el tratamiento de la inversión estatal, reservas, utilidades retenidas y relaciones con el propietario debe seguir el perfil normativo vigente, incluyendo las disposiciones que entren en vigor en 2027. No se debe imponer el modelo de capital social de una sociedad mercantil a una empresa estatal ni el modelo estatal a una cooperativa o MIPYME.

##### 15.20.8. Notas y memorias a los estados financieros

Las notas forman parte del conjunto de información financiera y no deben ser un campo de texto opcional sin estructura. El sistema debe ofrecer notas numeradas y versionadas, con referencias cruzadas desde las partidas de los estados, y permitir combinar datos calculados con explicaciones redactadas y aprobadas por la entidad.

Como mínimo, el diseño debe contemplar:

- Identificación de la entidad, actividad, período, moneda y marco contable aplicado.
- Bases de preparación y políticas contables significativas.
- Desgloses de partidas materiales y conciliaciones relevantes.
- Cambios de políticas, estimaciones y correcciones de errores.
- Saldos y operaciones con partes relacionadas y unidades del grupo.
- Compromisos, contingencias, litigios, garantías y hechos posteriores cuando sean exigibles.
- Restricciones, riesgos, incertidumbres y otras explicaciones relevantes.
- Información sobre entidades incluidas o excluidas de consolidación, sus razones y fechas de cierre.
- Explicación de diferencias entre políticas contables o bases de preparación, cuando no haya sido posible homogeneizarlas.

Las notas deben poder generarse parcialmente desde los auxiliares, pero el responsable contable debe revisar, completar y aprobar las explicaciones. Una nota no puede modificar silenciosamente una cifra del mayor.

##### 15.20.9. Consolidación y presentación por empresa, UEB y grupo

La estructura organizativa debe distinguir persona jurídica, OSDE, empresa, UEB, establecimiento, almacén, caja, banco y centro de costo. La UEB es una unidad organizativa y no debe recibir automáticamente personalidad jurídica por el hecho de tener contabilidad descentralizada.

La NCC 11 establece que, en las entidades con UEB, la consolidación de estas constituye el primer nivel. Para su preparación se requiere homogeneizar y agregar información, ajustar diferencias y eliminar operaciones recíprocas. La autorización para emitir estados financieros y el ámbito de aplicación de la norma deben verificarse en cada caso.

El sistema debe permitir:

1. Informes internos de cada UEB, incluso cuando no sean estados financieros legales independientes.
2. Estados de la entidad consolidante, según su nivel de responsabilidad y normativa.
3. Consolidación de UEB autorizadas a emitir estados financieros.
4. Consolidación de entidades subordinadas cuando exista control y se cumplan las condiciones normativas.
5. Informes de grupo y agregados de gestión, claramente identificados para no confundirlos con estados individuales.

La consolidación debe contemplar:

- Mismo período y fecha de referencia, o ajustes documentados cuando difieran.
- Políticas contables, criterios de valoración, clasificación y terminología homogéneos.
- Correspondencia entre operaciones internas y reconocimiento mutuo en las unidades.
- Eliminación de saldos recíprocos: cuentas por cobrar/pagar, préstamos, efectos y otras obligaciones internas.
- Eliminación de ingresos y gastos por ventas y servicios internos.
- Eliminación de transferencias internas de activos y de resultados no realizados cuando corresponda.
- Tratamiento patrimonial y de participaciones no controladoras cuando exista participación parcial.
- Registro de operaciones en tránsito para evitar diferencias por cortes o fechas de contabilización.
- Notas que identifiquen las entidades consolidadas, excluidas y las causas de exclusión.

Las eliminaciones deben mantenerse en un diario de consolidación separado, con identificación de período, entidades afectadas, motivo, regla, asiento y responsable. Nunca deben borrar los registros originales de las unidades.

##### 15.20.10. Cierre mensual, intermedio y anual

El cierre debe ser un proceso guiado, con tareas dependientes y controles previos. Debe admitir calendarios y períodos configurables por perfil, pero impedir que se cambie retroactivamente una fecha de cierre sin autorización y trazabilidad.

Secuencia funcional propuesta:

1. Verificar que las operaciones del período estén registradas y que no existan documentos pendientes sin tratamiento.
2. Conciliar caja, bancos, clientes, proveedores, inventarios, activos fijos, nóminas, impuestos y demás auxiliares.
3. Revisar operaciones en tránsito, anticipos, devengos, provisiones y diferencias de cambio.
4. Ejecutar depreciaciones, amortizaciones, deterioros, provisiones, distribución de costos y ajustes de inventario aplicables.
5. Revisar costos de producción en proceso, producción terminada, costo de ventas y gastos del período.
6. Generar balance de comprobación y listado de excepciones.
7. Preparar ajustes, reclasificaciones y asientos de regularización con aprobación.
8. Generar estados y notas preliminares.
9. Ejecutar controles aritméticos, contables, de integridad y de conciliación.
10. Revisar y aprobar los estados por los responsables autorizados.
11. Emitir los documentos correspondientes y conservar una copia inalterable de la versión emitida.
12. Bloquear el período para operaciones ordinarias y abrir el siguiente período conforme a las reglas de la entidad.

El cierre anual añade los procedimientos específicos de determinación del resultado, cierre de cuentas nominales, aplicación de utilidades o tratamiento de pérdidas, movimientos patrimoniales, ajustes de cierre y preparación de información anual. Debe conservar el detalle de las cuentas y movimientos que originaron los saldos, aunque se inicie el nuevo ejercicio.

Estados del período propuestos: abierto, en revisión, pendiente de aprobación, cerrado y reabierto mediante autorización. Los nombres definitivos y transiciones deben definirse con el flujo de aprobación de la entidad.

##### 15.20.11. Reapertura, correcciones y versiones emitidas

No se permitirá editar directamente un período cerrado ni reemplazar un estado financiero emitido sin dejar rastro. Las correcciones posteriores deben realizarse mediante asientos de ajuste, reversiones o procedimientos de reapertura autorizados, de acuerdo con el marco contable aplicable.

Cada emisión debe conservar:

- Identificador de período y entidad.
- Versión de proforma, políticas y reglas de cálculo utilizadas.
- Fecha y hora de preparación, revisión, aprobación y emisión.
- Usuario o responsable de cada acción.
- Saldos y asientos fuente.
- Ajustes y eliminaciones aplicados.
- Notas y anexos incluidos.
- Copia exacta del documento generado y su huella de integridad.

Una nueva emisión debe identificarse como nueva versión y explicar qué cambió, por qué, quién lo autorizó y qué documentos anteriores sustituye, si corresponde. La copia anterior no se elimina.

##### 15.20.12. Generación, exportación y archivo documental

Los documentos deben generarse desde una misma estructura de datos y reglas de cálculo para evitar que PDF, vista previa y exportación presenten cifras diferentes.

Capacidades previstas:

- Vista previa con paginación y validación antes de emitir.
- PDF con identificación de entidad, período, moneda, proforma, notas, firmas y aprobaciones requeridas.
- Exportación tabular para análisis, cuando esté permitida, sin alterar el documento oficial.
- Impresión legible, con encabezados repetidos, totales y notas cruzadas.
- Archivo local por entidad, ejercicio, período y tipo de documento.
- Copia de seguridad que incluya estados emitidos, notas, anexos y metadatos de aprobación.
- Reimpresión de una emisión histórica conservando su versión exacta.

La exportación no debe reemplazar el libro contable ni utilizarse como mecanismo interno de integración entre módulos.

##### 15.20.13. Seguridad, auditoría y control de acceso

Se requieren permisos diferenciados para preparar, revisar, aprobar, emitir, cerrar, reabrir y consultar estados financieros. Una misma persona no debe acumular funciones incompatibles cuando el perfil de control interno de la entidad exija segregación.

El registro de auditoría debe recoger intentos fallidos, cambios de parámetros, sustitución de proformas, ajustes, reclasificaciones, eliminaciones de consolidación, aprobaciones, emisiones, exportaciones y reaperturas. Los estados emitidos deben ser de solo lectura y estar protegidos contra modificación accidental.

El sistema debe permitir configurar niveles de autorización por entidad y unidad organizativa, sin debilitar controles esenciales ni permitir que un usuario se apruebe a sí mismo una operación cuando exista segregación obligatoria.

##### 15.20.14. Integración con el resto del sistema

Los estados financieros son una salida del núcleo contable y reciben información de todos los módulos integrados:

- Tesorería: efectivo, bancos, conciliaciones y flujos.
- Clientes y Cobros: derechos de cobro, anticipos, ingresos y saldos.
- Proveedores y obligaciones: cuentas por pagar, pagos y compromisos.
- Inventarios: existencias, costo, deterioros y movimientos.
- Activos: altas, bajas, depreciación, amortización y deterioro.
- Nóminas: gastos de personal, retenciones y obligaciones laborales.
- Costos y Producción: producción en proceso, costo de producción, costo de ventas y gastos.
- Presupuesto: plan, ejecución y desviaciones.
- Patrimonio y relaciones con el propietario: inversión estatal, capital, reservas y distribución de utilidades.
- Auditoría: trazabilidad documental, aprobaciones, incidencias y controles.

Los informes deben poder desglosarse desde el total hasta el módulo de origen, sin contabilizar dos veces el mismo hecho económico.

##### 15.20.15. Reglas automáticas y controles de aceptación

- No emitir un estado si el mayor está descuadrado o existen errores críticos de integridad.
- No presentar como conciliado un auxiliar que difiere de su cuenta de control.
- No permitir que el efectivo final del Estado de Flujos de Efectivo contradiga los saldos de efectivo y equivalentes sin una diferencia explicada.
- No consolidar unidades con períodos, políticas o clasificaciones incompatibles sin ajustes documentados.
- No eliminar operaciones recíprocas sin identificar las dos partes y la operación de origen.
- No considerar una transferencia interna como ingreso o gasto externo del grupo.
- No presentar como estado legal independiente un informe interno de UEB sin autorización normativa.
- No generar una nota sin referencia al período, estado y partida a la que corresponde cuando exista esa relación.
- No permitir la emisión de una versión nueva sin conservar la anterior.
- No reabrir un período sin autorización, motivo y registro de auditoría.
- No cerrar el ejercicio sin ejecutar las tareas de regularización y resultado que correspondan al perfil.
- No sustituir una proforma oficial por una plantilla personalizada sin identificar que se trata de un informe interno.
- Mantener los cálculos con precisión decimal y aplicar redondeos únicamente en los niveles exigidos por la proforma.
- Conservar trazabilidad de cada cifra hasta su cuenta, asiento, documento y operación de origen.

##### 15.20.16. Escenarios mínimos de aceptación funcional

1. Generar un balance de comprobación y localizar el asiento que origina una diferencia.
2. Generar el Estado de Situación con sus subtotales y referencias a notas.
3. Generar el Estado de Rendimiento Financiero y reconciliarlo con las cuentas nominales.
4. Generar el Estado de Gastos por Elementos desde los registros de costos y gastos.
5. Generar el Estado de Inversiones a partir de los movimientos del proceso inversionista.
6. Generar el Estado de Valor Agregado Bruto y rastrear cada componente hasta sus cuentas fuente.
7. Preparar la proforma 5927-00 y separar pagos a personas naturales y otras formas de gestión conforme a sus campos.
8. Generar el Estado de Flujos de Efectivo por método directo y reconciliar efectivo inicial y final.
9. Generar el Estado de Flujos de Efectivo por método indirecto y explicar los ajustes no monetarios.
10. Registrar una transferencia entre dos cuentas bancarias propias y comprobar que no se presenta como flujo externo.
11. Generar el Estado de Cambios en el Patrimonio y distinguir movimientos de capital, reservas, utilidades y resultado.
12. Adjuntar una nota a una partida y navegar desde el estado hasta el detalle que la sustenta.
13. Preparar un cierre intermedio, detectar una conciliación pendiente y bloquear la emisión hasta resolverla o autorizar una excepción documentada.
14. Cerrar un ejercicio, generar los estados y conservar los saldos y documentos de origen.
15. Generar informes internos por UEB sin atribuirle personalidad jurídica ni presentarlos indebidamente como estados legales independientes.
16. Consolidar UEB autorizadas con criterios homogéneos y eliminar saldos recíprocos.
17. Detectar una operación interna registrada en una sola unidad y evitar que la consolidación se apruebe sin resolver la diferencia.
18. Consolidar entidades con fechas de cierre distintas mediante ajustes documentados.
19. Reabrir un período cerrado con autorización y conservar la emisión anterior.
20. Emitir una nueva versión de un estado corregido, identificando diferencias y responsables.
21. Recuperar desde una copia de seguridad un período cerrado con estados, notas y documentos emitidos.
22. Comparar dos períodos y explicar cambios por cuenta, unidad, actividad y concepto.
23. Ejecutar las validaciones de emisión en un dispositivo Android ARM32 sin bloquear la interfaz ni agotar la memoria.
24. Comprobar que los importes del PDF, vista previa y exportación coinciden exactamente.

##### 15.20.17. Decisiones de diseño y clasificación por etapas

**Capacidades fundamentales de la primera versión contable:**

- Balance de comprobación, Estado de Situación y Estado de Rendimiento Financiero.
- Notas vinculadas a partidas y proformas aplicables al perfil cubano.
- Cierre mensual e inicio de nuevo período, con bloqueos y trazabilidad.
- Cierre anual y tratamiento de cuentas nominales según las reglas aprobadas.
- Informes internos por UEB y centros de responsabilidad, claramente diferenciados de estados legales.
- Generación PDF, archivo histórico y copia de seguridad de emisiones.
- Conciliación de auxiliares y controles de integridad antes de emitir.

**Ampliaciones posteriores:**

- Estado de Flujos de Efectivo y Estado de Cambios en el Patrimonio con sus validaciones completas.
- Consolidación formal empresa–UEB y, cuando corresponda, OSDE–entidades.
- Automatización avanzada de notas, comparativos y anexos.
- Paquetes de presentación y conciliación con organismos y sistemas externos.
- Plantillas de informes adicionales por sector y jurisdicción.

Esta clasificación es una propuesta de planificación. No significa que se pueda omitir una obligación normativa aplicable al segmento que se decida atender en una versión concreta. La puerta de lanzamiento debe exigir que estén cubiertos todos los estados, notas y modelos legalmente requeridos para ese perfil.

##### 15.20.18. Pendientes de validación normativa y funcional

- Obtener y contrastar el texto oficial consolidado y vigente de la NCC 1 y las modificaciones de la Resolución 235/2005, incluidas las resoluciones posteriores identificadas en sus relaciones normativas.
- Confirmar la vigencia actual de la NEC 5 aprobada por Resolución 498/2016 y todas sus modificaciones, incluyendo el alcance actual de la Resolución 224/2021.
- Verificar si existen nuevas proformas, modificaciones o instrucciones posteriores a 2021 y si se mantienen los códigos y estructuras de los modelos identificados.
- Precisar qué componentes del conjunto completo de estados de la NCC 1 son exigibles por tipo de entidad y cómo se relacionan con las proformas específicas de la NEC 5.
- Confirmar los requerimientos actuales del Estado de Flujos de Efectivo, método aplicable, clasificación de intereses, dividendos, impuestos y equivalentes de efectivo.
- Confirmar la estructura y requerimientos del Estado de Cambios en el Patrimonio, del Estado de Movimiento de la Inversión Estatal y de los estados complementarios por perfil.
- Verificar los plazos de emisión de la Resolución 381/2019 y sus posibles modificaciones posteriores.
- Contrastar la NCC 11 con el Decreto-Ley 120/2026 y las disposiciones de 2026/2027, especialmente respecto a UEB, descentralización contable, facultades, autorización para emitir estados y consolidación.
- Determinar el alcance de consolidación en empresas, OSDE y grupos, sin confundir agregación administrativa, consolidación contable e informes internos.
- Verificar el tratamiento de operaciones internas, transferencias de activos, resultados no realizados, operaciones en tránsito y diferencias de cierre.
- Obtener modelos reales no confidenciales de estados, notas, cierres y paquetes de entrega utilizados por empresas y UEB.
- Determinar firmas, aprobaciones, medios de presentación, formatos electrónicos, conservación documental y exigencias de auditoría vigentes.
- Confirmar reglas de moneda, conversión, comparativos, inflación, cambios de políticas, estimaciones y hechos posteriores.
- Definir qué informes son imprescindibles en la primera versión para cada perfil, evitando prometer certificación o cumplimiento legal antes de una validación especializada.
- Evaluar rendimiento y memoria en Android ARM32 para cierres, generación PDF, consolidación y consultas históricas extensas.

**Estado:** matriz funcional inicial elaborada para presentación de estados, notas, cierre, informes por unidad y consolidación. Se identifican como referencias principales la NCC 1, NEC 5, NCC 11, Resolución 381/2019 y el Decreto-Ley 120/2026. Es material de investigación y diseño; no constituye dictamen contable, certificación del producto ni confirmación de vigencia normativa integral.

##### Fuente normativa consultada

- Gaceta Oficial de la República de Cuba, Resolución 235/2005, que pone en vigor las Normas Cubanas de Información Financiera y la NCC 1 «Presentación de Estados Financieros»: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2005-1274-o67/
- Gaceta Oficial de la República de Cuba, Resolución 498/2016, que aprueba la NEC 5 «Proformas de Estados Financieros»: https://www.cibercuba.com/s/gacetaoficial/resolucion-498-de-2016-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, Resolución 224/2021, modificación de la NEC 5 e incorporación de la proforma EFE 5927-00: https://www.cibercuba.com/s/gacetaoficial/resolucion-224-de-2021-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, Resolución 120/2021, que aprueba la NCC 11 «Estados Financieros Consolidados»: https://www.cibercuba.com/s/gacetaoficial/resolucion-120-de-2021-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, Resolución 381/2019, plazos de emisión de estados financieros: https://www.cibercuba.com/s/gacetaoficial/resolucion-381-de-2019-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, Decreto-Ley 120/2026 «Del Sistema Empresarial Estatal Cubano»: https://www.cibercuba.com/s/gacetaoficial/decreto-ley-120-de-2026-de-consejo-de-estado

#### 15.21. Matriz funcional de análisis económico-financiero, indicadores de gestión y apoyo a decisiones

##### 15.21.1. Objetivo y alcance

Esta sección define las capacidades para convertir los registros contables, estados financieros, presupuestos, datos operativos y metas de la entidad en información útil para evaluar su situación, explicar resultados y apoyar decisiones.

El análisis económico-financiero no debe confundirse con la contabilidad ni con la emisión de estados financieros. Los estados presentan información bajo reglas contables; el análisis interpreta esa información, la compara con referencias y formula alertas o escenarios. Los indicadores no sustituyen los registros ni modifican automáticamente los saldos contables.

El sistema distinguirá tres capas:

1. **Indicadores contables y financieros:** calculados desde los estados, saldos y movimientos, como liquidez, endeudamiento, rentabilidad, rotación y capital de trabajo.
2. **Indicadores de gestión y planificación:** relacionan resultados con metas, presupuesto, producción, ventas, empleo, recursos y actividad. En el perfil cubano pueden incluir indicadores definidos por el MEP, el organismo rector, la OSDE o la propia entidad.
3. **Análisis y apoyo a decisiones:** comparación de períodos, explicación de desviaciones, tendencias, escenarios, sensibilidad, alertas y seguimiento de medidas correctivas.

La selección de indicadores dependerá del perfil jurídico, actividad, sector, tamaño, nivel organizativo, moneda y objetivos de la entidad. No se impondrá un cuadro idéntico a una empresa agrícola, una comercializadora, una entidad de servicios, una cooperativa y una MIPYME.

##### 15.21.2. Referencias normativas y metodológicas

- La Resolución 68/2025 del Ministerio de Economía y Planificación, publicada en la Gaceta Oficial No. 14 Ordinaria de 2 de febrero de 2026, aprobó las indicaciones metodológicas para elaborar el Plan de la Economía 2026. Incluye indicadores del Plan del Sistema Empresarial como ventas netas, utilidad o pérdida antes de impuestos, aporte por rendimiento de la inversión estatal o dividendos, valor agregado bruto, productividad del trabajo y fondo de salarios. También establece análisis sobre gasto total por peso de ingreso total y gasto de salario por peso de ingreso total.
- La misma metodología de planificación 2026 exige analizar estructura y precios de las ventas netas, relación entre ventas y costos, comportamiento de gastos fijos y gastos asociados a OSDE, y variaciones de utilidad antes de impuesto por peso de ventas netas. Los indicadores deben interpretarse según las filas y reglas del modelo aplicable, no mediante fórmulas inventadas por la aplicación.
- El Decreto-Ley 120/2026 incorpora entre los principios del sistema empresarial estatal eficiencia, racionalidad, rentabilidad, competitividad, transparencia e información veraz y sistemática. Su clasificación empresarial considera rendimiento económico-financiero, capacidad de generar utilidades, endeudamiento y potencial de crecimiento.
- La Resolución 1/2026 del INAEE, en su artículo 4, solicita para el análisis de movimientos organizativos estados de situación y rendimiento financiero, junto con indicadores de liquidez consistentes en capital de trabajo, índice de solvencia e índice de liquidez.
- La Resolución Conjunta 1/2022 MEP-MINCEX, sobre estudios de preinversión, contempla análisis de razones financieras de liquidez, apalancamiento, inventarios y rentabilidad, análisis sectorial, punto de equilibrio, sensibilidad y escenarios. También presenta VAN, TIR y períodos de recuperación para evaluar proyectos de inversión.
- La metodología de la Resolución Conjunta 1/2022 advierte que las razones financieras tienen limitaciones y que la selección y cantidad dependen de los usuarios de la información. Por ello, ContaMovil ++ no debe codificar umbrales universales ni presentar un ratio aislado como diagnóstico concluyente.

Estas normas y metodologías tienen ámbitos distintos: planificación empresarial, movimientos organizativos, estudios de inversión y análisis interno. El catálogo del sistema debe conservar esa distinción y la vigencia temporal de cada regla.

##### 15.21.3. Catálogo y configuración de indicadores

Cada indicador debe ser una definición configurable y versionada, con los siguientes atributos:

- Código y nombre.
- Descripción y finalidad.
- Tipo: contable, financiero, operativo, productivo, laboral, comercial, presupuestario, energético, ambiental o de inversión.
- Perfil de entidad, actividad y nivel organizativo al que aplica.
- Fórmula y componentes, con referencias a cuentas, estados, auxiliares o datos operativos.
- Unidad de medida: pesos, moneda extranjera, porcentaje, veces, días, unidades físicas, toneladas, hectáreas, horas u otra.
- Período de cálculo y forma de acumulación.
- Fuente de datos y responsable.
- Meta, límite, rango o referencia, si existe fundamento para establecerlo.
- Dirección deseable: mayor, menor, rango, estabilidad o dependencia contextual.
- Regla de redondeo y precisión.
- Fecha de vigencia, versión y fuente normativa o metodológica.
- Nivel de obligatoriedad: exigido por norma, requerido por organismo, definido por la entidad, recomendado o experimental.
- Explicación de limitaciones y condiciones de comparabilidad.

La entidad podrá crear indicadores propios sin alterar las fórmulas normativas. Los cambios de fórmula deben generar una nueva versión, conservando la definición anterior y permitiendo reproducir los informes históricos.

##### 15.21.4. Liquidez, capital de trabajo y solvencia de corto plazo

Indicadores básicos:

- **Capital de trabajo:** activo circulante menos pasivo circulante. Debe permitir examinar componentes y calidad de los activos y obligaciones que forman el resultado.
- **Índice de solvencia o razón circulante:** activo circulante dividido entre pasivo circulante, cuando el modelo y el perfil lo definan así.
- **Índice de liquidez inmediata o prueba ácida:** (activo circulante menos inventarios) dividido entre pasivo circulante, con los ajustes que correspondan al modelo aplicado.
- **Disponibilidad inmediata:** efectivo y equivalentes disponibles respecto a obligaciones de corto plazo, si la entidad decide utilizarlo y define con precisión su numerador y denominador.
- **Ciclo de conversión de efectivo:** análisis de días de inventario, días de cobro y días de pago, solo cuando los datos sean comparables y el indicador resulte útil para la actividad.

El sistema debe mostrar importes de origen y composición, no solamente el cociente. Debe distinguir inventarios obsoletos o de lento movimiento, cuentas por cobrar vencidas, anticipos, efectivo restringido y obligaciones con vencimiento inmediato.

Un índice elevado no garantiza buena gestión si existen inventarios inmovilizados o cuentas incobrables; uno bajo no determina automáticamente insolvencia si hay flujos previsibles, facilidades de financiamiento u otras condiciones verificables. Los umbrales serán referencias configurables, no reglas universales de bloqueo.

##### 15.21.5. Endeudamiento, apalancamiento y capacidad de pago

Indicadores candidatos:

- Deuda total sobre activos totales.
- Pasivo total sobre patrimonio, cuando el patrimonio sea positivo y la interpretación resulte válida.
- Deuda financiera sobre activos o patrimonio.
- Obligaciones corrientes sobre pasivo total.
- Cobertura de intereses, con definición explícita de resultado y gastos financieros utilizados.
- Flujo operativo disponible frente al servicio de deuda.
- Antigüedad y vencimiento de obligaciones por proveedor, acreedor y tipo de financiamiento.

El sistema debe diferenciar deuda financiera, obligaciones comerciales, obligaciones fiscales, laborales, provisiones, anticipos y otros pasivos. No todas las obligaciones tienen igual costo, exigibilidad ni efecto sobre la capacidad de pago.

Si el denominador es cero, negativo o no comparable, el sistema debe mostrar «no calculable» o una advertencia explicativa; nunca producir un porcentaje engañoso. Los ratios no sustituirán el análisis de contratos, garantías, vencimientos, moneda y condiciones de crédito.

##### 15.21.6. Rentabilidad, márgenes y eficiencia económica

Indicadores candidatos:

- Margen de utilidad antes de impuestos sobre ventas netas.
- Margen de resultado operativo, si la estructura de cuentas permite definirlo consistentemente.
- Rentabilidad sobre activos (ROA), especificando si utiliza activos iniciales, finales o promedio.
- Rentabilidad sobre patrimonio (ROE), con advertencia si el patrimonio es negativo o cambia significativamente.
- Utilidad antes de impuestos por peso de ventas netas.
- Gasto total por peso de ingreso total.
- Gasto salarial por peso de ingreso total.
- Costos por unidad producida, vendida o de servicio.
- Margen por producto, familia, cliente, canal, establecimiento, UEB o actividad, cuando la asignación de costos sea fiable.
- Desviación entre margen planificado y real.

Los indicadores oficiales del Plan 2026 deben reproducir exactamente la definición de las filas y proformas aplicables. Por ejemplo, el gasto total por peso de ingreso total se calcula según la relación entre el total de gastos y el total de ingresos del Estado de Rendimiento Financiero, con las filas definidas en la metodología del Plan. No debe reemplazarse por gasto/ventas netas si el indicador requerido utiliza ingreso total.

El sistema debe separar crecimiento de ventas, variación de precios, mezcla de productos, variación de cantidades, costo unitario y gastos fijos para evitar atribuir a eficiencia una mejora que solo provenga de precios o cambios de estructura.

##### 15.21.7. Actividad, rotación y gestión del capital circulante

Indicadores candidatos:

- Rotación de inventarios y días de inventario.
- Rotación de cuentas por cobrar y días promedio de cobro.
- Rotación de cuentas por pagar y días promedio de pago.
- Antigüedad de saldos por rangos de vencimiento.
- Porcentaje de inventario ocioso y de lento movimiento.
- Porcentaje de cuentas por cobrar vencidas y de dudoso cobro.
- Porcentaje de anticipos pendientes de aplicar o justificar.
- Ciclo de conversión de efectivo.
- Utilización de capacidad instalada y nivel de cumplimiento de producción o servicios.

Las fórmulas deben definir el saldo promedio y el flujo utilizado. Por ejemplo, la rotación de inventario comercial debe relacionar costo de ventas con inventario promedio, no comparar automáticamente ventas brutas con saldo final. Para producción agrícola y pecuaria se requieren indicadores físicos y ciclos productivos específicos; una rotación comercial convencional no describe adecuadamente cultivos en campo, animales en desarrollo ni producción en proceso.

El análisis debe mostrar unidades, almacenes, lotes, edades, vencimientos y causas, permitiendo investigar el detalle que genera el indicador.

##### 15.21.8. Ventas, producción, productividad y valor agregado

Para el perfil empresarial cubano se prevé un catálogo que incluya, según actividad y planificación:

- Ventas netas totales, por mercado, producto, servicio, canal y moneda.
- Utilidad o pérdida antes de impuestos.
- Valor agregado bruto.
- Productividad del trabajo.
- Fondo de salarios, salario medio y número de trabajadores.
- Aporte por rendimiento de la inversión estatal o pago de dividendos, según el perfil.
- Cumplimiento de niveles de actividad y producción física.
- Rendimiento por hectárea, cultivo, campaña, unidad animal o tonelada, cuando corresponda.
- Cumplimiento de entregas, contratos, exportaciones y sustitución de importaciones.
- Consumo de energía, combustibles y otros portadores por unidad de producción.
- Aprovechamiento de capacidad instalada, mermas, pérdidas y reprocesos.

Los indicadores de productividad deben definir con exactitud el numerador (producción, ventas, valor agregado u otra magnitud) y el denominador (trabajadores, horas trabajadas u otra base). No deben intercambiarse bajo una misma etiqueta.

Para agricultura y pecuaria, el análisis debe integrar campañas, parcelas, cultivos, lotes animales, labores, insumos, rendimiento físico, pérdidas, costos y tiempos biológicos. Debe distinguir productividad física, productividad laboral y rentabilidad monetaria.

##### 15.21.9. Plan, presupuesto, ejecución y análisis de desviaciones

El sistema debe comparar, como mínimo:

- Plan aprobado.
- Presupuesto aprobado.
- Reestimación o pronóstico actualizado.
- Ejecución real.
- Período anterior.
- Período comparable del año anterior.
- Acumulado del ejercicio y proyección al cierre.

Cada comparación debe identificar período, moneda, unidad, alcance organizativo, versión del plan y criterio de acumulación. Las desviaciones deben mostrarse en valor absoluto y porcentaje, con indicación de si son favorables o desfavorables según la naturaleza del indicador.

Se requiere explicar variaciones por causas, entre ellas:

- Volumen de actividad.
- Precio y tarifa.
- Mezcla de productos y servicios.
- Consumo físico y rendimiento.
- Precio de materiales y suministros.
- Productividad y horas trabajadas.
- Salarios y gastos asociados.
- Energía, combustible y logística.
- Tipo de cambio y operaciones en moneda extranjera.
- Disponibilidad de recursos, interrupciones y capacidad.
- Gastos no recurrentes, pérdidas, faltantes y contingencias.

No se debe marcar automáticamente una desviación como favorable solo por ser positiva. Un aumento de gastos puede ser necesario o estar asociado a mayor producción; una reducción de inventarios puede significar eficiencia o desabastecimiento. La interpretación debe considerar metas, contexto y explicación del responsable.

##### 15.21.10. Análisis horizontal, vertical y tendencias

El sistema debe permitir:

- Análisis horizontal: variación entre períodos de una misma partida o indicador.
- Análisis vertical: participación de cada partida respecto al total de referencia.
- Tendencias mensuales, trimestrales y anuales.
- Comparación acumulada y de períodos equivalentes.
- Análisis por empresa, UEB, establecimiento, actividad, producto y centro de costo.
- Comparación plan-real y real-real.
- Evolución de saldos y flujos, con separación de cambios por volumen, precio, moneda y clasificación.

Los informes deben indicar cuándo la comparación no es homogénea por cambios de estructura, reorganizaciones, moneda, políticas contables, criterios de valoración, períodos incompletos o cambios de proforma. Las cifras históricas no deben reescribirse silenciosamente para aparentar comparabilidad; las reclasificaciones y homologaciones deben conservarse como ajustes explicativos.

##### 15.21.11. Análisis de costos, márgenes y contribución

Integrado con la sección 15.19, el sistema debe analizar:

- Costo unitario planificado, estimado y real.
- Desviaciones de materiales, mano de obra, energía y gastos indirectos.
- Margen de contribución cuando exista una separación fiable entre costos variables y fijos.
- Punto de equilibrio en unidades y valor.
- Margen de seguridad.
- Capacidad ociosa y costo de capacidad no utilizada, cuando proceda.
- Rentabilidad por producto, servicio, línea, cliente, contrato y canal.
- Efecto de cambios de precio, volumen, mezcla y costos.

La clasificación fijo/variable debe ser configurable y documentada. No se debe suponer que todo costo indirecto es fijo ni que todo costo directo es variable. Los análisis de contribución y punto de equilibrio son herramientas de gestión y no sustituyen las reglas de valoración contable de inventarios y producción.

##### 15.21.12. Análisis de inversiones y evaluación de proyectos

Debe existir una capacidad de evaluación de proyectos separada del análisis ordinario de resultados, aunque utilice información del núcleo contable y de costos.

Para los estudios de inversión, la Resolución Conjunta 1/2022 contempla análisis de ingresos, costos, flujos de caja, estado de situación, razones financieras, riesgos, sensibilidad y escenarios. Entre los indicadores de eficiencia de inversión se encuentran:

- Valor Actual Neto (VAN).
- Tasa Interna de Retorno (TIR).
- Período de Recuperación (PR).
- Período de Recuperación Actualizado (PRA).
- Rentabilidad del VAN (RVAN), según definición de la metodología aplicable.

Requisitos funcionales:

- Flujo de caja por período y moneda.
- Inversión inicial, reposiciones, capital de trabajo y valor residual cuando proceda.
- Fuentes y condiciones de financiamiento.
- Proyección de ingresos, costos, gastos, impuestos y necesidades de recursos.
- Tasa de descuento, supuestos y método documentados.
- Escenarios base, favorable y adverso.
- Sensibilidad de precios, volúmenes, costos, plazos, tasas y tipo de cambio.
- Comparación de resultados previstos con los reales durante la explotación.
- Estudio de postinversión y explicación de desviaciones.

Los indicadores de proyectos no deben confundirse con la rentabilidad histórica de la entidad. VAN y TIR dependen de flujos, horizonte y tasa de descuento; no pueden calcularse correctamente a partir de un simple estado de resultados.

##### 15.21.13. Riesgos, alertas y explicación de resultados

El sistema debe detectar situaciones que merezcan revisión, sin emitir diagnósticos automáticos concluyentes. Alertas candidatas:

- Capital de trabajo negativo o deterioro sostenido.
- Obligaciones vencidas o concentración de vencimientos.
- Disminución de liquidez o cobertura de intereses.
- Crecimiento de cuentas por cobrar vencidas.
- Acumulación de inventarios ociosos y de lento movimiento.
- Pérdidas recurrentes o deterioro del margen.
- Gastos creciendo más rápido que ingresos o actividad.
- Diferencias persistentes entre plan y ejecución.
- Concentración de ventas, proveedores o clientes.
- Dependencia de financiamiento o de una moneda.
- Exposición a cambios de precios, tasas y disponibilidad de recursos.
- Desviaciones significativas de productividad, rendimiento y consumo energético.

Cada alerta debe incluir el dato que la originó, período, regla, umbral, fuente, responsable y acción de seguimiento. Debe poder reconocerse como revisada, justificada, corregida o pendiente, conservando el historial.

Las alertas no deben bloquear operaciones ordinarias salvo que exista una regla legal, contable o de control aprobada que lo exija. Un indicador de riesgo es una señal para investigar, no una sentencia sobre la entidad.

##### 15.21.14. Análisis por empresa, UEB y centros de responsabilidad

El sistema debe permitir evaluar resultados en distintos niveles:

- Entidad legal.
- Grupo empresarial u OSDE, cuando corresponda.
- Empresa.
- UEB y otras unidades organizativas.
- Establecimiento, sucursal o punto de operación.
- Centro de costo y área de responsabilidad.
- Producto, servicio, proyecto, campaña o contrato.

Se distinguirán:

1. **Resultados contables propios:** cifras que corresponden a la entidad o unidad según el sistema de registro y las facultades autorizadas.
2. **Resultados internos asignados:** costos, ingresos y gastos distribuidos para gestión, sin presentarlos como registros legales independientes.
3. **Resultados consolidados:** cifras agregadas o consolidadas conforme a las reglas de la sección 15.20.

Los gastos comunes, servicios compartidos y operaciones entre unidades deben asignarse mediante bases documentadas y consistentes. Los informes deben identificar los criterios de distribución y permitir reconstruir el resultado antes y después de las asignaciones.

##### 15.21.15. Paneles, informes y navegación al detalle

Los paneles deben ser compactos, rápidos y configurables, evitando saturar la interfaz o mantener gráficos costosos permanentemente activos. El usuario podrá seleccionar período, moneda, unidad, actividad, indicador y base de comparación.

Vistas previstas:

- Resumen financiero general.
- Liquidez y obligaciones.
- Rentabilidad y márgenes.
- Ventas, producción y productividad.
- Inventarios y capital circulante.
- Plan, presupuesto y ejecución.
- Costos por actividad y producto.
- Indicadores por UEB y centros de responsabilidad.
- Proyectos de inversión.
- Alertas y medidas correctivas.

Toda tarjeta, cifra o gráfico debe permitir abrir su definición, fórmula, período, fuente y detalle de origen cuando exista permiso. Los gráficos deben ser complementarios; siempre habrá una vista tabular y exportable para inspeccionar los valores.

Los informes deben poder imprimirse o exportarse con fecha de cálculo, parámetros, versión de indicadores, unidad, moneda y fuente de información.

##### 15.21.16. Seguridad, auditoría y responsabilidades

Se requieren permisos para crear indicadores, modificar fórmulas, establecer metas, aprobar planes, revisar resultados, cerrar análisis y publicar informes.

Los cambios en fórmulas, umbrales, clasificaciones y bases de comparación deben quedar registrados. Los informes históricos deben poder reproducirse con la versión de reglas vigente en su fecha, sin que la modificación posterior de un indicador cambie silenciosamente los informes emitidos.

La aplicación debe distinguir al menos los roles de preparador, responsable del área, analista, revisor y aprobador, configurables según el tamaño de la entidad. La explicación cualitativa de desviaciones debe identificar autor, fecha y documentos de respaldo.

##### 15.21.17. Integración con módulos

- Contabilidad General: saldos, resultados, patrimonio, estados y ajustes.
- Tesorería: flujos, liquidez, disponibilidad y conciliaciones.
- Clientes y Cobros: antigüedad de deuda, rotación, concentración y recuperación.
- Proveedores y obligaciones: vencimientos, pagos y exposición.
- Inventarios: rotación, inmovilización, pérdidas y necesidades de reposición.
- Costos y Producción: costos unitarios, rendimiento, productividad y márgenes.
- Activos: utilización, depreciación, mantenimiento e inversiones.
- Nóminas: productividad laboral, salarios y gastos por trabajador.
- Presupuesto y Planificación: metas, presupuesto, pronósticos y desviaciones.
- Patrimonio y financiamiento: endeudamiento, aportes, reservas y dividendos.
- Auditoría: alertas, evidencias, acciones correctivas y seguimiento.

El análisis debe consumir datos ya registrados en los módulos y no crear copias independientes de operaciones o saldos. Toda agregación debe respetar el identificador de operación y las reglas de integración del núcleo común.

##### 15.21.18. Escenarios mínimos de aceptación funcional

1. Calcular capital de trabajo e identificar los saldos que forman el resultado.
2. Calcular índice de solvencia y prueba ácida, mostrando numerador, denominador y partidas incluidas.
3. Detectar que una prueba ácida no es calculable por denominador cero y mostrar una explicación.
4. Comparar liquidez entre dos períodos y explicar los cambios por caja, cuentas por cobrar, inventarios y obligaciones.
5. Calcular endeudamiento total y distinguir obligaciones comerciales, financieras, fiscales y laborales.
6. Calcular cobertura de intereses y advertir cuando el resultado o los gastos financieros hacen inválida la interpretación.
7. Calcular margen de utilidad antes de impuestos sobre ventas netas.
8. Reproducir gasto total por peso de ingreso total conforme a las filas y definición del Plan 2026.
9. Calcular gasto salarial por peso de ingreso total con las magnitudes del período seleccionado.
10. Comparar ventas netas, utilidad antes de impuestos, valor agregado bruto y productividad frente al plan y período anterior.
11. Analizar rotación de inventarios con costo de ventas e inventario promedio, identificando mercancías de lento movimiento.
12. Analizar antigüedad de cuentas por cobrar y vencimientos de proveedores.
13. Comparar costos unitarios planificados y reales por producto y centro de costo.
14. Calcular punto de equilibrio y margen de seguridad a partir de una clasificación documentada de costos fijos y variables.
15. Analizar rentabilidad por UEB y distinguir costos asignados de resultados contables propios.
16. Comparar resultados antes y después de una reorganización, mostrando las limitaciones de comparabilidad.
17. Generar análisis horizontal y vertical de estados financieros.
18. Evaluar un proyecto de inversión con flujo de caja, VAN, TIR y período de recuperación, documentando los supuestos.
19. Ejecutar sensibilidad ante cambios de precios, volumen, costos, tasas y tipo de cambio.
20. Detectar deterioro sostenido de liquidez y crear una alerta con responsable y acción de seguimiento.
21. Comparar productividad agrícola por campaña y parcela, separando rendimiento físico y resultado monetario.
22. Crear un indicador propio y conservar las versiones anteriores de su fórmula.
23. Modificar un umbral y comprobar que los informes históricos mantienen la regla original.
24. Abrir un indicador desde un panel hasta el asiento, documento y operación de origen, respetando permisos.
25. Exportar un informe con fórmulas, períodos, fuentes, parámetros y moneda.
26. Ejecutar consultas y cálculos de varios períodos en Android ARM32 sin bloquear la interfaz ni agotar la memoria.

##### 15.21.19. Clasificación preliminar por etapas

**Capacidades fundamentales de la primera versión:**

- Catálogo configurable de indicadores básicos.
- Capital de trabajo, solvencia, liquidez, endeudamiento y rentabilidad.
- Comparación plan-real y período actual-anterior.
- Ventas, costos, gastos, utilidad, productividad e inventarios.
- Análisis horizontal y vertical básico.
- Informes por entidad, UEB y centros de responsabilidad, con distinción entre resultados contables y asignaciones internas.
- Alertas configurables y explicación de desviaciones.
- Navegación desde el indicador hasta las fuentes contables y operativas.

**Ampliaciones posteriores:**

- Paneles y análisis sectoriales avanzados.
- Proyecciones, escenarios y sensibilidad.
- Evaluación de inversiones con VAN, TIR y recuperación.
- Análisis avanzado de capital circulante, ciclos operativos y riesgos.
- Indicadores especializados agrícolas, pecuarios, industriales, comerciales y de servicios.
- Comparativas agregadas y consolidadas conforme al alcance normativo.
- Seguimiento de planes correctivos y evaluación de su efectividad.

Esta clasificación no permite omitir reportes o indicadores obligatorios que correspondan al segmento atendido. Las exigencias normativas de cada perfil prevalecen sobre la priorización comercial del producto.

##### 15.21.20. Pendientes de validación normativa y funcional

- Obtener y revisar el texto oficial íntegro de la Resolución 68/2025 MEP y sus anexos, confirmar alcance, vigencia y posibles instrucciones complementarias para 2027.
- Confirmar qué indicadores del Plan del Sistema Empresarial continúan vigentes para 2027 y sus definiciones, unidades, filas y reglas de cálculo.
- Verificar las disposiciones de la Resolución 1/2026 INAEE y el Decreto-Ley 120/2026 que regulan evaluación, clasificación y movimientos empresariales, así como sus normas complementarias.
- Obtener modelos actuales de reportes financieros y estadísticos exigidos por MEP, ONEI, MFP, INAEE y organismos rectores, determinando cuáles son aplicables a cada tipo de entidad.
- Precisar definiciones oficiales de capital de trabajo, índice de solvencia e índice de liquidez para los procedimientos donde sean requeridos.
- Confirmar metodologías sectoriales para agricultura, pecuaria, agroindustria, comercio, transporte, construcción y servicios.
- Verificar los métodos de cálculo de valor agregado bruto, productividad del trabajo y gasto por peso de ingreso, evitando mezclar definiciones estadísticas y contables.
- Revisar las normas de planificación empresarial, presupuesto, formación de precios, salarios, energía, exportaciones e inversiones que afecten los indicadores.
- Establecer criterios de comparación cuando existan inflación, cambios de precios, tipos de cambio, monedas, reorganizaciones y cambios de políticas contables.
- Determinar referencias sectoriales confiables y autorizadas; no incorporar promedios sin fuente, fecha, actividad y universo comparado.
- Obtener ejemplos reales no confidenciales de análisis económicos, informes de desviaciones, planes de medidas y evaluación de inversiones.
- Validar la utilidad de cada indicador con contadores, economistas y responsables de gestión de los segmentos objetivo.
- Determinar qué indicadores deben integrar la primera versión para empresa estatal/UEB y cuáles se habilitarán para MIPYMES, cooperativas y otros perfiles.
- Evaluar rendimiento de consultas históricas, agrupaciones y cálculos en dispositivos Android ARM32 con bases de datos extensas.

**Estado:** matriz funcional inicial elaborada para indicadores financieros, gestión empresarial, planificación, productividad, análisis de desviaciones, evaluación de inversiones y apoyo a decisiones. Se incorporan referencias de la planificación económica cubana de 2026 y de las normas sobre movimientos organizativos e inversiones. Es material de estudio y diseño; no constituye dictamen financiero, auditoría, certificación del producto ni confirmación de vigencia normativa integral.

##### Fuente normativa y metodológica consultada

- Gaceta Oficial de la República de Cuba, No. 14 Ordinaria, 2 de febrero de 2026, Resolución 68/2025 del Ministerio de Economía y Planificación, Indicaciones metodológicas para la elaboración del Plan de la Economía 2026: https://www.directoriocubano.com/servicios/gaceta-oficial/2026/ordinaria/14/
- Gaceta Oficial de la República de Cuba, No. 72 Ordinaria, 2 de septiembre de 2026, Decreto-Ley 120/2026 «Del Sistema Empresarial Estatal Cubano»: https://www.cibercuba.com/s/gacetaoficial/decreto-ley-120-de-2026-de-consejo-de-estado
- Gaceta Oficial de la República de Cuba, No. 72 Ordinaria, 2 de septiembre de 2026, Resolución 1/2026 del Instituto Nacional de Activos Empresariales Estatales: https://www.cibercuba.com/s/gacetaoficial/resolucion-1-de-2026-de-instituto-nacional-de-activos-empresariales-estatales
- Gaceta Oficial de la República de Cuba, No. 95 Ordinaria, 5 de septiembre de 2022, Resolución Conjunta 1/2022 MEP-MINCEX, bases metodológicas para estudios de preinversión y presentación de programas de inversión: https://www.cibercuba.com/s/gacetaoficial/resolucion-conjunta-1-de-2022-de-ministerio-de-economia-y-planificacion-ministerio-del-comercio

### 15.22. Matriz funcional de presupuestos, planificación económica y control de gestión

#### 15.22.1. Objetivo y alcance

ContaMovil ++ debe permitir elaborar, aprobar, desagregar, modificar, ejecutar, controlar y evaluar planes y presupuestos de la entidad, conectándolos con sus operaciones reales y con la contabilidad. El propósito no es sustituir los sistemas oficiales de planificación ni imponer una metodología única, sino ofrecer una herramienta integrada para preparar la información, gestionar responsabilidades y comparar lo previsto con lo realizado.

Se distinguirán expresamente:

- **Plan económico:** objetivos físicos, productivos, comerciales, laborales, financieros y de eficiencia definidos para un período.
- **Presupuesto empresarial o plan financiero:** previsión cuantificada de ingresos, gastos, resultados, necesidades de recursos y flujos de efectivo de la entidad.
- **Presupuesto del Estado:** instrumento público sujeto a sus propias reglas de notificación, desagregación, programación, modificación, ejecución y liquidación. No debe confundirse con el presupuesto interno de una empresa.
- **Ejecución real:** operaciones económicas y financieras efectivamente realizadas y registradas.
- **Compromisos y obligaciones pendientes:** contratos, pedidos, inversiones y compromisos aprobados que aún no se han convertido total o parcialmente en ejecución contable.
- **Pronóstico o reestimación:** estimación actualizada del resultado probable al cierre, que no modifica por sí misma el plan o presupuesto aprobado.

Las reglas aplicables dependen del perfil de entidad, su relación con el Presupuesto del Estado, el organismo rector, el sector y el ejercicio económico. No todas las empresas estatales administran directamente un presupuesto estatal ni todas las entidades no estatales están sujetas a las mismas metodologías.

#### 15.22.2. Referencias normativas y delimitación de vigencia

La investigación preliminar identifica como referencias relevantes:

- Resolución 412/2021 del Ministerio de Finanzas y Precios: metodología del proceso de planificación del presupuesto en los niveles correspondientes a titulares y entidades. Incluye empresas estatales, sociedades mercantiles de capital totalmente cubano, empresas mixtas y otros sujetos vinculados al Presupuesto del Estado. Para las empresas, contempla la confección del plan financiero y la consideración de indicadores del Estado de Rendimiento Financiero.
- Resolución 23/2025 del MFP: metodología para normar el proceso presupuestario del Presupuesto del Estado, con etapas de notificación, desagregación, programación, modificación y ejecución. Deroga la Resolución 309/2023; su alcance no debe extenderse automáticamente a todo presupuesto interno empresarial.
- Resolución 68/2025 del MEP, publicada en la Gaceta Oficial No. 14 Ordinaria de 2026: indicaciones metodológicas para elaborar el Plan de la Economía 2026. Es una metodología correspondiente a ese ejercicio, no una regla permanente para todos los años.
- Ley 181/2025: Presupuesto del Estado para 2026, con límites, obligaciones y responsabilidades de administración y control de los presupuestos aprobados. Sus importes y límites corresponden al ejercicio 2026.
- Decreto-Ley 120/2026 y Resolución 170/2026 del MFP: nuevo marco del sistema empresarial estatal y sus relaciones financieras. La Resolución 170/2026 entra en vigor el 1 de enero de 2027 y establece reglas relevantes sobre provisiones, reservas, aportes, dividendos y financiamiento de inversiones.

El catálogo normativo del sistema debe almacenar organismo emisor, número, año, publicación, ámbito, fecha de entrada en vigor, derogaciones, modificaciones, anexos y ejercicio de aplicación. Los formatos, indicadores, límites y calendarios anuales deben poder sustituirse por nuevas versiones sin alterar ejercicios cerrados ni sobrescribir planes históricos.

La vigencia de cada disposición y sus modificaciones posteriores debe verificarse en la Gaceta Oficial antes de utilizarla como regla obligatoria en una versión comercial. La documentación aquí incorporada es una base de diseño y no una certificación jurídica.

#### 15.22.3. Perfiles de planificación y presupuesto

El sistema debe admitir perfiles diferenciados, seleccionados según la naturaleza y obligaciones de cada entidad:

1. Empresa estatal y sus unidades organizativas.
2. Sociedad mercantil de capital totalmente cubano.
3. Empresa mixta y contrato de asociación económica internacional, cuando corresponda.
4. MIPYME privada o estatal.
5. Cooperativa y otras formas de gestión no estatal.
6. Entidad presupuestada, si se incorpora a un alcance específico posterior.
7. Otros perfiles y jurisdicciones mediante configuración futura.

El perfil determina plantillas, indicadores, formularios, flujos de aprobación, obligaciones de información y reglas de relación con el Presupuesto del Estado. No debe utilizarse una misma plantilla como si todas las formas jurídicas y económicas tuvieran idénticas obligaciones.

En el perfil empresa estatal/UEB, la empresa constituye el nivel jurídico de referencia. La UEB puede preparar, ejecutar y controlar planes internos o cifras desagregadas de acuerdo con las facultades otorgadas, sin que ello le atribuya personalidad jurídica propia ni convierta automáticamente su presupuesto interno en un presupuesto legal independiente.

#### 15.22.4. Estructura del plan y sus dimensiones

Cada plan debe definirse por ejercicio, versión, entidad, alcance organizativo y horizonte temporal. Sus dimensiones configurables podrán incluir:

- Empresa, UEB, establecimiento y área de responsabilidad.
- Actividad económica, proceso y centro de costo.
- Producto, servicio, familia y canal.
- Campaña agrícola, cultivo, parcela, lote pecuario o ciclo productivo.
- Proyecto de inversión, obra y activo.
- Cliente, proveedor, contrato y mercado.
- Moneda, unidad de medida y período.
- Fuente de financiamiento y destino de los recursos.
- Indicador directivo, específico o interno.

Las dimensiones se habilitan según el tipo de planificación; no se deben exigir todos los desgloses en todos los casos. Cada importe debe conservar su unidad, moneda, criterio de valoración, período y responsable.

#### 15.22.5. Presupuestos y planes parciales

La planificación integrada debe contemplar, según la actividad y el perfil:

- Ventas, ingresos y prestación de servicios.
- Producción física y servicios a prestar.
- Consumo de materias primas, materiales, combustibles y energía.
- Compras, suministros y necesidades de inventario.
- Mano de obra, plantilla, salarios y gastos asociados.
- Costos de producción, servicios y mercancías.
- Gastos de administración, distribución, operación y financieros.
- Impuestos, tasas, contribuciones, aportes y dividendos.
- Tesorería, cobros, pagos, financiamiento y flujo de efectivo.
- Activos fijos, mantenimiento e inversiones materiales e intangibles.
- Capital de trabajo y necesidades de financiamiento.
- Exportaciones, importaciones y operaciones en divisas, cuando proceda.
- Indicadores físicos, económicos, financieros, laborales y de eficiencia.

Los presupuestos parciales deben relacionarse entre sí. Por ejemplo, el plan de ventas debe alimentar la previsión de producción o abastecimiento; la producción debe generar necesidades de materiales, personal, energía y capacidad; esas necesidades deben repercutir en costos, pagos y tesorería. Las relaciones se calcularán mediante reglas visibles y revisables, no mediante modificaciones silenciosas de otras partidas.

#### 15.22.6. Planificación física, productiva y comercial

El sistema debe permitir planificar magnitudes físicas además de importes monetarios:

- Unidades, toneladas, litros, metros, hectáreas, servicios y otras unidades.
- Producción bruta y terminada, autoconsumo, mermas y pérdidas previstas.
- Ventas por producto, destino, canal, cliente y período.
- Rendimientos, normas de consumo y coeficientes técnicos.
- Capacidad instalada, capacidad disponible y utilización prevista.
- Existencias iniciales, producción, entradas, salidas y existencias finales proyectadas.
- Necesidades de transporte, almacenamiento, energía y otros recursos.

Los indicadores físicos y monetarios deben poder relacionarse, pero nunca mezclarse como si fueran magnitudes equivalentes. Los cambios de precio, tarifa, mezcla, rendimiento y volumen deben poder explicarse por separado.

#### 15.22.7. Particularidades agrícolas y pecuarias

El diseño debe admitir planes por campaña y ciclo productivo, con información como:

- Cultivo, variedad, parcela, superficie y calendario agrícola.
- Preparación de tierra, siembra, fertilización, riego, labores culturales y cosecha.
- Semillas, fertilizantes, productos fitosanitarios, combustible, agua y energía.
- Maquinaria, servicios contratados, fuerza de trabajo y jornadas.
- Rendimiento esperado, producción aprovechable, pérdidas y mermas.
- Lotes de animales, categorías, alimentación, reproducción, sanidad y producción.
- Inventarios biológicos y productos agropecuarios, sujetos a sus reglas contables específicas.
- Costos por hectárea, tonelada, unidad animal, litro u otra unidad productiva.

La planificación agrícola debe reflejar estacionalidad, riesgos climáticos, disponibilidad de insumos y diferencias entre campañas. No se deben convertir previsiones físicas en ingresos o costos definitivos hasta aplicar precios, rendimientos y criterios aprobados. El tratamiento contable de activos biológicos y productos agropecuarios requiere estudio normativo específico.

#### 15.22.8. Preparación ascendente, consolidación y desagregación

El proceso debe poder comenzar en las unidades operativas y consolidarse hacia la empresa, o partir de directivas generales y desagregarse a las unidades. Ambas direcciones pueden coexistir:

1. La dirección comunica objetivos, límites, indicadores y supuestos.
2. Las UEB y áreas preparan propuestas justificadas según sus actividades.
3. La empresa revisa consistencia, recursos, capacidad y restricciones.
4. Se concilian las propuestas con las directivas y compromisos generales.
5. Se prepara una propuesta consolidada.
6. La autoridad competente aprueba y notifica la versión aplicable.
7. Se desagregan las cifras aprobadas por unidad, actividad y período.
8. Se comunica la asignación y se habilita el seguimiento.

La suma de los planes de las unidades debe poder reconciliarse con el plan de la empresa. Las transferencias internas entre UEB no deben duplicar ingresos o gastos al consolidar. Se conservarán las propuestas originales, observaciones, ajustes y aprobaciones.

#### 15.22.9. Versiones, escenarios y supuestos

Se requiere un ciclo de versiones con estados diferenciados:

- Borrador inicial.
- Propuesta de unidad.
- Propuesta consolidada.
- Plan o presupuesto aprobado.
- Desagregación notificada.
- Modificación aprobada.
- Pronóstico o reestimación.
- Ejecución real.
- Cierre del ejercicio.

Cada versión debe conservar autor, fecha, autoridad, motivo, documentos de respaldo, supuestos y diferencias frente a la versión anterior. No se sobrescribirá un plan aprobado para ocultar desviaciones.

Se permitirán escenarios base, optimista, conservador y alternativos definidos por la entidad. Los escenarios sirven para evaluar decisiones y no adquieren carácter aprobado hasta completar el flujo de autorización correspondiente.

Los supuestos deben registrar, cuando aplique, precios, tarifas, volúmenes, rendimientos, salarios, disponibilidad de recursos, tipos de cambio, tasas, plazos, condiciones de financiamiento y fechas previstas. Cada supuesto debe indicar fuente y responsable.

#### 15.22.10. Modificaciones y control de autorizaciones

Toda modificación de un plan o presupuesto aprobado debe documentar:

- Partidas e indicadores afectados.
- Importe y período anterior y nuevo.
- Motivo y justificación.
- Impacto sobre otras partidas y módulos.
- Unidad o responsable que propone.
- Autoridad que revisa y aprueba.
- Fecha de vigencia y documentos de respaldo.

El sistema debe distinguir una redistribución interna autorizada, una modificación formal del plan, una reestimación y una corrección de error. No son operaciones equivalentes.

Las reglas de límites, autorizaciones y notificación deben configurarse conforme al perfil normativo y a las facultades de la entidad. El sistema no debe permitir que un usuario cambie por sí solo el plan aprobado ni asumir que todo desvío exige el mismo procedimiento.

#### 15.22.11. Ejecución, compromisos y disponibilidad

El control debe presentar al menos cuatro magnitudes separadas:

1. **Presupuesto aprobado:** límite o previsión vigente según su naturaleza.
2. **Comprometido:** importe reservado por contratos, pedidos u otras obligaciones autorizadas.
3. **Ejecutado:** importe de operaciones efectivamente realizadas, según el criterio de reconocimiento correspondiente.
4. **Pronóstico al cierre:** estimación del resultado final a partir de la ejecución y los compromisos pendientes.

Se calcularán saldos disponibles y desviaciones sin confundir compromiso con gasto contable ni pago con ejecución económica. Un pedido no recibido, una factura no pagada y un pago anticipado deben conservar sus estados y efectos específicos.

La reserva de disponibilidad o bloqueo preventivo de fondos será configurable. No se aplicará como restricción universal a toda operación, pues depende de la política interna, el tipo de presupuesto y la normativa aplicable.

#### 15.22.12. Integración con documentos y operaciones reales

La ejecución debe alimentarse de las operaciones ya registradas en los módulos, evitando capturar dos veces el mismo hecho económico:

- Ventas y facturación: ingresos, cantidades y márgenes.
- Inventarios y almacenes: consumos, recepciones, existencias y pérdidas.
- Producción y costos: producción real, materiales, mano de obra y costos.
- Compras y proveedores: pedidos, contratos, recepciones, facturas y obligaciones.
- Nóminas: plantilla, salarios, vacaciones y gastos asociados.
- Activos e inversiones: contratos, ejecución física, certificaciones, pagos y altas.
- Tesorería: cobros, pagos, saldos y flujos.
- Contabilidad General: gastos, ingresos, activos, pasivos, provisiones y resultados.

Cada dato ejecutado debe mantener referencia a la operación, documento y asiento de origen. Una operación anulada, devuelta o corregida debe actualizar el análisis mediante su efecto real y trazable, no borrando la historia presupuestaria.

#### 15.22.13. Presupuesto de caja, tesorería y financiamiento

La previsión de tesorería debe organizar cobros y pagos por fecha probable, moneda, cuenta bancaria, fuente y destino. Debe incluir:

- Saldos iniciales disponibles y restricciones.
- Cobros previstos por ventas, contratos, créditos y otros conceptos.
- Pagos a proveedores, trabajadores, Estado, financistas y otros beneficiarios.
- Anticipos, amortizaciones, préstamos y servicio de deuda.
- Inversiones y desembolsos asociados.
- Financiamientos, subvenciones y transferencias aprobadas.
- Diferencias temporales entre devengo, vencimiento y pago.
- Necesidad de financiamiento y déficit o excedente de caja proyectado.

Las transferencias entre cuentas propias no deben duplicarse como ingreso y gasto. Los fondos restringidos o con destino específico deben identificarse por separado. El presupuesto de caja no sustituye el Estado de Flujos de Efectivo ni la contabilidad por devengo.

#### 15.22.14. Inversiones y control de financiamiento

Cada inversión debe disponer de ficha y presupuesto independiente o identificable, con objeto, alcance, cronograma, contratos, fuentes de financiamiento, moneda, importes aprobados y responsables.

El control debe comparar:

- Inversión aprobada y sus modificaciones.
- Contratación y compromisos asumidos.
- Ejecución física certificada.
- Gastos y pagos registrados.
- Recursos propios, créditos y financiamiento presupuestario.
- Desviaciones de costo y plazo.
- Activos recibidos y pendientes de incorporar.

Cuando una inversión material de una empresa estatal se financie excepcionalmente con recursos del Presupuesto del Estado, la Resolución 170/2026 establece condiciones específicas, incluida una cuenta bancaria independiente para controlar los movimientos de esos recursos. Esta regla debe aplicarse únicamente al supuesto normativo que corresponda, no a toda inversión de cualquier entidad.

#### 15.22.15. Indicadores, desviaciones y análisis de causas

El sistema debe comparar plan aprobado, presupuesto vigente, ejecución, compromisos, pronóstico y períodos anteriores. Las variaciones se mostrarán en valores absolutos y porcentuales cuando el cálculo sea válido.

Se analizarán causas como:

- Volumen de producción o servicios.
- Precio, tarifa y mezcla de productos.
- Rendimiento y consumo físico.
- Precios de materiales y suministros.
- Productividad, plantilla y salarios.
- Energía, combustible y logística.
- Disponibilidad de insumos y capacidad.
- Plazos de cobro y pago.
- Cambios de moneda y tipos de cambio.
- Demoras, contingencias y gastos no recurrentes.

Para empresa estatal se deben contemplar indicadores de planificación y gestión empresarial que correspondan al ejercicio, entre ellos ventas netas, utilidad o pérdida antes de impuestos, aportes por rendimiento de la inversión estatal o dividendos, valor agregado, productividad y relaciones de gastos por peso de ingreso, según la metodología y definición vigentes. Los indicadores del Plan 2026 no deben quedar codificados como reglas perpetuas ni extrapolarse sin validación a 2027.

Cada desviación podrá documentarse con explicación, responsable, medida correctiva, plazo y estado de seguimiento. Una desviación favorable o desfavorable no debe inferirse únicamente por su signo: se necesita considerar el tipo de indicador, los objetivos y el contexto.

#### 15.22.16. Informes y salidas

Informes candidatos, sujetos al perfil y a las obligaciones aplicables:

- Plan económico anual y desagregación por períodos.
- Presupuesto empresarial y plan financiero.
- Propuesta inicial y presupuesto aprobado.
- Modificaciones y comparación entre versiones.
- Ejecución de ingresos y gastos.
- Plan, presupuesto, compromiso, ejecución y pronóstico.
- Análisis de desviaciones por unidad y responsable.
- Plan físico de producción y ventas.
- Necesidades de materiales, energía y fuerza de trabajo.
- Presupuesto de caja y flujo proyectado.
- Plan y ejecución de inversiones.
- Indicadores de eficiencia y gestión empresarial.
- Informe explicativo y medidas correctivas.
- Resúmenes por empresa, UEB y centros de responsabilidad.

Las salidas oficiales deben utilizar modelos y formatos vigentes del organismo competente. El sistema debe poder exportar PDF y formatos tabulares, conservar la versión de plantilla y registrar fecha, parámetros, filtros, moneda, unidad y aprobaciones. No se afirmará que un informe interno equivale a una presentación oficial si no se ha validado el formato exigido.

#### 15.22.17. Seguridad, auditoría y responsabilidades

Los permisos deben separar preparación, revisión, consolidación, aprobación, modificación, ejecución, consulta y publicación. Las facultades podrán asignarse por empresa, UEB, actividad y partida.

La auditoría registrará cambios de valores, fórmulas, supuestos, períodos, responsables, autorizaciones y documentos adjuntos. Los planes aprobados y sus modificaciones deben poder reconstruirse y compararse en cualquier momento.

Se debe impedir la aprobación por el mismo usuario cuando la política de control interno requiera segregación de funciones. El sistema debe permitir procedimientos alternativos documentados para entidades pequeñas, sin eliminar la trazabilidad.

#### 15.22.18. Escenarios mínimos de aceptación funcional

1. Crear un plan anual y distribuirlo por meses, unidades y actividades.
2. Crear presupuestos parciales de ventas, producción, compras, personal, costos, gastos, inversiones y caja.
3. Preparar una propuesta en una UEB y consolidarla en la empresa.
4. Comprobar que las cifras desagregadas se reconcilian con el total aprobado.
5. Comparar dos versiones de una propuesta y mostrar quién realizó cada cambio.
6. Aprobar un plan y comprobar que la versión aprobada queda protegida.
7. Registrar una modificación formal con justificación y autorización.
8. Crear una reestimación sin alterar el presupuesto aprobado.
9. Comparar plan aprobado, presupuesto vigente, compromisos, ejecución y pronóstico.
10. Registrar un pedido comprometido sin reconocerlo prematuramente como gasto ejecutado.
11. Relacionar una recepción de inventario con el presupuesto y el documento de origen.
12. Comparar consumo físico planificado y real por producto y centro de costo.
13. Preparar un plan de producción agrícola por campaña, parcela y cultivo.
14. Calcular necesidades de semillas, fertilizantes, combustible y mano de obra según parámetros configurados.
15. Preparar presupuesto de ventas por producto, cliente, canal y período.
16. Vincular el plan de ventas con la previsión de producción o abastecimiento.
17. Comparar plantilla, salarios y gastos de personal previstos con la nómina ejecutada.
18. Proyectar cobros y pagos y detectar un déficit de caja futuro.
19. Diferenciar facturas devengadas, vencidas y pagadas en la previsión de tesorería.
20. Controlar una inversión frente a su monto aprobado, contratos, ejecución física y pagos.
21. Separar los recursos presupuestarios de destino específico de los fondos propios.
22. Analizar una desviación de costos por precio, volumen y consumo.
23. Generar el informe plan-real por empresa y UEB sin duplicar operaciones internas.
24. Modificar una cifra desagregada y comprobar que no cambia el plan aprobado sin autorización.
25. Cerrar el ejercicio conservando las versiones, ejecuciones e informes históricos.
26. Reproducir un informe con la plantilla y metodología que estaban vigentes en la fecha de emisión.
27. Exportar los resultados con moneda, unidad, período, versión y fuentes.
28. Ejecutar consultas de varios períodos en Android ARM32 sin bloquear la interfaz ni consumir memoria excesiva.

#### 15.22.19. Clasificación preliminar por etapas

**Capacidades fundamentales de la primera versión:**

- Plan y presupuesto anual con desglose mensual.
- Versiones, estados, responsables y aprobación.
- Presupuestos básicos de ingresos, gastos, costos, ventas, producción y caja.
- Desagregación por empresa, UEB y centros de responsabilidad.
- Registro de compromisos y ejecución real vinculada a operaciones.
- Comparación plan-real y explicación de desviaciones.
- Informes básicos y exportación.
- Trazabilidad y auditoría de modificaciones.

**Ampliaciones posteriores:**

- Planificación física detallada y balances de recursos.
- Modelos agrícolas y pecuarios especializados.
- Pronósticos continuos, escenarios y simulaciones.
- Planificación avanzada de necesidades de materiales y capacidad.
- Control integral de inversiones y proyectos.
- Integración con calendarios y cronogramas sectoriales.
- Indicadores y modelos oficiales específicos de cada organismo.
- Consolidación avanzada de grupos empresariales y estructuras complejas.

La clasificación no permite omitir obligaciones normativas aplicables al segmento atendido. El alcance inicial debe mantenerse viable para Android ARM32 y para el funcionamiento local sin conexión.

#### 15.22.20. Pendientes de validación normativa y funcional

- Obtener y revisar los anexos íntegros de la Resolución 23/2025 y confirmar los modelos y procedimientos que siguen aplicándose al cierre de 2026 y durante 2027.
- Verificar la vigencia, modificaciones y alcance actual de la Resolución 412/2021, especialmente su relación con el plan financiero de las empresas.
- Obtener las indicaciones metodológicas del Plan de la Economía 2027 cuando se publiquen; no reutilizar automáticamente las reglas del Plan 2026.
- Revisar la Ley del Presupuesto del Estado para 2027 y las disposiciones de notificación, desagregación, programación, modificación y ejecución que correspondan.
- Contrastar el Decreto-Ley 120/2026 y las resoluciones complementarias del INAEE con los flujos de aprobación y facultades de empresas y UEB.
- Confirmar el efecto de la Resolución 170/2026, vigente desde el 1 de enero de 2027, en aportes, dividendos, provisiones, reservas e inversiones.
- Determinar qué entidades reciben presupuesto notificado, cuáles administran recursos presupuestarios y cuáles confeccionan únicamente planes financieros internos.
- Obtener modelos reales no confidenciales de planes empresariales, presupuestos, desagregaciones, modificaciones, ejecución e informes de desviaciones.
- Validar indicadores y definiciones por sector, organismo rector y ejercicio.
- Precisar reglas de compromisos, reservas, contratos y disponibilidad de fondos según perfil.
- Investigar metodologías sectoriales para agricultura, pecuaria, agroindustria, comercio, transporte, construcción y servicios.
- Determinar cómo se relacionan los presupuestos internos de UEB con la contabilidad descentralizada y la consolidación de la empresa.
- Confirmar reglas sobre moneda, tipos de cambio, precios, tarifas, inflación y comparabilidad entre períodos.
- Evaluar la utilidad de los modelos con especialistas económicos, contables y responsables de planificación de empresas y UEB.
- Probar rendimiento, almacenamiento y recuperación de planes multianuales y escenarios en dispositivos Android ARM32.

**Estado:** matriz funcional inicial elaborada para planificación económica, presupuestos empresariales, relación con el Presupuesto del Estado, desagregación, modificaciones, compromisos, ejecución, tesorería, inversiones y control de desviaciones. Se incorporan referencias cubanas de planificación y presupuesto hasta el corte de diciembre de 2026, con separación entre reglas anuales y reglas de vigencia más amplia. Es material de estudio y diseño; no constituye dictamen jurídico, certificación contable ni confirmación de vigencia integral de todas las disposiciones.

##### Fuentes normativas y metodológicas consultadas

- Gaceta Oficial de la República de Cuba, No. 128 Ordinaria, 10 de noviembre de 2021, Resolución 412/2021 del MFP, metodología para el proceso de planificación del presupuesto: https://www.cibercuba.com/s/gacetaoficial/resolucion-412-de-2021-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, No. 8 Ordinaria, 5 de febrero de 2025, Resolución 23/2025 del MFP, metodología para el proceso presupuestario del Presupuesto del Estado: https://www.cibercuba.com/s/gacetaoficial/resolucion-23-de-2025-de-ministerio-de-finanzas-y-precios
- Gaceta Oficial de la República de Cuba, No. 14 Ordinaria, 2 de febrero de 2026, Resolución 68/2025 del MEP, indicaciones metodológicas para elaborar el Plan de la Economía 2026: https://www.directoriocubano.com/servicios/gaceta-oficial/2026/ordinaria/14/
- Ley 181/2025 de la Asamblea Nacional del Poder Popular, Presupuesto del Estado para el año 2026: https://www.cibercuba.com/s/gacetaoficial/ley-181-de-2025-de-asamblea-nacional-del-poder-popular
- Gaceta Oficial de la República de Cuba, No. 72 Ordinaria, 2 de septiembre de 2026, Decreto-Ley 120/2026 «Del Sistema Empresarial Estatal Cubano»: https://www.cibercuba.com/s/gacetaoficial/decreto-ley-120-de-2026-de-consejo-de-estado
- Gaceta Oficial de la República de Cuba, No. 72 Ordinaria, 2 de septiembre de 2026, Resolución 170/2026 del MFP, procedimiento financiero y tributario para el sistema empresarial estatal: https://www.cibercuba.com/s/gacetaoficial/resolucion-170-de-2026-de-ministerio-de-finanzas-y-precios

### 15.23. Matriz funcional de control interno, prevención de riesgos, auditoría y cumplimiento

#### 15.23.1. Objetivo y principio de diseño

ContaMovil ++ debe incorporar capacidades que ayuden a las entidades a diseñar, ejecutar, documentar, supervisar y mejorar sus controles internos. El control no será un módulo aislado ni una auditoría automática posterior: debe acompañar el ciclo completo de cada operación, desde su preparación y autorización hasta su ejecución, registro, conciliación, revisión y conservación de evidencias.

El sistema debe proporcionar seguridad razonable, no prometer la eliminación de errores, fraudes o incumplimientos. La dirección y el personal de la entidad conservan sus responsabilidades. El software facilita procedimientos, alertas, trazabilidad y evaluación, pero no sustituye el juicio profesional, las decisiones de los responsables ni las funciones de los órganos de control.

Se diferenciarán:

- **Control interno:** proceso integrado a la gestión, realizado por la dirección y el personal para contribuir al cumplimiento de objetivos, la legalidad, la fiabilidad de la información y la protección de recursos.
- **Autocontrol:** revisión sistemática que realizan los responsables y trabajadores sobre sus propios procesos y controles.
- **Supervisión administrativa:** comprobación por responsables jerárquicos o funcionales.
- **Auditoría interna:** actividad independiente dentro de la organización, según la estructura y las normas aplicables, con enfoque preventivo y de evaluación.
- **Auditoría externa y acciones de prevención y control:** actuaciones de órganos o entidades facultadas, con procedimientos y competencias propios.
- **Cumplimiento:** observancia de obligaciones legales, normativas, contractuales y de políticas internas aplicables a la entidad.

El sistema no debe presentar una alerta automática como una conclusión de auditoría, ni clasificar a una persona como responsable de fraude o delito a partir de patrones estadísticos.

#### 15.23.2. Marco cubano de referencia y cautelas de vigencia

La Ley 158/2022, publicada en la Gaceta Oficial No. 21 Ordinaria de 28 de febrero de 2023, es la referencia legal central para la Contraloría General, el Sistema de Control Superior de los Fondos Públicos y la Gestión Administrativa. Su ámbito de aplicación comprende, en lo atinente, empresas, UEB, sociedades mercantiles, cooperativas y otras organizaciones y entidades enumeradas en su artículo 2.

Sus artículos 96 a 101 establecen el concepto de control interno, la obligación de diseñarlo, implementarlo y mantenerlo actualizado, la responsabilidad de la máxima autoridad, la participación de trabajadores y socios y la documentación de las acciones de prevención y control.

El Decreto Presidencial 674/2023 desarrolla el Reglamento de la Ley 158. Sus artículos 151 y siguientes describen objetivos del sistema, deberes de la administración y participación de los trabajadores. Debe estudiarse el texto íntegro y sus modificaciones antes de transformar cada disposición en una regla de producto.

La Resolución 60/2011 de la Contraloría General constituye una referencia histórica y metodológica importante: describe cinco componentes —ambiente de control, gestión y prevención de riesgos, actividades de control, información y comunicación, y supervisión y monitoreo— y un modelo de plan de prevención de riesgos. La Ley 158/2022 contiene disposiciones transitorias sobre continuidad de normas que no se opongan a ella hasta su sustitución. Por tanto, no se debe afirmar sin cotejo jurídico actualizado que cada artículo, anexo o formulario de la Resolución 60/2011 conserva plena vigencia y aplicación idéntica.

La Ley 158/2022 deroga expresamente la Ley 107/2009 y, en su disposición transitoria tercera, la Resolución 340/2012, Anexo II, sobre disposiciones generales de auditoría interna y sociedades civiles de servicio. La Resolución 76/2020 había modificado el Anexo I de la Resolución 340/2012, relativo a Normas Cubanas de Auditoría, y la propia Ley 158 actualizó posteriormente el marco legal. No se debe seguir citando el Anexo II de la Resolución 340 como norma vigente después de la entrada en vigor de la Ley 158. La vigencia y adaptación actual de las Normas Cubanas de Auditoría modificadas por la Resolución 76/2020 requieren revisión jurídica específica.

La Resolución 364/2023 aprueba el Manual de procedimientos de las acciones de prevención y control aplicable a quienes ejecutan esas acciones por la Contraloría General y el Sistema Nacional de Auditoría. No debe confundirse ese manual de actuación de los órganos de control con el manual de control interno propio de una empresa ni utilizarse como sustituto de los procedimientos internos de la entidad.

La biblioteca normativa deberá conservar organismo, número, fecha, publicación, ámbito, vigencia, disposiciones modificativas y derogatorias, relación con otras normas y evidencia del texto consultado. Ninguna regla legal se codificará como universal si depende del tipo de entidad, sector, facultades o fecha.

#### 15.23.3. Modelo de control interno y sus componentes

Como modelo funcional inicial se utilizarán los cinco componentes reconocidos en la metodología cubana de control interno, contrastándolos continuamente con la Ley 158, su Reglamento y las disposiciones complementarias vigentes:

1. **Ambiente de control:** estructura organizativa, ética, competencias, responsabilidades, facultades, políticas y procedimientos.
2. **Gestión y prevención de riesgos:** identificación, evaluación, tratamiento, responsables, medidas preventivas y seguimiento.
3. **Actividades de control:** autorizaciones, separación de funciones, verificaciones, conciliaciones, controles físicos y controles de sistemas.
4. **Información y comunicación:** documentación fiable, registros oportunos, canales, reportes, conservación y rendición de cuentas.
5. **Supervisión y monitoreo:** seguimiento continuo, evaluaciones puntuales, autocontrol, revisión de deficiencias y mejora.

Los componentes deben relacionarse con procesos concretos y evidencias observables. El sistema podrá ayudar a documentarlos y evaluar su ejecución, pero no declarar por sí solo que el sistema de control interno de la entidad es eficaz o está legalmente validado.

#### 15.23.4. Catálogo de procesos, riesgos y objetivos de control

La entidad podrá mantener un inventario de procesos y subprocesos, por ejemplo:

- Dirección, planificación y aprobación.
- Contabilidad General y cierres.
- Caja, bancos y tesorería.
- Ventas, facturación, clientes y cobros.
- Compras, proveedores y pagos.
- Recepción, almacenamiento, inventarios y despacho.
- Producción, costos y servicios.
- Activos fijos e inversiones.
- Nóminas, personal y obligaciones laborales.
- Tributos, aportes y obligaciones con el Estado.
- Contratos, financiamiento y operaciones en divisas.
- Tecnología, datos, respaldos y seguridad.
- Gestión documental y conservación de evidencias.

Cada proceso podrá tener objetivos, riesgos, causas, consecuencias, controles existentes, responsables, frecuencia, evidencias, indicadores y medidas correctivas. El catálogo debe ser configurable por actividad y tamaño de entidad; una UEB comercial no necesita exactamente el mismo mapa de riesgos que una unidad agrícola o industrial.

#### 15.23.5. Gestión y prevención de riesgos

Se requiere un registro estructurado de riesgos que permita:

- Identificar riesgos internos y externos por proceso, actividad, operación y objetivo.
- Documentar causas, eventos, consecuencias y vulnerabilidades.
- Estimar probabilidad e impacto con escalas configurables.
- Registrar controles preventivos, detectivos y correctivos.
- Valorar riesgo inherente y residual, explicando el método utilizado.
- Asignar responsable del riesgo, responsable de la medida y plazo.
- Crear medidas preventivas y objetivos de control.
- Revisar riesgos ante cambios organizativos, tecnológicos, normativos o de actividad.
- Registrar incidentes, pérdidas, errores y condiciones que originaron la revisión.
- Evaluar la efectividad de las medidas sin confundir ejecución formal con reducción real del riesgo.

El plan de prevención de riesgos debe permitir estructurar áreas o actividades, riesgos, posibles manifestaciones negativas, medidas, responsables, ejecutantes y fechas de cumplimiento, conforme al formato y a la metodología que resulten vigentes para el perfil de entidad. El sistema debe conservar las versiones y evidencias de revisión.

#### 15.23.6. Matriz de controles y pruebas de funcionamiento

Cada control deberá describirse mediante:

- Identificador y nombre.
- Objetivo de control y riesgo asociado.
- Proceso, módulo y operación cubierta.
- Tipo: preventivo, detectivo o correctivo.
- Naturaleza: manual, automatizado o mixto.
- Responsable de ejecutar y responsable de revisar.
- Frecuencia o evento que lo activa.
- Población o conjunto de operaciones cubiertas.
- Regla, tolerancia o criterio de revisión.
- Evidencia esperada.
- Resultado, excepción y medida adoptada.
- Fecha de vigencia y versión.

Las pruebas deben evaluar diseño y funcionamiento. Un control configurado pero nunca ejecutado no debe mostrarse como realizado. Un control ejecutado sin evidencia suficiente debe identificarse como incompleto. La entidad debe poder documentar controles alternativos cuando la separación de tareas no sea viable por limitación de personal, con autorización y revisión compensatoria.

#### 15.23.7. Segregación de funciones y matriz de facultades

La aplicación debe permitir definir roles y permisos por empresa, UEB, establecimiento, almacén, caja, cuenta bancaria, módulo, operación, importe y estado documental.

Se estudiarán conflictos de funciones, entre ellos:

- Crear un proveedor y aprobar sus pagos.
- Crear o modificar un producto y autorizar ajustes de inventario.
- Preparar y aprobar una misma operación.
- Registrar un cobro y efectuar la conciliación bancaria del mismo movimiento.
- Preparar nómina y aprobar su pago.
- Crear o modificar cuentas contables y aprobar asientos que las utilicen.
- Preparar, revisar y aprobar cierres contables.
- Administrar usuarios y modificar registros de auditoría.
- Autorizar una devolución y aprobar su liquidación cuando exista conflicto de interés.

Los conflictos no se resolverán con una lista rígida idéntica para toda entidad. Se configurarán según responsabilidades, tamaño, estructura y facultades legales. Cuando no sea posible separar tareas, se exigirá un control compensatorio documentado y una revisión independiente posterior.

#### 15.23.8. Autorizaciones y límites de operación

Se requiere un motor de autorizaciones que considere:

- Tipo de operación y documento.
- Importe, moneda y condiciones.
- Unidad organizativa y centro de responsabilidad.
- Usuario, cargo, rol y delegación vigente.
- Presupuesto o disponibilidad, cuando corresponda.
- Riesgo o excepción detectada.
- Estado del documento y secuencia de aprobación.

Las delegaciones deben tener alcance, vigencia, límites y autoridad que las concede. Una autorización no puede exceder las facultades del otorgante. Las aprobaciones deben conservar identidad, fecha, decisión, observaciones y evidencia.

Las operaciones rechazadas, devueltas para corrección, aprobadas con excepción o anuladas conservarán su historial. El sistema no debe permitir que una modificación posterior cambie el contenido aprobado sin reiniciar el flujo requerido.

#### 15.23.9. Controles transversales sobre operaciones económicas

Toda operación económica relevante debe tener controles comunes:

- Identificador único y referencia a documentos de origen.
- Validación de integridad y campos obligatorios.
- Comprobación de duplicidad e idempotencia.
- Verificación de período, entidad, unidad y moneda.
- Autorización conforme a facultades.
- Registro oportuno y vínculo con asiento contable cuando proceda.
- Trazabilidad de modificaciones, anulaciones y reversos.
- Restricción de edición tras contabilización o cierre.
- Conciliación con los módulos y auxiliares relacionados.
- Evidencia de revisión y tratamiento de excepciones.

Los controles deben respetar la integración del núcleo común: una operación que afecta varios módulos debe completar sus efectos coordinadamente o quedar en un estado recuperable y visible, sin dejar saldos contradictorios.

#### 15.23.10. Controles específicos por área

**Caja y tesorería**
- Apertura y cierre de caja, fondos autorizados y responsables.
- Arqueos y conteos sorpresivos documentados.
- Separación entre custodia, registro, aprobación y revisión.
- Validación de recibos, pagos, anticipos y comprobantes.
- Conciliación de movimientos y saldos bancarios.
- Investigación de diferencias y seguimiento de partidas pendientes.
- Control de transferencias entre cuentas propias y prevención de duplicados.

**Inventarios y almacenes**
- Recepción contra documentos y autorizaciones.
- Conteos físicos periódicos y selectivos.
- Ajustes con causa, evidencia y aprobación.
- Control de lotes, series, caducidad, ubicación y custodia cuando aplique.
- Restricción de movimientos retroactivos no autorizados.
- Detección de existencias negativas, duplicidades y movimientos atípicos.
- Investigación de faltantes, sobrantes, mermas y lento movimiento.

**Clientes, proveedores y documentos**
- Validación de identidad y datos maestros.
- Detección de terceros duplicados.
- Control de límites, vencimientos, anticipos y saldos.
- Confirmaciones y conciliaciones de cuentas.
- Relación entre pedido, recepción, factura y pago.
- Control de notas de crédito, devoluciones, litigios y castigos.
- Evidencia de aprobación de altas y cambios sensibles.

**Nóminas y personal**
- Control de altas, bajas, incidencias, tiempo trabajado y tarifas.
- Separación entre preparación, revisión y aprobación.
- Comprobación de duplicidad de trabajadores y cuentas de pago.
- Conciliación de nómina con pagos, retenciones y contabilidad.
- Protección de datos personales y acceso limitado.

**Activos e inversiones**
- Registro de alta, ubicación, custodio y responsable.
- Inventarios físicos y conciliación con registros contables.
- Autorización de transferencias, bajas y deterioros.
- Control de proyectos, contratos, certificaciones, pagos y recepción.
- Investigación de activos no localizados o sin uso.

**Contabilidad y cierres**
- Validación de asientos, documentos, períodos y cuentas.
- Revisión de asientos manuales y ajustes extraordinarios.
- Conciliación de auxiliares con mayor.
- Control de cuentas transitorias y saldos inusuales.
- Separación entre preparación, revisión y aprobación.
- Protección de períodos cerrados y reapertura autorizada.
- Reproducción de informes y asientos con su versión normativa.

#### 15.23.11. Auditoría y trazabilidad de la información

El registro de auditoría de la aplicación deberá ser independiente de las funciones ordinarias de edición y consulta. Como mínimo conservará:

- Usuario o identidad técnica que realizó la acción.
- Fecha y hora.
- Dispositivo o sesión, cuando sea técnicamente justificable y respetando la privacidad.
- Operación, entidad, módulo y registro afectados.
- Acción realizada y motivo.
- Valores anteriores y posteriores en los campos relevantes.
- Autorización y flujo de aprobación relacionado.
- Documento o evidencia asociada.
- Resultado de la acción y errores producidos.

Los eventos críticos deben protegerse frente a modificación o eliminación por usuarios ordinarios. Se estudiarán mecanismos de encadenamiento criptográfico o sellado de registros, verificaciones de integridad y exportación de evidencias. No se afirmará que un registro es inalterable en términos absolutos: administradores con acceso al dispositivo, almacenamiento o claves pueden constituir riesgos que deben analizarse.

La auditoría debe poder navegar desde un asiento hasta el documento, operación y aprobaciones de origen, y recorrer los efectos relacionados en otros módulos. Las consultas deben respetar permisos y registrar accesos a información especialmente sensible cuando corresponda.

#### 15.23.12. Incidencias, excepciones y acciones correctivas

Se necesita un registro de incidencias que permita clasificar errores, incumplimientos de procedimientos, diferencias de conciliación, fallas de control, pérdidas, interrupciones y observaciones.

Cada incidencia incluirá:

- Descripción objetiva y fecha de detección.
- Proceso, operación y activos o registros relacionados.
- Evidencia disponible.
- Riesgo o impacto estimado, sin atribuir responsabilidad antes de investigar.
- Responsable de análisis y plazo.
- Causa identificada o hipótesis pendiente.
- Medida inmediata y medida correctiva.
- Aprobación, ejecución y verificación de efectividad.
- Estado, fecha de cierre y reincidencias relacionadas.

Los estados podrán incluir nueva, en análisis, pendiente de evidencia, medida aprobada, en ejecución, pendiente de verificación, cerrada y reabierta. El cierre requiere documentar la verificación y no debe borrar el historial de la incidencia.

#### 15.23.13. Supervisión, autocontrol y seguimiento

El sistema debe apoyar revisiones periódicas y evaluaciones puntuales:

- Listas de comprobación por proceso.
- Calendario de arqueos, conteos y conciliaciones.
- Revisión de operaciones excepcionales.
- Seguimiento de controles no ejecutados o vencidos.
- Autoevaluación de riesgos y controles.
- Evaluación de medidas correctivas.
- Seguimiento de observaciones de auditorías anteriores.
- Informes para responsables de área y dirección.

Los cuestionarios y listas de verificación deben ser configurables y versionados. Una respuesta afirmativa no demuestra por sí sola que el control sea eficaz; debe poder adjuntarse evidencia y una valoración razonada.

#### 15.23.14. Expedientes y evidencias documentales

La Ley 158/2022 contempla el expediente «De las Acciones de Prevención y Control». El sistema debe estudiar cómo apoyar su organización y conservación, sin afirmar que una carpeta electrónica generada por la aplicación sustituye automáticamente el expediente oficial o cumple todos los requisitos de autenticidad, firma, soporte y conservación.

Se podrá organizar evidencia por:

- Riesgo, control y objetivo.
- Incidencia y medida correctiva.
- Acción de autocontrol o supervisión.
- Auditoría o acción de prevención y control.
- Acta, informe, requerimiento y respuesta.
- Documento contable, operación y aprobación.
- Responsable, fecha, unidad y período.

Los archivos deben conservar metadatos, versión, autor, fecha de incorporación, integridad y relación con el expediente. Se definirán políticas de respaldo, retención, exportación y eliminación conforme a la normativa aplicable. La eliminación de evidencias sujetas a conservación debe bloquearse o someterse a autorización formal.

#### 15.23.15. Seguridad informática, continuidad y protección de datos

El control interno también debe abarcar la aplicación y el dispositivo:

- Autenticación y gestión segura de credenciales.
- Permisos de mínimo privilegio.
- Protección de la base de datos y claves.
- Cifrado de respaldos y control de exportaciones.
- Registro de sesiones y eventos críticos.
- Bloqueo por inactividad y protección frente a acceso no autorizado.
- Validación de integridad de datos y restauraciones.
- Copias de seguridad verificables y pruebas de recuperación.
- Procedimiento ante pérdida, daño o sustitución del dispositivo.
- Actualización segura de la aplicación y verificación de paquetes.
- Gestión de vulnerabilidades y dependencias.
- Protección de información personal, laboral, bancaria y comercial.

El modo local/offline no elimina los riesgos: el acceso físico al dispositivo, la extracción de respaldos, la pérdida de claves, los fallos de almacenamiento y la manipulación del sistema operativo deben contemplarse. Se debe evitar la telemetría innecesaria y no transmitir información empresarial a servicios externos sin autorización expresa y una justificación clara.

#### 15.23.16. Gestión de cumplimiento normativo

El sistema debe permitir un catálogo de obligaciones aplicables a cada perfil:

- Norma y artículo o apartado.
- Organismo emisor y jurisdicción.
- Entidad, actividad y proceso alcanzados.
- Fecha de entrada en vigor y período de aplicación.
- Obligación, frecuencia y responsable.
- Evidencia requerida y estado de cumplimiento.
- Norma modificativa, derogatoria o sustituta.
- Evaluación de impacto sobre procedimientos y datos.

Las obligaciones se clasificarán como legales, regulatorias, contractuales o internas. Las reglas de cumplimiento deben ser versionadas y revisadas por personal competente. El software puede advertir sobre plazos, documentos faltantes y cambios normativos registrados, pero no emitir una certificación jurídica automática.

#### 15.23.17. Integración con módulos y núcleo común

- Contabilidad: integridad de asientos, períodos, autorizaciones, conciliaciones y cierres.
- Tesorería: arqueos, pagos, cobros, conciliaciones y custodia.
- Inventarios: recepción, despacho, conteos y ajustes.
- Ventas y clientes: precios, descuentos, crédito, facturación y cobros.
- Proveedores y obligaciones: altas, contratos, recepción, facturas y pagos.
- Nóminas: incidencias, cálculos, autorizaciones y liquidación.
- Activos e inversiones: altas, custodia, bajas y ejecución.
- Costos y producción: consumos, rendimientos, mermas y desviaciones.
- Presupuesto: autorizaciones, modificaciones y ejecución.
- Administración de usuarios: roles, delegaciones, sesiones y privilegios.
- Informes: alertas, excepciones, conciliaciones y seguimiento.

El núcleo común debe proporcionar identidad única de operación, referencias de origen, estados, autorizaciones, auditoría e idempotencia. Ningún módulo podrá crear su propio historial paralelo que contradiga la operación original.

#### 15.23.18. Roles y responsabilidades

El sistema podrá configurar perfiles como preparador, ejecutor, custodio, revisor, aprobador, supervisor, auditor interno, administrador técnico y consultor de solo lectura. Estos perfiles son roles de aplicación, no equivalencias automáticas con cargos legales.

La asignación de roles debe vincularse a las facultades reales y a la estructura organizativa. Los auditores deben disponer de acceso de consulta y obtención de evidencia conforme a su competencia, sin alterar los registros que examinan. La administración técnica no debe otorgar automáticamente facultad para aprobar operaciones económicas.

La máxima autoridad conserva la responsabilidad que establece la Ley 158 y su Reglamento. La aplicación no puede asumirla ni transferirla a un administrador informático.

#### 15.23.19. Escenarios mínimos de aceptación funcional

1. Configurar un proceso y asociarle objetivos, riesgos y controles.
2. Crear un riesgo con causa, impacto, probabilidad, responsable y medida.
3. Elaborar un plan de prevención por área y consolidarlo para la entidad.
4. Versionar el plan de prevención y conservar las revisiones anteriores.
5. Definir un control preventivo sobre pagos y comprobar que se ejecuta antes de autorizar la operación.
6. Configurar un control detectivo de pagos duplicados y generar una excepción verificable.
7. Impedir que un usuario sin facultades apruebe una operación.
8. Detectar un conflicto entre creación de proveedor y aprobación de pago, según la matriz de funciones configurada.
9. Permitir un control compensatorio documentado cuando la entidad no pueda separar tareas.
10. Modificar una operación aprobada y exigir una nueva aprobación cuando cambien sus datos relevantes.
11. Registrar arqueo de caja y documentar diferencias.
12. Ejecutar conciliación bancaria y dar seguimiento a partidas pendientes.
13. Realizar conteo físico de inventario y aprobar un ajuste con evidencia.
14. Detectar movimientos de inventario atípicos sin declarar automáticamente que existe fraude.
15. Conciliar auxiliar de clientes y proveedores con el mayor contable.
16. Revisar cambios de cuentas bancarias o datos maestros sensibles.
17. Verificar que la nómina preparada no pueda ser aprobada por el mismo usuario cuando exista segregación obligatoria.
18. Consultar la trazabilidad de un asiento hasta el documento, operación y aprobaciones de origen.
19. Comprobar que un usuario ordinario no puede alterar ni borrar eventos críticos de auditoría.
20. Registrar una incidencia, asignar medida correctiva y verificar su efectividad antes del cierre.
21. Adjuntar evidencia a una acción de autocontrol y conservar autor, fecha y versión.
22. Crear una lista de comprobación periódica para caja, inventarios y cierres.
23. Registrar una obligación normativa con vigencia y responsable.
24. Actualizar una regla normativa sin cambiar retrospectivamente la evaluación histórica ya emitida.
25. Crear un expediente documental de acciones de prevención y control y exportar su índice y evidencias.
26. Restaurar un respaldo y comprobar la integridad de la base y de los registros de auditoría.
27. Intentar acceder a información bancaria o laboral sin permiso y verificar que el acceso sea denegado.
28. Revisar una alerta de riesgo, documentar la explicación y conservar su historial.
29. Ejecutar controles con varios módulos afectados por una misma operación sin duplicar eventos ni generar inconsistencias.
30. Operar con una estructura empresa–UEB y aplicar facultades diferenciadas sin atribuir personalidad jurídica independiente a la UEB.
31. Exportar un informe de control con filtros, período, responsable, evidencias y versión de reglas.
32. Ejecutar consultas y controles en Android ARM32 sin bloquear la interfaz ni comprometer el funcionamiento offline.

#### 15.23.20. Clasificación preliminar por etapas

**Capacidades fundamentales de la primera versión:**

- Usuarios, roles, permisos y facultades.
- Flujos de autorización configurables.
- Historial de operaciones y cambios relevantes.
- Controles básicos de duplicidad, integridad y períodos.
- Conciliaciones y revisiones de caja, bancos e inventarios.
- Registro básico de riesgos, incidencias y medidas correctivas.
- Evidencias y trazabilidad desde operación hasta asiento.
- Protección de respaldos, datos y registros críticos.

**Ampliaciones posteriores:**

- Matriz avanzada de riesgos y controles por proceso.
- Plan de prevención de riesgos con modelos adaptados al perfil.
- Autoevaluaciones y seguimiento de controles.
- Expedientes amplios de acciones de prevención y control.
- Analítica de excepciones y patrones inusuales con revisión humana.
- Gestión de cumplimiento normativo versionada.
- Informes avanzados para auditoría interna y acciones de control.
- Integración con herramientas de gestión documental y firma, si se justifica y se aprueba.

La priorización no puede eliminar controles legalmente exigibles para el segmento atendido. Los controles fundamentales de integridad, autorización, trazabilidad, respaldo y protección de datos deben existir desde las primeras operaciones reales.

#### 15.23.21. Pendientes de validación normativa y funcional

- Obtener y estudiar íntegramente el Decreto Presidencial 674/2023, especialmente los artículos 151 a 158 y las disposiciones sobre expediente de acciones de prevención y control.
- Verificar las modificaciones posteriores del Reglamento de la Ley 158 y las disposiciones emitidas por la Contraloría General hasta el corte de diseño.
- Confirmar qué partes de la Resolución 60/2011 y sus anexos se mantienen aplicables tras la Ley 158, su Reglamento y las disposiciones posteriores; no asumir vigencia íntegra solo por su uso histórico.
- Confirmar las Normas Cubanas de Auditoría vigentes y su relación con la Resolución 76/2020, la Ley 158 y las normas que la desarrollan.
- No utilizar el Anexo II de la Resolución 340/2012 como marco vigente: la Ley 158 lo deroga expresamente en su disposición transitoria tercera.
- Diferenciar la Resolución 364/2023, que regula el manual de procedimientos de las acciones de prevención y control del Sistema Nacional de Auditoría, de los procedimientos de control interno de cada entidad.
- Determinar los requerimientos de conservación, autenticidad, firma, digitalización y valor probatorio de expedientes y documentos electrónicos.
- Precisar las obligaciones de protección de datos personales, información laboral, bancaria y comercial, así como las reglas de acceso y conservación.
- Validar modelos y escalas de riesgos, controles, autoevaluación y planes de prevención por tipo de entidad y sector.
- Estudiar las reglas de arqueos, conteos físicos, conciliaciones, custodia, rotación de responsables y controles sorpresivos por actividad.
- Determinar las obligaciones de auditoría interna según estructura, tamaño, forma jurídica y normativa aplicable; no imponer un departamento de auditoría a toda entidad.
- Validar las matrices de incompatibilidad de funciones y controles compensatorios con contadores, auditores y responsables de control interno.
- Obtener ejemplos no confidenciales de planes de prevención, matrices de riesgos, actas de autocontrol, informes de auditoría y expedientes de acciones de prevención y control.
- Evaluar los riesgos de un sistema local/offline en dispositivos Android, especialmente extracción de respaldos, pérdida de claves, alteración del reloj y manipulación del dispositivo.
- Realizar pruebas de integridad, restauración, rendimiento y resistencia a fallos en Android ARM32.
- Determinar qué informes pueden denominarse auxiliares internos y cuáles requieren formato, firma, aprobación o presentación oficial.

**Estado:** matriz funcional inicial elaborada para control interno integrado, prevención de riesgos, autorizaciones, segregación de funciones, auditoría y trazabilidad, incidencias, supervisión, evidencias, seguridad y cumplimiento. Se utiliza la Ley 158/2022 y el Decreto Presidencial 674/2023 como marco central, y se tratan con cautela las normas anteriores cuya vigencia o compatibilidad debe verificarse. Es material de estudio y diseño; no constituye dictamen jurídico, auditoría, certificación del sistema de control interno ni garantía de cumplimiento normativo.

##### Fuentes normativas consultadas

- Gaceta Oficial de la República de Cuba, No. 21 Ordinaria, 28 de febrero de 2023, Ley 158/2022 «De la Contraloría General de la República de Cuba y del Sistema de Control Superior de los Fondos Públicos y de la Gestión Administrativa»: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2023-181-o21/
- Gaceta Oficial de la República de Cuba, No. 90 Ordinaria, 27 de septiembre de 2023, Decreto Presidencial 674/2023, Reglamento de la Ley 158: https://api-gaceta.eltoque.com/files/goc-2023-o90.pdf
- Gaceta Oficial de la República de Cuba, No. 13 Extraordinaria, 3 de marzo de 2011, Resolución 60/2011 de la Contraloría General, Normas del Sistema de Control Interno: https://www.cibercuba.com/s/gacetaoficial/resolucion-60-de-2011-de-contraloria-general-de-la-republica
- Gaceta Oficial de la República de Cuba, No. 18 Extraordinaria, 9 de abril de 2020, Resolución 76/2020 de la Contraloría General, modificación de las Normas Cubanas de Auditoría: https://www.cibercuba.com/s/gacetaoficial/resolucion-76-de-2020-de-contraloria-general-de-la-republica
- Gaceta Oficial de la República de Cuba, No. 119 Ordinaria, 1 de diciembre de 2023, Resolución 364/2023 de la Contraloría General, Manual de procedimientos de las acciones de prevención y control: https://www.cibercuba.com/s/gacetaoficial/resolucion-364-de-2023-de-contraloria-general-de-la-republica



### 15.24. Matriz funcional de gestión documental, archivo, expedientes y ciclo de vida de la información

#### 15.24.1. Objetivo y alcance

La gestión documental debe formar parte del sistema integrado y no limitarse a una carpeta de archivos adjuntos. Su objetivo es conservar, localizar, relacionar, utilizar y proteger los documentos y evidencias que nacen o se reciben durante la actividad económica, administrativa, laboral, comercial y contable de la entidad.

El alcance comprende documentos físicos referenciados y documentos digitales; documentos primarios y justificantes; expedientes; contratos; facturas; recibos; comprobantes; autorizaciones; actas; informes; correspondencia; archivos de personal; documentación de activos, inventarios, tesorería, impuestos, nóminas, costos, inversiones y auditoría.

El sistema debe permitir que cada documento mantenga su contexto, procedencia, relación con las operaciones y situación dentro de su ciclo de vida. No se pretende sustituir las responsabilidades archivísticas de la entidad ni afirmar que el almacenamiento en la aplicación, por sí solo, convierte una copia digital en original legal.

#### 15.24.2. Marco normativo cubano de referencia

- Decreto-Ley 3/2020, «Del Sistema Nacional de Gestión Documental y Archivos de la República de Cuba», publicado en la Gaceta Oficial No. 55 Ordinaria de 31 de julio de 2020. Derogó expresamente el Decreto-Ley 265/2009. Su alcance incluye entidades estatales y formas de gestión no estatal, y define la gestión documental desde la creación o recepción hasta la disposición y preservación.
- Decreto 7/2020, Reglamento del Sistema Nacional de Gestión Documental y Archivos, publicado en la misma Gaceta. Desarrolla la organización de archivos, cuadros de clasificación, tablas de plazos de retención, transferencias, depuración, custodia y responsabilidades.
- Ley 149/2022, «De Protección de Datos Personales», publicada en la Gaceta Oficial No. 90 Ordinaria de 25 de agosto de 2022. Sus principios afectan la recogida, finalidad, calidad, uso, seguridad y conservación de datos personales contenidos en documentos y expedientes.
- Resolución 23/2022 del Ministerio del Interior, publicada en la Gaceta Oficial No. 70 Extraordinaria de 10 de noviembre de 2022, sobre reglas generales para servicios de firma digital de documentos electrónicos basados en dispositivos y técnicas criptográficas.
- Decreto-Ley 370/2018 y sus disposiciones complementarias, en lo que continúen vigentes y resulten aplicables a documentos digitales, certificados y servicios de confianza. Su articulación con normas posteriores debe verificarse antes de implementar flujos jurídicamente relevantes.
- Ley 169/2024, en particular sus reglas sobre documentos administrativos electrónicos, como referencia para distinguir los requisitos de validez de documentos emitidos en procedimientos administrativos de los documentos internos de una entidad.
- Se deberán incorporar las disposiciones complementarias archivísticas, contables, tributarias, laborales, mercantiles, notariales y sectoriales que correspondan al perfil de la entidad.

Este marco es una base de investigación, no una certificación de vigencia exhaustiva a la fecha de lanzamiento. El sistema debe mantener un registro normativo versionado y permitir actualizar reglas por jurisdicción, tipo de entidad y fecha de aplicación.

#### 15.24.3. Principios de gestión documental

1. Autenticidad: poder identificar quién creó, recibió o incorporó el documento y en qué contexto.
2. Integridad: detectar alteraciones no autorizadas y conservar el vínculo con el contenido original incorporado.
3. Fiabilidad: representar de forma completa y precisa el hecho o actividad que documenta.
4. Disponibilidad y accesibilidad: localizar y consultar la información durante el plazo autorizado, según permisos.
5. Trazabilidad: conservar los eventos relevantes de incorporación, consulta, modificación de metadatos, transferencia, exportación y disposición.
6. Contexto: preservar relaciones entre documento, expediente, entidad, unidad, tercero, operación y proceso.
7. Minimización: no recopilar ni conservar datos personales innecesarios.
8. Conservación controlada: no destruir ni alterar documentos sujetos a retención, litigio, auditoría o investigación.
9. Interoperabilidad: permitir exportar e intercambiar documentos y metadatos sin depender exclusivamente de la aplicación.
10. Neutralidad de soporte: gestionar documentación física y digital sin presumir que ambos soportes tienen idéntica validez jurídica.

#### 15.24.4. Tipología y clasificación documental

El catálogo documental debe poder organizar, al menos:

- Documentos primarios que justifican operaciones económicas.
- Facturas, vales, recibos, órdenes, conduces, actas de recepción y despacho.
- Contratos, convenios, anexos, modificaciones y documentos de terminación.
- Comprobantes contables, submayores, conciliaciones y soportes de asientos.
- Expedientes de clientes, proveedores, trabajadores y otros terceros.
- Documentos de caja, bancos, pagos, cobros, tributos y nóminas.
- Inventarios, activos fijos, inversiones, producción, costos y presupuestos.
- Actas de órganos colegiados, autorizaciones, delegaciones y resoluciones internas.
- Informes financieros, estados, notas, auditorías y acciones de control.
- Correspondencia recibida y emitida.
- Documentos normativos, manuales, procedimientos y versiones de políticas.
- Documentos de archivo histórico o de conservación permanente, cuando corresponda.

La clasificación debe admitir un cuadro documental configurable por entidad, actividad y jurisdicción. No se impondrá una clasificación única e inmutable para todas las organizaciones.

#### 15.24.5. Series documentales, expedientes y estructura archivística

Cada documento podrá pertenecer a una serie documental y a uno o varios expedientes, según las reglas de clasificación y sin duplicar innecesariamente el archivo binario.

El expediente debe identificar su asunto, código, entidad responsable, unidad productora, fechas extremas, estado, responsable de custodia, documentos integrantes, índice, restricciones de acceso y plazo de retención aplicable.

Se distinguirán los archivos de gestión u oficina, los archivos centrales y los archivos históricos, conforme a la estructura y responsabilidades de la entidad. La aplicación podrá reflejar transferencias y custodias, pero no sustituirá la autorización ni los procedimientos de los órganos archivísticos competentes.

La estructura organizativa debe permitir clasificar por empresa, UEB, establecimiento, área, centro de responsabilidad y proceso, sin confundir una unidad interna con una persona jurídica independiente.

#### 15.24.6. Documento original, copia, digitalización y referencia externa

El sistema distinguirá expresamente:

- Original físico: documento cuya custodia material corresponde a la entidad o a un tercero.
- Original electrónico: documento creado o recibido originalmente en formato digital, con los atributos y mecanismos de autenticidad que le correspondan.
- Copia digitalizada: reproducción de un documento físico; debe identificarse como copia y conservar datos sobre quién la digitalizó, cuándo y desde qué soporte, sin atribuirle automáticamente la condición de original.
- Copia electrónica: duplicado de un archivo digital, relacionado con el documento fuente.
- Documento generado por la aplicación: salida producida por el sistema, identificada con su versión, fecha, datos de origen y estado de aprobación.
- Referencia externa: localización de un documento custodiado fuera de la aplicación, con datos suficientes para identificarlo y recuperarlo.

La incorporación de una imagen o PDF no demuestra por sí sola que el documento sea auténtico, que la firma sea válida o que se haya cumplido una formalidad legal. Se conservará la distinción entre soporte, origen, autenticación y valor probatorio.

#### 15.24.7. Registro de incorporación y metadatos

Al incorporar un documento se registrarán, según corresponda:

- Identificador interno único y estable.
- Título, tipo, serie, expediente y clasificación.
- Entidad, unidad productora y responsable de custodia.
- Autor, emisor, remitente, destinatario y tercero relacionado.
- Fecha de creación, emisión, recepción, incorporación y vencimiento.
- Número o código externo del documento.
- Operación, asiento, contrato, factura, pago, cobro o proceso relacionado.
- Formato, extensión, tamaño, número de páginas y soporte.
- Origen: generado internamente, recibido, digitalizado o importado.
- Estado de revisión, aprobación, firma, vigencia y archivo.
- Nivel de confidencialidad, permisos y restricciones.
- Regla y fecha de inicio del plazo de retención.
- Huella criptográfica del contenido y datos de verificación disponibles.
- Historial de versiones y eventos.

Los metadatos obligatorios dependerán del tipo documental. No se exigirán campos irrelevantes a todos los documentos.

#### 15.24.8. Captura, digitalización e importación

La captura debe permitir incorporar archivos desde el almacenamiento local y, cuando el dispositivo lo permita, desde cámara o escáner. Debe validar formato, tamaño, legibilidad básica y posibles duplicados.

La importación masiva deberá permitir previsualizar archivos, revisar nombres y metadatos, detectar errores y confirmar el lote antes de incorporarlo. Los documentos rechazados o incompletos no deben quedar registrados como incorporaciones válidas.

Cuando se utilice OCR, el texto reconocido será un índice auxiliar de búsqueda, no una sustitución del documento visual ni una transcripción certificada. El usuario debe poder corregir metadatos sin alterar silenciosamente el archivo fuente.

La compresión, conversión o generación de miniaturas nunca debe destruir el archivo original incorporado. Cualquier versión derivada se conservará como tal y se relacionará con su fuente.

#### 15.24.9. Integración documental con las operaciones del sistema

Cada operación relevante podrá vincular uno o varios documentos y evidencias: factura, recepción, salida de inventario, cobro, pago, conciliación, asiento, nómina, activo, inversión, cierre, ajuste o auditoría.

La relación debe ser navegable desde ambos sentidos: documento hacia operación y operación hacia documentos. Un mismo documento podrá respaldar varias líneas o efectos relacionados cuando corresponda, sin generar copias innecesarias ni contabilizarlo más de una vez.

Los documentos no sustituirán los registros transaccionales estructurados. El sistema mantendrá separadas la información operativa, la representación contable y la evidencia documental, coordinándolas mediante identificadores y referencias comunes.

La anulación o corrección de una operación no eliminará el documento fuente ni romperá sus relaciones históricas. Se incorporarán los documentos rectificativos y se conservará el vínculo con el documento anterior.

#### 15.24.10. Flujo de revisión, aprobación y firma

Se podrán configurar estados como recibido, pendiente de clasificación, en revisión, observado, aprobado, rechazado, firmado, vigente, sustituido, cerrado y archivado.

La aprobación interna debe registrar usuario, rol, fecha, decisión, observaciones y versión aprobada. Una marca de aprobación dentro de la aplicación constituye evidencia del flujo interno, pero no se presentará automáticamente como firma electrónica o firma digital reconocida.

Cuando se requiera firma digital jurídicamente reconocida, el sistema deberá integrarse con los servicios, certificados y formatos autorizados que correspondan, verificar el resultado y conservar los datos necesarios para futuras comprobaciones. No se simulará una firma criptográfica mediante una imagen, nombre escrito, PIN o botón de aceptación.

Los documentos firmados no se sobrescribirán. Las correcciones generarán una nueva versión o documento rectificativo, preservando el ejemplar firmado y su evidencia de validación.

#### 15.24.11. Versiones, sustituciones y documentos relacionados

El sistema distinguirá entre modificación de metadatos, nueva versión del contenido, sustitución formal y documento rectificativo.

Cada versión tendrá identificador, fecha, autor, motivo, estado y relación con la versión anterior. Las versiones aprobadas o firmadas permanecerán inmutables; cualquier sustitución conservará la historia y señalará cuál versión está vigente.

Se permitirán relaciones como antecedente, anexo, complemento, respuesta, rectificación, sustitución, renovación, prórroga, cancelación y documento derivado. La eliminación de una relación requerirá autorización y dejará constancia.

#### 15.24.12. Plazos de retención y disposición documental

Los plazos se configurarán mediante tablas de retención documental aprobadas por la autoridad o comisión competente, según la normativa y organización archivística aplicables. El sistema no impondrá un plazo universal para facturas, contratos, nóminas, comprobantes o expedientes.

El Decreto 7/2020 establece que los archivos de gestión proponen los plazos de conservación y que estos se someten a aprobación de la Comisión de Valoración Documental correspondiente. Su referencia a la permanencia de documentación de consulta continua en archivos de gestión hasta cinco años no debe interpretarse como un plazo general de destrucción de todos los documentos.

El cálculo del vencimiento debe admitir reglas basadas en fecha de cierre, terminación contractual, último movimiento, conclusión de expediente u otro hecho desencadenante, con versión normativa y fundamento identificables.

Antes de cualquier disposición se comprobará si existe auditoría, litigio, reclamación, investigación, fiscalización, bloqueo legal o necesidad operativa que suspenda la eliminación. La destrucción o transferencia debe requerir autorización, relación de documentos, acta o evidencia correspondiente y registro de quién la ejecutó.

No se eliminarán automáticamente documentos por alcanzar una fecha calculada. La aplicación podrá alertar y preparar propuestas de transferencia o depuración, pero la disposición final dependerá de las autorizaciones aplicables.

#### 15.24.13. Protección de datos personales y confidencialidad

Los documentos pueden contener datos identificativos, económicos, laborales, bancarios, judiciales o de otra naturaleza protegida. El acceso se limitará por finalidad, rol, entidad, expediente, clasificación y necesidad funcional.

Se aplicarán minimización de datos, exactitud, finalidad declarada, control de uso, protección contra acceso no autorizado y conservación limitada al período necesario y legalmente exigible.

El sistema debe facilitar la atención de solicitudes de acceso, rectificación, actualización, cancelación u oposición cuando procedan, sin destruir registros contables, evidencias o documentos sujetos a obligaciones legales de conservación. En caso de conflicto entre una solicitud de cancelación y una obligación de retención, deberá bloquearse el uso no necesario y documentarse la causa de conservación, conforme a la evaluación jurídica aplicable.

La exportación, impresión, copia y envío de documentos confidenciales se registrarán cuando el nivel de riesgo lo requiera. Los datos sensibles no aparecerán en notificaciones, vistas previas o resultados de búsqueda para usuarios no autorizados.

#### 15.24.14. Seguridad, integridad y trazabilidad

El repositorio documental debe aprovechar el cifrado de la base de datos y los mecanismos de protección disponibles, pero no asumir que cifrar la base de datos protege automáticamente todos los archivos almacenados fuera de ella.

Se evaluará cifrado de adjuntos, protección de claves, control de acceso, integridad mediante huellas criptográficas, detección de alteraciones, separación de permisos y protección frente a extracción o sustitución de archivos.

La auditoría registrará incorporación, descarga, visualización cuando sea necesario, exportación, cambio de clasificación, cambio de permisos, aprobación, firma, transferencia y disposición. Los registros de auditoría no deben permitir que un usuario ordinario modifique o borre sus propias acciones.

La huella criptográfica ayuda a detectar cambios, pero por sí sola no demuestra autoría, fecha cierta, firma válida ni autenticidad jurídica.

#### 15.24.15. Búsqueda, consulta y recuperación

La búsqueda debe contemplar texto de metadatos, códigos, números de documentos, terceros, expedientes, fechas, operaciones relacionadas y texto OCR cuando exista.

Se admitirán filtros por tipo, serie, estado, unidad, responsable, período, nivel de acceso y plazo de retención. Los resultados respetarán los permisos del usuario y no revelarán la existencia de expedientes restringidos cuando ello no esté autorizado.

La consulta debe permitir abrir el documento, revisar sus metadatos, conocer su expediente y navegar hacia las operaciones relacionadas. Se podrán generar índices locales para trabajar sin conexión, manteniendo coherencia con el archivo real y evitando resultados de documentos eliminados o no disponibles.

#### 15.24.16. Archivo, almacenamiento y rendimiento en Android

La solución debe priorizar almacenamiento local, operación sin conexión y compatibilidad con dispositivos modestos, incluido Android ARM32 con memoria limitada.

No se cargarán todos los adjuntos en memoria al abrir un expediente. Se utilizarán vistas previas bajo demanda, paginación, miniaturas, límites configurables y procesamiento por lotes.

Los archivos grandes, formatos poco comunes y documentos escaneados de muchas páginas deberán gestionarse sin bloquear la interfaz ni provocar cierres. Se evaluará el almacenamiento interno protegido frente al uso de carpetas compartidas, que puede facilitar el intercambio pero requiere controles adicionales.

La aplicación debe informar claramente del espacio ocupado, de los archivos no disponibles y de los documentos pendientes de respaldo. No se borrarán adjuntos para liberar espacio sin una acción autorizada y verificable.

#### 15.24.17. Copias de seguridad, restauración y portabilidad

Los respaldos deberán incluir, de forma coherente, los documentos, metadatos, índices, relaciones, versiones y registros necesarios para reconstruir expedientes y operaciones.

La exportación debe mantener identificadores y estructura lógica, incluir un manifiesto de contenido y permitir verificar integridad. La restauración debe comprobar compatibilidad de versiones, integridad, espacio disponible y completitud antes de reemplazar datos existentes.

Se distinguirá el respaldo completo de una exportación documental selectiva. La exportación selectiva respetará permisos y dejará constancia de los documentos incluidos y excluidos.

El sistema deberá permitir recuperar documentos aunque se pierda la instalación original, siempre que exista un respaldo válido y se disponga de las credenciales o claves necesarias. No se afirmará que un respaldo es recuperable hasta que las pruebas de restauración lo demuestren.

#### 15.24.18. Intercambio e interoperabilidad

La aplicación debe ofrecer exportaciones en formatos ampliamente utilizables, conservando los archivos originales y un índice estructurado de metadatos. Se evaluarán PDF/A para preservación cuando resulte apropiado, PDF para consulta, formatos de imagen sin pérdida para digitalizaciones y CSV/JSON para índices o metadatos.

No se convertirá todo documento a PDF si ello elimina firmas, datos estructurados, anexos o propiedades necesarias. Los formatos de firma deberán conservar el contenedor firmado y los elementos requeridos para su validación.

La interoperabilidad futura con sistemas archivísticos, contables, tributarios, bancarios y de firma se resolverá mediante adaptadores y perfiles, sin hacer que el núcleo dependa de un proveedor externo ni de conectividad permanente.

#### 15.24.19. Responsabilidades y gobierno documental

La entidad definirá responsables de producción, recepción, clasificación, revisión, aprobación, custodia, archivo, transferencia y disposición documental. Estas funciones podrán recaer en personas diferentes o acumularse conforme a la estructura y normativa aplicables.

El sistema permitirá asignar responsabilidades por empresa, UEB, establecimiento, área o serie documental. La delegación de facultades deberá tener vigencia, alcance y evidencia de aprobación.

La aplicación apoyará la organización documental, pero no sustituirá al responsable institucional, al gestor de archivos, a las comisiones de valoración ni a las autoridades archivísticas competentes.

#### 15.24.20. Integración transversal con los módulos

- Contabilidad: comprobantes, justificantes, conciliaciones, cierres, estados financieros y soportes.
- Facturación y ventas: facturas, notas de crédito, ofertas, contratos, entregas y documentos de cobro.
- Inventario y almacenes: recepciones, vales, transferencias, conteos, bajas y trazabilidad de lotes.
- Tesorería: órdenes, recibos, comprobantes bancarios, extractos y conciliaciones.
- Clientes y proveedores: contratos, expedientes, reclamaciones, documentos fiscales y correspondencia.
- Nóminas y personal: contratos laborales, incidencias, nóminas y soportes con acceso restringido.
- Activos e inversiones: altas, bajas, fichas, proyectos, contratos y actas de recepción.
- Costos y producción: órdenes, partes, fichas de costo, consumos, rendimientos y cierres.
- Presupuestos: planes aprobados, modificaciones, informes y justificaciones.
- Control interno y auditoría: evidencias, hallazgos, planes de medidas, actas y resultados.
- Administración del sistema: manuales, versiones, configuraciones y documentación de cambios.

Las referencias deben utilizar el identificador común de la operación o del objeto de dominio, evitando que cada módulo cree expedientes paralelos sin relación.

#### 15.24.21. Reglas automáticas y controles de aceptación

- Impedir la incorporación incompleta cuando falten metadatos obligatorios del tipo documental.
- Detectar duplicados probables mediante huella, tamaño, nombre y contexto, sin eliminar automáticamente documentos coincidentes.
- Verificar que el archivo pueda abrirse y que su huella corresponda con la registrada.
- Bloquear sobrescritura de documentos aprobados o firmados.
- Impedir disposición automática cuando exista bloqueo legal, auditoría, litigio o retención vigente.
- Alertar sobre documentos próximos a vencer, contratos expirados y plazos de retención pendientes de revisión.
- Mantener relaciones entre documento, expediente, tercero, operación y asiento.
- Respetar permisos en búsqueda, vista previa, descarga, impresión y exportación.
- Registrar eventos críticos y cambios de custodia.
- Validar integridad de los paquetes de respaldo y restauración.
- Distinguir claramente documentos originales, copias digitalizadas, derivados y referencias externas.
- No equiparar aprobación interna con firma digital reconocida.
- No tratar OCR como evidencia original ni como transcripción certificada.
- Mantener trazabilidad de las versiones normativas que sustentan los plazos de retención.

#### 15.24.22. Escenarios mínimos de aceptación funcional

1. Incorporar una factura recibida y relacionarla con proveedor, recepción, obligación y asiento correspondiente.
2. Digitalizar un documento físico y marcarlo inequívocamente como copia digitalizada.
3. Registrar un documento nacido digitalmente sin convertirlo innecesariamente a imagen.
4. Crear un expediente con índice y documentos de varias clases.
5. Vincular un mismo documento a más de una operación relacionada sin duplicar el archivo.
6. Buscar por número, tercero, fecha, expediente y texto reconocido por OCR.
7. Impedir que un usuario sin permiso consulte o exporte un expediente restringido.
8. Cambiar metadatos conservando el historial del cambio y el archivo original.
9. Sustituir una versión por otra sin borrar la versión aprobada anterior.
10. Incorporar una rectificación y mantener el vínculo con el documento rectificado.
11. Aprobar un documento y evitar que se sobrescriba posteriormente.
12. Registrar una aprobación interna sin presentarla como firma digital reconocida.
13. Verificar una firma digital mediante el mecanismo admitido y conservar el resultado de validación.
14. Detectar una alteración posterior del archivo mediante comparación de huella.
15. Aplicar una tabla de retención diferente según serie documental y perfil de entidad.
16. Calcular un vencimiento a partir del cierre de un ejercicio o terminación contractual.
17. Bloquear la disposición de documentos sujetos a litigio, auditoría o investigación.
18. Preparar una propuesta de transferencia con inventario e índice documental.
19. Registrar una transferencia de custodia con acta y responsable receptor.
20. Impedir la eliminación automática al vencer el plazo sin autorización de disposición.
21. Atender una solicitud de rectificación de datos personales sin alterar indebidamente evidencia contable retenida.
22. Exportar un expediente con sus documentos, metadatos, versiones y manifiesto de integridad.
23. Restaurar un respaldo y comprobar que se recuperan documentos y relaciones.
24. Detectar un adjunto ausente o corrupto y señalarlo sin ocultar el resto del expediente.
25. Abrir un expediente voluminoso en Android ARM32 sin cargar todos sus documentos en memoria.
26. Incorporar un lote de documentos con previsualización y rechazo de archivos inválidos.
27. Recuperar un documento desde una referencia externa e identificar claramente que no está almacenado localmente.
28. Mantener la búsqueda y consulta local sin conexión a Internet.
29. Registrar la exportación de un documento confidencial por un usuario autorizado.
30. Conservar la trazabilidad de un documento cuando una operación económica se anula o rectifica.

#### 15.24.23. Clasificación preliminar por etapas

**Base imprescindible para la primera versión funcional:**
- Repositorio local protegido de documentos y metadatos.
- Incorporación, consulta, clasificación básica y búsqueda por metadatos.
- Expedientes sencillos y vínculos con operaciones.
- Diferenciación entre original, copia digitalizada y documento generado.
- Control de acceso, auditoría de eventos críticos e integridad de archivos.
- Respaldo y restauración de adjuntos junto con la base de datos.
- Bloqueo de eliminación de documentos vinculados a operaciones confirmadas.
- Gestión básica de versiones y rectificaciones.

**Ampliaciones posteriores:**
- Cuadros de clasificación configurables y tablas de retención.
- Transferencias archivísticas, actas e inventarios.
- OCR, captura avanzada y búsqueda de texto.
- Flujos configurables de revisión y aprobación.
- Exportaciones documentales estructuradas y manifiestos de integridad.
- Integración con servicios de firma digital reconocida cuando sea viable.
- Informes de cumplimiento y administración documental.

**Capacidades especializadas o futuras:**
- Integración con sistemas archivísticos institucionales.
- Preservación digital a largo plazo y validación periódica de formatos.
- Gestión avanzada de documentos históricos y transferencias permanentes.
- Interoperabilidad con plataformas oficiales y servicios de confianza.
- Automatización documental asistida, siempre con revisión humana y trazabilidad.

La clasificación no autoriza a omitir obligaciones legales del segmento atendido. Los controles de custodia, acceso, integridad, respaldo y conservación de evidencias deben estar presentes desde el inicio.

#### 15.24.24. Pendientes de validación normativa y funcional

- Confirmar el texto íntegro y las disposiciones complementarias vigentes del Decreto-Ley 3/2020 y Decreto 7/2020, así como las modificaciones posteriores.
- Obtener los cuadros de clasificación y tablas de retención documental aplicables a empresas estatales, UEB y otros perfiles; no inventar plazos por tipo de documento.
- Precisar qué documentos contables, tributarios, laborales, mercantiles y contractuales requieren conservación física, digital o de ambos soportes y durante cuánto tiempo.
- Verificar las reglas de digitalización, certificación de copias, sustitución de originales y destrucción de soportes físicos.
- Confirmar las condiciones técnicas y jurídicas para que los documentos electrónicos tengan eficacia probatoria en cada trámite y sector.
- Validar la aplicación de la Resolución 23/2022, los certificados de la Infraestructura Nacional de Llave Pública y los formatos de firma disponibles para las entidades destinatarias.
- Verificar la vigencia y articulación del Decreto-Ley 370/2018 con las normas posteriores sobre documentos electrónicos y firma.
- Estudiar el reglamento y procedimientos de aplicación de la Ley 149/2022, incluidos registros de bases de datos, transferencias, derechos de titulares y responsabilidades.
- Determinar si existen requisitos específicos de conservación para documentos de nóminas, seguridad social, tributos, bancos, comercio exterior, inventarios y activos.
- Obtener ejemplos no confidenciales de expedientes, índices, actas de transferencia y tablas de retención utilizados por entidades reales.
- Evaluar almacenamiento, cifrado de adjuntos, límites de tamaño, consumo de memoria y rendimiento en Android ARM32.
- Probar restauración completa en un dispositivo distinto y escenarios de pérdida de instalación, clave o soporte.
- Definir política de exportación, portabilidad y migración para evitar dependencia permanente de la aplicación.

**Estado:** matriz funcional inicial elaborada para clasificación, expedientes, incorporación, digitalización, metadatos, retención, disposición, protección de datos, integridad, trazabilidad, interoperabilidad y respaldo documental. Se toma como marco de referencia el Decreto-Ley 3/2020, el Decreto 7/2020, la Ley 149/2022 y la Resolución 23/2022, sujetos a validación de vigencia, alcance y disposiciones complementarias. Es material de estudio y diseño; no constituye dictamen jurídico ni certificación archivística.

##### Fuentes normativas consultadas

- Gaceta Oficial de la República de Cuba, No. 55 Ordinaria, 31 de julio de 2020, Decreto-Ley 3/2020 «Del Sistema Nacional de Gestión Documental y Archivos de la República de Cuba»: https://www.cibercuba.com/s/gacetaoficial/decreto-ley-3-de-2020-de-consejo-de-estado
- Gaceta Oficial de la República de Cuba, No. 55 Ordinaria, 31 de julio de 2020, Decreto 7/2020, Reglamento del Sistema Nacional de Gestión Documental y Archivos: https://www.cibercuba.com/s/gacetaoficial/decreto-7-de-2020-de-consejo-de-ministros
- Gaceta Oficial de la República de Cuba, No. 90 Ordinaria, 25 de agosto de 2022, Ley 149/2022 «De Protección de Datos Personales»: https://www.cibercuba.com/s/gacetaoficial/ley-149-de-2022-de-asamblea-nacional-del-poder-popular
- Gaceta Oficial de la República de Cuba, No. 70 Extraordinaria, 10 de noviembre de 2022, Resolución 23/2022 del Ministerio del Interior, reglas generales sobre servicios de firma digital: https://www.cibercuba.com/s/gacetaoficial/resolucion-23-de-2022-de-ministerio-del-interior
- Gaceta Oficial de la República de Cuba, No. 121 Ordinaria, 11 de diciembre de 2024, Ley 169/2024, disposiciones sobre documentos administrativos electrónicos: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2024-661-o121/


### 15.25. Matriz funcional de identidad, usuarios, roles, permisos y administración de accesos

#### 15.25.1. Objetivo y alcance

ContaMovil ++ debe identificar de forma inequívoca a las personas que utilizan el sistema, determinar qué operaciones pueden realizar, limitar la información que pueden consultar y conservar evidencia de las acciones relevantes. La seguridad no puede depender de que todos los usuarios compartan una misma contraseña ni de que la aplicación oculte botones sin proteger también las operaciones subyacentes.

La matriz comprende cuentas de usuario, autenticación, sesiones, roles, permisos, ámbitos organizativos, delegaciones, autorizaciones, privilegios administrativos, recuperación de acceso, bloqueo, baja, auditoría y revisión periódica.

Se diferenciarán tres identidades:
- La identidad del dispositivo y del sistema operativo Android, que controla el acceso al equipo y a sus recursos.
- La identidad de la persona usuaria dentro de ContaMovil ++, responsable de las acciones realizadas en la aplicación.
- La identidad de la entidad, empresa, UEB o unidad operativa cuyos datos se gestionan.

El desbloqueo del teléfono, la cuenta de Google o la autenticación biométrica del dispositivo no identifican por sí solos a la persona que ejecuta una operación contable. La aplicación debe disponer de su propio contexto de usuario y permisos.

#### 15.25.2. Marco cubano de referencia y cautelas

- Ley 149/2022 «De Protección de Datos Personales»: exige finalidad legítima, limitación de recogida, salvaguarda de seguridad, confidencialidad y acceso de titulares conforme a las reglas aplicables. Los artículos 10, 20, 21, 44 y 45 son referencias centrales para diseñar el tratamiento y el acceso a información personal.
- Resolución 58/2022 del Ministerio de Comunicaciones: aprueba el Reglamento para la Seguridad y Protección de los Datos Personales en Soporte Electrónico. Sus artículos 2, 4, 5 y 6 contemplan responsables y encargados, medidas técnicas y administrativas, gestión de aplicaciones, confidencialidad, integridad, respaldo y derechos de titulares. Su alcance concreto y aplicación a cada modalidad de despliegue debe verificarse jurídicamente.
- Decreto 360/2019 «Sobre la Seguridad de las Tecnologías de la Información y la Comunicación y la Defensa del Ciberespacio Nacional»: incluye el sistema empresarial, cooperativas y otras organizaciones en su ámbito; establece responsabilidades institucionales, gestión de riesgos, sistemas y planes de seguridad TIC. Se estudiarán sus disposiciones aplicables a la instalación, operación y administración del sistema.
- Ley 151/2022, Código Penal: sus disposiciones sobre acceso no autorizado y afectación de la confidencialidad, integridad o disponibilidad refuerzan la necesidad de impedir y registrar accesos indebidos.
- Ley 158/2022 y Decreto Presidencial 674/2023: aportan el marco de responsabilidades, control interno, autorizaciones, supervisión y evidencia de las actuaciones.
- Las normas laborales, organizativas y sectoriales pueden determinar quién está facultado para autorizar, ejecutar, revisar o certificar operaciones específicas.

No se interpretará que estas normas prescriben una matriz universal de roles ni una tecnología concreta de autenticación. Los permisos y controles deberán adaptarse al tipo de entidad, sus facultades internas, la normativa aplicable y el riesgo de cada operación.

#### 15.25.3. Principios de identidad y control de acceso

1. Identidad individual: cada persona debe disponer de una cuenta propia cuando sus acciones deban ser atribuibles.
2. Mínimo privilegio: cada cuenta recibe únicamente los permisos necesarios para su función.
3. Necesidad de conocer: el acceso a datos y documentos depende de la finalidad y responsabilidad del usuario.
4. Denegación por defecto: toda operación no autorizada expresamente se rechaza.
5. Separación de funciones: quien inicia una operación no debe aprobarla cuando la matriz de incompatibilidades así lo prohíba.
6. Ámbito limitado: los permisos se restringen a la entidad, unidad, almacén, caja, centro o expediente que corresponda.
7. Vigencia: roles, delegaciones y permisos tienen fechas y estados.
8. Trazabilidad: las acciones relevantes se atribuyen al usuario autenticado y conservan contexto.
9. Revocación efectiva: los permisos retirados dejan de surtir efecto en las sesiones y operaciones futuras.
10. Responsabilidad compartida: el sistema aplica las reglas configuradas, pero la dirección de la entidad conserva la responsabilidad por asignarlas y revisarlas.

#### 15.25.4. Modelo de usuarios y cuentas

Cada cuenta debe tener identificador interno estable, nombre visible, identificador de inicio de sesión, estado, entidad principal, unidades autorizadas, roles vigentes y datos mínimos de contacto o recuperación cuando sean necesarios.

Se admitirán estados como invitación pendiente, activa, bloqueada temporalmente, suspendida, expirada y deshabilitada. La deshabilitación no borrará el historial de operaciones atribuidas al usuario.

No se reutilizarán identificadores internos de cuentas eliminadas o deshabilitadas para otra persona. Los cambios de nombre, cargo, unidad o responsabilidad conservarán su historial.

Una persona podrá tener más de un rol y pertenecer a varias unidades, pero las combinaciones efectivas de permisos deberán calcularse y mostrarse de forma comprensible para el administrador.

Las cuentas técnicas o de servicio, si fueran necesarias, serán diferenciadas de las cuentas personales, tendrán alcance restringido, propietario responsable, propósito documentado y credenciales gestionadas de forma segura. No se utilizarán para ocultar la autoría de operaciones humanas.

#### 15.25.5. Alta, modificación, suspensión y baja de usuarios

El alta debe requerir una solicitud o autorización de la persona facultada, identificación suficiente, asignación de entidad y unidad, rol inicial, vigencia y aceptación de las condiciones de uso y confidencialidad que correspondan.

Los cambios de cargo, traslado, sustitución, licencia o terminación de vínculo deben activar una revisión de roles y permisos. La modificación de una cuenta no debe cambiar retroactivamente la autoría de las operaciones anteriores.

La suspensión temporal impedirá iniciar nuevas operaciones y deberá permitir mantener evidencia y resolver procesos pendientes mediante sustitución autorizada. La baja revocará sesiones, credenciales y delegaciones, y dejará la cuenta en estado histórico.

No se borrarán usuarios que tengan operaciones, aprobaciones, firmas o eventos de auditoría asociados. Las referencias históricas conservarán un identificador estable y un nombre de presentación histórico cuando sea necesario para interpretar el registro.

#### 15.25.6. Autenticación y credenciales

La aplicación deberá verificar la identidad antes de permitir acceso a información protegida o ejecutar operaciones. La política de credenciales será configurable según el riesgo y las posibilidades del despliegue.

Los secretos de autenticación nunca se almacenarán en texto claro ni en registros de diagnóstico. Se utilizarán mecanismos actuales de derivación y verificación de contraseñas, con sal individual y parámetros adecuados, evitando cifrado reversible o hashes rápidos diseñados para integridad general.

La política contemplará longitud suficiente, bloqueo frente a intentos automatizados, protección contra reutilización cuando resulte viable y cambio obligatorio en credenciales iniciales o comprometidas. No se impondrán reglas de composición que fomenten contraseñas débiles o difíciles de recordar sin mejorar la seguridad.

La biometría del dispositivo podrá facilitar el desbloqueo local cuando esté disponible, pero no sustituirá la identidad individual, la autorización de una operación ni los requisitos de firma digital. Debe existir un mecanismo alternativo seguro.

#### 15.25.7. Sesiones, bloqueo y reautenticación

Cada sesión estará vinculada a una cuenta y a un contexto de entidad/unidad. El sistema permitirá cierre de sesión, bloqueo manual, bloqueo por inactividad y expiración conforme a una política configurable.

Las operaciones de riesgo elevado podrán exigir reautenticación reciente o una aprobación independiente, sin convertir cada acción cotidiana en una barrera innecesaria.

Al cambiar de usuario, la aplicación debe limpiar el contexto visible y los datos en memoria que no deban quedar accesibles a la siguiente persona. Las notificaciones, vistas previas, pantallas recientes y mensajes de error no expondrán datos de usuarios anteriores.

Una sesión bloqueada no podrá continuar ejecutando operaciones sensibles sin autenticación. El cambio de hora del dispositivo no debe permitir prolongar indefinidamente una sesión ni eludir controles de expiración.

#### 15.25.8. Modelo de roles y permisos

Se utilizará un modelo de roles y permisos como base, complementado por atributos de contexto y alcance organizativo cuando sea necesario. El rol agrupa funciones; el permiso representa una acción concreta sobre un recurso; el ámbito determina dónde y sobre qué datos puede ejecutarse.

Los permisos se definirán por acciones como consultar, crear, editar, anular, aprobar, contabilizar, cerrar, reabrir, exportar, imprimir, administrar o auditar. No se reducirá la autorización a categorías genéricas como «acceso al módulo».

Los permisos deberán considerar el estado del objeto y del proceso. Por ejemplo, poder crear una factura no implica poder aprobarla, contabilizarla, anularla después del cierre o eliminar su evidencia.

La interfaz puede ocultar opciones no autorizadas para simplificar el uso, pero cada operación y servicio de dominio debe comprobar los permisos de forma independiente. No se confiará en controles visuales como mecanismo de seguridad.

#### 15.25.9. Catálogo inicial de roles de referencia

Se estudiarán como perfiles configurables, no como cargos obligatorios ni una estructura impuesta:

- Administrador técnico: configura la instalación y sus parámetros técnicos; no recibe automáticamente facultades contables.
- Administrador funcional: gestiona catálogos, usuarios y parámetros de negocio dentro de la delegación autorizada.
- Dirección: consulta información de gestión y aprueba operaciones que le correspondan.
- Contador: registra, revisa y procesa operaciones contables según sus facultades.
- Especialista económico: prepara análisis, presupuestos, informes y operaciones asignadas.
- Cajero/tesorero: gestiona caja, cobros, pagos y conciliaciones dentro de sus límites.
- Almacenero: registra movimientos y consultas de almacenes asignados.
- Facturador/comercial: crea documentos comerciales y consulta clientes autorizados.
- Responsable de unidad: consulta y opera dentro de la UEB o unidad delegada.
- Auditor/control interno: accede a evidencias y registros según su mandato, sin modificar operaciones revisadas.
- Consulta: accede únicamente a información expresamente autorizada.
- Responsable de seguridad: administra políticas de acceso y revisa eventos de seguridad, sin adquirir por ello privilegios de negocio.

Una misma persona podrá asumir varias funciones si la entidad lo autoriza y no se vulneran incompatibilidades. El sistema debe advertir conflictos de segregación y exigir controles compensatorios documentados cuando la estructura pequeña de la entidad impida separar funciones.

#### 15.25.10. Alcance organizativo y aislamiento de datos

El modelo debe representar empresa, UEB, establecimiento, área, centro de costo, almacén, caja, cuenta bancaria, proyecto y demás unidades pertinentes, sin confundirlas con identidades jurídicas.

Un usuario podrá tener acceso a una o varias unidades con permisos diferentes. El alcance de una consulta, informe, exportación u operación se limitará a las unidades autorizadas, salvo permiso explícito de consolidación.

Las operaciones entre unidades deberán respetar las facultades de origen y destino. La capacidad de consultar datos de una empresa no implica automáticamente facultad para modificar los datos de todas sus UEB.

Los filtros de interfaz no bastan para aislar información. La capa de dominio y persistencia debe comprobar el ámbito autorizado y evitar que una consulta manipulada revele registros de otra unidad.

#### 15.25.11. Matriz de incompatibilidades y segregación de funciones

La configuración debe permitir definir combinaciones incompatibles por proceso y operación. Se estudiarán, entre otras, las separaciones entre:
- Alta de proveedor y aprobación de pagos.
- Creación de factura y aprobación/anulación excepcional.
- Custodia de efectivo y conciliación independiente.
- Movimiento de inventario y aprobación de ajustes por faltantes.
- Preparación de nómina y aprobación del pago.
- Registro de asiento y autorización de ajustes/cierres sensibles.
- Administración de usuarios y auditoría independiente de sus propias acciones.
- Preparación de respaldo y autorización de su restauración sobre datos productivos.

La matriz no será una lista rígida idéntica para toda entidad. Debe poder configurarse por riesgo, tamaño, estructura y exigencias normativas.

Cuando no sea posible la segregación completa, se podrán establecer controles compensatorios: revisión posterior independiente, límites, doble autorización, conciliación, alertas y evidencia reforzada. La excepción tendrá responsable, fundamento, vigencia y aprobación.

#### 15.25.12. Delegaciones, sustituciones y permisos temporales

El sistema permitirá delegar funciones durante ausencias o períodos definidos, especificando delegante, delegado, permisos concretos, ámbito, inicio, vencimiento y aprobación.

La delegación no transferirá la identidad del titular ni hará que el delegado opere como si fuera otra persona. La auditoría identificará al ejecutor real y, además, la delegación bajo la cual actuó.

Los permisos temporales expirarán automáticamente. Las extensiones requerirán nueva autorización. No se permitirán delegaciones circulares o acumulaciones que concedan privilegios superiores a los autorizados.

#### 15.25.13. Autorizaciones y operaciones de riesgo elevado

La autorización de negocio se modelará separadamente del permiso técnico para acceder a una función. Una persona puede tener permiso para preparar una operación, pero no facultad para aprobarla.

Se podrán exigir umbrales por importe, tipo de operación, moneda, unidad, cuenta, riesgo, estado de cierre o naturaleza del documento. Las reglas deberán ser configurables y versionadas.

Las operaciones sensibles podrán requerir doble aprobación, revisión por otra persona o confirmación reforzada. El sistema conservará solicitud, datos sometidos a aprobación, aprobadores, decisión, fecha y cambios posteriores.

La aprobación quedará vinculada a la versión exacta de la operación revisada. Si el contenido cambia materialmente después de aprobarse, la aprobación deberá invalidarse o someterse nuevamente a revisión.

#### 15.25.14. Administración privilegiada y separación técnica/funcional

Los privilegios de administración técnica no implican facultad para contabilizar, aprobar pagos o alterar documentos de negocio. De igual forma, un administrador funcional no debe poder acceder a claves, secretos o mecanismos internos que no necesite.

Las funciones privilegiadas deberán estar limitadas, justificadas, protegidas y auditadas. Los cambios de políticas, roles, permisos, claves y configuración de seguridad requerirán registro de quién los realizó y, cuando proceda, aprobación independiente.

No se permitirá que un administrador ordinario elimine registros de auditoría, altere la autoría histórica o se otorgue permisos sin dejar evidencia. Las acciones excepcionales de recuperación deberán quedar registradas y revisarse posteriormente.

#### 15.25.15. Recuperación de credenciales y acceso de emergencia

La recuperación de acceso debe verificar que quien la solicita está autorizado. No se utilizarán preguntas de seguridad basadas en datos personales fáciles de conocer ni mecanismos que revelen contraseñas existentes.

En una instalación local sin servidor central, la entidad deberá designar responsables de recuperación y conservar procedimientos seguros para no quedar bloqueada si se pierde la única cuenta administradora. El mecanismo no debe permitir que un usuario común eleve sus propios privilegios.

Se estudiará un procedimiento de emergencia con credencial o código de recuperación generado de forma segura, custodiado por la entidad y no almacenado en texto claro dentro de la aplicación. Su uso será excepcional, limitado, auditable y sujeto a revisión.

La recuperación de cuenta no equivale a recuperar la clave de cifrado de la base de datos. Ambas funciones se diseñarán por separado para no crear una puerta de acceso que comprometa los datos protegidos.

#### 15.25.16. Operación local, offline y múltiples dispositivos

El modelo inicial priorizará operación local y sin conexión. No se asumirá que existe un servidor central que pueda validar cada inicio de sesión o revocar permisos en tiempo real.

En un único dispositivo, los cambios de usuarios y permisos se aplicarán localmente y quedarán auditados. Si posteriormente se habilitan varios dispositivos, se deberá estudiar sincronización de identidades, conflictos, revocación, sesiones y permisos sin permitir que una copia antigua restaure accesos ya retirados.

Los respaldos deberán proteger la información de cuentas y permisos, pero la restauración no podrá reactivar usuarios deshabilitados o delegaciones vencidas sin una política explícita de recuperación y reconciliación.

La aplicación deberá advertir las limitaciones de revocación cuando existan copias independientes que no se hayan sincronizado. No se prometerá revocación inmediata entre dispositivos desconectados.

#### 15.25.17. Auditoría de accesos y acciones de usuario

Se registrarán, según el riesgo, inicios y cierres de sesión, intentos fallidos, bloqueos, recuperaciones, cambios de credenciales, altas y bajas, asignación de roles, cambios de permisos, delegaciones, elevaciones privilegiadas, consultas o exportaciones sensibles y operaciones de negocio.

Cada evento incluirá identificador, usuario, fecha/hora, tipo de acción, resultado, recurso afectado, ámbito, dispositivo o instalación cuando corresponda y contexto necesario para la investigación.

No se almacenarán contraseñas, códigos de recuperación, tokens secretos ni datos personales innecesarios en los registros. Los eventos deben ser protegidos contra alteración por usuarios ordinarios y conservarse conforme a la política de auditoría y retención.

El sistema debe distinguir entre una acción realizada por un usuario, una tarea automática y una operación importada. No atribuirá a una persona una acción ejecutada por el sistema o por otro usuario.

#### 15.25.18. Protección de datos personales y transparencia

El catálogo de usuarios y permisos contendrá datos personales y laborales. Se recogerán solo los atributos necesarios para identificar, asignar responsabilidades y proteger el sistema.

La entidad deberá definir finalidad, responsables, personas autorizadas, período de conservación y mecanismos para que los titulares ejerzan los derechos que correspondan. La información de autenticación y los registros de seguridad tendrán acceso restringido.

Los cambios de política de privacidad o condiciones de uso se documentarán y comunicarán conforme a las obligaciones aplicables al despliegue. La aplicación no enviará datos de identidad, credenciales ni registros de actividad a servicios externos por defecto.

#### 15.25.19. Integración con módulos y núcleo común

La autorización será transversal y centralizada en el núcleo común. Cada módulo declarará las acciones y recursos que necesita, pero no implementará un sistema de usuarios independiente.

Los módulos consultarán el contexto de usuario, roles, permisos, ámbito y delegaciones mediante contratos comunes. Una misma operación conservará un único autor y un historial coordinado aunque genere efectos en Contabilidad, Inventario, Tesorería, Clientes, Facturación u otros módulos.

Los permisos se aplicarán tanto a la interfaz como a comandos, procesos automáticos, importaciones, exportaciones, restauraciones y operaciones internas. Las tareas automáticas tendrán identidad técnica explícita y no heredarán privilegios ilimitados del usuario que las inició.

#### 15.25.20. Reglas automáticas y controles de aceptación

- Denegar por defecto cualquier operación sin permiso explícito.
- Rechazar accesos fuera del ámbito organizativo autorizado.
- Impedir que ocultar un botón sea la única protección de una operación.
- No permitir cuentas personales compartidas para operaciones atribuibles.
- Impedir el uso de cuentas deshabilitadas o suspendidas.
- Revocar sesiones y delegaciones al suspender o dar de baja una cuenta.
- Expirar automáticamente permisos temporales y delegaciones vencidas.
- Verificar incompatibilidades antes de aprobar operaciones sensibles.
- Invalidar aprobaciones si cambia la versión material de la operación.
- Separar administración técnica de facultades de negocio.
- Proteger credenciales y códigos de recuperación frente a lectura o exportación.
- No permitir que usuarios ordinarios borren o alteren auditorías.
- Registrar intentos fallidos, bloqueos y recuperaciones.
- Evitar que el cambio de hora del dispositivo eluda expiraciones.
- Respetar permisos en búsquedas, informes, documentos, exportaciones y respaldos.
- Mantener autoría histórica aunque cambie el nombre, rol o unidad de una persona.
- No convertir autenticación biométrica en autorización contable ni firma digital.
- Aplicar permisos en las operaciones internas y procesos automáticos, no solo en pantallas.
- Alertar sobre roles excesivos, combinaciones incompatibles y privilegios sin uso.
- Exigir revisión periódica de usuarios, roles y delegaciones.

#### 15.25.21. Escenarios mínimos de aceptación funcional

1. Crear dos cuentas personales y demostrar que las operaciones de cada una conservan autoría distinta.
2. Impedir el inicio de sesión con una cuenta deshabilitada.
3. Suspender un usuario y revocar sus sesiones activas.
4. Cambiar el nombre o cargo de un usuario sin modificar la autoría histórica.
5. Asignar dos roles y mostrar los permisos efectivos resultantes.
6. Retirar un permiso y comprobar que la operación queda denegada aunque se invoque fuera de la interfaz.
7. Conceder acceso a una UEB e impedir consultar registros de otra unidad no autorizada.
8. Permitir consulta consolidada solo a un usuario con facultad explícita.
9. Crear una factura y exigir que otra persona autorizada la apruebe.
10. Detectar una incompatibilidad entre custodiar efectivo y conciliar la misma caja.
11. Configurar un control compensatorio y conservar su justificación y aprobación.
12. Crear una delegación temporal y comprobar su expiración.
13. Ejecutar una operación delegada y registrar al ejecutor real y al titular de la delegación.
14. Cambiar datos de una operación después de su aprobación e invalidar la aprobación anterior.
15. Impedir que el administrador técnico apruebe un pago sin el permiso de negocio correspondiente.
16. Impedir que el auditor modifique los registros que está revisando.
17. Bloquear una sesión por inactividad y exigir autenticación para continuar.
18. Cambiar de usuario y evitar que queden visibles datos de la sesión anterior.
19. Registrar intentos fallidos y aplicar la política de protección frente a intentos reiterados.
20. Recuperar una cuenta mediante el procedimiento autorizado sin revelar la contraseña anterior.
21. Demostrar que recuperar la cuenta no permite descifrar una base de datos sin la clave correspondiente.
22. Registrar un acceso de emergencia y generar evidencia para su revisión.
23. Restaurar un respaldo sin reactivar automáticamente delegaciones vencidas.
24. Comprobar que las consultas, exportaciones e informes respetan el mismo ámbito de permisos.
25. Impedir que una consulta manipulada acceda a datos de otra empresa o unidad.
26. Registrar cambios de roles, permisos y políticas con usuario, fecha y valores anteriores/nuevos.
27. Impedir que un usuario ordinario borre o altere sus propios eventos de auditoría.
28. Ejecutar un proceso automático y distinguir su identidad técnica de la persona que lo programó o inició.
29. Mantener el acceso local y la auditoría básica sin conexión a Internet.
30. Comprobar el comportamiento de bloqueo, reautenticación y cambio de usuario en Android ARM32 con memoria limitada.
31. Retirar a un trabajador y verificar que pierde acceso sin destruir sus operaciones históricas.
32. Detectar una combinación de roles que concede privilegios excesivos y advertir al administrador.
33. Exportar datos y demostrar que se excluyen registros fuera del ámbito autorizado.
34. Cambiar la hora del dispositivo y comprobar que no se eluden los controles de sesión.
35. Impedir que una huella biométrica o el desbloqueo Android se utilicen como sustituto de una autorización de negocio.
36. Verificar que las notificaciones y vistas previas no revelan información restringida.

#### 15.25.22. Clasificación preliminar por etapas

**Base imprescindible para la primera versión funcional:**
- Cuentas individuales, autenticación local y cierre de sesión.
- Roles y permisos básicos, con denegación por defecto.
- Ámbito por entidad y unidad.
- Separación entre permisos de consulta, creación, edición, aprobación y administración.
- Protección de credenciales y bloqueo de sesión.
- Auditoría de inicios de sesión, cambios de permisos y operaciones sensibles.
- Baja y suspensión sin borrar historial.
- Comprobaciones de autorización en la capa de dominio.

**Ampliaciones posteriores:**
- Matrices avanzadas de incompatibilidades y controles compensatorios.
- Delegaciones temporales y sustituciones.
- Doble aprobación y reglas por umbral.
- Revisión periódica de accesos y alertas de privilegios excesivos.
- Recuperación de emergencia y administración avanzada.
- Integración con proveedores de identidad o servicios de autenticación cuando proceda.

**Capacidades especializadas o futuras:**
- Identidad federada entre instalaciones o entidades.
- Gestión centralizada de múltiples dispositivos.
- Sincronización segura de roles y revocaciones.
- Autenticación reforzada y mecanismos criptográficos institucionales.
- Informes de cumplimiento y certificación de controles de acceso.

La priorización no elimina controles legales ni permite operar sin atribución, autorización y protección de datos. La primera versión debe contar con una separación real de usuarios, permisos y ámbitos, aunque la administración avanzada se incorpore progresivamente.

#### 15.25.23. Pendientes de validación normativa y funcional

- Verificar el texto íntegro y las disposiciones complementarias vigentes del Decreto 360/2019 y su aplicación a cada perfil de entidad y modalidad de despliegue.
- Precisar el alcance de la Resolución 58/2022 para aplicaciones instaladas localmente, bases de datos autónomas, respaldos extraíbles y futuras modalidades de sincronización.
- Revisar las obligaciones de registro y control de bases de datos personales de los artículos 40 y siguientes de la Ley 149/2022, determinando cuáles alcanzan al responsable de cada instalación.
- Confirmar las medidas técnicas y organizativas mínimas exigibles para datos personales, incidentes, respaldo, acceso, rectificación y cancelación.
- Estudiar las disposiciones laborales y organizativas que determinan nombramientos, sustituciones, delegaciones y facultades de aprobación en empresas y UEB.
- Obtener matrices reales no confidenciales de funciones incompatibles, límites de autorización y delegaciones de entidades de referencia.
- Definir el catálogo inicial de permisos por módulo y operación sin convertirlo en una estructura rígida.
- Precisar la política de credenciales, intentos fallidos, bloqueo y reautenticación adecuada a dispositivos compartidos y trabajo offline.
- Evaluar amenazas de extracción física, dispositivos rooteados, depuración, restauración manipulada y acceso al almacenamiento local.
- Definir cómo proteger claves de autenticación y cifrado sin hacer imposible la recuperación institucional.
- Diseñar una estrategia de sincronización y revocación solo cuando exista una modalidad multi-dispositivo aprobada.
- Probar aislamiento de datos, autorización en dominio, auditoría y rendimiento en Android ARM32.
- Determinar los plazos de conservación de los registros de acceso y seguridad según la normativa y política institucional aplicables.
- Revisar el tratamiento de cuentas técnicas y procesos automáticos para asegurar que ninguna acción quede atribuida falsamente a una persona.

**Estado:** matriz funcional inicial elaborada para identidad individual, autenticación, sesiones, roles, permisos, ámbitos organizativos, segregación de funciones, delegaciones, administración privilegiada, recuperación, auditoría y protección de datos. Se utilizan como referencias la Ley 149/2022, la Resolución 58/2022, el Decreto 360/2019, la Ley 151/2022 y el marco de control interno de la Ley 158/2022 y su Reglamento. Su aplicación concreta y vigencia complementaria deben verificarse por segmento y despliegue. Es material de estudio y diseño; no constituye dictamen jurídico ni certificación de seguridad.

##### Fuentes normativas consultadas

- Gaceta Oficial de la República de Cuba, No. 90 Ordinaria, 25 de agosto de 2022, Ley 149/2022 «De Protección de Datos Personales»: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2022-832-o90/
- Gaceta Oficial de la República de Cuba, No. 90 Ordinaria, 25 de agosto de 2022, Resolución 58/2022 del Ministerio de Comunicaciones, Reglamento para la Seguridad y Protección de los Datos Personales en Soporte Electrónico: https://www.cibercuba.com/s/gacetaoficial/resolucion-58-de-2022-de-ministerio-de-comunicaciones
- Gaceta Oficial de la República de Cuba, No. 45 Ordinaria, 4 de julio de 2019, Decreto 360/2019 «Sobre la Seguridad de las Tecnologías de la Información y la Comunicación y la Defensa del Ciberespacio Nacional»: https://www.oncubanews.com/wp-content/uploads/2019/07/goc-2019-o45.pdf
- Gaceta Oficial de la República de Cuba, No. 93 Ordinaria, 1 de septiembre de 2022, Ley 151/2022, Código Penal: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2022-861-o93/
- Gaceta Oficial de la República de Cuba, No. 21 Ordinaria, 28 de febrero de 2023, Ley 158/2022 «De la Contraloría General de la República de Cuba y del Sistema de Control Superior de los Fondos Públicos y de la Gestión Administrativa»: https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2023-181-o21/
- Gaceta Oficial de la República de Cuba, No. 90 Ordinaria, 27 de septiembre de 2023, Decreto Presidencial 674/2023, Reglamento de la Ley 158: https://api-gaceta.eltoque.com/files/goc-2023-o90.pdf

### 15.26. Matriz funcional de configuración general, parámetros del sistema y administración funcional

#### 15.26.1. Objetivo y alcance

Definir un modelo de configuración que permita adaptar ContaMovil ++ a las características organizativas, contables, operativas y documentales de cada entidad, sin fragmentar el producto en variantes incompatibles ni alterar la integridad de los registros históricos.

La configuración no será un conjunto indiscriminado de opciones. Cada parámetro tendrá un alcance, tipo, responsable, valor predeterminado, reglas de validación, fecha de vigencia y, cuando corresponda, historial de cambios.

Esta matriz estudia la administración funcional del sistema. No sustituye las decisiones de arquitectura, el catálogo de nomencladores, las reglas contables específicas, el control de acceso ni las matrices de cada módulo.

#### 15.26.2. Principios generales

1. Configurar no equivale a programar: las diferencias legítimas entre entidades se resolverán mediante parámetros y perfiles, no mediante bifurcaciones del código.
2. Los valores predeterminados facilitarán la puesta en marcha, pero no se presentarán como obligaciones normativas universales.
3. Ningún parámetro podrá invalidar una operación ya registrada ni reescribir silenciosamente documentos, asientos o saldos históricos.
4. Los cambios que afecten operaciones económicas tendrán responsable, justificación, fecha de aplicación y evidencia.
5. La configuración se validará antes de aplicarse y deberá advertir incompatibilidades, dependencias y efectos.
6. Los parámetros estarán sujetos a permisos; la posibilidad de visualizar una opción no implica facultad para modificarla.
7. El sistema conservará un núcleo común y admitirá perfiles jurisdiccionales y sectoriales versionados.
8. La configuración esencial deberá funcionar localmente y sin conexión a Internet.

#### 15.26.3. Niveles de configuración y separación de responsabilidades

Se distinguen cinco niveles, sin confundirlos:

- **Configuración global del producto:** idioma disponible, funciones instaladas, políticas técnicas, opciones generales de seguridad, compatibilidad y mantenimiento. No contiene decisiones contables particulares de una entidad.
- **Perfil de entidad:** identificación, forma organizativa, jurisdicción, actividad, marco contable aplicable, moneda de registro y presentación cuando proceda, ejercicio económico y políticas aprobadas.
- **Configuración de unidades organizativas:** estructura empresa–UEB–establecimiento, almacenes, cajas, bancos, centros de costo, áreas de responsabilidad y facultades delegadas.
- **Preferencias del usuario:** idioma de interfaz, tema, accesibilidad, formatos de visualización, filtros, orden y otras preferencias personales que no cambian el significado económico de los datos.
- **Catálogos y reglas normativas versionadas:** planes de cuentas, reglas de contabilización, impuestos, tasas, métodos de valoración, modelos e instrucciones con jurisdicción, alcance y vigencia.

Una preferencia personal no podrá cambiar la moneda de registro, el método contable, la numeración oficial ni una regla que afecte a toda la entidad.

#### 15.26.4. Alta y ficha de la entidad

La ficha de entidad deberá permitir registrar, según corresponda:

- Denominación legal y nombre comercial.
- Identificadores registrales, fiscales y administrativos aplicables.
- Forma jurídica y perfil económico.
- Jurisdicción, territorio, sector y actividad.
- Domicilio y datos de contacto.
- Fecha de constitución, inicio de operaciones, suspensión o extinción.
- Entidad matriz, grupo, propietario o relación institucional, cuando exista.
- Representantes y responsables funcionales.
- Marco contable y normativo adoptado, con su versión y fecha de vigencia.
- Estado de configuración y datos obligatorios pendientes.

Los campos serán condicionales al tipo de entidad. No se exigirá a una UEB un identificador de persona jurídica independiente cuando actúe como unidad interna de una empresa.

El alta deberá distinguir la entidad jurídica de sus unidades organizativas y permitir incorporar documentos de respaldo, sin convertir la ficha en un repositorio de datos personales innecesarios.

#### 15.26.5. Estructura organizativa y unidades operativas

La estructura deberá modelar, según el perfil aplicable:

- Grupo empresarial u organización superior.
- Empresa o entidad con personalidad jurídica.
- Filiales y sociedades cuando correspondan.
- UEB y otras unidades internas.
- Sucursales, establecimientos, talleres, granjas, fábricas y agencias.
- Áreas de responsabilidad, departamentos y centros de costo.
- Almacenes, puntos de venta, cajas y cuentas bancarias.

Cada unidad tendrá identificador estable, denominación, tipo, unidad superior, estado, fechas de vigencia y facultades asignadas. La estructura permitirá informes por unidad y consolidación por niveles, pero no confundirá una unidad interna con una entidad jurídica.

Los traslados, fusiones, divisiones, cambios de denominación y cierres organizativos deberán conservar la historia. No se reutilizarán identificadores de unidades extinguidas ni se trasladarán automáticamente sus saldos sin un proceso documentado.

#### 15.26.6. Perfil económico, sectorial y jurisdiccional

El perfil permitirá seleccionar el marco aplicable a la entidad: estatal, sociedad mercantil, MIPYME, cooperativa, trabajador por cuenta propia, entidad presupuestada u otro perfil reconocido por el ordenamiento vigente.

El perfil será un punto de partida para sugerir catálogos, modelos e informes, no una autorización para aplicar reglas indiscriminadamente. Una entidad podrá requerir particularidades sectoriales, actividades mixtas o más de un régimen operativo.

Para la primera etapa, la investigación y configuración de referencia priorizarán empresa estatal y UEB en Cuba. La arquitectura no excluirá otros actores económicos ni impedirá la incorporación futura de jurisdicciones distintas.

Cada perfil tendrá versión, fuente normativa, fecha de aprobación y vigencia. Las normas sustituidas se conservarán para interpretar operaciones de períodos anteriores.

#### 15.26.7. Ejercicio económico, períodos y calendario contable

La configuración deberá contemplar:

- Fecha de inicio y fin del ejercicio económico.
- Períodos contables mensuales y anuales, y períodos especiales cuando estén autorizados.
- Calendario de días laborables y no laborables para tareas operativas.
- Apertura, bloqueo, cierre y reapertura de períodos.
- Períodos de ajuste y operaciones de cierre.
- Fechas límite de registro y presentación de información.
- Reglas de comparación entre períodos y ejercicios.

No se asumirá que todas las entidades o jurisdicciones tienen idéntico ejercicio. Cambiar el calendario no moverá ni reescribirá operaciones ya contabilizadas.

Un período cerrado solo podrá reabrirse mediante facultad autorizada, motivo documentado, registro de la persona responsable y trazabilidad de los efectos. Los períodos bloqueados por auditoría, presentación o proceso legal deberán respetar esa restricción.

#### 15.26.8. Monedas, tasas de cambio y precisión monetaria

La configuración monetaria deberá distinguir expresamente:

- Moneda de registro contable.
- Moneda funcional, cuando la norma aplicable la defina.
- Moneda de presentación de estados financieros.
- Monedas de transacción, cobro, pago y tenencia.
- Moneda de cada caja, cuenta bancaria, documento y saldo auxiliar.

La posibilidad de operar con varias monedas no significa mantener varias contabilidades independientes ni autoriza a elegir libremente la moneda de registro. El sistema deberá conservar el importe original, la moneda, la tasa aplicada, su fuente, fecha y resultado convertido.

La tasa no se actualizará retroactivamente por cambiar una fuente o una configuración. Los ajustes y diferencias de cambio se procesarán conforme a la regla normativa vigente para el sujeto y la fecha de la operación.

Para Cuba, la NEC 17 y sus modificaciones requieren especial atención. La Resolución 373/2025 modifica la NEC 17 y su alcance está vinculado a determinados sujetos y segmentos cambiarios; no debe aplicarse automáticamente a todas las entidades. La Resolución 113/2023 tampoco debe tratarse como regla universal sin comprobar su alcance y modificaciones posteriores.

La precisión decimal será configurable por magnitud y contexto cuando corresponda: importes monetarios, cantidades físicas, precios, tasas, porcentajes y cálculos unitarios pueden necesitar precisiones distintas. El sistema conservará precisión suficiente durante los cálculos y aplicará redondeos explícitos en el punto exigido por la regla correspondiente. No impondrá dos decimales a todos los datos ni utilizará coma flotante binaria para importes contables.

#### 15.26.9. Idioma, formatos regionales y presentación

Se podrán configurar, por entidad o usuario según su naturaleza:

- Idioma de interfaz y de documentos.
- Formato de fecha.
- Separadores decimal y de miles.
- Presentación de moneda y símbolo.
- Zona horaria y formato horario.
- Unidades de medida y convenciones regionales.
- Formatos de impresión y exportación.

La presentación localizada no cambiará el valor almacenado ni la semántica de una fecha o cantidad. Las fechas se conservarán de forma inequívoca y se mostrarán conforme a la preferencia seleccionada.

El español será el idioma inicial para el contexto cubano. La estructura deberá permitir traducciones futuras sin duplicar reglas contables ni alterar identificadores de datos.

#### 15.26.10. Numeración, series y códigos documentales

La administración de series deberá contemplar facturas, recibos, comprobantes, notas, órdenes, expedientes y otros documentos según los módulos habilitados.

Cada serie tendrá tipo documental, entidad y unidad emisora, prefijo o estructura, secuencia, período de vigencia, estado y política de asignación. La configuración permitirá reinicios por ejercicio o período únicamente cuando la norma y el procedimiento aplicables lo admitan.

No se permitirán colisiones entre unidades, documentos o dispositivos. En operación offline, la asignación deberá evitar duplicados mediante rangos reservados, identificadores internos y mecanismos de conciliación. No se resolverán colisiones renumerando silenciosamente documentos emitidos.

Los cambios de prefijo, longitud o política afectarán a nuevas emisiones desde una fecha efectiva; no alterarán los documentos existentes.

#### 15.26.11. Parámetros de contabilización y políticas de operación

La entidad podrá seleccionar y mantener políticas autorizadas relacionadas con:

- Correspondencia entre operaciones y cuentas.
- Reglas de débito y crédito por tipo de hecho económico.
- Dimensiones auxiliares obligatorias.
- Tratamiento de impuestos, descuentos, recargos y retenciones.
- Métodos de valoración y determinación de costos.
- Depreciación, amortización y deterioro.
- Provisiones, estimaciones y ajustes.
- Reconocimiento de ingresos y gastos.
- Criterios de cierre y distribución.

Estas reglas no serán simples interruptores sin contexto. Tendrán alcance, versión, fecha de vigencia, condiciones, cuentas afectadas, responsable y pruebas de validación. Se deberá previsualizar el asiento o efecto esperado antes de activar una regla relevante.

Una modificación de política no recalculará automáticamente documentos y asientos históricos. Cuando una norma exija corrección o aplicación retrospectiva, se ejecutará un procedimiento específico, autorizado, trazable y con conservación del estado anterior.

#### 15.26.12. Catálogos, unidades de medida y parámetros maestros

La configuración deberá permitir seleccionar, importar, adaptar y mantener catálogos de:

- Cuentas contables y nomencladores auxiliares.
- Productos, servicios y categorías.
- Unidades de medida y conversiones.
- Clientes, proveedores y terceros.
- Impuestos, tasas, retenciones y conceptos.
- Bancos, cajas y medios de pago.
- Almacenes, ubicaciones y centros de costo.
- Tipos documentales, estados y motivos.
- Actividades, proyectos, campañas y objetos de costo.

Los catálogos normativos de referencia estarán separados de los datos maestros activos de cada entidad. Actualizar una plantilla no sustituirá silenciosamente los datos en uso.

Los códigos utilizados en documentos históricos se conservarán aunque el elemento se inactive. No se eliminarán elementos con movimientos asociados; se aplicarán estados de inactividad, sustituciones o equivalencias documentadas.

#### 15.26.13. Parámetros de inventario, producción y costos

Según el perfil y los módulos habilitados, se configurarán almacenes, métodos de valoración autorizados, políticas de lotes y series, unidades, conversiones, tolerancias, producción en proceso, centros de costo, partidas y bases de distribución.

La aplicación de métodos de costo será explícita y compatible con las normas vigentes. No se permitirá cambiar el método de valoración de un inventario con movimientos sin un proceso formal de transición, conciliación y autorización.

Las actividades agrícolas y pecuarias podrán requerir parámetros adicionales para campañas, parcelas, cultivos, labores, ciclos, lotes animales, unidades productivas, rendimientos y costos físicos. Estos parámetros serán sectoriales y no se impondrán a entidades que no los necesiten.

#### 15.26.14. Impuestos, tasas, retenciones y obligaciones

Los parámetros fiscales tendrán jurisdicción, sujeto, actividad, base, porcentaje o importe, vigencia, exenciones, condiciones y fuente normativa. Se distinguirán las reglas fiscales de las políticas comerciales y de los recargos internos.

Los cambios normativos deberán incorporarse con fecha de vigencia y pruebas. Una tasa nueva no recalculará documentos emitidos antes de su entrada en vigor, salvo que la disposición aplicable exija un ajuste específico.

No se ofrecerán tasas o tratamientos fiscales como valores universales para todos los perfiles. La entidad deberá poder consultar la norma de referencia y el historial de parámetros aplicados a cada operación.

#### 15.26.15. Plantillas, documentos e informes

Se administrarán plantillas para facturas, recibos, comprobantes, ofertas, órdenes, estados financieros, informes de gestión y otros documentos.

Las plantillas podrán incluir logotipo, denominación, datos identificativos, firmas, sellos, pie de página, campos y distribución visual. La personalización no podrá suprimir datos obligatorios ni alterar el contenido económico del documento.

Cada plantilla tendrá versión, idioma, formato, ámbito, fecha de vigencia y responsable. Los documentos emitidos conservarán la referencia a la plantilla utilizada o una representación inmutable suficiente para reproducirlos fielmente.

#### 15.26.16. Preferencias de interfaz, accesibilidad y experiencia de uso

Las preferencias visuales estarán separadas de los parámetros funcionales y contables. Podrán incluir tema claro, oscuro o dinámico, densidad de presentación, tamaño de texto, contraste, accesibilidad, orden de paneles y preferencias de navegación.

Material You será la base visual del producto. La configuración de apariencia no podrá ocultar controles críticos, reducir la legibilidad de importes ni cambiar el significado de estados, alertas o permisos.

Las preferencias individuales no modificarán la experiencia ni los datos de otros usuarios, salvo que exista una política organizativa expresamente definida.

#### 15.26.17. Seguridad y administración de parámetros

Cada grupo de parámetros tendrá permisos diferenciados de consulta, propuesta, aprobación y aplicación. La administración de configuración no concederá por sí misma facultades para contabilizar, aprobar pagos, modificar saldos o autorizar operaciones.

Los cambios de alto impacto podrán requerir doble aprobación o separación entre quien propone y quien aplica. La aplicación de parámetros sensibles registrará usuario, fecha, valor anterior, valor nuevo, motivo, aprobación y resultado.

La recuperación de configuración no deberá comprometer la clave de cifrado de la base de datos ni permitir que una copia de seguridad sustituya controles de acceso.

#### 15.26.18. Versionado, vigencia y cambios organizativos

Los parámetros relevantes tendrán historial versionado. Se distinguirán:

- Fecha en que se registra el cambio.
- Fecha desde la que el cambio produce efectos.
- Período o documentos a los que aplica.
- Responsable y autoridad aprobadora.
- Fuente normativa o decisión interna.
- Estado de revisión, aprobación, aplicación o anulación.

Las modificaciones organizativas, contables o fiscales deberán poder programarse para una fecha futura cuando proceda. El sistema no confundirá la fecha de aprobación con la fecha efectiva.

La consulta histórica deberá reconstruir qué configuración estaba vigente al registrar una operación. Los cambios posteriores no alterarán la interpretación histórica sin un proceso de rectificación explícito.

#### 15.26.19. Validación, previsualización y aplicación de cambios

Antes de aplicar un conjunto de parámetros, el sistema deberá:

1. Validar tipos, rangos, formatos y campos obligatorios.
2. Comprobar dependencias con módulos, documentos y operaciones abiertas.
3. Detectar duplicados, incompatibilidades y conflictos de vigencia.
4. Mostrar diferencias entre configuración actual y propuesta.
5. Estimar el alcance de los efectos.
6. Solicitar autorización según el riesgo.
7. Aplicar el conjunto de forma consistente o no aplicarlo.
8. Registrar resultado y permitir consultar la evidencia.

Las operaciones de configuración relacionadas deberán ser atómicas cuando una aplicación parcial pueda dejar a la entidad en un estado incoherente.

#### 15.26.20. Importación, exportación y portabilidad de configuración

Se permitirá exportar e importar configuraciones mediante formatos documentados y versionados, con selección de alcance. La exportación podrá incluir estructura organizativa, preferencias de entidad, catálogos y parámetros, pero excluirá por defecto credenciales, secretos y datos personales no necesarios.

La importación contará con validación, previsualización, mapeo de identificadores, detección de conflictos y resumen de cambios. No se asumirá que los identificadores internos de otra instalación son portables.

Se distinguirán los paquetes de configuración de las copias de seguridad completas y de las migraciones de datos contables. Importar un perfil no deberá sobrescribir movimientos, saldos, documentos o usuarios existentes.

#### 15.26.21. Configuración inicial y asistente de puesta en marcha

La primera ejecución podrá ofrecer un asistente guiado que permita:

- Crear o seleccionar la entidad.
- Definir perfil jurisdiccional y económico.
- Registrar estructura organizativa inicial.
- Seleccionar marco contable y nomencladores.
- Configurar ejercicio y períodos.
- Definir monedas y parámetros regionales.
- Establecer series documentales.
- Crear usuarios y asignar responsabilidades.
- Seleccionar módulos y catálogos necesarios.
- Revisar un resumen antes de activar la configuración.

El asistente podrá dejar pasos pendientes cuando no sean imprescindibles para comenzar una fase de trabajo. No deberá inventar datos legales, fiscales ni contables. Las decisiones sugeridas deberán identificarse como propuestas y requerir confirmación de una persona autorizada.

#### 15.26.22. Operación offline, dispositivos y rendimiento

La configuración esencial deberá almacenarse localmente, cifrada cuando corresponda y disponible sin Internet. El sistema no dependerá de un servicio remoto para consultar parámetros ya descargados y vigentes.

En escenarios futuros con varios dispositivos, las modificaciones concurrentes de parámetros críticos requerirán control de versiones, detección de conflictos y resolución autorizada. No se aplicará la regla de «última escritura gana» a parámetros contables, series documentales o permisos.

La implementación inicial priorizará Android y el dispositivo de referencia ARM32 con recursos limitados. La configuración deberá cargarse bajo demanda, evitar catálogos duplicados en memoria y no bloquear la navegación por operaciones pesadas.

#### 15.26.23. Copias de seguridad y restauración de configuración

La copia de seguridad identificará la versión de esquema, perfil, configuración y catálogos incluidos. La restauración validará compatibilidad, integridad y correspondencia de la entidad antes de reemplazar datos.

Se distinguirá restaurar toda la base de datos de recuperar solo parámetros. No se permitirá restaurar selectivamente una configuración antigua sobre movimientos recientes sin evaluar dependencias y presentar advertencias.

Los secretos, credenciales y claves de cifrado seguirán procedimientos separados y protegidos. Una copia de parámetros no equivaldrá a una copia íntegra de la base de datos.

#### 15.26.24. Integración transversal con módulos y núcleo común

La configuración será un servicio común consultado por los módulos mediante contratos explícitos. Los módulos no mantendrán copias independientes de parámetros críticos ni introducirán valores predeterminados contradictorios.

Los cambios en moneda, períodos, numeración, cuentas, unidades o políticas deberán notificarse a los componentes dependientes y comprobar sus invariantes. Los módulos podrán conservar preferencias específicas, pero las reglas compartidas tendrán una única fuente de verdad.

La activación de un módulo comprobará que existan los parámetros mínimos requeridos y mostrará qué falta sin crear datos ficticios.

#### 15.26.25. Clasificación preliminar por etapas

**Base inicial:**
- Ficha y perfil de entidad.
- Configuración de empresa y unidades organizativas básicas.
- Ejercicio y períodos contables.
- Moneda y precisión monetaria conforme al perfil.
- Idioma y formatos regionales básicos.
- Series documentales con prevención de duplicados.
- Parámetros esenciales de módulos y catálogos.
- Roles para administrar configuración.
- Historial de cambios y validación antes de aplicar.
- Exportación/importación inicial de configuración documentada.
- Copias de seguridad y restauración coherentes.

**Ampliaciones posteriores:**
- Perfiles sectoriales más detallados.
- Calendarios y períodos especiales.
- Reglas fiscales y contables con gestión avanzada de vigencias.
- Plantillas e informes configurables.
- Asistente de puesta en marcha ampliado.
- Parámetros agrícolas, pecuarios y productivos especializados.
- Gestión de configuración multi-entidad y delegación avanzada.
- Comparación y migración asistida entre perfiles.

**Capacidades futuras:**
- Administración coordinada de parámetros entre dispositivos.
- Paquetes de configuración jurisdiccionales mantenidos y firmados.
- Comparación de configuraciones entre entidades autorizadas.
- Herramientas avanzadas de simulación de impacto y migración.

Estas etapas son una propuesta de planificación, no una aprobación automática de alcance o calendario.

#### 15.26.26. Escenarios mínimos de aceptación funcional

1. Crear una entidad y distinguir su personalidad jurídica de sus unidades internas.
2. Configurar una empresa con varias UEB y consultar la estructura jerárquica.
3. Crear una unidad con facultades delegadas sin convertirla en entidad jurídica.
4. Desactivar una unidad conservando sus operaciones históricas.
5. Registrar un cambio de denominación con fecha de vigencia y trazabilidad.
6. Configurar un ejercicio económico y sus períodos.
7. Impedir contabilizar en un período bloqueado a un usuario sin autorización.
8. Reabrir un período únicamente mediante el flujo autorizado.
9. Configurar moneda de registro y monedas de transacción sin confundirlas.
10. Registrar una operación en moneda extranjera conservando importe original, tasa, fuente y conversión.
11. Consultar la tasa y regla aplicadas a una operación histórica aunque la tasa actual haya cambiado.
12. Aplicar precisión distinta a importes, cantidades y precios sin pérdida prematura de decimales.
13. Cambiar formato de fecha sin modificar el valor almacenado.
14. Cambiar idioma de interfaz sin traducir ni alterar códigos e identificadores.
15. Configurar series documentales distintas por tipo y unidad emisora.
16. Evitar colisiones de numeración entre dispositivos que operan offline.
17. Cambiar una serie sin renumerar documentos ya emitidos.
18. Programar una regla contable para una fecha futura.
19. Impedir que la nueva regla modifique asientos de períodos anteriores.
20. Importar un catálogo y mostrar previamente altas, modificaciones, conflictos y elementos protegidos.
21. Rechazar una configuración con cuentas o unidades referenciadas inexistentes.
22. Mantener inactivos los elementos maestros que ya tengan movimientos.
23. Configurar impuestos con alcance y vigencia diferenciados.
24. Evitar que una tasa fiscal nueva se aplique automáticamente a documentos anteriores.
25. Personalizar una plantilla sin eliminar campos obligatorios.
26. Conservar la versión de plantilla utilizada en documentos emitidos.
27. Permitir que un usuario cambie el tema sin alterar las preferencias de los demás.
28. Impedir que un administrador de apariencia modifique políticas contables sin permiso.
29. Exigir aprobación adicional para cambios de configuración de alto impacto.
30. Consultar el historial completo de un parámetro y reconstruir su vigencia.
31. Exportar configuración sin incluir secretos ni credenciales.
32. Importar configuración sin sobrescribir movimientos ni saldos de la entidad.
33. Detectar incompatibilidad de versión antes de restaurar una configuración.
34. Recuperar configuración desde una copia sin reemplazar inadvertidamente la base contable.
35. Activar un módulo y recibir una lista de parámetros obligatorios pendientes.
36. Operar sin Internet utilizando la última configuración local válida.
37. Detectar cambios concurrentes de parámetros críticos y solicitar resolución.
38. Aplicar un conjunto de parámetros relacionado de forma completa o cancelar toda la aplicación.
39. Registrar quién propuso, aprobó y aplicó cada cambio sensible.
40. Consultar qué perfil, política y versión normativa estaban vigentes al registrar una operación.

#### 15.26.27. Pendientes de validación normativa y funcional

- Verificar en fuentes oficiales el texto consolidado, vigencia y alcance de las normas contables sobre moneda extranjera, especialmente NEC 17, Resolución 113/2023 y modificación 1 aprobada por Resolución 373/2025.
- Precisar qué segmentos cambiarios y sujetos quedan comprendidos en cada regla, sin generalizarla a todas las entidades cubanas.
- Revisar las disposiciones posteriores sobre gestión, control y asignación de divisas y su relación con las operaciones interempresariales, mayoristas y minoristas.
- Contrastar las reglas de moneda, ejercicio y presentación con las NCIF vigentes y con los perfiles de empresa estatal, sociedades, MIPYMES, cooperativas y entidades presupuestadas.
- Verificar el desarrollo reglamentario del Decreto-Ley 120/2026 y sus efectos en estructura empresarial, facultades de UEB y configuración por entidad.
- Confirmar requisitos legales de numeración, conservación, emisión y rectificación de documentos por tipo de entidad y actividad.
- Determinar qué parámetros deben ser obligatorios, recomendados o meramente preferenciales para cada perfil.
- Definir el catálogo de unidades de medida, redondeos, tasas, impuestos y reglas sectoriales con fuentes y fechas efectivas.
- Validar el procedimiento de configuración inicial con entidades reales y datos no confidenciales.
- Medir el consumo de memoria, tiempo de carga y almacenamiento en el dispositivo Android de referencia.
- Delimitar qué funciones de administración avanzada pertenecen a la primera versión y cuáles deben esperar a la consolidación de los módulos dependientes.

#### 15.26.28. Criterio de cierre del estudio

La configuración se considerará suficientemente especificada cuando cada parámetro crítico tenga un propietario funcional, alcance, valor permitido, fuente o justificación, vigencia, validaciones, permisos, dependencias y tratamiento histórico definidos. Ninguna opción se incorporará únicamente porque sea técnicamente posible: deberá existir una necesidad operativa demostrable y una regla clara sobre sus efectos.
