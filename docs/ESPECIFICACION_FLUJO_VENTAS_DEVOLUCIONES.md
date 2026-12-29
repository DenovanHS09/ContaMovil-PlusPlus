# Especificación funcional: flujo de ventas y devoluciones

**Estado:** especificación funcional preliminar; reglas contables pendientes de perfil y validación profesional.  
**Dependencias:** Matriz de flujos contables, Diseño de Contabilidad General, dominios Ventas, Inventario, Cuentas por Cobrar y Tesorería.  
**Principio:** la venta comercial, la entrega física, el derecho de cobro, el cobro y el reconocimiento contable son hechos relacionados, pero no son el mismo registro.

## 1. Objetivo y límites

Definir los eventos, estados, validaciones, contratos y controles para ventas y devoluciones. La especificación permite que los dominios trabajen integrados sin duplicar documentos ni reconocer dos veces un mismo hecho.

No fija:
- El momento normativo definitivo de reconocimiento de ingresos.
- Las cuentas concretas de ingreso, impuesto, costo, inventario, anticipo o cuenta por cobrar.
- Tasas, recargos, descuentos, impuestos, métodos de valoración ni reglas de moneda.
- Si factura, entrega y cobro se producen simultáneamente en todos los escenarios.

Estos elementos se configuran según el sujeto, su actividad, la norma vigente y los procedimientos aprobados.

## 2. Propiedad de los datos

| Dato/registro | Dominio propietario |
|---|---|
| Cliente y sus condiciones comerciales | Datos maestros/Clientes |
| Oferta, pedido y factura | Ventas |
| Confirmación de entrega y salida física | Inventario/Despacho |
| Derecho de cobro y aplicaciones | Cuentas por Cobrar |
| Entrada efectiva de fondos | Caja/Bancos/Tesorería |
| Comprobante, asiento y apuntes oficiales | Contabilidad General |
| Evidencia, aprobaciones y auditoría | Servicio común de control, con referencias al dominio |

Un dominio puede consultar información de otro mediante contratos, pero no modificar directamente sus registros. Los identificadores de origen se conservan en todos los efectos posteriores.

## 3. Ciclo comercial y estados

### 3.1 Oferta y pedido

Estados candidatos de oferta: borrador, pendiente de aprobación, aprobada, enviada, aceptada, rechazada, vencida y convertida. La conversión a pedido/factura conserva la referencia de origen y evita volver a capturar productos, precios y condiciones sin necesidad.

La oferta no produce por sí sola reconocimiento de ingreso, salida de inventario ni derecho de cobro. Una reserva de existencias, si se habilita, será un estado de disponibilidad separado del movimiento físico y contable.

### 3.2 Factura

Estados candidatos: borrador, pendiente de revisión, aprobada, emitida, parcialmente satisfecha, satisfecha, vencida, anulada antes de efectos y cancelada mediante documento compensatorio.

La emisión de una factura no se equipara automáticamente a entrega, cobro ni reconocimiento contable. El perfil de la entidad determinará la condición de reconocimiento y la relación con la entrega.

La factura conservará:
- Organización, unidad y cliente.
- Número, tipo, fechas y período de referencia.
- Líneas, cantidades, unidades de medida y descripciones.
- Precio, descuento, recargo e impuesto por línea cuando aplique.
- Moneda original, moneda de registro y datos de conversión.
- Condiciones de pago, vencimientos y medios previstos.
- Referencias a oferta, pedido, entrega, contrato y documentos justificativos.
- Estado y responsables.

### 3.3 Entrega

Estados candidatos: pendiente, preparada, parcialmente entregada, entregada, rechazada, devuelta y cerrada.

La entrega genera movimiento físico de inventario solo cuando la salida queda confirmada según el procedimiento. Debe identificar almacén, artículos, cantidades, lote/serie si aplica, responsable, receptor, fecha y documento de soporte.

Una factura puede tener varias entregas y una entrega puede relacionarse con más de una factura si el procedimiento lo permite. La relación será explícita y no se inferirá solo por coincidencia de producto o fecha.

### 3.4 Cuenta por cobrar

El auxiliar de Cuentas por Cobrar registra derechos, vencimientos, aplicaciones, anticipos, créditos no aplicados y diferencias. Su saldo se concilia con la cuenta o cuentas de control del mayor.

La factura puede crear una obligación de pago del cliente según la regla de reconocimiento; los cobros posteriores liquidan total o parcialmente el saldo. No se vuelve a reconocer el ingreso por el simple hecho de recibir el dinero.

### 3.5 Cobro

El cobro requiere evidencia del movimiento de fondos o de la recepción efectiva del medio autorizado. Un recibo preparado, una orden de cobro o una captura pendiente no equivalen a dinero confirmado.

Estados candidatos: borrador, pendiente de confirmación, confirmado, parcialmente aplicado, aplicado, no aplicado, rechazado, anulado antes de confirmar y revertido/compensado.

