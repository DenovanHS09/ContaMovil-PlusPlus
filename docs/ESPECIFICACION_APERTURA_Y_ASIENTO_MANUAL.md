# Especificación funcional: apertura de saldos y comprobantes manuales

**Estado:** especificación funcional preliminar, neutral respecto al motor de persistencia.  
**Dependencias:** Plan Maestro, diseño de Contabilidad General, nomenclador de cuentas y arquitectura LAN.  
**Límite:** no define cuentas, importes, tasas, asientos oficiales ni sustitutos de autorizaciones legales. Los ejemplos de prueba usan datos sintéticos.

## 1. Objetivo y alcance

Definir dos procesos fundacionales del núcleo contable:

1. Incorporar saldos iniciales de una entidad o instalación, con su desglose y conciliación.
2. Crear, revisar, aprobar y contabilizar comprobantes manuales cuando el hecho no sea originado por un módulo operativo o cuando la política autorice expresamente ese canal.

Se distinguen tres operaciones que no deben confundirse:

- **Apertura de una instalación nueva:** carga inicial de saldos y auxiliares a una fecha de corte.
- **Apertura de un ejercicio/período posterior:** arrastre de saldos conforme al cierre anterior y a las reglas del perfil.
- **Asiento manual ordinario:** registro de un hecho económico del período, con soporte y autorización.

La carga inicial no será un mecanismo para introducir movimientos operativos corrientes ni para corregir silenciosamente saldos históricos.

## 2. Roles y separación de funciones

Los roles son capacidades, no nombres de cargos fijos:

| Capacidad | Responsabilidad |
|---|---|
| Preparar apertura | Crear lote, cargar archivos y adjuntar documentos |
| Revisar apertura | Comprobar correspondencias, totales y auxiliares |
| Aprobar apertura | Autorizar diferencias y la fecha de corte |
| Ejecutar apertura | Confirmar el lote en el núcleo contable |
| Preparar comprobante manual | Crear borrador y aportar soporte |
| Revisar comprobante | Verificar naturaleza, cuenta, período y documentación |
| Aprobar comprobante | Autorizar según umbrales y matriz de funciones |
| Contabilizar | Confirmar el asiento en el mayor |
| Reversar/ajustar | Crear operación compensatoria autorizada |

La misma persona no deberá preparar y aprobar una operación cuando la política de control interno exija separación. El sistema soportará esa separación y registrará cualquier excepción autorizada. La matriz final de cargos, límites y doble aprobación pertenece a la entidad.

## 3. Apertura de saldos

### 3.1 Datos del lote

Cada lote de apertura deberá identificar:

- Organización jurídica y unidad contable responsable.
- Instalación de destino y modalidad de operación.
- Fecha de corte y primer período operativo.
- Origen: inicio nuevo, migración desde otro sistema o reorganización autorizada.
- Moneda de registro y monedas/documentos originales que deban conservarse.
- Versión del nomenclador y correspondencias utilizadas.
- Sistema/archivo fuente, fecha de extracción y responsable.
- Total de registros y huella criptográfica del paquete.
- Estado, preparador, revisores, aprobador y evidencia.
- Identificador idempotente y versión del lote.

### 3.2 Detalle de saldos

Cada línea de apertura podrá incluir:

- Cuenta/subcuenta de origen y cuenta/subcuenta destino.
- Código original conservado como texto, incluso si contiene ceros iniciales.
- Importe Debe o Haber, nunca ambos en la misma línea.
- Moneda original, importe original, tasa, fecha/fuente de tasa e importe convertido cuando corresponda.
- Tercero, documento pendiente, vencimiento y referencia del auxiliar.
- Producto, almacén, lote, cantidad y valoración para inventario, cuando proceda.
- Activo fijo, costo, depreciación acumulada, fecha de puesta en servicio y vida útil, cuando proceda.
- Centro de costo, unidad y demás dimensiones requeridas.
- Documento fuente, observación y evidencia.

