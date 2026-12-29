# Especificación funcional del motor de reglas contables

> Documento complementario del Diseño del núcleo de Contabilidad General. Define cómo se preparan, validan, aprueban, versionan, seleccionan y ejecutan reglas contables. No contiene asientos oficiales ni sustituye la validación profesional de las políticas aplicables.

**Estado:** diseño funcional propuesto.  
**Ámbito inicial:** perfiles contables de entidades que operan en Cuba.  
**Principio de seguridad:** ninguna regla no validada podrá contabilizar automáticamente operaciones reales.

## 1. Objetivo y límites

El motor de reglas convierte un hecho económico confirmado por su dominio propietario en una propuesta de reconocimiento contable. Aplica reglas aprobadas y vigentes, verifica restricciones y produce un resultado explicable y trazable.

El motor no:
- Decide por sí solo si un hecho económico ocurrió; esa responsabilidad pertenece al dominio propietario y a sus autorizaciones.
- Sustituye la aprobación humana exigida por la política de la entidad.
- Inventa cuentas, tasas, impuestos, métodos de valoración o criterios de reconocimiento.
- Modifica asientos ya contabilizados al cambiar una regla.
- Ejecuta scripts arbitrarios, SQL proporcionado por usuarios ni código descargado.
- Considera que una regla es legal por haber sido guardada o activada por un administrador.

El motor sí:
- Selecciona la regla válida para organización, perfil, operación y fecha.
- Comprueba que los datos de entrada cumplen las condiciones.
- Calcula líneas propuestas con aritmética exacta.
- Identifica errores, advertencias y necesidades de aprobación.
- Conserva la versión de regla y los datos relevantes utilizados.
- Permite probar reglas con escenarios sintéticos antes de activarlas.

## 2. Separación entre política, regla y ejecución

Se distinguen cuatro niveles:

1. **Marco normativo:** norma, disposición, anexo, ámbito, sujeto, fecha de vigencia y evidencia documental.
2. **Política de la organización:** decisión contable/operativa aprobada por la entidad dentro del marco que le corresponde.
3. **Regla ejecutable:** traducción estructurada de una política a condiciones, cuentas, cálculos, dimensiones y resultados.
4. **Ejecución:** aplicación de una versión de regla a una solicitud concreta, con datos de entrada, resultado, aprobaciones y auditoría.

Una regla deberá enlazar con la política que implementa. La política identificará su responsable y documento de aprobación. Si se trata de un requisito normativo, se vinculará a la referencia y al apartado exacto revisado. El sistema no confundirá norma legal, interpretación profesional y decisión interna.

## 3. Ámbito y precedencia de selección

Cada regla declarará su ámbito explícito:

- Instalación y organización jurídica.
- Perfil normativo y tipo de sujeto.
- Unidad contable, cuando esté habilitada.
- Dominio y tipo de hecho económico.
- Tipo de documento y condición de operación.
- Moneda, segmento o régimen, si son relevantes.
- Fecha efectiva desde/hasta.
- Versión de política y catálogo de cuentas requerido.

La selección no se basará en una jerarquía implícita que permita heredar silenciosamente reglas incompatibles. El orden de resolución será determinista y visible. Una regla más específica podrá sustituir una regla general solo si la política declara expresamente esa relación.

Resultados de selección:
- Una regla única y válida: continuar.
- Ninguna regla válida: bloquear y mostrar que falta configuración.
- Más de una regla válida sin precedencia explícita: bloquear por ambigüedad.
- Regla suspendida, vencida o asociada a un perfil incompatible: no ejecutar.
- Regla cuya versión de catálogo/política no coincide con la organización: bloquear o exigir migración controlada.

No existirá una cuenta predeterminada universal para resolver errores de selección.

## 4. Estructura de una regla

Una versión de regla incluirá, como mínimo:

| Grupo | Datos |
|---|---|
| Identidad | ID estable, código legible, nombre, descripción y versión |
| Propiedad | Organización propietaria, unidad responsable y administrador funcional |
| Ámbito | Perfil, dominio, operación, documento, condiciones y fechas |
| Referencias | Política aprobada, normas aplicables, evidencia y responsable de validación |
| Dependencias | Versión de catálogo, dimensiones, tasas y parámetros requeridos |
| Condiciones | Predicados explícitos sobre los datos del hecho |
| Cálculos | Base, fórmula declarativa, escala, redondeo y distribución |
| Resultado | Líneas Debe/Haber, cuentas, importes, monedas y dimensiones |
| Control | Requisitos de soporte, revisión, aprobación y límites |
| Pruebas | Casos, entradas sintéticas y resultados esperados aprobados |
| Auditoría | Autor, revisor, aprobador, fechas, motivo y huella de contenido |

Una versión aprobada será inmutable. Cualquier modificación genera una versión nueva con relación a la anterior y explicación del cambio.

## 5. Cálculos y lenguaje de reglas

El diseño favorecerá un formato declarativo limitado, tipado y validable. Las operaciones permitidas deberán ser conocidas: comparaciones, condiciones AND/OR, selección por categoría, sumas, multiplicaciones, porcentajes, prorrateos, conversión con tasa identificada y redondeo según política.

