# Matriz de trazabilidad del Procedimiento de Control Interno No. 4 (PCI No. 4)

> Documento complementario de la Especificación de controles internos de los subsistemas contables. Traduce los apartados del PCI No. 4 aprobado por la Resolución 268/2018 del MFP a capacidades, evidencias y pruebas que el producto deberá soportar cuando el subsistema forme parte del alcance utilizado por la entidad.

**Estado:** matriz de diseño y trazabilidad normativa; no es certificación ni dictamen de vigencia.  
**Fuente primaria:** Resolución 268/2018, GOC-2018-658-EX61, Gaceta Oficial No. 61 Extraordinaria de 29 de octubre de 2018, Anexo Único, PCI No. 4.  
**Ámbito indicado por el procedimiento:** entidades económicas de actividad presupuestada y no presupuestada, incluidas cooperativas agropecuarias y no agropecuarias radicadas en Cuba. Su aplicabilidad concreta y las modificaciones posteriores deberán confirmarse para el perfil piloto.

## 1. Cómo interpretar esta matriz

La matriz diferencia cuatro cosas:

- **Requisito del procedimiento:** control descrito en el PCI No. 4.
- **Capacidad del producto:** función o restricción que el software puede proporcionar.
- **Evidencia:** registro, documento, aprobación, conciliación o informe que permite demostrar la ejecución del control.
- **Estado de preparación:** diseño documentado, especificación vinculada, pendiente de validación del piloto o fuera de la primera versión.

La presencia de una capacidad en esta matriz no significa que ya esté implementada ni que la entidad haya cumplido su procedimiento. El PCI No. 4 dispone que cada entidad diseñe sus propios procedimientos internos; el sistema debe permitir configurarlos y conservar evidencia, pero no sustituye la responsabilidad de dirección ni la ejecución de controles por personas.

Los controles de Nóminas y Activos Fijos se documentan para mantener trazabilidad normativa, pero no quedan aprobados como módulos de la primera versión. Cuando un subsistema no forme parte del alcance contratado o utilizado, no se afirmará que el producto controla ese subsistema.

## 2. Controles generales del sistema (párrafos 1–11)

| Párrafo | Requisito | Capacidad que debe soportarse | Evidencia y prueba |
|---|---|---|---|
| 1 | Operaciones basadas en documentos primarios confiables, formalizados y autorizados; registro actualizado; uso correcto de cuentas; adaptación a normas | Documentos con estado, autor, aprobación, soporte, fechas, referencias y reglas contables versionadas | Reconstruir una operación desde documento primario hasta informe y asiento; rechazar soporte o cuenta inválida |
| 2–3 | Definir controles internos para subsistemas; ámbito sobre entidades presupuestadas y no presupuestadas incluidas en el procedimiento | Configuración de controles por entidad y subsistema, sin codificar un procedimiento único para todas | Perfil de entidad, procedimiento interno y alcance aprobado |
| 4 | Manual/procedimiento interno con plan de cuentas, uso/contenido, análisis, tratamientos y modelos primarios | Repositorio de políticas, catálogos, procedimientos y versiones; vínculo de reglas a su fuente | Consultar la versión aplicada a un período y localizar su aprobación |
| 5 | Modelos primarios respetan datos obligatorios | Formularios y exportaciones configurables que preservan campos requeridos | Validación de campos y reproducción del registro |
| 6 | Acceso a Normas Cubanas de Información Financiera actualizadas | Registro de fuentes normativas, versiones, fechas y alertas de revisión | Verificar norma, sujeto, período, cadena de modificaciones y responsable |
| 7 | Procesos y responsables definidos; contrapartida entre funciones | Usuarios individuales, roles, delegaciones, separación de funciones y controles compensatorios | Pruebas de incompatibilidad de roles y aprobación independiente |
| 8 | Riesgos por no depositar oportunamente efectivo recaudado | Control de cobros, fecha de recepción, plazo de depósito, excepciones autorizadas y alertas | Detectar cobro fuera del plazo y conservar motivo/autor de excepción |
| 9 | Seguridad informática, contraseñas particulares, acceso por módulos, certificación y exportación a SIGELITE | Credenciales individuales, permisos por módulo/acción/alcance, ruta de certificación y capa de exportación estadística | Pruebas negativas de acceso; paquete de exportación validado contra esquema ONEI confirmado |
| 10 | Área de Contabilidad sin acceso directo a bases de datos de sistemas automatizados; niveles de acceso definidos | Acceso exclusivamente por aplicación/servicio; credenciales de persistencia solo en servidor; administración técnica separada de funciones contables | Intentar conexión directa con usuario funcional; inspeccionar APK/configuración para asegurar que no contiene credenciales SQL |
| 11 | Balance de Comprobación por cuentas/subcuentas al cierre, firmado por responsable, y proformas aplicables | Informe reproducible por período y versión, exportación imprimible, flujo de revisión y firma/autorización | Generar balance y proformas del período, verificar saldos y conservar aprobación |

