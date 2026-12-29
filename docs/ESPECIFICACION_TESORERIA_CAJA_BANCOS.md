# Especificación funcional: Tesorería, Caja, Bancos y conciliación

**Estado:** especificación funcional preliminar.  
**Dependencias:** Plan Maestro, Diseño de Contabilidad General, flujos de ventas/cobros y abastecimiento/pagos, inventario, cierre contable y arquitectura LAN.  
**Límite:** no define cuentas, tasas, comisiones bancarias, medios de pago autorizados ni asientos oficiales sin validación del perfil piloto.

## 1. Objetivo y principios

Definir la gestión integrada de fondos, cajas físicas, cuentas bancarias, movimientos financieros y conciliaciones. La solución deberá mantener una única realidad financiera trazable y evitar que cobros, pagos, depósitos o transferencias se contabilicen dos veces.

Principios:

- Caja física, cuenta bancaria, medio de pago y cuenta contable son conceptos distintos.
- Todo movimiento confirmado tiene identidad, origen, fecha efectiva, moneda, importe, responsable y evidencia.
- Los saldos se derivan de movimientos confirmados y apuntes contabilizados; no se editan directamente.
- Un cobro o pago se aplica a obligaciones en Cuentas por Cobrar/Pagar; Tesorería conserva el movimiento monetario.
- Una transferencia entre fondos propios no crea ingreso ni gasto.
- El efectivo contado y el saldo contable pueden diferir, pero la diferencia debe investigarse y registrarse explícitamente.
- Los extractos bancarios son evidencia externa; su importación no modifica automáticamente el mayor.
- Las operaciones compartidas se confirman por el servidor autoritativo y son idempotentes.

## 2. Propiedad de datos y entidades

| Entidad | Propietario | Responsabilidad |
|---|---|---|
| FinancialAccount | Tesorería | Cuenta bancaria, caja contable, fondo fijo u otra cuenta financiera |
| PhysicalCashbox | Tesorería | Ubicación/fondo físico, custodio y reglas de sesión |
| CashSession | Tesorería | Apertura, movimientos de sesión, arqueo y cierre |
| FinancialMovement | Tesorería | Entrada, salida, transferencia, depósito, retiro, comisión y ajuste |
| PaymentInstrument | Tesorería/configuración | Efectivo, transferencia, cheque, tarjeta u otro medio permitido |
| BankStatement | Tesorería | Extracto importado, cuenta, período, origen y hash |
| BankStatementLine | Tesorería | Línea individual del extracto |
| Reconciliation | Tesorería | Conciliación entre movimientos internos y extracto |
| Application | CxC/CxP | Aplicación del cobro/pago a documentos |
| AccountingPosting | Contabilidad General | Comprobante y asiento que corresponda |

Los módulos de Ventas y Cuentas por Cobrar no crearán una segunda copia del movimiento financiero. Mantendrán referencias al movimiento de Tesorería y sus aplicaciones. De igual modo, Pagos y Cuentas por Pagar compartirán el mismo patrón.

## 3. Cuentas financieras y medios de pago

Cada cuenta financiera tendrá:

- Identificador interno estable.
- Organización propietaria y ámbito de uso.
- Tipo: caja física, caja menor, cuenta bancaria, fondos en tránsito u otro tipo autorizado.
- Moneda y política de moneda.
- Banco/entidad, identificador enmascarado y datos de referencia cuando aplique.
- Cuenta contable asociada según plan y perfil vigente.
- Responsable/custodio y usuarios autorizados.
- Fecha de apertura/cierre y estado.
- Límites, restricciones y aprobaciones aplicables.

Los datos bancarios sensibles se limitarán por rol y se almacenarán con protección adecuada. No se mostrarán números completos en informes o notificaciones si no es necesario.

Un medio de pago describe el canal utilizado, no la cuenta receptora. Una tarjeta puede generar una liquidación neta y comisiones; una transferencia puede permanecer en tránsito hasta confirmación; un cheque puede tener estado emitido, entregado, cobrado o cancelado. Los estados se definirán por medio y procedimiento.

## 4. Movimientos financieros

