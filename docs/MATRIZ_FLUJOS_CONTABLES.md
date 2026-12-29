# Matriz de flujos contables de la primera versión

> Documento complementario del Plan Maestro y del Diseño del núcleo de Contabilidad General. Descompone los flujos operativos prioritarios en hechos separados y contratos contables. No fija cuentas, tasas, tratamientos tributarios ni asientos oficiales sin validación del perfil de la entidad piloto.

**Estado:** diseño funcional; pendiente de validación contable y operativa.  
**Regla de lectura:** el dominio indicado como propietario registra el hecho operativo. Contabilidad General registra el reconocimiento contable que corresponda. Los dominios no se apropian de datos ajenos.

## 1. Matriz de propiedad y efectos

| Flujo | Hecho y propietario | Hechos relacionados, pero distintos | Solicitud contable | Conciliación obligatoria |
|---|---|---|---|---|
| Venta a crédito | Venta/factura: Ventas | Entrega/salida: Inventario; obligación: Cuentas por Cobrar | Reconocimiento de ingreso, impuestos y costo cuando proceda y según regla validada | Factura, entrega, salida, auxiliar de cliente y mayor |
| Venta al contado | Venta/factura: Ventas | Cobro: Caja/Bancos; salida: Inventario | Reconocimiento de venta y costo; tratamiento del cobro según el momento y documentos | Factura, recibo/movimiento financiero, salida y mayor |
| Venta parcialmente cobrada | Venta: Ventas; cobro: Caja/Bancos; saldo: Cuentas por Cobrar | Aplicación del cobro y obligación residual | Reconocer venta una sola vez; aplicar cobro a obligación sin duplicar ingreso | Importe facturado = cobros aplicados + saldo pendiente, considerando créditos válidos |
| Devolución de venta | Nota de crédito: Ventas | Recepción física: Inventario; reembolso/aplicación: Caja/Bancos/Cuentas por Cobrar | Reverso o ajuste de ingreso/impuestos y tratamiento del costo/mercancía según condición real | Nota de crédito, cantidades recibidas, saldo del cliente, reembolso y asientos |
| Abastecimiento y recepción | Orden/condición pactada: capacidad de abastecimiento si se aprueba; recepción física: Inventario | Factura: documento de proveedor; obligación: Cuentas por Pagar; pago: Caja/Bancos | Reconocimiento del inventario/gasto/activo y obligación según recepción, factura, diferencias y política aplicable | Orden, recepción, factura, auxiliar proveedor, inventario y mayor |
| Factura sin recepción o recepción sin factura | Documento de factura: dominio documental/obligación; recepción: Inventario | Diferencia temporal entre hechos | Aplicar cuentas transitorias solo si la política validada lo exige | Antigüedad de recepciones no facturadas y facturas pendientes de recepción |
| Pago a proveedor | Movimiento de pago: Caja/Bancos; aplicación: Cuentas por Pagar | Cancelación total/parcial de obligación | Reducir obligación y reflejar salida financiera; no reconocer de nuevo adquisición, costo o inventario | Movimiento financiero = aplicaciones + importe no aplicado justificado |
| Cobro de cliente | Movimiento de cobro: Caja/Bancos; aplicación: Cuentas por Cobrar | Cancelación total/parcial de obligación | Reducir saldo por cobrar; no reconocer de nuevo el ingreso | Movimiento financiero = aplicaciones + importe no aplicado justificado |
| Ajuste de inventario | Conteo/diferencia autorizada: Inventario | Causa, aprobación y asiento de ajuste | Reconocimiento de diferencia conforme a causa y regla validada | Conteo, acta, autorización, movimiento, valoración y asiento |
| Transferencia entre almacenes | Salida y entrada logística: Inventario | Traslado en tránsito si procede | No generar ingreso/gasto por simple traslado interno; contabilización según estructura y política | Cantidad/costo origen = destino + diferencia documentada |
| Movimiento entre cuentas financieras | Transferencia: Caja/Bancos | Débito y crédito bancarios pueden llegar en fechas distintas | Evitar duplicar ingreso/gasto; usar estado transitorio conciliable si corresponde | Orden, movimiento origen, movimiento destino y conciliación |
| Apertura de saldos | Carga inicial autorizada: Contabilidad General y auxiliares propietarios | Inventario físico, saldos de clientes/proveedores, bancos y documentos pendientes | Asiento de apertura con origen, fecha de corte y soporte aprobado | Balance de apertura, auxiliares, existencias, bancos y documentos de corte |
| Cierre de período | Cierre: Contabilidad General coordinado con dominios | Inventarios, bancos, cuentas por cobrar/pagar y operaciones pendientes | Asientos de ajuste/cierre según reglas vigentes y aprobadas | Conciliaciones, comprobación del mayor, incidencias y acta de cierre |

