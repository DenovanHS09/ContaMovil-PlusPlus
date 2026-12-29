# Especificación funcional del cierre contable y reapertura

> Documento complementario del Plan Maestro y del Diseño del núcleo de Contabilidad General. Convierte los criterios de cierre en un flujo verificable, sin fijar asientos de cierre ni tratamientos normativos no validados.

**Estado:** especificación funcional preliminar.  
**Ámbito:** períodos mensuales y ejercicio anual, según calendario de cada organización.  
**Autoridad:** Contabilidad General coordina el cierre; cada dominio certifica sus propios auxiliares y operaciones.

## 1. Objetivo y principios

El cierre es un proceso de control, conciliación, aprobación y congelación de un período. No es un filtro de fechas ni un simple cambio de estado.

Principios:

- El cierre verifica la integridad del conjunto de dominios activos.
- Las comprobaciones se adaptan al perfil y a los módulos habilitados.
- No se declara realizada una comprobación que fue omitida.
- Un cierre no borra ni reescribe operaciones.
- Los ajustes y correcciones posteriores conservan relación con el período y documento de origen.
- Una operación que afecte varios dominios no puede quedar parcialmente confirmada por el cierre.
- La autoridad del servidor valida períodos, permisos y bloqueos en modalidad multiusuario.
- El expediente de cierre es versionado y reproducible.

## 2. Calendario y estados

Cada organización configura su ejercicio, fecha inicial, frecuencia y calendario. Se distinguen el período contable mensual y el ejercicio contable anual. Podrán existir períodos especiales de ajuste cuando el perfil y la política aprobada lo permitan.

Estados propuestos:

| Estado | Descripción | Restricción principal |
|---|---|---|
| Abierto | Acepta operaciones ordinarias | Reglas y permisos normales |
| En revisión | Se ejecuta el checklist de cierre | Se limitan cambios que invaliden comprobaciones |
| Cierre provisional | Revisión inicial terminada; quedan validaciones autorizadas | Bloqueo ordinario, con correcciones controladas |
| Cerrado definitivo | Aprobación final y expediente congelado | No se permiten cambios ordinarios |
| Reapertura solicitada | Solicitud pendiente de autorización | Sin modificación hasta aprobar |
| Reabierto | Excepción autorizada y acotada | Solo operaciones y fechas autorizadas |
| Cerrado nuevamente | Nueva revisión tras reapertura | Se conserva expediente anterior y nueva versión |

Los estados y transiciones definitivos se parametrizarán por perfil, pero no podrán eliminar la evidencia de cierres anteriores.

## 3. Responsables y separación de funciones

Se diferenciarán, según la política de la entidad:

- Preparador del cierre.
- Responsables de conciliación por dominio.
- Revisor contable.
- Aprobador del cierre.
- Administrador técnico, sin facultad automática para aprobar tratamientos contables.
- Autorizador de reapertura excepcional.

La misma persona no deberá preparar, revisar y aprobar un cierre definitivo cuando la política de control interno exija separación. Toda delegación tendrá alcance y vigencia.

## 4. Expediente de cierre

Cada ejecución producirá un expediente con:

- Organización, unidad incluida, ejercicio y período.
- Fecha/hora de corte y fecha/hora de ejecución.
- Versión de calendario, catálogo, reglas y políticas aplicables.
- Usuario preparador, revisores y aprobador.
- Resultado de cada comprobación: aprobado, con incidencia, omitido justificadamente o bloqueado.
- Incidencias, responsables, explicaciones, documentos y acciones correctivas.
- Balance de comprobación, diario, mayor y demás informes generados.
- Resultados de conciliaciones de auxiliares, caja/bancos e inventario.
- Referencias a las operaciones pendientes o excluidas.
- Huella de integridad de los datos y documentos del expediente, según mecanismo técnico aprobado.
- Identificador de versión del cierre y relación con cualquier reapertura posterior.

El expediente no sustituye los documentos fuente ni la copia de seguridad. Debe permitir reconstruir qué se revisó, con qué datos y bajo qué reglas.

## 5. Lista de comprobaciones

El sistema generará el checklist según el perfil, calendario y módulos activos. Como base:

### 5.1 Integridad de operaciones

- Operaciones multi-módulo pendientes de confirmación o recuperación.
- Documentos incompletos, duplicados, rechazados o en estado desconocido.
- Movimientos sin documento, autorización o clasificación requerida.
- Solicitudes de contabilización pendientes, rechazadas o con resultado desconocido.
- Asientos manuales en borrador o pendientes de aprobación.

### 5.2 Cuentas por cobrar y pagar