Cada movimiento tendrá:

- Identificador y clave idempotente.
- Organización, cuenta financiera y moneda.
- Tipo y dirección.
- Importe decimal exacto.
- Fecha de operación, fecha efectiva/valor y fecha de registro.
- Tercero y documento origen cuando proceda.
- Medio de pago y referencia externa.
- Estado, responsable, autorizador y soporte.
- Vínculos con aplicaciones, transferencias, extractos y asiento contable.
- Motivo para movimientos manuales o ajustes.

Tipos iniciales:

- Cobro de cliente.
- Pago a proveedor.
- Entrada/salida de caja no asociada a factura.
- Depósito/retiro de efectivo.
- Transferencia entre cuentas propias.
- Comisión/interés bancario.
- Liquidación de tarjeta o plataforma.
- Reembolso.
- Diferencia de caja autorizada.
- Ajuste financiero autorizado.

No se permitirá editar directamente un movimiento confirmado. Los errores se corrigen con anulación previa cuando aún no ha producido efectos, o con movimiento compensatorio trazable.

## 5. Caja física: apertura, custodia y cierre

Cada caja física tendrá sesiones de trabajo con:

- Caja, organización, responsable y fecha/hora de apertura.
- Fondo inicial y moneda.
- Movimientos confirmados durante la sesión.
- Cobros y pagos por medio.
- Depósitos/entregas a tesorería y fondos en tránsito.
- Efectivo esperado calculado desde movimientos.
- Conteo real, diferencia, causa y evidencia.
- Responsable de arqueo, revisor y aprobación.
- Fecha/hora y estado de cierre.

El fondo inicial no es ingreso. El conteo real no modifica automáticamente el saldo esperado. Diferencias positivas/negativas requerirán investigación, motivo, autorización y registro separado conforme a política.

Una sesión cerrada conserva instantánea de sus movimientos y totales. No se reabre para modificar cifras históricas; cualquier corrección posterior se registra en una nueva operación vinculada.

## 6. Depósitos, retiros y transferencias

### 6.1 Depósito de efectivo

El depósito conecta una caja física con una cuenta bancaria:

1. Preparar depósito con caja origen, importe, moneda, fecha y soporte.
2. Autorizar y registrar salida de caja.
3. Mantener el importe como fondos en tránsito si aún no está confirmado por banco.
4. Importar o registrar el crédito bancario.
5. Conciliar la confirmación con el depósito original.
6. Cerrar la transferencia cuando ambos lados estén enlazados.

No se registra ingreso al depositar dinero que ya existía en caja.

### 6.2 Retiro bancario

La salida del banco y la recepción de efectivo se vinculan como una transferencia. Si las fechas difieren, se conserva el estado en tránsito hasta confirmar la recepción física.

### 6.3 Transferencias entre cuentas

Una transferencia tendrá un identificador común, cuenta origen, cuenta destino, importe, moneda, fechas y referencias externas. Se registran los dos movimientos relacionados. Diferencias por comisiones o conversión se documentan por separado. No se contabiliza como ingreso/gasto por el simple movimiento de fondos.

## 7. Extractos y conciliación bancaria

La conciliación compara los movimientos internos con líneas del extracto:

- Cuenta bancaria y período.
- Archivo fuente, banco, fecha de descarga y huella.
- Saldo inicial/final del extracto.
- Líneas con fecha valor, fecha de operación, referencia, descripción, débito/crédito e importe.
- Correspondencia manual o asistida con movimientos internos.
- Diferencias, comisiones, intereses, cargos no identificados y depósitos en tránsito.
- Estado de conciliación, responsable, fecha y evidencia.

La importación de extractos será solo lectura hasta que el usuario valide correspondencias. No se contabilizará automáticamente una línea desconocida. Las coincidencias propuestas mostrarán criterios y grado de certeza; la aprobación será humana.

La conciliación distinguirá:

- Conciliado: coincidencia confirmada.
- Pendiente de movimiento interno: existe línea bancaria sin registro interno.
- Pendiente bancario: existe movimiento interno aún no reflejado en extracto.
- Diferencia: fecha, importe, moneda o referencia no coinciden.
- No identificado: requiere investigación.
- Ajuste propuesto: comisión, interés u otro hecho nuevo pendiente de aprobación.