## 2. Reglas transversales por flujo

### 2.1 Ventas

- La factura comercial, entrega física, salida de inventario, obligación del cliente y cobro son hechos distintos, aunque puedan confirmarse coordinadamente.
- El reconocimiento de ingreso no se repetirá al cobrar.
- La salida de inventario se registra una sola vez por Inventario; el cálculo del costo y su asiento deben referenciar esa salida y el método de valoración vigente.
- La factura no se considerará entregada ni cobrada por el mero hecho de estar emitida.
- Una venta al contado puede tener cobro pendiente por conciliación o diferencia; el estado financiero no se inferirá únicamente del método de pago seleccionado.
- Descuentos, impuestos, anticipos, retenciones, cambios de precio y monedas requieren reglas específicas y vigentes.

### 2.2 Devoluciones

- La nota de crédito comercial no demuestra por sí sola que la mercancía regresó físicamente.
- La recepción de mercancía devuelta exige inspección/aceptación y movimiento de Inventario; los artículos dañados o no revendibles deben conservar su condición.
- El reembolso de dinero y la aplicación contra una obligación pendiente son alternativas distintas y deben quedar documentadas.
- La parte contable debe enlazar el documento original, la nota de crédito, la recepción física y el movimiento financiero cuando existan.
- El sistema bloqueará cantidades e importes superiores a los aún reversibles, salvo procedimiento excepcional aprobado.

### 2.3 Abastecimiento, recepción y cuentas por pagar

- Una orden de abastecimiento no crea automáticamente inventario ni obligación definitiva.
- La recepción aceptada crea el movimiento físico y conserva cantidades, lotes, calidad, fecha y responsable.
- La factura del proveedor constituye un documento separado; la obligación se reconocerá de acuerdo con la política contable aplicable al hecho, los documentos y las diferencias.
- Recepciones parciales, excedentes, faltantes, rechazos, facturas anticipadas y documentos tardíos se registran como estados diferenciados.
- El pago no vuelve a reconocer la compra ni la recepción.
- No se incorpora un módulo completo de Compras por documentar estos contratos.

### 2.4 Cobros y pagos

- El movimiento financiero pertenece a Caja/Bancos; la aplicación a facturas y obligaciones pertenece al auxiliar correspondiente.
- Un cobro/pago puede ser parcial, múltiple, no aplicado o aplicado a más de un documento cuando la política lo permita.
- La suma de aplicaciones no podrá superar el importe disponible del movimiento ni el saldo aplicable de cada obligación.
- Comisiones, retenciones, diferencias de cambio, anticipos, devoluciones y diferencias de caja deben clasificarse explícitamente; no se forzarán como aplicaciones ordinarias.
- Un movimiento conciliado no podrá editarse silenciosamente; su corrección conservará el rastro y las relaciones con el extracto.

### 2.5 Inventario

- Cada movimiento físico tendrá identificador, origen, destino cuando corresponda, artículo, unidad de medida, cantidad, fecha efectiva, responsable y documento justificativo.
- Las existencias no se modificarán mediante edición directa del saldo.
- Los ajustes requieren conteo, motivo, autorización y evidencia.
- El costo de inventario y el costo de venta utilizarán el método aprobado y su versión; el método no se cambiará retroactivamente.
- Las transferencias internas no generarán automáticamente ingresos ni gastos.
- Un inventario físico pendiente, una salida en tránsito o una recepción no aceptada deben permanecer identificables al cierre.

## 3. Estados y puntos de confirmación

El flujo de negocio y el flujo contable tendrán estados separados. Ejemplo general:

