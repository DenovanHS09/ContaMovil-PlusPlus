# Especificación funcional: inventario, movimientos y valoración

**Estado:** especificación funcional preliminar; la política de valoración y las cuentas contables requieren validación del perfil piloto.  
**Alcance:** existencia física, movimientos, transferencias, conteos, ajustes, trazabilidad y su integración contable.

## 1. Objetivo y principios

El inventario será el registro operativo de cantidades y condiciones físicas. Contabilidad General conservará los efectos monetarios reconocidos. El saldo físico no se sustituye por el saldo contable ni viceversa.

Principios:
- Toda variación de existencia tiene un evento y documento de origen.
- La existencia se controla por organización, almacén, artículo, unidad y, cuando proceda, lote/serie/ubicación.
- Las transferencias entre almacenes no se confunden con ventas ni consumo.
- Los conteos físicos generan diferencias que requieren investigación y autorización.
- El costo/valor se calcula con política versionada y trazable.
- El mayor no recibe cambios directos desde pantallas de inventario.

## 2. Propiedad de información

| Información | Propietario |
|---|---|
| Catálogo de productos y unidades | Datos maestros |
| Existencia por almacén/lote/ubicación | Inventario |
| Documento de venta/devolución | Ventas |
| Recepción de proveedor/devolución a proveedor | Abastecimiento/Recepción |
| Confirmación de consumo/producción | Dominio operativo correspondiente |
| Valoración y capas/costos de inventario | Servicio de valoración de inventario |
| Comprobante, asiento y cuentas de control | Contabilidad General |
| Recuento y evidencia | Inventario y responsables de conteo |

La valoración podrá ser un subdominio interno de Inventario en la primera versión; no requiere crear una aplicación independiente.

## 3. Modelo de existencias

El saldo físico se desglosará, según necesidad del perfil, por:
- Organización jurídica.
- Almacén y ubicación.
- Artículo y unidad de medida.
- Lote, serie, fecha de vencimiento o condición.
- Estado de disponibilidad: disponible, reservado, cuarentena, dañado, en tránsito, bloqueado.
- Cantidad física, comprometida, disponible y pendiente.
- Fecha/hora del último movimiento.

No se permitirá existencia negativa salvo que una política explícita lo autorice para una operación concreta, con permiso, causa, límite y control posterior. La reserva no cambia la cantidad física. Los artículos en cuarentena o dañados no se consideran disponibles para venta/consumo.

## 4. Libro de movimientos de inventario

Cada movimiento será inmutable después de confirmarse y contendrá:
- Identificador único.
- Tipo de movimiento y versión.
- Documento de origen y referencias relacionadas.
- Organización, almacén de origen/destino y ubicación.
- Artículo, unidad, cantidad y conversión de unidad.
- Lote/serie y condición.
- Fecha efectiva y fecha de registro.
- Usuario, dispositivo y autorización.
- Estado, motivo, observaciones y evidencia.
- Referencia al movimiento compensatorio si se corrige.

Tipos de movimiento:
- Recepción de proveedor.
- Salida por venta/entrega.
- Devolución de cliente.
- Devolución a proveedor.
- Transferencia entre almacenes.
- Consumo interno.
- Entrada/salida de producción.
- Ajuste aprobado.
- Merma, deterioro o baja.
- Regularización inicial por apertura.

No se editará ni borrará un movimiento confirmado. Se corregirá mediante movimiento compensatorio que conserve relación y motivo.

## 5. Transferencias entre almacenes

La transferencia tendrá origen, destino, líneas, cantidades, responsable, transporte y fechas. Estados candidatos: borrador, aprobada, preparada, despachada, en tránsito, recibida parcial, recibida, con diferencias, cancelada antes de despacho y cerrada.

- Preparar no cambia existencia.
- Despachar reduce disponibilidad en origen y crea cantidad en tránsito.
- Recibir confirma la cantidad aceptada en destino.
- Faltantes, sobrantes y daños se registran como diferencias, no se ocultan cambiando la cantidad original.
- Una transferencia entre almacenes de la misma organización no genera automáticamente ingreso o gasto.
- Entre entidades jurídicas distintas se requiere un flujo interorganizativo con documentos y reconocimiento de ambas partes.

