# Especificación funcional: abastecimiento, recepción y cuentas por pagar

**Estado:** diseño funcional preliminar; sujeto a procedimientos y validación contable de la entidad piloto.  
**Alcance:** flujo integrado de autorización de abastecimiento, recepción, factura de proveedor, obligación, pago y devolución. No presupone un módulo independiente de Compras en la primera versión.

## 1. Objetivo y principios

Definir un flujo que permita controlar bienes y servicios adquiridos, sus documentos, recepción, obligaciones y liquidaciones, sin duplicar registros ni reconocer gastos/inventarios dos veces.

Principios:
- La autorización de adquirir, la recepción física, la factura, la obligación y el pago son hechos distintos.
- La recepción física pertenece al control de inventario/servicio recibido; la factura y obligación al proceso de cuentas por pagar; el movimiento de fondos a Tesorería; el asiento al núcleo contable.
- Una orden o autorización de abastecimiento no equivale a recepción ni a gasto reconocido.
- El sistema debe admitir factura antes, durante o después de la recepción, según procedimiento autorizado, sin forzar estados ficticios.
- Los efectos contables se generan mediante contratos y reglas versionadas; no se fijan cuentas ni asientos universales.

## 2. Propiedad de registros

| Registro | Dominio propietario |
|---|---|
| Proveedor y condiciones | Datos maestros/Proveedores |
| Solicitud y autorización de abastecimiento | Flujo de abastecimiento/Administración |
| Orden o contrato | Flujo de abastecimiento |
| Recepción, cantidades, lote y ubicación | Inventario/Recepción |
| Servicio recibido y conformidad | Dominio solicitante/Recepción de servicios |
| Factura, vencimientos y obligación | Cuentas por Pagar |
| Orden de pago y ejecución | Tesorería |
| Comprobante y asiento oficial | Contabilidad General |
| Evidencias y aprobaciones | Servicio común de control y dominio propietario |

El producto podrá agrupar estos procesos en una interfaz sencilla, pero la propiedad lógica y los estados seguirán separados.

## 3. Solicitud y autorización de abastecimiento

Una solicitud deberá identificar solicitante, unidad, necesidad, bienes/servicios, cantidades estimadas, destino, justificación, fecha requerida, presupuesto/financiamiento si el perfil lo exige y evidencia.

Estados candidatos: borrador, presentada, en revisión, observada, aprobada, rechazada, parcialmente atendida, atendida, cancelada.

La aprobación podrá exigir niveles, límites y doble control según política. No se habilitará una orden si la solicitud fue rechazada, cancelada o excede facultades del aprobador.

La solicitud y orden no generan por sí solas un movimiento de inventario ni un asiento. Cualquier compromiso presupuestario o registro de orden deberá definirse en un perfil específico y no se confundirá con el reconocimiento de la obligación por bienes/servicios recibidos.

## 4. Orden, contrato y seguimiento

La orden/contrato conservará referencia a la solicitud aprobada y especificará proveedor, artículos/servicios, cantidades, precios, moneda, condiciones, impuestos/recargos cuando proceda, fechas, lugar de entrega, condiciones de aceptación y documentos asociados.

Estados candidatos: borrador, aprobada, emitida, parcialmente recibida, recibida, cerrada, cancelada.

Se permitirán entregas parciales y múltiples facturas asociadas a una misma orden, y una factura que cubra varias recepciones cuando los documentos lo acrediten. La relación será explícita mediante líneas y cantidades, no por coincidencia de importe.

Cambios posteriores a la aprobación generarán versión y nueva autorización cuando afecten precio, cantidad, proveedor, moneda, fecha o condiciones esenciales.

## 5. Recepción de bienes

### 5.1 Confirmación física

La recepción deberá registrar:
- Orden/contrato y proveedor relacionados.
- Documento de entrega del proveedor.
- Fecha/hora, almacén y responsable.
- Artículo, unidad de medida, cantidad recibida, aceptada, rechazada y pendiente.
- Lote/serie/caducidad cuando aplique.
- Estado: aceptado, en cuarentena, dañado, rechazado o pendiente de inspección.
- Diferencias, motivo, evidencia y autorización.
- Referencia a factura si ya existe.

La existencia disponible solo aumentará por cantidad aceptada y confirmada. Lo recibido en cuarentena o rechazado no se mezclará con existencias disponibles. La cantidad recibida no podrá superar la orden abierta salvo autorización de exceso.

### 5.2 Recepción de servicios

Para servicios, el dominio solicitante confirmará conformidad, período, entregable, cantidad/unidad de servicio, responsable y evidencia. No se utilizará el flujo de almacén para simular una recepción física.

### 5.3 Diferencias

Se distinguirán faltantes, sobrantes, daños, sustituciones, errores de unidad, precio y calidad. Cada diferencia tendrá estado, responsable, evidencia y resolución. La recepción no se corregirá editando el registro confirmado: se generará una incidencia o evento compensatorio.