No se permitirá:
- Evaluar código libre o expresiones arbitrarias.
- Ejecutar llamadas de red o leer archivos desde una regla.
- Ejecutar SQL generado por la regla.
- Modificar directamente la base de datos.
- Consultar datos fuera del alcance de la organización.
- Cambiar el resultado después de aprobado sin generar nueva versión.

Las fórmulas tendrán tipos definidos: importe, cantidad, porcentaje, tasa, fecha, moneda y dimensión. Se rechazará una operación entre tipos incompatibles. La precisión intermedia y el punto de redondeo estarán definidos por la política y no dependerán del dispositivo cliente.

La implementación concreta del lenguaje, su parser y su almacenamiento se decidirán en la especificación técnica. Hasta entonces, los ejemplos serán estructuras conceptuales y no código ejecutable.

## 6. Validación de una regla antes de aprobarla

La validación comprobará al menos:

1. Identidad, propietario y ámbito completos.
2. Fechas de vigencia válidas y sin solapamiento ambiguo.
3. Perfil normativo compatible con el sujeto.
4. Política aprobada y fuente/evidencia identificadas.
5. Cuentas existentes, imputables, vigentes y compatibles.
6. Dimensiones requeridas y tipos correctos.
7. Fórmulas y bases de cálculo definidas.
8. Moneda, tasa, fecha y fuente cuando proceda.
9. Equilibrio del asiento en la moneda de registro aplicable.
10. Redondeo explícito y diferencias tratadas.
11. Requisitos de aprobación y soporte.
12. Casos de prueba suficientes para escenarios ordinarios y excepcionales.
13. Ausencia de duplicidad o ambigüedad con otras reglas del mismo ámbito.
14. Compatibilidad con las versiones de catálogo, dominio y contrato.

Una regla que no supere una validación bloqueante no podrá aprobarse. Las advertencias no bloqueantes deberán justificarse y quedar registradas por el revisor.

## 7. Ciclo de vida y gobierno

Estados propuestos:

- **Borrador:** editable por su autor.
- **En revisión:** congelado para revisión.
- **Observado:** devuelto con motivos y correcciones necesarias.
- **Aprobado:** validado por responsables autorizados, pendiente de vigencia.
- **Programado:** aprobado con fecha futura de activación.
- **Activo:** elegible para nuevas solicitudes dentro de su ámbito.
- **Suspendido:** temporalmente no seleccionable; requiere causa y responsable.
- **Sustituido:** una versión posterior lo reemplazó desde una fecha efectiva.
- **Retirado:** no se utiliza para nuevas operaciones, pero conserva historia.

La aprobación podrá requerir dos personas distintas: autor/preparador y revisor/aprobador. El administrador técnico no tendrá automáticamente permiso para validar contenido contable.

Las reglas críticas (cierre, impuestos, moneda, depreciación, inventario, cuentas transitorias, provisiones) requerirán aprobación reforzada según política. La entidad definirá los cargos y límites reales.

## 8. Activación, vigencia y operaciones históricas

La fecha efectiva del hecho económico determinará la regla candidata conforme a la política y al marco normativo. La fecha de creación de la regla no sustituye su vigencia.

Al activar una nueva versión:
- Se registra la fecha/hora de activación y la fecha efectiva autorizada.
- Se valida que no exista solapamiento no permitido.
- Se identifica qué operaciones futuras quedan afectadas.
- Se conserva la versión anterior para reproducir resultados históricos.
- No se recalculan ni modifican asientos existentes.

Si se detecta un error después de activar una regla, se suspende su uso futuro mediante procedimiento autorizado, se determina el conjunto de operaciones afectadas y se genera un plan de corrección. Los asientos contabilizados se corrigen mediante reversos, ajustes o reexpresión aprobada, nunca editando el resultado original.

## 9. Simulación y banco de pruebas

Antes de aprobar una regla deberá ejecutarse una simulación con casos sintéticos que cubran:

- Caso ordinario y límites de importes/cantidades.
- Operación parcial, anticipada o con diferencias.
- Documento anulado, rechazado o duplicado.
- Fecha anterior, dentro y posterior a la vigencia.
- Período abierto, en cierre y cerrado.
- Cuenta inactiva o sin dimensión obligatoria.
- Moneda original distinta de la moneda de registro.
- Tasa ausente, vencida o no autorizada.
- Redondeo, prorrateo y diferencia residual.
- Reintento idempotente y concurrencia.
- Reverso total/parcial y documento de corrección.
- Permiso insuficiente y organización/unidad incorrecta.

El banco de pruebas conservará entrada, versión de regla, salida esperada, salida calculada, diferencias, revisor y aprobación. Los resultados esperados de reglas contables oficiales deberán provenir de un especialista y de la documentación de la entidad piloto.

Una simulación satisfactoria demuestra consistencia de la regla con los casos introducidos; no certifica por sí sola su legalidad.

## 10. Ejecución en línea y resultado explicable