El sistema impedirá que una transferencia se reciba más de una vez y conciliará cantidades despachadas, recibidas y en tránsito.

## 6. Conteos físicos y ajustes

El conteo deberá identificar alcance, fecha de corte, almacén, artículos, equipo responsable, método, hojas/escaneo, cantidades observadas y evidencias. Se soportarán conteos ciegos o con saldo esperado oculto cuando la política lo requiera.

Flujo:
1. Autorizar y delimitar el conteo.
2. Congelar o controlar movimientos del alcance durante el conteo, o capturar el corte y reconciliar movimientos concurrentes.
3. Registrar conteos y reconteos.
4. Comparar saldo teórico y físico.
5. Clasificar diferencias por causa.
6. Investigar y adjuntar evidencia.
7. Aprobar ajustes según materialidad y responsabilidad.
8. Crear movimiento compensatorio y solicitar efecto contable.
9. Conciliar existencia y mayor.

No se generará ajuste contable automático solo porque la cantidad física difiera. La causa, valoración y autorización determinan el tratamiento.

## 7. Valoración de inventario

La política de valoración será configurada por entidad, categoría de inventario y vigencia. El sistema deberá poder modelar métodos autorizados sin codificar uno universal.

Cada capa/movimiento valorado conservará:
- Cantidad base y unidad.
- Costo unitario y total exactos.
- Moneda de origen y moneda de registro.
- Componentes del costo y documentos asociados.
- Método y versión de política.
- Fecha efectiva y orden de valoración.
- Ajustes de costo, deterioro y reversos.
- Referencia a recepción, producción, devolución o salida.

Las salidas consumirán costo según el método y política aprobados. Las devoluciones de cliente y a proveedor requerirán reglas que relacionen el costo original, condición de mercancía y tratamiento de diferencias. No se utilizará precio de venta como sustituto del costo.

El sistema permitirá reconstruir el costo de una salida a partir de sus capas y documentos, y explicar diferencias por cambios de costo, moneda, devolución, deterioro o ajuste.

## 8. Integración contable

Los eventos candidatos que pueden solicitar contabilización incluyen:
- Recepción aceptada y reconocible.
- Salida por venta y costo relacionado.
- Consumo interno.
- Entrada/salida de producción.
- Devolución de cliente aceptada.
- Devolución a proveedor con condición/documento aplicable.
- Ajuste aprobado de inventario.
- Deterioro, merma o baja autorizada.
- Diferencia de valoración.

La regla de Contabilidad General validará el perfil, período, cuentas, dimensiones, valoración, moneda y referencia fuente. Un movimiento físico puede no producir un asiento inmediato si la política lo prevé; aun así, debe conservarse y poder conciliarse.

Cada evento contable tendrá una clave idempotente derivada del movimiento y finalidad contable, no solo del artículo o documento. Una venta puede generar efectos distintos de ingreso y costo, cada uno con su propia referencia.

## 9. Conciliaciones y controles

Conciliaciones:
1. Cantidad por almacén/artículo/lote frente a libro de movimientos.
2. Cantidad despachada frente a recibida y en tránsito.
3. Existencia disponible frente a reservas y bloqueos.
4. Valor auxiliar de inventario frente a cuentas de control.
5. Salidas por venta frente a entregas facturadas/pendientes.
6. Costo de ventas frente a salidas valoradas.
7. Devoluciones frente a entradas físicas y notas de crédito.
8. Ajustes frente a autorizaciones y evidencias.
9. Producción consumida/terminada frente a órdenes y partes.
10. Movimientos sin efecto contable esperado y asientos sin movimiento fuente.

Las diferencias se clasificarán por cantidad, valoración, tiempo, documento y período. No se resolverán modificando el saldo directamente.

## 10. Seguridad y concurrencia