## 6. Factura del proveedor y cuentas por pagar

La factura conservará proveedor, identificador fiscal/documental, fecha de emisión/recepción, vencimiento, líneas, impuestos, moneda, totales, orden/recepciones relacionadas, soporte y estado.

Estados candidatos: recibida, en validación, observada, aprobada, reconocida, parcialmente pagada, pagada, vencida, disputada, anulada antes de reconocer y compensada.

Validaciones:
- Detección de duplicados por proveedor, serie, número, fecha e importe, sin depender de un único campo.
- Coincidencia de proveedor y moneda.
- Comparación de cantidades/precios con orden y recepción, aplicando tolerancias autorizadas.
- Identificación de factura sin recepción, recepción sin factura o factura anticipada.
- Impuestos y tasas por perfil, sujeto, fecha y tipo de operación.
- Aprobación y soporte documental.
- Período y condición de reconocimiento.

Una factura recibida no se contabiliza automáticamente si está disputada, duplicada o carece de las condiciones exigidas. La factura sin recepción no se rechazará automáticamente si el procedimiento permite anticipos, servicios, facturación anticipada u otros casos; se clasificará y controlará según su naturaleza.

## 7. Reconocimiento contable

La regla determinará el hecho económico reconocido y su fecha. Entre escenarios que deberán especificarse:

- Bienes recibidos y aceptados, factura recibida.
- Bienes recibidos y aceptados, factura pendiente.
- Factura recibida antes de la mercancía.
- Recepción parcial con factura total.
- Recepción parcial con factura parcial.
- Servicio recibido y conformado.
- Factura con diferencias en precio, cantidad o impuestos.
- Anticipo a proveedor antes de recibir bienes/servicios.
- Devolución física antes o después de factura.
- Nota de crédito del proveedor.
- Obligación en moneda distinta a la moneda de registro.

No se usará una cuenta transitoria genérica para todos los casos sin validar su uso, conciliación y vigencia. Cada saldo transitorio deberá tener responsable, origen, antigüedad, condición de liquidación y control de diferencias.

## 8. Pago y liquidación

El pago deberá distinguir:
- Preparación de propuesta/orden de pago.
- Aprobación del pago.
- Envío/ejecución por caja o banco.
- Confirmación del movimiento financiero.
- Aplicación a una o varias obligaciones.
- Comisión, diferencia o importe no aplicado.

Estados candidatos: borrador, pendiente de aprobación, aprobado, enviado, confirmado, parcialmente aplicado, aplicado, rechazado, cancelado antes de ejecutar y revertido/compensado.

La obligación se reduce solo por importes efectivamente confirmados y aplicados. Un pago enviado pero no confirmado no se tratará como liquidación definitiva. Un pago confirmado cuya aplicación falle se conservará como fondo no aplicado identificable y se permitirá reintentar la aplicación con la misma referencia.

## 9. Devoluciones a proveedor y notas de crédito

La devolución deberá referenciar recepción, orden y factura originales, indicar cantidad, artículo, estado, motivo, autorización, salida física, transportación y evidencia de aceptación del proveedor cuando exista.

Se diferenciarán:
- Devolución autorizada pero no despachada.
- Mercancía despachada y pendiente de aceptación.
- Devolución aceptada por proveedor.
- Nota de crédito recibida.
- Reembolso o compensación confirmada.
- Mercancía dañada que se retira por otro procedimiento.

La salida física y el crédito financiero no son simultáneos necesariamente. No se reducirá la obligación solo por haber preparado una devolución. La nota de crédito y su aplicación se registran como hechos separados con referencia al documento original.

## 10. Contratos de eventos

Eventos conceptuales:
- SupplyRequestApproved.
- SupplyOrderApproved / SupplyOrderChanged.
- GoodsReceiptConfirmed / GoodsReceiptPartiallyConfirmed.
- ServiceReceiptAccepted.
- SupplierInvoiceReceived / SupplierInvoiceApproved.
- SupplierPayableRecognized.
- SupplierPaymentApproved / SupplierPaymentConfirmed.
- SupplierPaymentApplied.
- SupplierReturnAuthorized / SupplierReturnDispatched / SupplierReturnAccepted.
- SupplierCreditNoteReceived / SupplierCreditNoteApplied.

Cada evento llevará identificador único, organización, unidad, versión, fecha efectiva, actor, documento fuente, referencias y clave idempotente. El servicio contable recibirá los datos necesarios y decidirá la regla; el dominio operativo no enviará asientos arbitrarios.

## 11. Controles y conciliaciones

