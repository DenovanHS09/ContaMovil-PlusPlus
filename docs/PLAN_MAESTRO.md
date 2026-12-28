# Plan maestro de ContaMovil ++

> Documento de planificación vivo. Recoge la visión, los acuerdos y las líneas de investigación del proyecto. No sustituye las especificaciones técnicas ni convierte automáticamente cada propuesta en una funcionalidad aprobada.

**Estado:** planificación en elaboración  
**Plataforma inicial:** Android  
**Documento:** versión 0.1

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
| CRM y seguimiento | Historial de clientes, actividades, tareas y recordatorios | Futuro |
| Control de costos y proyectos | Centros de costo, presupuestos y seguimiento por actividad | Futuro / pendiente de análisis |
| Gestión especializada | Flotas, servicios, inmuebles u otras áreas según utilidad real | Futuro |

La inclusión de Compras, POS u otros módulos en el mapa no significa que estén aprobados para la primera versión.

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

## 7. Requisitos de importes y cálculos

- **Definido:** no imponer dos decimales como escala global para todos los valores.
- **Definido:** utilizar aritmética decimal exacta para importes y cantidades; la base inicial contempla `BigDecimal` mediante `DecimalAmount`.
- **Definido:** admitir hasta cinco decimales donde la naturaleza del dato lo requiera, por ejemplo precios o cantidades.
- **Pendiente de análisis:** establecer escalas, precisión y reglas de redondeo por tipo de dato y operación: cantidades, precios, importes, tasas, impuestos, costos y totales.
- **Pendiente de análisis:** documentar el tratamiento de monedas, conversiones y diferencias por redondeo.

No se debe copiar sin adaptación el modelo de Everything que almacena todo el dinero en centavos enteros y presupone dos decimales.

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

El orden es orientativo; las etapas y su alcance deberán revisarse al terminar la investigación.

1. **Fundación Android:** estructura del proyecto, compilación reproducible, persistencia cifrada y diseño base.
2. **Análisis funcional:** mapa definitivo de módulos, datos maestros, procesos y reglas compartidas.
3. **Diseño del núcleo:** operaciones, contratos de dominio, integridad, auditoría y coordinación multi-módulo.
4. **Contabilidad General:** especificación y construcción del núcleo contable.
5. **Módulos operativos:** incorporar progresivamente las áreas priorizadas, comprobando cada flujo transversal.
6. **Consolidación:** pruebas de integridad, rendimiento, recuperación, backups y validación en dispositivos reales.
7. **Ampliaciones:** evaluar Windows y otros módulos cuando la base Android esté consolidada.

No se considera aprobado un calendario ni una lista cerrada de entregas por el solo hecho de que aparezcan en este documento.

## 12. Investigación pendiente

La auditoría funcional debe continuar, como mínimo, con:

- Compras y proveedores: completar el diseño integrado de órdenes, recepción, facturas, obligaciones, pagos, devoluciones y conciliación de diferencias.
- Activos fijos y mantenimiento: definir un ciclo completo de activos, depreciación, reparaciones, piezas, gastos y vínculo con contabilidad.
- Conciliación y control interno: profundizar en arqueos, conciliación bancaria, cierres, anulaciones, permisos, auditoría y recuperación.
- Revisión de relaciones entre módulos para detectar registros duplicados o efectos incompletos.
- Revisión de licencias y dependencias de cada componente que se considere reutilizar.

Después de esas rondas, se elaborará una matriz que relacione módulo, entidades compartidas, operaciones, efectos, documentos de origen, estados y controles.

## 13. Registro de decisiones

| Tema | Decisión o criterio vigente | Estado |
|---|---|---|
| Plataforma inicial | Android primero; Windows más adelante | Definido |
| Funcionamiento | Local, sin dependencia obligatoria de nube | Definido |
| Seguridad | Base de datos cifrada | Definido |
| Diseño | Material You / Material 3 | Definido |
| Iconografía | Tabler Icons | Definido |
| Arquitectura funcional | Sistema modular integrado | Definido |
| Contabilidad General | Núcleo contable principal | Definido |
| Navegación | Catálogo de módulos por diseñar; no fijar módulos en una barra inferior limitada | Definido como criterio |
| Datos maestros comunes | Identidad compartida entre módulos | Propuesto como diseño |
| Coordinación multi-módulo | Operaciones coherentes, trazables y protegidas contra duplicados | Definido como requisito |
| Precisión decimal | No imponer dos decimales globales; precisión según el dato | Definido |
| Compras | Evaluar como módulo, sin asumir su inclusión inicial | Pendiente de análisis |

## 14. Mantenimiento del documento

- Actualizar este plan cuando se tome una decisión relevante o concluya una ronda de investigación.
- Mantener separados los acuerdos, las propuestas y los asuntos pendientes.
- Al aprobar una funcionalidad para una versión, trasladar su definición detallada a una especificación propia cuando sea necesario.
- No utilizar este documento como sustituto de pruebas, decisiones técnicas documentadas o criterios de aceptación.
- Registrar los cambios importantes para que la evolución del proyecto pueda entenderse sin depender del historial del chat.