1. Preparado: documento operativo editable.
2. Validado: requisitos comerciales/físicos cumplidos, pero sin confirmación final de todos los efectos.
3. Pendiente de efectos: se han solicitado movimientos a otros dominios.
4. Confirmado operativamente: los efectos obligatorios están persistidos.
5. Pendiente de contabilización/revisión: existe hecho operativo, pero la regla contable requiere revisión o proceso diferido.
6. Contabilizado: el núcleo confirmó el asiento y su identificador.
7. Compensado/revertido: existe documento o asiento posterior que corrige total o parcialmente el hecho.
8. Rechazado/cancelado: no llegó a confirmarse; se conserva motivo e historial.

Los nombres definitivos se ajustarán a cada dominio. No se impondrá un único estado universal a documentos que representan hechos diferentes.

## 4. Fallos, reintentos y consistencia

| Situación | Comportamiento obligatorio |
|---|---|
| Cliente pierde conexión antes de enviar | Mantener borrador local; no anunciar confirmación |
| Servidor recibe solicitud y cliente pierde respuesta | Consultar/reintentar con misma clave idempotente |
| Documento origen cambia durante validación | Rechazar por versión incompatible y pedir revisión |
| Inventario se actualiza pero falta un efecto contable obligatorio | Mantener operación en estado recuperable; no mostrar éxito final |
| Contabilización confirmada y respuesta perdida | Recuperar asiento por la misma clave; nunca duplicarlo |
| Pago confirmado pero aplicación a obligación falla | Mantener importe no aplicado identificable y permitir reintento controlado |
| Devolución aprobada pero mercancía no recibida | No reincorporar existencias; mantener separado el efecto comercial |
| Cierre solicitado con operaciones pendientes | Mostrar bloqueos y diferencias; no cerrar como si estuviera completo |
| Restauración de respaldo | Reconciliar identificadores y estados; evitar repetir efectos externos |

La solución técnica podrá usar transacciones de base de datos, bandejas de entrada/salida durables y procesos de recuperación. La elección se hará en el diseño técnico, pero la semántica de negocio descrita aquí es obligatoria.

## 5. Matriz de controles y permisos

| Acción | Control mínimo |
|---|---|
| Crear/editar documento operativo | Permiso de creación/edición y alcance de organización/unidad |
| Confirmar entrega/recepción | Permiso del dominio físico, evidencia y responsable |
| Autorizar ajuste de inventario | Separación entre preparación y aprobación según política |
| Emitir nota de crédito/devolución | Permiso comercial y referencia al documento original |
| Aplicar cobro/pago | Permiso de auxiliar, validación de saldos y movimiento financiero confirmado |
| Contabilizar manualmente | Permiso contable, soporte, concepto y período abierto |
| Aprobar contabilización automática excepcional | Rol y delegación vigentes, con motivo |
| Reversar o ajustar asiento | Permiso especial, referencia al original y motivo |
| Reabrir período | Autorización especial, alcance, motivo y auditoría |
| Importar nomenclador | Permiso administrativo-contable, vista previa y aprobación de conflictos |
| Ejecutar cierre | Responsable de cierre y conciliaciones obligatorias |

La matriz concreta de roles no se congela en este documento. Se diseñará a partir de las funciones reales de la entidad y el principio de mínimo privilegio.

## 6. Casos de prueba de extremo a extremo

Los casos se ejecutarán con datos sintéticos hasta que una entidad piloto aporte ejemplos autorizados. Los importes, cuentas, impuestos y resultados contables esperados deberán ser suministrados y aprobados por especialista.

1. Venta a crédito con salida total de inventario.
2. Venta al contado con cobro confirmado y conciliación posterior.
3. Venta parcialmente cobrada con saldo pendiente y aplicación posterior.
4. Venta con varios medios de cobro y una diferencia no aplicada.
5. Devolución parcial con recepción aceptada de mercancía revendible.
6. Devolución de mercancía dañada y reembolso parcial.
7. Recepción de proveedor parcial, factura posterior y pago parcial.
8. Recepción con faltante y factura por cantidad distinta.
9. Factura anticipada a recepción y recepción posterior.
10. Cobro duplicado por reintento tras timeout.
11. Pago con comisión y conciliación bancaria posterior.
12. Transferencia entre almacenes con diferencia en tránsito.
13. Ajuste de inventario aprobado tras conteo físico.
14. Solicitud de cierre con facturas, cobros o movimientos pendientes.
15. Operación confirmada cuyo cliente pierde respuesta antes de recibir el asiento.
16. Restauración y reenvío de solicitudes ya procesadas.
17. Cambio de regla contable con documentos anteriores y posteriores a la vigencia.
18. Dos usuarios intentando aplicar simultáneamente el mismo saldo.