- Auxiliares conciliados con cuentas de control.
- Cobros y pagos no aplicados identificados.
- Anticipos, créditos, disputas y vencimientos revisados.
- Obligaciones y derechos pendientes con soporte.
- Diferencias de aplicación explicadas.

### 5.3 Caja, bancos e inventario

- Conciliaciones bancarias y de caja hasta la fecha de corte.
- Transferencias en tránsito y movimientos sin identificar.
- Conteos físicos, ajustes autorizados y mercancías en tránsito.
- Diferencias entre recepción, factura y pago.
- Existencias y valoración conciliadas con el mayor.

### 5.4 Contabilidad y obligaciones

- Balance de comprobación equilibrado.
- Saldos anómalos y cuentas transitorias revisados.
- Ajustes y reclasificaciones autorizados.
- Impuestos, retenciones y obligaciones revisados cuando apliquen.
- Activos, depreciación, costos, nómina y demás procesos solo si están habilitados y aplican al perfil.
- Informes requeridos generados y revisados.

Cada verificación tendrá responsable, fecha, resultado, evidencia y observación. Una incidencia bloqueante impide cerrar definitivamente hasta resolverse o tramitar una excepción autorizada.

## 6. Ejecución del cierre

1. El preparador solicita el cierre del período y confirma el ámbito organizativo.
2. El sistema verifica permisos, calendario, estado y ausencia de otro cierre concurrente.
3. Se fija una referencia de corte y se identifican operaciones ya confirmadas y pendientes.
4. Los dominios ejecutan sus conciliaciones y devuelven resultados con referencias.
5. Contabilidad General genera balance, diario, mayor y comprobaciones.
6. Se presentan diferencias, bloqueos y tareas pendientes.
7. Los responsables corrigen en períodos abiertos o tramitan el procedimiento de ajuste/reapertura que corresponda.
8. El revisor verifica el expediente y registra observaciones.
9. El aprobador autoriza el cierre provisional o definitivo según el flujo.
10. El servidor confirma el estado y conserva la versión del expediente.

La confirmación final deberá tener una frontera transaccional o recuperable. Si se pierde la respuesta, el cliente consultará el mismo identificador de ejecución; no iniciará otro cierre ni duplicará asientos de cierre.

## 7. Bloqueos y operaciones posteriores

| Operación | Período abierto | Período en revisión/provisional | Período cerrado definitivo |
|---|---|---|---|
| Crear documento con fecha del período | Según permisos | Puede bloquearse si afecta checklist | No |
| Contabilizar asiento ordinario | Sí, si cumple reglas | Solo flujo autorizado | No |
| Editar/anular documento no contabilizado | Según permisos | Si no invalida controles o tras retirar revisión | No si altera historia cerrada |
| Corregir asiento contabilizado | Mediante reverso/ajuste | Mediante flujo controlado | Mediante ajuste posterior o reapertura autorizada |
| Cobrar factura de período cerrado | Sí, en período abierto | Sí, sin reescribir factura | Sí, si solo liquida saldo histórico y cumple política |
| Pagar obligación de período cerrado | Sí, en período abierto | Sí, sin reescribir obligación | Sí, si solo liquida saldo histórico y cumple política |
| Modificar regla contable histórica | No | No | No; nueva versión prospectiva |

Cambiar la fecha de un documento no puede utilizarse para eludir bloqueos. El sistema validará fechas efectivas, fecha de registro, documentos relacionados y todos los efectos derivados.

## 8. Reapertura excepcional

La solicitud deberá incluir:

- Período y organización afectados.
- Motivo concreto y evidencia.
- Documentos, cuentas y operaciones que se pretende corregir.
- Efecto esperado sobre informes y períodos posteriores.
- Solicitante y aprobador distinto cuando la política lo exija.
- Alcance y duración de la reapertura.
- Restricciones que permanecerán vigentes.

Al aprobarse, el sistema registrará una autorización temporal y acotada. No se permitirá una reapertura genérica que habilite todas las operaciones a cualquier usuario. Al terminar, se ejecutarán nuevamente las comprobaciones afectadas, se generará una nueva versión del expediente y el período volverá a cerrarse.

## 9. Cierre anual y continuidad de ejercicios

El cierre anual es un proceso distinto del cierre mensual. Deberá:

- Confirmar el cierre de los períodos que componen el ejercicio.
- Revisar ingresos, gastos, costos, impuestos, activos y obligaciones según el perfil.
- Determinar el resultado y su tratamiento con reglas aprobadas.
- Generar estados financieros y proformas correspondientes.
- Conservar el balance final y su vínculo con la apertura del ejercicio siguiente.
- Trasladar saldos patrimoniales según la norma y política aplicables.
- Mantener saldos auxiliares y documentos pendientes conciliados.

