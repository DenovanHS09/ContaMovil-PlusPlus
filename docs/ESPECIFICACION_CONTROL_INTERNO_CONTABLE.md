# Especificación funcional: controles internos de los subsistemas contables

**Estado:** especificación funcional preliminar basada en el Procedimiento de Control Interno No. 4 (PCI No. 4), aprobado por la Resolución 268/2018 del MFP.  
**Ámbito documental:** entidades económicas de actividad presupuestada y no presupuestada radicadas en Cuba, sujeto a comprobación de vigencia y disposiciones posteriores.  
**Límite:** el sistema apoya los controles y conserva evidencia; no sustituye los procedimientos internos, las responsabilidades de dirección ni la validación jurídica de cada entidad.

## 1. Objetivo y alcance

Traducir los controles del PCI No. 4 en capacidades y evidencias del sistema, sin reducir el control interno a una lista de permisos o a una auditoría técnica.

La Resolución 268/2018 aprueba el PCI No. 4 como parte del Manual de Normas de Control Interno. Su alcance declarado incluye entidades de actividad presupuestada y no presupuestada, incluidas cooperativas agropecuarias y no agropecuarias. Las entidades deben diseñar sus propios procedimientos de control interno en correspondencia con lo dispuesto.

El documento cubre los subsistemas de efectivo en caja y banco, cuentas por cobrar, inventarios, activos fijos, cuentas por pagar, nóminas y Contabilidad General. La inclusión de nóminas y activos fijos en el mapa de controles no los convierte automáticamente en módulos completos de la primera versión.

## 2. Principios de control que debe soportar el producto

1. Los hechos económicos se apoyan en documentos primarios confiables, formalizados y autorizados.
2. Los registros se actualizan oportunamente, desde el documento primario hasta los estados financieros.
3. Las cuentas se utilizan conforme a su uso y contenido aplicable.
4. Las funciones se asignan por escrito y mantienen contrapartida entre preparación, custodia, aprobación, registro y pago.
5. Las credenciales son individuales; cada usuario accede únicamente a los módulos y acciones autorizados.
6. El acceso a la base de datos se separa del acceso funcional a la aplicación.
7. Los saldos auxiliares se concilian periódicamente con las cuentas de control.
8. Las diferencias, faltantes, sobrantes, reclamaciones y partidas pendientes se investigan, documentan y aprueban.
9. Los cierres producen balance de comprobación y proformas aplicables con evidencia de revisión.
10. Las copias de seguridad se realizan periódicamente con controles de seguridad informática.

## 3. Requisitos generales del sistema contable informatizado

El PCI No. 4 establece requisitos para sistemas contables soportados en TIC, entre ellos seguridad informática, credenciales particulares, acceso por módulos, certificación según las disposiciones vigentes y exportación hacia SIGELITE de la ONEI. También indica que el área de Contabilidad no debe tener acceso directo a las bases de datos de los sistemas automatizados y que deben definirse niveles de acceso para evitar manipulación.

### 3.1 Consecuencias de arquitectura

- El usuario contable trabajará mediante la aplicación y sus permisos, no mediante acceso directo al archivo de base de datos ni a credenciales SQL.
- En red local, solo el servicio autoritativo tendrá credenciales de base de datos. Las estaciones cliente no conocerán ni almacenarán usuarios/contraseñas SQL.
- En modalidad Android individual, la base cifrada y sus claves se gestionarán mediante los mecanismos de seguridad de la plataforma; no se ofrecerá un editor de base de datos ni acceso directo a tablas.
- Las operaciones administrativas de infraestructura estarán separadas de la aprobación y contabilización de operaciones económicas.
- Cada módulo y acción tendrá permiso explícito y alcance organizativo.
- El sistema conservará trazabilidad de acceso, operaciones, autorizaciones, cambios de configuración y exportaciones.
- Las copias se programarán según la política aprobada y su resultado quedará registrado.

### 3.2 Certificación y exportación estadística