Un cobro podrá:
- Aplicarse a una o varias facturas del mismo cliente según reglas.
- Quedar parcialmente aplicado.
- Mantenerse como anticipo o crédito no aplicado.
- Generar diferencia pendiente de investigar.
- Revertirse mediante un nuevo evento financiero trazable, no borrando el cobro confirmado.

## 4. Eventos y contratos

Cada evento tendrá un identificador único, organización, dominio emisor, versión del contrato, fecha/hora, actor, documento origen y clave idempotente.

Eventos conceptuales:

- SalesInvoiceIssued: factura emitida.
- SalesInvoiceCorrected: factura rectificada por documento autorizado.
- DeliveryConfirmed: entrega física confirmada.
- DeliveryPartiallyConfirmed: entrega parcial confirmada.
- CustomerReceivableRecognized: derecho de cobro reconocido por la regla del perfil.
- CustomerPaymentConfirmed: fondos recibidos y confirmados.
- CustomerPaymentApplied: cobro aplicado a documentos.
- CustomerAdvanceRecorded: anticipo recibido sin factura aplicada.
- SalesReturnAuthorized: devolución comercial autorizada.
- ReturnedGoodsReceived: mercancía devuelta físicamente y aceptada.
- CustomerRefundConfirmed: reembolso financiero confirmado.
- CreditNoteIssued: nota de crédito emitida.

El evento de origen no contendrá instrucciones arbitrarias de débito/crédito. Contabilidad General resolverá la regla versionada aplicable y validará la solicitud.

## 5. Matriz de efectos y puntos de confirmación

| Hecho | Confirmación requerida | Efecto operativo | Posible efecto contable |
|---|---|---|---|
| Oferta aprobada | Aprobación comercial | Oferta disponible para conversión | Normalmente no contabiliza; verificar excepciones del perfil |
| Factura emitida | Emisión autorizada | Documento comercial definitivo | Puede generar reconocimiento según norma y condición aplicable |
| Entrega confirmada | Evidencia de salida/recepción | Reduce existencia y registra entrega | Puede generar costo de venta u otro efecto según política |
| Derecho de cobro reconocido | Condición de reconocimiento cumplida | Actualiza auxiliar del cliente | Registra derecho y contrapartida definida por regla |
| Cobro confirmado | Evidencia de fondos | Aumenta fondos disponibles | Registra entrada financiera y liquida o crea anticipo |
| Cobro aplicado | Distribución aprobada | Reduce saldo abierto de factura | Aplica contra auxiliar; no duplica ingreso |
| Devolución autorizada | Aprobación comercial | Autoriza retorno o compensación | No revierte nada hasta que se cumplan condiciones contables |
| Mercancía devuelta aceptada | Recepción y evaluación física | Reingresa, queda en cuarentena o se clasifica dañada | Efecto de inventario/costo según condición y valoración |
| Nota de crédito emitida | Documento válido | Reduce saldo comercial conforme al documento | Ajusta ingreso/impuesto/derecho según regla aplicable |
| Reembolso confirmado | Salida financiera real | Liquida crédito a favor del cliente | Reduce fondos y cancela obligación de reembolso |

No se exigirá que una devolución comercial, la entrada física de mercancía, la nota de crédito y el reembolso ocurran al mismo tiempo. Cada uno tiene estado propio y referencias recíprocas.

## 6. Devoluciones y correcciones

La devolución se modelará como un expediente que vincula factura original, líneas, cantidades, motivo, autorización, recepción física, evaluación de estado, nota de crédito y reembolso si procede.

Se distinguirán:

- Mercancía revendible aceptada y reingresada.
- Mercancía dañada o no revendible.
- Devolución autorizada pero no recibida.
- Devolución parcial por cantidad o línea.
- Nota de crédito sin retorno físico, cuando esté autorizada.
- Reembolso sin devolución, cuando el procedimiento lo permita.
- Corrección documental sin movimiento físico.
- Anulación previa a emisión frente a compensación posterior.

Las cantidades devueltas no podrán superar la cantidad facturada/entregada que siga siendo reversible, descontando devoluciones anteriores. La mercancía no se incorporará a existencias disponibles hasta que Inventario confirme recepción y clasificación. La nota de crédito no duplicará la corrección del ingreso y el cobro no se reembolsará dos veces.

## 7. Reglas de consistencia e idempotencia

- La misma factura no podrá emitirse dos veces con la misma identidad y serie.
- Una entrega confirmada no podrá reducir existencias por segunda vez tras reintento.
- Un evento de reconocimiento contable no podrá producir dos efectos por el mismo evento/version.
- El cobro confirmado se conserva aunque su aplicación falle; se reintenta la aplicación, no la recepción del dinero.
- El cliente no muestra contabilizado hasta obtener confirmación del nodo autoritativo.
- La pérdida de conexión deja el comando en estado de resultado desconocido y consulta con la misma clave.
- La devolución conserva las cantidades disponibles y ya compensadas.
- El reverso de un asiento no revierte automáticamente la entrega, el cobro ni el reembolso.
- Un cambio en documento aprobado invalida aprobaciones afectadas y genera nueva versión.
- Las relaciones entre factura, entrega, cobro, nota de crédito, reembolso y asiento son consultables en ambos sentidos.