No se programará un asiento universal de distribución de resultados. Las cuentas, reservas, pérdidas, aportes y demás destinos dependen del sujeto y de las normas vigentes.

## 10. Concurrencia, recuperación y seguridad

- Solo una ejecución de cierre podrá controlar el mismo período/ámbito a la vez.
- Las operaciones que compitan con el cierre se aceptarán o rechazarán según una política transaccional explícita.
- El servidor será la autoridad de estado; los clientes no podrán cerrar localmente un período compartido.
- La pérdida de conexión no equivale a cierre ni reapertura.
- El identificador de ejecución será idempotente.
- La restauración conservará los expedientes y las revocaciones; las sesiones se revalidarán.
- El expediente y la auditoría estarán protegidos frente a modificación ordinaria.
- Una copia de seguridad verificable se exigirá antes de operaciones críticas según política aprobada.

## 11. Criterios de aceptación

1. No se cierra un período con operaciones multi-módulo de resultado desconocido.
2. Cada comprobación registra resultado, responsable y evidencia.
3. Una comprobación omitida aparece como omitida y no como aprobada.
4. Las conciliaciones obligatorias bloquean el cierre cuando presentan diferencias no justificadas.
5. El cierre provisional bloquea cambios ordinarios que invaliden la revisión.
6. El cierre definitivo conserva un expediente reproducible.
7. Dos usuarios no pueden cerrar concurrentemente el mismo período.
8. La pérdida de respuesta no duplica la ejecución ni sus asientos.
9. El cobro/pago posterior de una obligación histórica no reescribe el período original.
10. Cambiar la fecha del documento no elude el bloqueo.
11. La reapertura requiere alcance, motivo, aprobación y auditoría.
12. Una reapertura genera nueva versión de expediente y obliga a repetir controles afectados.
13. El cierre anual conserva continuidad entre saldo final y apertura siguiente.
14. La restauración conserva estados, expedientes y vínculos de auditoría.
15. Los controles se adaptan a módulos activos sin marcar como ejecutadas comprobaciones no aplicables.

## 12. Decisiones pendientes de la entidad piloto

- Calendario fiscal y períodos especiales.
- Comprobaciones obligatorias por tipo de entidad.
- Responsables, segregación de funciones y doble aprobación.
- Operaciones posteriores permitidas sin reapertura.
- Tratamiento de ajustes y errores de períodos declarados.
- Reglas de cierre anual y distribución del resultado.
- Retención, exportación y custodia de expedientes.
- RPO/RTO y copia exigida antes de cierre/reapertura.
- Informes y proformas obligatorios para el perfil.
- Autoridad que valida los procedimientos y su evidencia normativa.

La especificación permite avanzar con contratos, estados, auditoría y pruebas sintéticas. Las reglas de cierre, asientos y proformas oficiales no se codificarán hasta la validación del perfil del piloto.

## 13. Controles internos derivados del PCI No. 4

El cierre contable deberá soportar los controles de la Resolución 268/2018 (PCI No. 4) y los procedimientos propios de la entidad:

- Las operaciones se registrarán oportunamente, preferentemente en el momento en que se producen conforme al procedimiento aplicable.
- El cierre se realizará dentro del calendario aprobado y conservará responsables, revisiones y aprobaciones.
- Se emitirá balance de comprobación por cuentas y subcuentas al cierre de cada período, junto con las proformas aplicables.
- Se conservará evidencia de revisión y firma/autorización del responsable contable en la forma validada para el sistema.
- Las salvas periódicas de datos se ejecutarán conforme al plan de seguridad y registrarán resultado e integridad.
- El cierre comprobará conciliaciones de caja/bancos, clientes, proveedores e inventarios, además de documentos pendientes de registro.

La especificación transversal se encuentra en [Especificación de controles internos de los subsistemas contables](ESPECIFICACION_CONTROL_INTERNO_CONTABLE.md). La aplicación no sustituye la firma, cuño, procedimiento interno ni responsabilidad de dirección que resulten exigibles.

### 13.1 Pruebas adicionales

1. El cierre detecta documentos primarios pendientes de registro.
2. El balance de comprobación incluye cuentas y subcuentas y conserva su versión emitida.
3. Las proformas generadas corresponden al perfil normativo y período.
4. Las conciliaciones y arqueos pendientes aparecen como incidencias.
5. Una salva periódica registra fecha, versión, resultado e integridad.