La referencia a certificación se coordinará con la Resolución 166/2017 MINCOM, la Resolución 351/2021 MFP para MIPYMES y demás disposiciones aplicables. ContaMovil ++ no se declarará certificado por implementar controles de diseño. La Resolución 24/2026 de la ONEI aprueba el SIEN 2026–2027 y exige conservar durante cinco años los formularios que contienen información reportada, para los centros informantes alcanzados.

El PCI No. 4 establece expresamente la exportación hacia SIGELITE de la ONEI como requisito de los sistemas contables TIC dentro de su ámbito. El marco estadístico posterior incluye el Decreto-Ley 98/2024, el Decreto 130/2025 y la Resolución ONEI 24/2026, que aprueba el SIEN para 2026–2027. La evidencia pública localizada confirma la continuidad del SIEN, pero no permite confirmar que SIGELITE siga siendo el canal técnico vigente ni identificar el formato, formularios, catálogos, validaciones y modalidad de entrega que corresponden a cada sujeto. Antes de implementar un adaptador se obtendrá esa especificación de la ONEI o de la entidad piloto. Mientras se verifica, el sistema mantendrá una capa de exportación estadística separada del libro contable, con adaptadores versionados y trazabilidad. Referencias: [Resolución 268/2018, GOC-2018-658-EX61](https://api-gaceta.eltoque.com/files/goc-2018-ex61.pdf#page=25), [Decreto-Ley 98/2024](https://www.cibercuba.com/s/gacetaoficial/decreto-ley-98-de-2024-de-consejo-de-estado) y [Resolución ONEI 24/2026, GOC-2026-539-EX88](https://www.directoriocubano.com/servicios/gaceta-oficial/norma/goc-2026-539-ex88/).

## 4. Efectivo en Caja y Bancos

Controles identificados en el PCI No. 4 y soporte funcional requerido:

| Control | Capacidad del producto | Evidencia |
|---|---|---|
| Autorización escrita de fondos de caja | Configuración de fondo, límite, moneda, responsable y vigencia | Acto/soporte de autorización y versión |
| Funciones del cajero delimitadas y sin acceso a libros oficiales | Rol de custodio separado del rol contable | Matriz de funciones y prueba de permisos |
| Registro diario de cobros y pagos | Movimientos fechados, numerados y vinculados a documentos | Diario de caja y auditoría |
| Custodia de efectivo y documentos de valor | Control de custodio, caja, fondos y cambio de responsable | Acta y registro de entrega |
| Custodia de efectivo separada de aprobación/contabilización | Segregación de funciones y prohibición de autoaprobación cuando proceda | Historial de preparador, aprobador y contabilizador |
| Relación de personas autorizadas para aprobar operaciones | Registro de delegaciones y firmas autorizadas con vigencia | Documento de autorización |
| Arqueos sorpresivos al menos mensuales y al cierre | Planificar arqueos, registrar conteo, diferencia, testigo y aprobación | Acta de arqueo y conciliación |
| Depósito de ingresos en efectivo a más tardar al siguiente día hábil bancario, salvo período autorizado | Alertas de antigüedad y seguimiento de fondos pendientes de depósito | Depósito, fecha de cobro, fecha bancaria y excepción autorizada |
| No usar cobros para pagos menores salvo autorización bancaria | Impedir compensación informal entre entradas y salidas; registrar movimientos separados | Referencias de cobro/pago y autorización excepcional |
| Conciliación mensual bancaria | Conciliación entre extracto y libro de movimientos | Informe, partidas pendientes y responsable |
| Control de cheques y transferencias emitidos | Registro de emitidos, cargados, caducados y cancelados | Historial de estados y referencias |
| Expedientes de faltantes/sobrantes | Incidencia, investigación, autorización y registro contable | Expediente y asiento relacionado |

Los plazos, excepciones bancarias y procedimientos internos se parametrizarán por entidad y no se inventarán como constantes universales.

## 5. Cuentas y documentos por cobrar

- Separar facturación, custodia/entrega, firma de factura y registro contable cuando la entidad tenga condiciones para ello; de lo contrario, permitir controles compensatorios documentados.
- Mantener submayores analíticos por cliente/documento y conciliar mensualmente con las cuentas de control.
- Cada cobro deberá vincularse a justificantes y aplicaciones a documentos.
- Mantener expediente de cobro con factura/conduce, contrato o referencia localizable, cheque/transferencia cuando corresponda, gestiones y reclamaciones aceptadas.
- Controlar la numeración de facturas en blanco o automática; en sistema informatizado, la numeración no podrá modificarse por usuarios ordinarios.
- Registrar conciliaciones con clientes cuando la deuda exceda los plazos contractuales.
- Gestionar expedientes de incobrables, provisiones y su aprobación conforme a norma/política vigente.
- Controlar efectos por cobrar, vencimiento y cobro.

La aplicación deberá permitir perfiles de autorización, límites, alertas de vencimiento, conciliación, expediente documental y trazabilidad. No asumirá que toda factura se cobra de una vez ni que el importe cobrado se aplica automáticamente sin revisión.

## 6. Inventarios

- Restringir el acceso físico y lógico a almacenes a personal facultado.
- Separar custodios de almacén de acceso a registros contables y submayores de inventario.
- Registrar cada entrada, salida, ajuste y traslado con documento primario y fecha del hecho.
- La recepción se basa en cantidades y calidades físicamente recibidas, no en copiar sin revisión los datos de la factura.
- Registrar diferencias y reclamaciones de precio, cantidad y calidad.
- Conciliar existencias físicas, tarjetas/registro de almacén y submayores según el procedimiento de la entidad.
- Mantener conteos rotativos, inventarios físicos, actas y responsables.
- Controlar consignación, depósitos, lento movimiento, ociosos, deterioros, faltantes y sobrantes por estados diferenciados.
- Entregar documentos de almacén a Contabilidad en el plazo definido por el procedimiento interno.

El sistema apoyará el control con permisos separados, documentos de recepción, movimientos inmutables, conteos, diferencias, conciliaciones y expedientes. No permitirá modificar directamente el saldo físico ni el valor contable.

## 7. Activos fijos tangibles e intangibles

Aunque la gestión avanzada de activos fijos sea una ampliación posterior, la arquitectura deberá permitir:

- Registro de altas, bajas, traslados, deterioros, faltantes y sobrantes con soporte y autorización.
- Responsable/custodio por activo y ubicación.
- Plan de chequeo físico y evidencia.
- Conciliación periódica de auxiliares con cuentas de control.
- Cálculo y registro de depreciación/amortización conforme a política vigente.
- Conservación de costo, depreciación acumulada, método, vida útil, fechas y versiones de política.

No se implementarán tasas o métodos oficiales sin identificar el sujeto, norma y política aprobada.

## 8. Cuentas y documentos por pagar

- Separar abastecimiento/compra, recepción de bienes, autorización de pago y firma/ejecución de pago cuando existan condiciones.
- Mantener submayores por proveedor/documento y conciliar mensualmente con las cuentas de control.
- Cada pago conservará factura, recepción cuando corresponda, reclamación, contrato o referencia y justificante financiero.
- Evitar doble pago mediante estado pagado, número de cheque/transferencia, fecha y referencia.
- Controlar devoluciones y reclamaciones para pagar por lo realmente recibido y recuperar lo devuelto/reclamado.
- Conciliar obligaciones vencidas con proveedores.
- Controlar cobros anticipados y pagos anticipados, su liquidación y saldos contrarios a naturaleza.
- Controlar efectos por pagar, vencimiento y liquidación.

El sistema conectará los documentos de abastecimiento, recepción, factura, obligación, pago y devolución sin confundir sus estados.

## 9. Nóminas

Nóminas no se convierte automáticamente en módulo de primera versión, pero el futuro dominio deberá separar:

- Control de tiempo trabajado.
- Preparación y cálculo de nómina.
- Revisión/aprobación de cálculos.
- Registro contable.
- Ejecución del pago o acreditación de tarjetas.
- Custodia de evidencias, autorizaciones y reintegros.

Los roles y evidencias deberán permitir esa segregación. Los asientos se generarán solo a partir de una nómina aprobada y una regla validada.

## 10. Contabilidad General

El PCI No. 4 establece que las operaciones se registren diariamente cuando se producen, que el cierre se realice oportunamente, que existan procedimientos de salvas periódicas y que se emita al cierre de cada período el Balance de Comprobación de Saldos por cuentas/subcuentas, firmado por el responsable, junto con las proformas correspondientes.

Capacidades necesarias:

- Bandeja de documentos y hechos pendientes de contabilizar.
- Alertas de operaciones no registradas oportunamente.
- Balance de comprobación por cuenta/subcuenta.
- Evidencia de revisión y firma/autorización según el procedimiento aceptado.
- Cierre mensual y anual con controles previos.
- Respaldo periódico y evidencia de ejecución.
- Exportación de informes y formatos requeridos por la entidad y autoridades.

La firma, el cuño, la conservación y la validez de evidencia electrónica requieren validación jurídica y de certificación. No se presume que una imagen de firma o el nombre de usuario equivalgan a la formalidad exigida.

## 11. Pruebas de aceptación transversales

1. Un usuario sin permiso no puede acceder a un módulo ni ejecutar acciones fuera de su alcance.
2. El custodio de caja no puede aprobar ni contabilizar sus propios movimientos cuando la segregación lo exige.
3. Un cajero no accede a los libros oficiales ni a la base de datos.
4. El usuario contable accede a los registros por la aplicación, pero no a la base de datos subyacente.
5. Los arqueos planificados y sorpresivos generan evidencia, diferencias y responsables.
6. Las alertas detectan cobros no depositados dentro del plazo configurado o autorizado.
7. Un pago no se aprueba ni ejecuta por quien lo prepara cuando la política exige separación.
8. La numeración de facturas no se modifica después de la emisión.
9. Las cuentas de control de clientes/proveedores concilian con auxiliares.
10. Los movimientos físicos de inventario se concilian con documentos y valoración.
11. Las recepciones reflejan cantidades y calidad realmente recibidas.
12. Un faltante/sobrante crea expediente y requiere aprobación.
13. La conciliación bancaria conserva extracto, partidas y responsable.
14. El Balance de Comprobación se emite por cuenta/subcuenta al cierre del período.
15. El cierre detecta documentos primarios pendientes de registro.
16. Las salvas periódicas registran resultado, fecha, versión e integridad.
17. La exportación estadística valida esquema, período, catálogos y errores antes de generar el paquete.
18. La restauración conserva evidencias de control y auditoría.

## 12. Referencias y decisiones pendientes

- Resolución 268/2018 MFP, Gaceta Oficial No. 61 Extraordinaria de 29 de octubre de 2018, PCI No. 4.
- Resolución 60/2011 de la Contraloría General de la República, marco de normas del Sistema de Control Interno citado por el PCI No. 4.
- Resolución 166/2017 MINCOM y Resolución 351/2021 MFP, para certificación según sujeto y alcance.
- Resolución 14/2007 MFP, modelos contables y datos obligatorios, cuya vigencia y adecuación deben comprobarse.
- Decreto-Ley 98/2024 y disposiciones de ONEI sobre el Sistema de Información Estadística Nacional.
- Resolución ONEI 24/2026, SIEN 2026–2027, a comprobar para la obligación y formularios concretos del sujeto.

Decisiones pendientes: vigencia consolidada del PCI No. 4 y sus actualizaciones; procedimientos internos de la entidad; quién puede aprobar y custodiar; formatos y periodicidad de SIGELITE/SIEN; requisitos de firma y conservación; controles compensatorios cuando la plantilla de personal impida segregación completa.

La referencia a SIGELITE en el PCI No. 4 no basta para implementar un adaptador. Se requiere confirmar con la ONEI y la entidad piloto si el sistema, los formularios y el formato de intercambio siguen vigentes en el período correspondiente.