Los ajustes derivados de conciliación crean nuevos movimientos y solicitudes contables; nunca alteran el extracto importado ni el movimiento original.

## 8. Cobros, pagos y aplicaciones

Tesorería es propietaria del movimiento de dinero. Cuentas por Cobrar/Pagar es propietaria de la aplicación a documentos.

- Un cobro puede liquidar varias facturas de un cliente.
- Una factura puede recibir varios cobros.
- Un pago puede liquidar varias obligaciones de proveedor.
- Una obligación puede pagarse en partes.
- Los importes no aplicados permanecen como crédito/anticipo identificado.
- Las aplicaciones no superan el importe disponible ni el saldo del documento.
- El mismo movimiento no se aplica a terceros distintos salvo un procedimiento de compensación expresamente autorizado.
- La devolución de un cobro o pago se registra como nuevo movimiento vinculado, no editando el original.

El estado financiero y el estado de la obligación son independientes: un pago puede estar emitido pero no confirmado, confirmado pero no conciliado, o conciliado sin estar aplicado a una factura si es un anticipo.

## 9. Comisiones, intereses y liquidaciones netas

Comisiones, intereses, retenciones y descuentos de plataforma se registran como hechos separados con referencia al movimiento bruto que los originó.

En liquidaciones de tarjetas/plataformas se conservarán importe bruto, devoluciones, comisiones, retenciones, importe neto, fechas y referencias. La llegada del neto al banco no volverá a reconocer la venta ni el ingreso.

## 10. Monedas y diferencias

Cada cuenta financiera tendrá moneda permitida. Un movimiento conservará importe y moneda originales, importe de registro, tasa, fecha/fuente de tasa y regla de conversión cuando corresponda.

No se mezclarán monedas en una suma sin conversión explícita. Las diferencias cambiarias y redondeos se tratarán según perfil normativo y política aprobada; no se crearán tasas por defecto ni se usará una cotización actual para reescribir una operación histórica.

## 11. Contratos y estados

Eventos conceptuales:

- FinancialMovementPrepared.
- FinancialMovementAuthorized.
- FinancialMovementConfirmed.
- FinancialMovementCancelled.
- TransferInitiated / TransferReceived.
- BankStatementImported.
- BankLineMatched / BankLineUnmatched.
- ReconciliationCompleted.
- CashSessionOpened / CashSessionCounted / CashSessionClosed.

Estados del movimiento: borrador, pendiente de autorización, autorizado, pendiente de confirmación, confirmado, conciliado, anulado antes de confirmar, compensado o rechazado. Los estados concretos se adaptarán al tipo de instrumento.

La respuesta del servidor distinguirá solicitud recibida, operación confirmada y asiento contabilizado. La pérdida de conexión no se interpreta como éxito ni fracaso; se consulta con la misma clave idempotente.

## 12. Seguridad, permisos y auditoría

Permisos separados para abrir/cerrar caja, registrar movimientos, autorizar diferencias, preparar depósitos, confirmar transferencias, importar extractos, conciliar, aprobar ajustes y consultar datos bancarios.

La segregación de funciones podrá exigir custodio y revisor diferentes, así como doble aprobación por límites definidos por la entidad. El servidor validará permisos, organización, cuenta y período.

La auditoría conservará actor, dispositivo, fecha, estado anterior/nuevo, motivo, importes, cuenta, documento, aprobación, referencias bancarias y asiento. Los extractos originales y sus huellas no se modificarán.

## 13. Conciliaciones y cierre

Como mínimo se conciliarán:

- Efectivo esperado vs conteo de caja.
- Saldo contable de cada cuenta bancaria vs extracto y partidas pendientes.
- Movimientos financieros vs aplicaciones a CxC/CxP.
- Fondos en tránsito vs transferencias abiertas.
- Saldos auxiliares de Tesorería vs cuentas de control del mayor.