Cada prueba verificará documento fuente, estados, cantidades, saldos auxiliares, asientos, referencias, permisos, auditoría, idempotencia y recuperación.

## 7. Decisiones pendientes del piloto

- Procedimiento de facturación, entrega y cobro.
- Momento de reconocimiento de ingresos y costo.
- Política de valoración de inventarios y costo de ventas.
- Tratamiento de recepciones pendientes de factura y facturas sin recepción.
- Reglas de devoluciones, mercancía dañada y notas de crédito.
- Aplicación de anticipos, pagos/cobros parciales y diferencias.
- Cuentas transitorias autorizadas y su conciliación.
- Tipos de comprobantes, numeración, documentación y aprobaciones.
- Impuestos, retenciones, tasas y monedas que realmente utiliza el sujeto.
- Calendario, fechas efectivas, cierres y excepciones.
- Umbrales y roles para ajustes, diferencias y autorizaciones.
- Procedimientos de migración de saldos iniciales y documentos en tránsito.

No se detiene el diseño por estas decisiones: se mantienen explícitamente configurables o pendientes y se avanza con contratos neutrales. No se codificará una regla real hasta recibir su fuente y validación.


## 8. Apertura de saldos y migración inicial

La apertura constituye una operación de corte y reconocimiento inicial, no una suma manual de saldos sin procedencia. Debe realizarse una sola vez por organización, fecha de corte y versión de migración, con aprobación y posibilidad de auditoría.

### 8.1 Fuentes y componentes

La carga podrá incluir, según el alcance real de la entidad:

- Saldos por cuenta y subcuenta del balance de comprobación aprobado.
- Saldos auxiliares detallados de clientes y documentos por cobrar.
- Saldos auxiliares de proveedores y documentos por pagar.
- Existencias por producto, almacén, ubicación, lote, unidad y valoración.
- Saldos por caja y cuenta bancaria, con conciliaciones y partidas pendientes.
- Activos fijos, costo, depreciación acumulada, fecha de puesta en servicio y vida útil restante.
- Anticipos, cobros/pagos no aplicados, obligaciones y documentos en tránsito.
- Saldos patrimoniales, resultados acumulados y otros componentes de apertura aprobados.

No se cargarán módulos o componentes que no formen parte del alcance de implantación, pero toda cuenta de control que se abra deberá contar con un auxiliar o una justificación documentada de por qué no requiere desglose.

### 8.2 Proceso de apertura

1. Identificar la organización jurídica y el período de corte.
2. Obtener exportación de saldos y auxiliares del sistema de origen, con responsable y fecha.
3. Conservar copia íntegra e inalterada de los archivos recibidos.
4. Validar estructura, moneda, códigos, duplicados, jerarquías, fechas, documentos y consistencia de unidades.
5. Mapear cuentas y dimensiones de origen al nomenclador adoptado, sin perder códigos ni descripción original.
6. Cargar en un área de preparación no contabilizada y presentar vista previa de altas, diferencias, saldos sin correspondencia y documentos incompletos.
7. Conciliar total Debe/Haber y comparar cada cuenta de control con sus auxiliares.
8. Conciliar inventario físico/valorado, bancos, caja, clientes, proveedores y documentos pendientes según los módulos activados.
9. Resolver o aceptar formalmente diferencias, identificando responsables y evidencia.
10. Obtener aprobación de apertura por los responsables designados.
11. Generar un comprobante de apertura con referencias al lote de migración, archivos, mapeo y aprobaciones.
12. Contabilizar de forma atómica y bloquear una segunda ejecución de la misma apertura.
13. Emitir balance, auxiliares y acta de apertura para revisión y archivo.

### 8.3 Controles y prohibiciones

- No se permitirá que el usuario escriba un saldo inicial directamente en la ficha de una cuenta o tercero.
- No se considerará válida una apertura solo porque el total Debe coincida con el total Haber; también deben conciliarse auxiliares y documentos.
- No se ocultarán diferencias en una cuenta puente sin responsable, causa, antigüedad, plan de resolución y aprobación.
- No se inventarán documentos individuales para justificar un saldo agregado cuando el origen solo aporta un total; se registrará el nivel real de detalle y su limitación.
- La fecha de corte, el sistema origen, el método de conversión, el mapeo y los criterios de valoración quedarán documentados.
- Una corrección posterior a la apertura se realizará mediante ajuste o reverso autorizado, no modificando la importación ya contabilizada.

