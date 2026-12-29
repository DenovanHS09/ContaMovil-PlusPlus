# Especificación funcional de permisos y segregación de funciones contables

> Documento complementario del núcleo contable y de la arquitectura LAN. Define el modelo de autorización y controles funcionales para la primera versión. No asigna cargos reales ni sustituye la matriz de responsabilidades de la entidad piloto.

**Estado:** diseño funcional preliminar.  
**Principio:** los permisos son capacidades verificadas por el servicio autoritativo y limitadas por un alcance explícito.

## 1. Objetivo

Proteger los registros y procesos contables mediante usuarios individuales, roles configurables, permisos por acción y alcance organizativo, separación de funciones, autorizaciones temporales y auditoría.

La interfaz puede ocultar acciones no permitidas para mejorar la experiencia, pero esa medida no es seguridad suficiente. Cada operación se validará nuevamente en el servidor, en el momento de ejecutarse.

## 2. Elementos del modelo

- **Usuario:** identidad individual, estado, credenciales y datos mínimos de identificación.
- **Rol:** conjunto nombrado de permisos, sin implicar un cargo laboral específico.
- **Permiso:** acción concreta sobre un recurso (por ejemplo, journal.post, period.reopen).
- **Asignación:** relación de usuario con rol, organización y alcance.
- **Alcance:** conjunto de objetos sobre los que puede actuar: organización, unidad, período, almacén, caja/cuenta, centro de costo o documento.
- **Delegación:** autorización temporal y limitada otorgada por responsable facultado.
- **Aprobación:** decisión registrada sobre una operación específica, con actor, fecha, motivo y evidencia.
- **Sesión/dispositivo:** contexto autenticado desde el que se solicita la operación.
- **Evento de auditoría:** evidencia de concesión, uso, rechazo, cambio o revocación de permisos.

No se asumirá que el usuario administrador de la instalación posee automáticamente autorización para contabilizar, aprobar cierres o consultar todos los datos de negocio. La administración técnica y la responsabilidad contable son funciones distintas.

## 3. Catálogo inicial de permisos

Los códigos son identificadores funcionales propuestos; podrán cambiar antes de congelar la API.

| Área | Permisos propuestos |
|---|---|
| Usuarios | user.read, user.create, user.update, user.disable |
| Roles | role.read, role.create, role.update, role.assign |
| Catálogo | account.read, account.create, account.update, account.deactivate, account.import, account.export, account.approve_changes |
| Comprobantes | voucher.read, voucher.create, voucher.update_draft, voucher.submit, voucher.review, voucher.approve, voucher.reject, voucher.post, voucher.void_draft |
| Asientos | journal.read, journal.post_manual, journal.reverse, journal.adjust, journal.export |
| Reglas | rule.read, rule.create_draft, rule.simulate, rule.review, rule.approve, rule.activate, rule.suspend |
| Períodos | period.read, period.open, period.close_prepare, period.close_approve, period.close_execute, period.reopen_request, period.reopen_approve, period.reopen_execute |
| Conciliación | reconciliation.read, reconciliation.prepare, reconciliation.review, reconciliation.approve, reconciliation.resolve_difference |
| Informes | report.read, report.export, report.issue, report.reissue, report.consolidate |
| Auditoría | audit.read, audit.export, audit.review |
| Respaldo | backup.create, backup.restore_request, backup.restore_approve, backup.restore_execute |

El catálogo deberá ser extensible y permitir permisos específicos de cada dominio operativo. No se utilizarán permisos genéricos como admin=true para omitir los controles de negocio.

## 4. Alcance de las asignaciones

Una asignación podrá limitarse por:

- Instalación.
- Organización jurídica.
- Unidad organizativa o unidad contable.
- Período o ejercicio.
- Almacén.
- Caja o cuenta financiera.
- Centro de costo/proyecto.
- Tipo de documento o rango de operaciones.
- Vigencia temporal.

El alcance efectivo será la intersección de las asignaciones válidas. Un permiso concedido para una UEB no habilita el acceso a otra. La pertenencia a un grupo u OSDE no habilita por sí sola el acceso a los libros de sus entidades subordinadas.

Los cambios de estructura organizativa no ampliarán automáticamente permisos. Se revisarán las asignaciones y sus vigencias conservando el historial.

## 5. Matriz de segregación de funciones

La entidad definirá qué combinaciones deben separarse. Como protección inicial, el sistema deberá poder imponer:

| Proceso | Separación recomendada |
|---|---|
| Alta/cambio de cuenta | Preparador distinto del aprobador de cambios sensibles |
| Importación de nomenclador | Preparación, revisión de diferencias y aprobación antes de aplicar |
| Regla contable | Autor distinto de quien revisa/aprueba y activa |
| Comprobante manual | Preparador distinto del aprobador/contabilizador cuando la política lo exija |
| Reverso/ajuste | Solicitante distinto del aprobador; motivo y asiento original |
| Cierre de período | Preparador, revisor y ejecutor/aprobador según política |
| Reapertura | Solicitud motivada, aprobación especial y ejecución autorizada |
| Restauración | Solicitante, aprobador y ejecutor separados; acceso de emergencia auditado |
| Informe oficial | Preparación, revisión y emisión cuando se exija certificación interna |