El cierre de período verificará sesiones abiertas, depósitos en tránsito, movimientos sin confirmar, extractos sin conciliar y ajustes pendientes. La entidad definirá qué incidencias bloquean el cierre y cuáles pueden aceptarse con justificación y responsable.

## 14. Criterios de aceptación

1. Un cobro confirmado reduce el saldo por cobrar solo por sus aplicaciones válidas.
2. Reintentar una solicitud no duplica el movimiento ni su asiento.
3. Una transferencia entre cuentas propias no genera ingreso/gasto ficticio.
4. Un depósito no vuelve a reconocer efectivo como ingreso.
5. Una sesión cerrada conserva su instantánea y no admite edición destructiva.
6. Una diferencia de caja no se registra automáticamente como venta.
7. Una línea bancaria desconocida no genera asiento sin revisión.
8. Una importación repetida del mismo extracto detecta duplicados.
9. La conciliación distingue pendientes bancarios y pendientes internos.
10. Comisiones e intereses se registran separadamente y con referencia al extracto.
11. Una liquidación neta de tarjeta conserva bruto, deducciones y neto sin duplicar venta.
12. Los movimientos y aplicaciones mantienen propietarios distintos y referencias comunes.
13. Dos usuarios no pueden consumir simultáneamente el mismo saldo disponible.
14. Un cierre detecta sesiones y transferencias pendientes.
15. Un timeout recupera el resultado por idempotencia.
16. La restauración conserva extractos, movimientos, conciliaciones, auditoría y relaciones.
17. Los importes y tasas mantienen precisión decimal en todas las modalidades.

## 15. Decisiones pendientes del piloto

- Tipos de caja, cuentas bancarias y fondos que realmente existen.
- Monedas y política de conversión.
- Medios de pago y documentos justificativos admitidos.
- Procedimiento de arqueo, custodia, depósito y retiro.
- Tolerancias y autorización de diferencias.
- Formatos de extractos bancarios y campos disponibles.
- Política de conciliación y antigüedad de partidas.
- Comisiones, liquidaciones y plataformas utilizadas.
- Roles, límites, doble aprobación y segregación.
- Cuentas contables y reglas de contabilización aprobadas.
- Operaciones permitidas sin conexión y su confirmación posterior.

La especificación permite prototipos con datos sintéticos y contratos neutrales. No autoriza conexión bancaria real ni automatización de asientos hasta validar el perfil y la seguridad del piloto.

## 16. Controles internos derivados del PCI No. 4

La operación de Tesorería deberá configurarse conforme al procedimiento interno aprobado por la entidad y a los controles del PCI No. 4 (Resolución 268/2018). Se aplican, según el perfil y las excepciones autorizadas:

- El custodio del efectivo no será la misma persona que aprueba y contabiliza las operaciones cuando existan condiciones para separar funciones.
- Cada fondo de caja tendrá autorización, cuantía, moneda, custodio y vigencia documentados.
- Se conservará registro diario de cobros y pagos, arqueos sorpresivos al menos mensuales y arqueo al cierre de mes, con acta y testigo cuando corresponda.
- Los cobros en efectivo se depositarán a más tardar el siguiente día hábil bancario, salvo período autorizado o modalidad de recogida contratada; el sistema alertará sobre vencimientos y documentará excepciones.
- Los cobros recibidos no se utilizarán para pagos menores salvo autorización bancaria aplicable.
- La conciliación bancaria será mensual y conservará evidencia, responsable y partidas pendientes.
- Los cheques y transferencias emitidos mantendrán estados de emisión, carga bancaria, caducidad y cancelación.

La matriz completa y las decisiones pendientes se encuentran en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). Los plazos y excepciones no se convertirán en constantes universales sin validación del procedimiento de la entidad.

### 16.1 Pruebas adicionales

1. Un custodio no aprueba ni contabiliza su propio movimiento cuando se exige segregación.
2. Una caja sin autorización vigente no puede abrirse con fondo operativo.
3. Se genera evidencia de arqueo sorpresivo y mensual.
4. El sistema alerta sobre efectivo no depositado dentro del plazo aplicable.
5. Una excepción de depósito requiere documento y aprobación.
6. Una conciliación bancaria mensual conserva extracto y responsable.