No se permitirá importar un único saldo neto de una cuenta de control cuando el perfil exija detalle de terceros, documentos, inventario, activos u otros auxiliares. Las cuentas de control y sus auxiliares deberán quedar conciliados desde el inicio.

### 3.3 Correspondencias de cuentas

Cuando el origen use un catálogo distinto, la apertura requerirá una tabla explícita de correspondencias. Cada fila indicará cuenta de origen, cuenta destino, descripción, motivo, regla de conversión, responsable y aprobación.

- No se asignarán cuentas automáticamente por similitud de nombre.
- Una cuenta origen podrá dividirse entre varias cuentas destino solo con una regla documentada y desglose verificable.
- Varias cuentas origen podrán consolidarse en una destino solo si la naturaleza y análisis requeridos lo permiten.
- Las cuentas sin correspondencia bloquean la confirmación.
- Las cuentas agrupadoras no reciben imputaciones.
- Los códigos se conservan como texto; no se eliminan ceros iniciales ni se normalizan de forma destructiva.

### 3.4 Validaciones antes de aprobar

El sistema verificará:

1. Organización, fecha de corte y período válidos.
2. Plan de cuentas vigente y correspondencias completas.
3. Cuentas destino imputables, activas y compatibles.
4. Igualdad Debe/Haber en moneda de registro.
5. Totales por cuenta, moneda y dimensión.
6. Conciliación de auxiliares con las cuentas de control.
7. Integridad de terceros, documentos abiertos, vencimientos e inventarios.
8. Coherencia de cantidades y valoración de inventario.
9. Coherencia de costo y depreciación de activos.
10. Ausencia de duplicados de lote, documento o clave de importación.
11. Evidencia de saldos fuente y aprobación de diferencias.
12. Compatibilidad con el período y ausencia de movimientos previos incompatibles en destino.

Las diferencias no se compensarán con una cuenta genérica de ajuste por defecto. Cualquier diferencia de conversión, redondeo, saldo sin identificar o ajuste de migración requerirá causa, cuenta autorizada, responsable y aprobación específica.

### 3.5 Vista previa y resultado

La vista previa mostrará, al menos:

- Líneas válidas, advertencias y errores bloqueantes.
- Saldos por cuenta, tercero, documento, almacén y moneda.
- Total Debe/Haber y diferencia.
- Comparación entre sistema origen y destino.
- Cuentas sin correspondencia y cambios de clasificación.
- Documentos y auxiliares que quedarían abiertos.
- Impacto sobre informes iniciales.
- Diferencias que requieren aprobación.

La aprobación congela el contenido del lote mediante versión y huella. Si se modifica el archivo o sus correspondencias, la aprobación anterior queda invalidada y se exige nueva revisión.

### 3.6 Confirmación y recuperación

La contabilización de la apertura será una operación atómica desde el punto de vista del usuario:

- Antes de confirmar, el lote no afecta el mayor.
- Al confirmar, se crean los comprobantes/asientos de apertura y sus auxiliares relacionados.
- Se conserva el detalle de origen y la correspondencia aplicada.
- Un reintento con la misma clave devuelve el resultado original.
- Si se pierde la conexión, el cliente consulta el estado; no vuelve a crear el lote con otra clave.
- Si falla un paso obligatorio, no se presenta una apertura parcial como terminada.
- Una apertura ya contabilizada no se elimina; se corrige con reverso/ajuste autorizado y un lote compensatorio trazable.

Si por volumen la ejecución se divide internamente en paquetes, el lote mantendrá un estado global pendiente hasta que todas las partes obligatorias se confirmen. La interfaz mostrará avance, no éxito parcial.

## 4. Apertura de períodos posteriores

El arrastre de saldos al nuevo ejercicio no se tratará como una segunda importación inicial. El sistema deberá:

- Identificar el período y ejercicio de origen cerrados.
- Aplicar las reglas de cierre y apertura del perfil.
- Determinar qué cuentas conservan saldo y cuáles se saldan/cancelan según las reglas vigentes.
- Mantener el vínculo entre saldos de cierre y saldos de apertura.
- Conciliar el total trasladado y los auxiliares.
- Conservar versión de catálogo, reglas y proformas aplicadas.
- Impedir que un segundo proceso repita el arrastre.
- Permitir consulta comparativa entre cierre y apertura.

Las reglas de cierre de resultados, patrimonio y otras cuentas no se fijan aquí; requieren el perfil normativo y el procedimiento de la entidad.

## 5. Comprobante manual ordinario

### 5.1 Cabecera

El borrador incluirá:

- Organización y unidad responsable.
- Tipo y número provisional de comprobante.
- Fecha del hecho económico, fecha documental y fecha de registro cuando proceda.
- Período propuesto.
- Concepto y explicación suficiente.
- Motivo del registro manual y dominio operativo que se verificó como origen.
- Documento justificativo y anexos.
- Moneda de registro y datos de conversión si aplica.
- Preparador, revisor y aprobador según el flujo.

La numeración definitiva se asignará conforme a la política aprobada al contabilizar. Los números anulados o reservados conservarán trazabilidad y no se reutilizarán automáticamente.

### 5.2 Líneas

Cada línea contendrá:

- Cuenta imputable vigente.
- Lado Debe o Haber.
- Importe decimal exacto.
- Moneda original, tasa y equivalente en moneda de registro si aplica.
- Concepto específico de la línea.
- Dimensiones y análisis exigidos por la cuenta.
- Tercero/documento cuando sea necesario para el auxiliar.
- Referencia a evidencia.

El editor deberá mostrar totales Debe, Haber y diferencia en tiempo real. La validación del cliente mejora la experiencia, pero el servidor repite todas las comprobaciones antes de aprobar y contabilizar.

### 5.3 Controles

- No se admite contabilizar un borrador incompleto o desequilibrado.
- La cuenta debe ser imputable y vigente en la fecha aplicable.
- Se exigen dimensiones, terceros y documentos requeridos.
- No se permite registrar en período cerrado sin excepción formal.
- Se valida el permiso sobre organización, unidad, período y tipo de comprobante.
- Los asientos manuales requieren concepto y soporte, no solo una etiqueta genérica.
- Si el hecho corresponde a un módulo operativo, se bloquea la duplicación y se remite al documento de origen.
- Los cambios posteriores a la aprobación invalidan la aprobación.
- Un asiento contabilizado es inmutable.
- La corrección se hace con reverso o ajuste enlazado.

### 5.4 Flujo de estados

Estados propuestos:

1. Borrador.
2. En revisión.
3. Observado (devuelto al preparador con motivo).
4. Aprobado.
5. Pendiente de contabilización.
6. Contabilizado.
7. Anulado antes de contabilizar.
8. Rechazado.

El estado de comunicación con el servidor se registra por separado. Un timeout no cambia un comprobante a rechazado ni a contabilizado.

## 6. Contrato de importación

La apertura podrá recibir CSV versionado y un manifiesto de lote. La estructura concreta se acordará con los formatos que realmente pueda exportar la entidad piloto. El contrato debe contemplar:

- Codificación UTF-8 y detección controlada de BOM.
- Separador declarado o detectado con ambigüedad reportada.
- Códigos, cuentas y documentos como texto.
- Decimales exactos con convención explícita.
- Fechas en formato declarado, sin inferencias ambiguas.
- Identificadores estables para detectar duplicados.
- Manifiesto con organización, fecha de corte, versión, conteos, totales y huella.
- Validación previa sin modificar la base.
- Aplicación atómica e idempotente.
- Informe de resultado y errores por fila/campo.

El paquete no contendrá macros ni fórmulas ejecutables. La importación no aceptará instrucciones SQL, scripts ni referencias a rutas externas.

## 7. Auditoría y evidencia

Se registrarán, como mínimo:

- Creación y modificación del lote/comprobante.
- Importación, huella, filas, advertencias y errores.
- Correspondencias seleccionadas y cambios.
- Preparación, revisión, observaciones y aprobaciones.
- Usuario, dispositivo, fecha/hora y alcance.
- Confirmación, identificador de asiento y resultado.
- Reintentos, conflictos y recuperación.
- Anulación previa, reverso o ajuste posterior.
- Exportación del informe de apertura o comprobante.

La auditoría deberá permitir reconstruir qué datos se recibieron, qué reglas se aplicaron, quién autorizó y cuál fue el resultado final.

## 8. Criterios de aceptación

### 8.1 Apertura

1. Un lote válido y equilibrado puede validarse y previsualizarse sin afectar saldos.
2. Un lote descuadrado no puede aprobarse.
3. Una cuenta destino inexistente, agrupadora o inactiva bloquea la línea.
4. Los códigos con ceros iniciales se conservan.
5. Las cuentas sin correspondencia bloquean la apertura.
6. Las cuentas de control concilian con sus auxiliares detallados.
7. Un documento o lote duplicado se detecta antes de confirmar.
8. La modificación del paquete invalida la aprobación anterior.
9. Cancelar antes de confirmar no altera el mayor ni auxiliares.
10. Un reintento tras timeout no duplica la apertura.
11. La pérdida de conexión no presenta éxito sin confirmación autoritativa.
12. La restauración conserva el lote, sus evidencias y el resultado.
13. Una corrección posterior conserva el lote original y crea relación compensatoria.
14. El arrastre de ejercicio no puede ejecutarse dos veces para el mismo origen/destino.

### 8.2 Comprobante manual

1. No se contabiliza un comprobante descuadrado.
2. No se aceptan cuentas no imputables o fuera de vigencia.
3. Los análisis obligatorios se exigen por cuenta y perfil.
4. Un documento fuente ya contabilizado no puede duplicarse manualmente.
5. Cambiar el borrador tras aprobación exige nueva aprobación.
6. El período cerrado bloquea el registro ordinario.
7. Un usuario sin permiso o alcance no puede aprobar ni contabilizar.
8. El asiento confirmado es inmutable.
9. Un reverso mantiene vínculo y no se ejecuta dos veces.
10. El historial identifica preparador, revisor, aprobador y contabilizador.
11. La consulta del comprobante permite navegar al documento y a sus líneas.
12. La operación conserva la versión de reglas y configuración aplicadas.

## 9. Pruebas de rendimiento y ARM32

El proceso de vista previa y validación deberá ser incremental para evitar cargar archivos grandes completos en memoria en dispositivos de 32 bits. Se medirán:

- Tamaño máximo práctico del archivo de apertura.
- Memoria máxima durante parseo, validación y previsualización.
- Tiempo de validación por cantidad de filas.
- Cancelación segura sin dejar cambios parciales.
- Continuidad de la interfaz mientras procesa lotes.
- Reanudación de consulta del estado tras cierre de aplicación o pérdida de red.

Los límites de tamaño y tiempo se definirán mediante pruebas en el dispositivo de referencia y en el nodo servidor del piloto; no se fijan cifras arbitrarias en esta especificación.

## 10. Decisiones pendientes de la entidad piloto

- Fecha de corte y procedimiento de migración.
- Formatos de exportación del sistema anterior.
- Catálogo y correspondencias aprobadas.
- Desglose obligatorio por terceros, documentos, inventarios y activos.
- Política de moneda, tasa y diferencias de migración.
- Tratamiento de saldos no identificados y diferencias históricas.
- Numeración y modelos de comprobantes.
- Roles, montos y doble aprobación.
- Procedimiento de apertura anual y cierre de resultados.
- Evidencia, firma y conservación documental exigidas.
- Límites de volumen y ventana de carga.

Estas decisiones no bloquean el contrato técnico neutral ni la construcción de prototipos con datos sintéticos, pero sí la carga de saldos reales y la contabilización de operaciones reales.