El motor de autorización deberá poder detectar conflicto de funciones en una misma operación y bloquearlo, advertirlo o permitir excepción según política aprobada. Las excepciones serán explícitas, con motivo, alcance, duración y auditoría.

## 6. Ciclo de autorización

1. El usuario inicia una acción autenticada.
2. El servicio identifica recurso, organización y alcance real.
3. Verifica estado de usuario, dispositivo y sesión.
4. Comprueba permiso y asignaciones vigentes.
5. Comprueba estado del documento/período y restricciones de negocio.
6. Verifica segregación, límites y aprobaciones requeridas.
7. Ejecuta la acción bajo la transacción y control de concurrencia definidos.
8. Registra el resultado y evento de auditoría.
9. Devuelve resultado explícito al cliente.

La autorización no se confiará a un permiso cacheado indefinidamente. Los cambios sensibles de rol, asignación, estado de usuario o dispositivo deberán invalidar o reevaluar las sesiones pertinentes.

## 7. Delegaciones y permisos excepcionales

Una delegación debe identificar otorgante facultado, beneficiario, permiso, alcance, inicio, vencimiento, motivo y evidencia. No podrá exceder las facultades del otorgante ni extenderse más allá de la vigencia de estas.

Las delegaciones expiradas se rechazan automáticamente. La revocación será inmediata para nuevas operaciones. Las operaciones ya confirmadas conservan su evidencia y no se revierten por la sola revocación del permiso.

Se podrá definir acceso de emergencia para continuidad, pero deberá:
- Estar limitado a operaciones y tiempo estrictamente necesarios.
- Exigir motivo y autorización definida.
- Generar alerta y evento de auditoría de alta prioridad.
- Ser revisado posteriormente por responsable independiente.
- No permitir borrar ni alterar el rastro de auditoría.

## 8. Usuarios, dispositivos y sesiones

El control de permisos se combinará con los estados definidos en el plan de red local. La autorización se rechazará si el usuario está suspendido/desactivado, el dispositivo revocado o la sesión expirada/revocada.

La vinculación de un dispositivo no otorga por sí sola permisos contables. Un dispositivo puede pertenecer a un usuario, pero las acciones se autorizan por identidad individual y alcance.

No se almacenarán contraseñas en texto claro ni se registrarán tokens o secretos en auditoría. La rotación de credenciales, invalidación de sesiones y recuperación de cuenta se especificarán en el contrato de identidad.

## 9. Auditoría de seguridad y negocio

Se registrarán, al menos:

- Alta, modificación, suspensión y desactivación de usuarios.
- Creación/cambio de roles y permisos.
- Asignación, delegación y revocación de facultades.
- Intentos de acceso fuera de alcance.
- Aprobaciones y rechazos.
- Acciones de contabilización, reverso, ajuste, cierre y reapertura.
- Cambios de reglas y nomenclador.
- Emisión y exportación de informes restringidos.
- Accesos de emergencia y revisiones posteriores.

Cada evento incluirá actor, acción, objeto, alcance, fecha/hora, dispositivo/sesión, resultado, motivo, aprobaciones y referencia de operación. No contendrá credenciales ni datos secretos.

Los eventos de auditoría estarán protegidos contra modificación ordinaria y se conservarán según la política de retención validada.

## 10. Criterios de aceptación

1. Un usuario sin permiso no puede ejecutar la acción aunque manipule la interfaz o la petición.
2. Un permiso limitado a una organización/unidad no permite leer ni modificar otra.
3. Un usuario suspendido, dispositivo revocado o sesión expirada no puede ejecutar operaciones.
4. La expiración de una delegación impide su uso.
5. La revocación de un rol invalida o reevalúa permisos sin demora no autorizada.
6. El sistema detecta combinaciones incompatibles de preparación/aprobación.
7. Una excepción requiere motivo, alcance, vigencia y auditoría.
8. El administrador técnico no obtiene automáticamente permiso para aprobar o contabilizar.
9. Las acciones contables críticas conservan identidad del actor y sus aprobaciones.
10. La restauración no reactiva usuarios, dispositivos ni sesiones revocados.
11. Los informes y exportaciones respetan filtros de seguridad en el servidor.
12. Los registros de auditoría no contienen contraseñas, tokens ni claves.
13. Dos solicitudes concurrentes no permiten superar límites de autorización o aprobación.
14. La política puede modificarse sin reescribir la historia de permisos y acciones anteriores.

## 11. Decisiones pendientes de la entidad piloto

- Cargos, áreas y responsabilidades reales.
- Combinaciones de funciones que deben separarse obligatoriamente.
- Límites monetarios y niveles de aprobación.
- Facultades de cada unidad y alcance de usuarios.
- Delegaciones permitidas y procedimiento de emergencia.
- Retención y revisión de auditoría.
- Requisitos de firma, sello y evidencia de aprobación.
- Quién administra usuarios y quién valida responsabilidades contables.

Estas decisiones se parametrizarán tras recibir la matriz aprobada de la entidad. El modelo de permisos y sus verificaciones técnicas puede especificarse sin inventar los cargos ni las facultades reales.