## 8. Seguridad y autorización

Se aplicarán permisos distintos para crear, aprobar, emitir, entregar, aplicar cobros, autorizar devoluciones, emitir notas de crédito, reembolsar y contabilizar manualmente. El permiso debe incluir el alcance de organización, unidad, cliente, almacén, caja/cuenta y período cuando corresponda.

Las operaciones sensibles requerirán doble control según umbrales y política de la entidad. Las excepciones deberán registrar motivo, responsable, autorización y evidencia. Un administrador técnico no adquiere automáticamente facultades contables o comerciales.

## 9. Conciliaciones

Conciliaciones mínimas:

1. Facturas emitidas frente a derechos de cobro reconocidos.
2. Derechos de cobro frente a saldos auxiliares y cuentas de control.
3. Cobros confirmados frente a movimientos de caja/banco.
4. Cobros aplicados frente a documentos y saldos abiertos.
5. Entregas confirmadas frente a movimientos de inventario.
6. Costo asociado a ventas frente a salidas valoradas de inventario.
7. Devoluciones autorizadas frente a mercancía físicamente recibida.
8. Notas de crédito frente a factura original y auxiliar del cliente.
9. Reembolsos frente a obligaciones a favor del cliente y salidas financieras.
10. Asientos contables frente a todos los documentos y eventos fuente.

Las diferencias se mostrarán por documento, tercero, artículo, almacén, moneda, período y antigüedad. No se corregirán editando saldos de control.

## 10. Criterios de aceptación

1. Una oferta aceptada no se confunde con una factura emitida.
2. Emitir factura no reduce existencias si no existe movimiento físico confirmado.
3. Confirmar entrega registra movimiento físico una sola vez.
4. Una venta a crédito deja saldo por cobrar según el perfil aplicable.
5. Un cobro parcial reduce el saldo solo por la cantidad aplicada.
6. Un cobro confirmado no se pierde si falla la aplicación a factura.
7. Un anticipo queda identificable sin forzarlo a factura inexistente.
8. Dos usuarios no pueden aplicar simultáneamente más importe del saldo disponible.
9. Una devolución parcial respeta las cantidades todavía reversibles.
10. La mercancía dañada no se reincorpora a inventario disponible.
11. La nota de crédito conserva relación con la factura y su tratamiento fiscal.
12. El reembolso solo se considera completado cuando el movimiento financiero está confirmado.
13. Reintentos de eventos y pérdida de conexión no duplican efectos.
14. Cada asiento permite navegar al documento, evento, regla y evidencia.
15. Revertir un asiento no modifica por sí solo inventario ni caja/banco.
16. Los cierres detectan facturas, entregas, cobros o devoluciones pendientes.
17. Las reglas históricas permanecen vinculadas a los asientos contabilizados.
18. La conciliación muestra diferencias reales y temporales sin ocultarlas.

Los resultados numéricos y cuentas esperadas se incorporarán solo cuando el especialista valide el perfil de la entidad piloto.

## 11. Decisiones pendientes

- Momento de reconocimiento de ingresos y condiciones de entrega.
- Facturación previa, simultánea o posterior a entrega.
- Tratamiento de impuestos, descuentos, recargos y retenciones.
- Método de valoración de inventario y costo de ventas.
- Política de anticipos, crédito, límites y vencimientos.
- Monedas, tasas y diferencias de cambio.
- Documentación legal de factura, nota de crédito y recibo.
- Procedimiento de devolución, cuarentena, deterioro y reembolso.
- Roles, umbrales y aprobaciones.
- Modelos y proformas de información que deben emitirse.

## 12. Controles internos derivados del PCI No. 4

El flujo de ventas y cuentas por cobrar deberá permitir la aplicación del PCI No. 4 (Resolución 268/2018) y del procedimiento propio de la entidad:

- Separar, cuando existan condiciones, custodia/entrega de mercancía, facturación, aprobación de la factura y registro contable.
- La numeración automática de facturas no podrá modificarse por usuarios ordinarios; las anulaciones y huecos conservarán motivo y auditoría.
- El submayor de clientes y documentos se actualizará oportunamente y conciliará mensualmente con las cuentas de control.
- El expediente de cobro conservará factura, conduce/entrega, contrato o referencia, cobros y gestiones de reclamación.
- Se facilitarán conciliaciones con clientes cuyas cuentas excedan los plazos contractuales.
- Los cobros y anticipos mantendrán su naturaleza y no se aplicarán a documentos inexistentes.

La matriz de controles completa está en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). La entidad definirá los controles compensatorios cuando la plantilla no permita una segregación completa.

### 12.1 Pruebas adicionales

1. Un usuario ordinario no puede alterar numeración de factura emitida.
2. El rol de facturación no puede aprobar o contabilizar su propia operación si se exige separación.
3. Un cobro conserva su recibo, documento y aplicación.
4. Los auxiliares de clientes concilian con la cuenta de control.
5. Las cuentas vencidas generan tarea/evidencia de conciliación o gestión de cobro.