**Punto de arquitectura:** los párrafos 9 y 10 refuerzan el modelo de servicio autoritativo. Ningún cliente Android/Windows ni usuario contable recibirá credenciales directas de SQLite/PostgreSQL. El acceso a registros se realizará mediante la aplicación y sus permisos; el administrador técnico no adquiere por ello autoridad contable.

**SIGELITE y SIEN:** la obligación de exportación aparece expresamente en el párrafo 9 del PCI No. 4. La Resolución ONEI 24/2026 aprueba el SIEN 2026–2027 y dispone que los centros informantes conserven durante cinco años los formularios reportados. Para la actividad empresarial incluye, entre otros, 5920-04 Estado de Situación, 5921-04 Estado de Rendimiento Financiero, 5924-04 Estado de Gastos por Elementos, 5925-04 Estado de Inversiones, 5926-04 Estado de Valor Agregado Bruto, 5927-00 proforma para pagos a personas naturales y otras formas de gestión (mensuales), y 5941-01 Indicadores seleccionados de la contabilidad (anual). Otros formularios corresponden a perfiles específicos, como seguros/reaseguros o contratos de asociación económica internacional. Estos formularios y su periodicidad se seleccionan según el sujeto y las instrucciones metodológicas. La obligación de conservar los formularios SIEN por cinco años sí está expresamente establecida; lo que permanece por confirmar es si SIGELITE sigue siendo el canal técnico y cuál es el esquema de intercambio vigente. No se inventarán endpoints ni formatos.

## 3. Efectivo en Caja y Bancos (párrafos 12–40)

| Control | Capacidad del producto | Evidencia / prueba |
|---|---|---|
| Autorización de fondos y responsabilidades de caja (12–20) | Fondos de caja configurables, límites, cajero responsable, firmantes autorizados y actas de responsabilidad | Fondo sin autorización no se habilita; cambio de custodio conserva historial |
| Registros diarios de cobros/pagos (14–15) | Libro de movimientos con fecha efectiva, documento, usuario y estado | Operación confirmada aparece en registro y auditoría |
| Separación entre custodia, aprobación y contabilización (13, 17–18) | Matriz de incompatibilidades y controles compensatorios | Cajero no aprueba/contabiliza sus propios movimientos cuando la política lo prohíbe |
| Arqueos sorpresivos y de cierre (21) | Planificación de arqueos, acta, conteo, diferencia, responsable y aprobación | Arqueo mensual y de cierre genera evidencia; diferencia no desaparece por editar saldo |
| Pagos menores y anticipos de viaje (22–26, 33–34) | Expediente, numeración, anticipos, vencimientos, liquidación, comprobantes y reembolso | No emitir nuevo anticipo cuando existe liquidación pendiente si la regla de la entidad lo prohíbe |
| Recibos prenumerados y control de numeración (27) | Numeración controlada, secuencial y no editable tras emisión | Intento de cambiar número emitido se bloquea y audita |
| No compensar ingresos con pagos no autorizados (28) | Separación de cobros y pagos, reglas de caja y autorización bancaria | Un cobro no se usa como pago menor por defecto |
| Verificación de ingresos y depósito oportuno (29–30) | Revisión por persona distinta, vencimiento de depósito y excepciones autorizadas | Alerta de cobro no depositado al siguiente día hábil o dentro del plazo autorizado |
| Nóminas no reclamadas (31) | Integración futura con Nóminas y Tesorería, con control de reintegro | Prueba solo cuando Nóminas forme parte del alcance |
| Tarjetas prepagadas y combustible (25, 32) | Registro de medio, custodio, gasto y justificante; integración futura con módulos especializados | Conciliar tarjetas, justificantes y gastos |
| Cheques, transferencias y pagos justificados (35–38) | Registro de emisión, caducidad, cancelación, custodio, autorización y comprobante | Pago sin soporte o doble autorización incompatible se bloquea |
| Conciliación bancaria mensual (39) | Conciliación por extracto, partidas, responsable y aprobación independiente | Diferencias y partidas pendientes quedan identificadas y auditadas |
| Faltantes/sobrantes (40) | Expediente, registro, investigación, aprobación y resolución | No cancelar una diferencia sin aprobación y evidencia |