La ejecución recibirá la solicitud de contabilización descrita en el diseño del núcleo. El motor devolverá:

- Regla y versión seleccionadas.
- Política y perfil normativo aplicados.
- Cuentas y versiones utilizadas.
- Cálculos, bases, tasas y redondeos.
- Dimensiones asignadas.
- Advertencias, errores y controles superados.
- Aprobaciones requeridas y estado.
- Identificador de comprobante/asiento cuando se confirme.

El resultado explicable estará disponible para usuarios autorizados y auditores. No expondrá información de otras organizaciones ni detalles técnicos sensibles.

El motor no confirma el hecho operativo ni contabiliza por el solo hecho de generar una propuesta. La confirmación final sigue el flujo transaccional e idempotente definido por Contabilidad General y el servicio autoritativo en red local.

## 11. Versiones dependientes y compatibilidad

Una regla puede depender de:
- Versión del nomenclador.
- Versión de la política contable.
- Perfil normativo.
- Contrato de dominio y esquema de entrada.
- Tabla de monedas y tasas autorizadas.
- Dimensiones y catálogos auxiliares.
- Calendario y política de períodos.

La versión de regla registrará estas dependencias. Una actualización incompatible bloqueará la ejecución hasta migrar o aprobar una versión compatible. No se aplicará automáticamente una regla a una cuenta que cambió de identidad, naturaleza o vigencia.

Las migraciones de reglas serán explícitas, auditadas y probadas. Los datos históricos conservarán referencias a las versiones anteriores.

## 12. Seguridad y auditoría

Permisos diferenciados para crear, editar borradores, enviar a revisión, aprobar, programar, activar, suspender, retirar y consultar resultados. El alcance se limita por organización y unidad autorizada.

La auditoría conservará:
- Identidad del actor y dispositivo.
- Acción y objeto.
- Versión anterior/nueva y huella del contenido.
- Motivo y evidencia.
- Fecha de solicitud, aprobación y activación.
- Resultado de validaciones y pruebas.
- Operaciones contabilizadas con esa versión.
- Suspensión, sustitución y correcciones posteriores.

La auditoría no se modificará mediante operaciones ordinarias. El acceso a resultados y soportes respetará los permisos del dominio de origen.

## 13. Integración con el resto del sistema

Los módulos operativos envían hechos, no reglas privadas ni asientos finales. El motor:
1. Valida la identidad y la versión del hecho.
2. Selecciona regla según ámbito y fecha.
3. Comprueba catálogo, período, permisos y datos.
4. Genera propuesta contable.
5. Solicita revisión/aprobación si procede.
6. Confirma mediante el mecanismo transaccional del núcleo.
7. Devuelve el resultado idempotente al dominio de origen.

Los módulos podrán consultar el estado, pero no podrán modificar la regla ni el asiento. La misma operación no podrá generar efectos contables por dos rutas distintas.

## 14. Criterios de aceptación

1. Una regla sin fuente/política aprobada no puede activarse para contabilización automática.
2. Dos reglas solapadas sin precedencia explícita se detectan y bloquean.
3. Si no existe regla, la operación no se contabiliza mediante una cuenta genérica.
4. Una regla no puede utilizar cuentas no imputables, inactivas o fuera de vigencia.
5. Una regla con fórmula incompatible o redondeo no definido se rechaza.
6. Una regla aprobada es inmutable; un cambio crea otra versión.
7. Una operación histórica conserva la versión que produjo su asiento.
8. Una regla futura no se aplica antes de su fecha efectiva.
9. Suspender una regla impide nuevas ejecuciones, sin borrar resultados anteriores.
10. La simulación detecta asientos desequilibrados y diferencias esperadas.
11. Un reintento no duplica la ejecución ni el asiento.
12. Dos solicitudes concurrentes no pueden seleccionar versiones incompatibles ni contabilizar dos veces el mismo origen.
13. La salida permite explicar la cuenta, fórmula, tasa, fuente y versión aplicadas.
14. Un cambio de nomenclador incompatible obliga a revisión/migración.
15. La auditoría identifica quién preparó, revisó, aprobó y activó cada versión.
16. Una regla fiscal o cambiaria se aplica únicamente al sujeto, operación y período incluidos en su ámbito.

## 15. Decisiones pendientes antes de implementación

- Definir perfiles normativos iniciales con documentación de la entidad piloto.
- Aprobar el catálogo de reglas de cada flujo y sus responsables.
- Determinar qué reglas pueden ejecutarse automáticamente y cuáles requieren revisión.
- Aprobar el modelo de doble control y niveles de autorización.
- Elegir el lenguaje declarativo y su esquema de validación.
- Definir cómo se adjuntan y conservan las fuentes normativas y documentos internos.
- Establecer la política de activación, suspensión y corrección de reglas.
- Preparar ejemplos contables y casos esperados aprobados por especialistas.
- Medir rendimiento y memoria del motor en ARM32 y en el nodo servidor elegido.

Estas decisiones no impiden continuar el diseño de contratos neutrales. Sí impiden activar contabilización automática real hasta contar con reglas aprobadas y evidencia suficiente.