### 8.4 Criterios de aceptación

1. El lote de apertura conserva el archivo fuente y su huella de integridad.
2. Los códigos originales y su mapeo se pueden reconstruir.
3. El balance de apertura cuadra y las diferencias están explicadas.
4. Las cuentas de control concilian con los auxiliares cargados.
5. Las existencias coinciden con el inventario aprobado en cantidad y valoración.
6. Los saldos bancarios distinguen saldo contable y partidas conciliatorias.
7. Los documentos por cobrar/pagar conservan tercero, número, fecha, vencimiento, moneda y saldo.
8. La misma apertura no puede contabilizarse dos veces por reintento.
9. Un lote rechazado no deja saldos parciales contabilizados.
10. Una corrección posterior conserva el registro original y su relación con el ajuste.

## 9. Asientos manuales, comprobantes y autorizaciones

El asiento manual será una capacidad controlada del núcleo contable, destinada a operaciones que no provengan de un módulo operativo o a ajustes autorizados. No se utilizará como atajo para corregir datos de ventas, inventario, caja, bancos, clientes o proveedores.

### 9.1 Preparación y validación

El usuario autorizado prepara un comprobante con:

- Organización, unidad y período.
- Tipo/clave y número según la secuencia aprobada.
- Fecha del hecho, fecha documental y fecha de registro cuando sean diferentes.
- Concepto específico, explicación y motivo.
- Cuentas y subcuentas imputables.
- Importes Debe/Haber, moneda y tasa/base cuando proceda.
- Tercero, documento, centro de costo y dimensiones exigidas por cuenta.
- Documentos justificativos adjuntos o referencias a expediente.
- Usuario preparador y versión del borrador.

El sistema calcula los totales, muestra el descuadre si existe y valida cuentas, período, dimensiones, monedas, permisos y documentos. No permitirá contabilizar si el asiento no está equilibrado o si falta una dimensión obligatoria.

### 9.2 Revisión, aprobación y contabilización

La entidad definirá umbrales y separación de funciones. El preparador no podrá aprobar su propio comprobante cuando la política requiera independencia. El aprobador verá el detalle, soporte, justificación, reglas y efectos antes de aprobar.

Tras la aprobación, el servicio contable volverá a validar período, permisos, versión de cuentas y concurrencia. La numeración definitiva se asignará en el momento de contabilización para evitar reservas ambiguas. Si la normativa o procedimiento interno exige numeración previa, se conservarán las reservas, anulaciones y huecos con evidencia.

### 9.3 Corrección y auditoría

- Un borrador puede editarse antes de su aprobación, conservando historial de cambios según la política.
- Un comprobante aprobado pero no contabilizado puede volver a revisión mediante flujo autorizado.
- Un comprobante contabilizado no puede editarse ni eliminarse.
- Los errores posteriores se corrigen con reverso, ajuste o asiento sustituto enlazado.
- Los asientos recurrentes o plantillas solo proponen líneas; cada ejecución valida período, importes, cuentas, vigencia y autorización.
- La auditoría registra quién preparó, revisó, aprobó, contabilizó, revirtió o modificó reglas, con fechas, motivo y referencia.

### 9.4 Casos de prueba

1. Asiento equilibrado con todas las dimensiones obligatorias.
2. Asiento descuadrado y rechazo con detalle de diferencia.
3. Cuenta agrupadora o inactiva seleccionada.
4. Cuenta válida pero fuera de vigencia.
5. Período cerrado o en cierre provisional.
6. Preparador intenta aprobar su propio comprobante bajo segregación obligatoria.
7. Cambio de permisos después de preparar y antes de contabilizar.
8. Dos usuarios intentan obtener el siguiente número simultáneamente.
9. Pérdida de conexión después de confirmar y reintento idempotente.
10. Reverso de asiento contabilizado con motivo y referencia.
11. Intento de editar o eliminar asiento contabilizado.
12. Comprobante con adjunto faltante o evidencia no accesible.