Especificación relacionada: [Tesorería, Caja, Bancos y conciliación](ESPECIFICACION_TESORERIA_CAJA_BANCOS.md).

## 4. Cuentas y documentos por cobrar (párrafos 41–52)

| Control | Capacidad del producto | Evidencia / prueba |
|---|---|---|
| Separación entre almacén, facturación, firma y registro contable (41) | Permisos separados por dominio y acción; controles compensatorios | Usuario de almacén no contabiliza ni modifica saldos de clientes |
| Submayores actualizados al ejecutar operaciones (42–43) | Auxiliar por cliente/documento, aplicación de cobros y conciliación con cuenta de control | Saldo auxiliar coincide con mayor y no presenta saldo contrario sin justificación |
| Expediente de cobro por cliente (44) | Expediente con factura, conduce/entrega, contrato, cobros, reclamaciones y gestiones | Navegar desde saldo a documentos y gestiones de cobro |
| Numeración de facturas no modificable (45) | Secuencia controlada, sin edición posterior a emisión | Cambio de número emitido se rechaza y audita |
| Conciliación de cuentas vencidas con clientes (46) | Gestión de vencimientos, confirmación y evidencia de conciliación | Reporte de vencidos y acta/resultado de conciliación |
| Pagos anticipados a proveedores (47) | Auxiliar de anticipos y conciliación por proveedor | Anticipo no liquidado se identifica por antigüedad y documento |
| Cobros en defecto por faltantes facturados (48) | Incidencia vinculada a factura, entrega y reclamación | Diferencia no se elimina editando factura |
| Cuentas incobrables y provisión (49–50) | Expediente, aprobación, política y ajuste periódico | Movimiento de provisión conserva causa, cálculo, aprobación y versión |
| Reclasificación de largo plazo (51) | Reglas por vencimiento y período, con reclasificación auditable | Saldo próximo a vencer se reclasifica solo con regla aprobada |
| Efectos por cobrar (52) | Registro de títulos, cliente, importe, vencimiento, estado y cobro | Vencimiento y cobro conciliados con documento y mayor |

Especificaciones relacionadas: [Ventas y devoluciones](ESPECIFICACION_FLUJO_VENTAS_DEVOLUCIONES.md), [Tesorería](ESPECIFICACION_TESORERIA_CAJA_BANCOS.md), [Motor de reglas contables](ESPECIFICACION_REGLAS_CONTABLES.md). Los tratamientos de provisiones, castigos y reclasificaciones requieren política validada.

## 5. Inventarios (párrafos 53–72)

| Control | Capacidad del producto | Evidencia / prueba |
|---|---|---|
| Acceso físico autorizado y seguridad de almacén (53–55) | Usuarios, almacenes, permisos y responsables por ubicación | Usuario no autorizado no confirma entradas/salidas |
| Separación entre almacén y submayores contables (55) | Inventario administra movimientos físicos; contabilidad consulta resultados sin acceso directo a su base | Usuario de almacén no altera cuentas ni saldos contables |
| Registro de movimientos y conciliación física/auxiliar (56–58, 66, 72) | Libro de movimientos, tarjetas/ubicaciones digitales, auxiliares y conciliación de cantidad/valor | Entradas, salidas, ajustes y traslados tienen documento; diferencias se investigan |
| Flujo de documentos oportuno (59) | Bandeja de documentos pendientes de revisión/registro y alertas de retraso | Documento recibido se registra o marca pendiente con responsable |
| Chequeos rotativos y responsabilidad material (60–61) | Plan de conteos, actas, responsables, incidencias y aprobación | Conteo conserva evidencia y diferencias no se editan directamente |
| Recepción por cantidad/calidad real y recepción a ciegas cuando corresponda (62) | Recepción independiente de factura, cantidades aceptadas/rechazadas, calidad, diferencias y evidencia | La recepción no copia automáticamente cantidades de la factura; prueba de recepción a ciegas según configuración |
| Revisión de precios y reclamaciones (63–64) | Validación de precios, cantidades y calidad contra documentos; reclamación vinculada | Diferencia crea expediente y ajuste solo tras aprobación |
| Producción terminada (65) | Integración futura con Producción, con documento de terminación | No se genera inventario terminado sin documento fuente |
| Faltantes, sobrantes, roturas y obsolescencia (67–71) | Expedientes, clasificación, aprobación, cuentas/reglas aplicables y seguimiento de lento movimiento | No se borra diferencia; informe de inventario ocioso/lento movimiento |
| Consignación y depósitos (69) | Estado de propiedad separado de ubicación física | Existencia en consignación no se trata como propiedad propia sin regla |
| Desgaste de útiles y herramientas (68) | Tratamiento configurable según política y catálogo | Cuenta/regla solo se usa si está validada |