Conciliaciones mínimas:
1. Solicitudes aprobadas frente a órdenes emitidas.
2. Órdenes frente a recepciones y cantidades pendientes.
3. Recepciones aceptadas frente a existencias y valoración.
4. Recepciones sin factura frente a saldos transitorios y antigüedad.
5. Facturas frente a recepciones, contratos y tolerancias.
6. Facturas reconocidas frente a auxiliares de proveedores y cuentas de control.
7. Pagos confirmados frente a movimientos bancarios/caja.
8. Pagos aplicados frente a obligaciones abiertas.
9. Devoluciones frente a salidas físicas, aceptación del proveedor y notas de crédito.
10. Notas de crédito frente a obligaciones y reembolsos.
11. Asientos frente a documentos y eventos fuente.

La conciliación distinguirá diferencias temporales, diferencias justificadas y errores. No permitirá cerrar una obligación con saldo oculto ni ajustar directamente la cuenta de control para hacerla coincidir.

## 12. Idempotencia, concurrencia y desconexión

- Un mismo documento de proveedor no se reconoce dos veces.
- Una recepción confirmada no aumenta existencias por reintento.
- Una factura no consume dos veces la cantidad recibida.
- Dos usuarios no pueden aprobar o aplicar pagos incompatibles con el mismo saldo.
- El servidor valida disponibilidad, versiones y permisos al confirmar.
- Los clientes reintentan con la misma clave idempotente.
- La desconexión no convierte una recepción o pago en confirmado.
- Las operaciones que requieren existencia, saldo o autorización del servidor no se confirman offline.
- Los estados del documento fuente y del asiento se mantienen separados.

## 13. Criterios de aceptación

1. Una solicitud aprobada no se confunde con una compra recibida.
2. Una orden no aumenta inventario ni crea por sí sola obligación reconocida.
3. Recepciones parciales mantienen cantidades pendientes.
4. Recepción dañada/cuarentena no incrementa existencias disponibles.
5. Una factura duplicada se bloquea antes de reconocer obligación.
6. Una factura sin recepción queda en estado y flujo permitido, no se pierde ni se reconoce automáticamente.
7. Una recepción sin factura conserva control y antigüedad.
8. La factura parcial se concilia con las cantidades recibidas.
9. Un pago no liquida obligación hasta confirmación y aplicación.
10. Pago confirmado no se duplica si falla la aplicación.
11. Devolución autorizada sin salida física no altera existencias.
12. Devolución despachada no reduce automáticamente obligación sin el documento/condición aplicable.
13. Nota de crédito no se aplica más de una vez.
14. Un cambio en orden o factura aprobada exige nueva versión/autorización.
15. El mayor y los auxiliares concilian o muestran diferencias trazables.
16. Reintentos, conflictos y restauración no duplican efectos.
17. Cada asiento puede rastrearse a solicitud, orden, recepción, factura, pago y regla que lo originó.
18. El cierre detecta recepciones, facturas, pagos y devoluciones pendientes.

## 14. Decisiones pendientes del piloto

- Si la primera versión usa solicitud/orden o solo autorización simplificada.
- Procedimientos de compra/abastecimiento y niveles de aprobación.
- Documentos válidos para recepción y conformidad de servicios.
- Tolerancias de cantidad, precio, calidad y recepción parcial.
- Tratamiento de factura anticipada y recepción sin factura.
- Uso y cuentas autorizadas para bienes recibidos sin facturar.
- Política de anticipos y pagos a proveedores.
- Impuestos, tasas, monedas, tasas de cambio y retenciones.
- Procedimiento de devolución, aceptación y nota de crédito.
- Reglas de valoración de inventario y costo.
- Numeración, conservación y requisitos de firma/evidencia.
- Roles, segregación y límites por monto.

## 15. Controles internos derivados del PCI No. 4

El flujo de abastecimiento, recepción y cuentas por pagar deberá soportar el PCI No. 4 (Resolución 268/2018) y el procedimiento interno de la entidad:

- Separar abastecimiento/compra, recepción física, autorización del pago y ejecución/firma del pago cuando existan condiciones.
- La recepción registrará lo realmente contado, medido o pesado; diferencias de cantidad, calidad o precio generarán reclamación y seguimiento.
- La obligación se respaldará con factura, recepción cuando corresponda, contrato/referencia y reclamación.
- Los submayores de proveedores y documentos se conciliarán mensualmente con las cuentas de control.
- Un documento pagado conservará número de cheque/transferencia y fecha para evitar doble pago.
- Devoluciones y reclamaciones se vincularán al proveedor y al documento origen.
- Anticipos y efectos por pagar conservarán análisis, vencimiento y liquidación.

La matriz transversal está en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). No se asumirá que el producto debe incorporar un módulo independiente de Compras para satisfacer estos controles.

### 15.1 Pruebas adicionales

1. Una misma persona no puede completar todos los pasos de compra, recepción, autorización y pago si la política exige separación.
2. Una factura no se paga sin recepción/soporte requerido.
3. Una factura pagada no puede volver a pagarse sin una operación compensatoria autorizada.
4. Los auxiliares de proveedores concilian con las cuentas de control.
5. Una diferencia de recepción conserva reclamación, responsable y resultado.