- Permisos separados para crear, aprobar, despachar, recibir, contar, ajustar, valorar y consultar costos.
- El alcance de permisos incluye organización, almacén, período y categoría cuando corresponda.
- La confirmación valida versión de saldo y disponibilidad en servidor.
- Dos usuarios no pueden despachar la misma existencia disponible por encima del saldo.
- La reserva y el despacho tienen semánticas diferentes.
- El cliente desconectado puede preparar conteos o borradores según política, pero no confirma existencias ni ajustes que dependan del saldo central.
- Reintentos no duplican movimientos.
- Toda excepción queda auditada.

## 11. Criterios de aceptación

1. Cada movimiento confirmado tiene identificador y documento de origen.
2. Una reserva no cambia existencia física.
3. Una recepción en cuarentena no se ofrece como disponible.
4. Transferir entre almacenes mantiene cantidad total y registra tránsito.
5. La recepción parcial deja saldo en tránsito.
6. Reintentar despacho/recepción no duplica cantidades.
7. Un conteo no modifica existencias hasta aprobación del ajuste.
8. Un ajuste conserva causa, evidencia, responsable y autorización.
9. Dos usuarios no pueden consumir simultáneamente más existencia que la disponible.
10. La salida por venta se vincula a factura/entrega y a su costo.
11. Una devolución dañada no reingresa a existencias disponibles.
12. Una devolución conserva relación con movimiento original y cantidad reversible.
13. El método de valoración puede reconstruir el costo histórico de una salida.
14. Cambiar la política de valoración no reescribe movimientos contabilizados.
15. El saldo físico y su valoración concilian con cuentas de control o muestran diferencias trazables.
16. Los informes permiten llegar desde el saldo a movimiento, documento, regla y asiento.
17. La restauración conserva movimientos, capas, políticas y relaciones.
18. Los movimientos entre entidades jurídicas se distinguen de transferencias internas.

## 12. Decisiones pendientes del piloto

- Tipos de almacén y ubicaciones.
- Unidades de medida y conversiones.
- Uso de lotes, series, caducidad y cuarentena.
- Método de valoración por categoría.
- Política de existencias negativas y reservas.
- Procedimiento de conteos y congelación/corte.
- Tolerancias de recepción y transferencia.
- Tratamiento de mermas, daños, deterioro y obsolescencia.
- Documentos de soporte y aprobaciones.
- Cuentas de control, subcuentas y dimensiones.
- Frecuencia de contabilización y conciliación.
- Reglas para operaciones entre UEB y entre personas jurídicas.

## 13. Controles internos derivados del PCI No. 4

La gestión de inventario deberá permitir que la entidad cumpla su procedimiento interno y los controles del PCI No. 4 (Resolución 268/2018):

- El acceso a almacenes y la autorización de movimientos se limitarán a personal facultado.
- El personal custodio del almacén no tendrá acceso directo a libros oficiales ni a submayores contables.
- Las entradas, salidas, ajustes y traslados se registrarán desde documentos primarios valorados y autorizados.
- La recepción se basará en cantidades y calidades realmente recibidas; las diferencias contra factura generarán reclamación.
- Los movimientos se anotarán oportunamente y se facilitará conciliación física diaria cuando corresponda.
- Los conteos rotativos y físicos conservarán plan, responsables, actas y diferencias.
- Los submayores se conciliarán periódicamente con las cuentas de control.
- Los inventarios en consignación, depósito, lento movimiento u ociosos se identificarán separadamente.

La especificación transversal está en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). La periodicidad exacta de conteos y conciliaciones se configurará según el procedimiento de la entidad y la norma aplicable.

### 13.1 Pruebas adicionales

1. Un usuario de almacén no puede consultar ni modificar el mayor o submayor contable.
2. Una recepción registra cantidades aceptadas físicamente, no solo las facturadas.
3. Una diferencia de calidad/cantidad crea expediente y bloquea el cierre de recepción hasta su tratamiento.
4. Un conteo genera acta, diferencia, investigación y aprobación.
5. La conciliación muestra diferencias entre existencia física, submayor y mayor.