Especificaciones relacionadas: [Inventario y valoración](ESPECIFICACION_INVENTARIO_Y_VALORACION.md), [Abastecimiento, recepción y Cuentas por Pagar](ESPECIFICACION_ABASTECIMIENTO_RECEPCION_CXP.md).

## 6. Activos fijos tangibles e intangibles (párrafos 73–84)

**Estado de alcance:** capacidad prevista para ampliación; no se incorpora automáticamente al núcleo de primera versión.

La solución futura deberá soportar registro y submayores, titularidad, chequeos físicos anuales y rotativos, actas de responsabilidad, movimientos documentados, altas/bajas/traslados/deterioros, expedientes de diferencias, depreciación/amortización, conciliación mensual con cuentas de control y conciliación con registros externos de vehículos cuando aplique.

Especificación funcional futura: sección 6G del Plan Maestro. Pruebas requeridas antes de activar: alta con soporte, chequeo físico, baja aprobada, depreciación reproducible, conciliación del auxiliar y trazabilidad de movimientos.

## 7. Cuentas y documentos por pagar (párrafos 85–94)

| Control | Capacidad del producto | Evidencia / prueba |
|---|---|---|
| Separación entre compra/abastecimiento, recepción, autorización y pago (85) | Roles distintos y matriz de incompatibilidades | Quien solicita/recibe no aprueba su propio pago cuando la política lo prohíbe |
| Registro oportuno y submayores (86–87) | Auxiliar por proveedor/documento, vencimientos y conciliación con cuenta control | Saldo auxiliar coincide con mayor y no tiene saldos contrarios injustificados |
| Expediente de pago por proveedor (88) | Factura, recepción, reclamación, soporte bancario, contrato y referencia | Pago no se confirma sin soporte exigido por el perfil |
| Evitar doble pago (89) | Aplicación de pagos idempotente y estado «pagado»/parcial con referencia al movimiento | Reintento o segunda orden no liquida dos veces la factura |
| Devoluciones/reclamaciones (90) | Relación con recepción, devolución, aceptación y nota de crédito | La obligación no disminuye solo por solicitar devolución |
| Conciliación de proveedores vencidos (91) | Conciliación, antigüedad y evidencia | Partidas vencidas aparecen con responsable y estado |
| Cobros anticipados de clientes (92) | Auxiliar de anticipos y aplicación controlada | Anticipo no entregado se identifica y contabiliza según regla validada |
| Efectos por pagar (93) | Registro de títulos, vencimiento, actualización y pago | Vencimiento y liquidación trazables |
| Cuentas impagables (94) | Expediente, análisis, aprobación y asiento compensatorio | No cancelar deuda sin autorización y evidencia |

Especificaciones relacionadas: [Abastecimiento, recepción y Cuentas por Pagar](ESPECIFICACION_ABASTECIMIENTO_RECEPCION_CXP.md), [Tesorería](ESPECIFICACION_TESORERIA_CAJA_BANCOS.md).

## 8. Nóminas (párrafos 95–106)

**Estado de alcance:** ampliación posterior; no forma parte automáticamente de la primera versión.

Cuando el módulo se incorpore deberá separar control de tiempo, elaboración, revisión/aprobación, contabilización y pago; conservar prenóminas, partes de tiempo, descuentos, recibos, autorizaciones, reintegros, submayores de salarios no reclamados/vacaciones y conciliación con las cuentas de control. Recursos Humanos deberá conservar la propiedad de los datos laborales y Contabilidad la de los asientos.

Especificación funcional prevista: sección 6I del Plan Maestro. No se afirmará cumplimiento de estos párrafos mientras Nóminas no esté incluido, validado y probado.

## 9. Contabilidad General (párrafos 107–113)

| Control | Capacidad del producto | Evidencia / prueba |
|---|---|---|
| Registro diario y oportuno (107) | Solicitudes contables con fecha efectiva, fecha de registro, origen y cola de pendientes | Informe de documentos pendientes y tiempo entre origen y contabilización |
| Cierre oportuno (108) | Calendario, expediente, bloqueos, conciliaciones y aprobación | Cierre solo se confirma con controles obligatorios completados |
| Salvas periódicas y seguridad informática (109) | Plan de respaldo, manifiesto, integridad, cifrado y prueba de restauración | Evidencia de copia y restauración exitosa |
| Comprobantes consecutivos y detalle de origen (110) | Numeración controlada, origen y concepto; no edición tras contabilizar | Secuencia auditable, anulaciones conservadas y vínculo a documentos |
| Corte por ejercicio (111) | Fechas efectivas, período y validación de corte | Operación no se registra en período posterior sin tratamiento autorizado |
| Mayor vs registros de operaciones (112) | Conciliación de mayor, diario, auxiliares y registros de origen | Informe de diferencias y resolución trazable |
| Operaciones internas entre dependencias/UEB (113) | Referencias recíprocas, conciliación y control previo al cierre | Diferencias interunidad visibles antes de cerrar |

Especificaciones relacionadas: [Diseño del núcleo de Contabilidad General](DISENO_CONTABILIDAD_GENERAL.md), [Cierre contable y reapertura](ESPECIFICACION_CIERRE_CONTABLE.md), [Apertura y comprobantes manuales](ESPECIFICACION_APERTURA_Y_ASIENTO_MANUAL.md), [Arquitectura LAN](PLAN_RED_LOCAL.md).

## 10. Evidencias comunes que debe conservar el sistema

- Documento primario, versión, fecha, autor, responsable y estado.
- Aprobación, delegación y fundamento de autoridad.
- Identificador de operación y clave idempotente.
- Usuario, dispositivo, módulo, acción, alcance y fecha/hora.
- Cambios de estado, motivo, observaciones y excepciones.
- Asiento y versión de regla que se aplicó.
- Conciliaciones, diferencias, expedientes y resolución.
- Exportaciones, archivos, versión de esquema y resultado de validación.
- Formularios SIEN efectivamente reportados, instrucciones aplicadas, fecha de entrega y conservación durante cinco años cuando corresponda al centro informante.
- Cierres, balances, proformas, revisión y firma/autorización.
- Respaldos, integridad, restauraciones y resultados de prueba.

La evidencia debe poder consultarse por usuarios autorizados y exportarse para auditoría, sin permitir que los registros de auditoría o los asientos contabilizados se modifiquen mediante operaciones ordinarias.

## 11. Criterios de preparación y decisiones pendientes

1. Obtener de la entidad piloto su Manual/Reglamento de Control Interno y procedimientos específicos.
2. Identificar cuáles subsistemas se utilizarán realmente con ContaMovil ++ en la primera versión y cuáles permanecerán fuera del alcance.
3. Mapear cargos y responsabilidades reales a permisos por acción y alcance.
4. Definir controles compensatorios cuando no sea posible separar todas las funciones por tamaño de plantilla.
5. Confirmar vigencia consolidada del PCI No. 4 y su relación con normas posteriores de control interno.
6. Obtener el esquema ONEI/SIEN 2026–2027 aplicable al sujeto y confirmar el canal técnico que corresponda a la exportación mencionada en el PCI No. 4.
7. Validar con especialista los procedimientos de caja, cobros/pagos, cuentas por cobrar/pagar, inventario, activos y nóminas.
8. Ejecutar pruebas de aceptación con datos sintéticos y luego con documentación anonimizada autorizada.
9. No declarar cumplimiento integral, certificación ni exportación compatible hasta superar las verificaciones y pruebas correspondientes.

## 12. Fuentes normativas

- Resolución 268/2018 del MFP, GOC-2018-658-EX61, Gaceta Oficial No. 61 Extraordinaria, 29/10/2018, Anexo Único PCI No. 4. [PDF de la Gaceta](https://api-gaceta.eltoque.com/files/goc-2018-ex61.pdf).
- Decreto-Ley 98/2024, «De la Estadística Oficial». [Texto de referencia](https://www.cibercuba.com/s/gacetaoficial/decreto-ley-98-de-2024-de-consejo-de-estado).
- Resolución 24/2026 de la ONEI, GOC-2026-539-EX88, SIEN 2026–2027. [Ficha de la norma](https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2026-539-ex88/).

La matriz es una herramienta de trazabilidad del diseño. La vigencia de cada requisito, su aplicación al sujeto y el cumplimiento efectivo deberán ser confirmados por la entidad, especialistas y autoridades competentes.
