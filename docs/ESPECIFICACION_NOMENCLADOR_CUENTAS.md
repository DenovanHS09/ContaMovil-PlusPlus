# Especificación funcional del nomenclador de cuentas

> Documento complementario del Plan Maestro y del Diseño del núcleo de Contabilidad General. Define el intercambio CSV del plan de cuentas por organización. No incluye un catálogo oficial ni sustituye la validación normativa de la entidad.

**Estado:** especificación funcional propuesta.  
**Modalidades:** Android individual y red local; contrato reutilizable por Windows cuando se incorpore.

## 1. Objetivo y propiedad

Cada organización contable podrá administrar su propio nomenclador, con versiones y fechas de vigencia. La aplicación podrá ofrecer plantillas verificadas, pero no impondrá un catálogo universal. La identidad interna de la cuenta será estable y distinta de su código visible.

Las UEB no tendrán planes jurídicamente independientes por defecto; la asignación dependerá de la estructura, descentralización contable y autorizaciones de la entidad.

## 2. Formato CSV

- Codificación UTF-8; admitir BOM.
- Delimitadores coma o punto y coma, detectados y confirmados en vista previa.
- Encabezados estables y versión del esquema identificable.
- Códigos e identificadores siempre como texto, conservando ceros iniciales.
- Fechas ISO 8601, formato AAAA-MM-DD.
- Campos con delimitadores, comillas o saltos de línea escapados según RFC 4180.
- Finales de línea CRLF y LF admitidos.
- No interpretar valores según configuración regional del dispositivo.
- No ejecutar fórmulas, macros, scripts ni enlaces.

## 3. Columnas propuestas

| Columna | Obligatoria | Significado |
|---|---|---|
| account_code | Sí | Código visible, siempre texto |
| account_name | Sí | Denominación |
| parent_code | Según jerarquía | Cuenta superior |
| account_level | Recomendado | Nivel, validado contra jerarquía |
| nature | Sí | Naturaleza deudora/acreedora según perfil |
| account_class | Sí | Clasificación del nomenclador |
| account_type | Sí | Tipo de cuenta del perfil |
| is_postable | Sí | Admite apuntes |
| is_active | Sí | Estado propuesto |
| valid_from | Sí | Inicio de vigencia |
| valid_to | No | Fin de vigencia |
| requires_third_party | No | Exige análisis de tercero |
| requires_document | No | Exige documento auxiliar |
| requires_cost_center | No | Exige centro de costo |
| required_dimensions | No | Dimensiones obligatorias en lista versionada |
| currency_policy | No | Política de moneda permitida |
| normative_reference | No | Norma o política interna |
| account_description | No | Uso y contenido |
| external_reference | No | Identificador para correspondencia externa |

Los dominios de naturaleza, clase, tipo, booleanos y política de moneda usarán códigos estables documentados, no traducciones de interfaz. La lista final y los campos obligatorios se cerrarán con el perfil del piloto. Se podrán admitir extensiones con prefijo x_; los campos desconocidos no se descartarán silenciosamente ni se interpretarán como reglas contables.

## 4. Manifiesto e integridad

La exportación completa podrá acompañarse de un manifiesto JSON separado con versión del formato, organización/perfil, versión del catálogo, fecha de exportación, versión de aplicación, número de filas, SHA-256 del CSV, codificación, delimitador y referencias normativas declaradas. El manifiesto verifica integridad y procedencia, pero no constituye firma digital ni certificación.

## 5. Exportación

Se permitirá seleccionar organización, versión, fecha de referencia y alcance. La exportación incluirá encabezados, versión del esquema, códigos exactos, jerarquía, atributos, vigencia, estado y referencias disponibles. No incluirá saldos, terceros ni movimientos; esos datos pertenecen a procesos separados.

Exportar una versión sin cambios y volver a importarla deberá producir una vista previa sin diferencias funcionales. Los campos internos no editables se excluirán o marcarán explícitamente.

## 6. Flujo de importación

1. Seleccionar organización y plan de destino.
2. Seleccionar archivo y detectar codificación, delimitador, esquema y encabezados.
3. Validar sintaxis y tipos sin escribir datos.
4. Resolver cuentas existentes por identidad estable o combinación inequívoca de código y ámbito.
5. Validar jerarquía, vigencias, naturaleza, tipos y restricciones.
6. Detectar altas, cambios, desactivaciones, ausencias y conflictos.
7. Mostrar resumen y detalle de diferencias.
8. Exigir confirmación de usuario autorizado.
9. Aplicar como nueva versión mediante operación atómica.
10. Registrar auditoría y mostrar resultado.

La vista previa indicará que aún no se han modificado datos. Cancelar no tendrá efectos persistentes. Si se pierde la respuesta tras la confirmación, el resultado se recuperará mediante clave idempotente; no se aplicará dos veces.

## 7. Validaciones e integridad histórica

- Encabezados obligatorios presentes y sin duplicados.
- Códigos no vacíos; detectar duplicados exactos y tras normalización.
- Códigos preservados como texto; no convertirlos a números.
- Padres existentes y jerarquía coherente; rechazar ciclos y autorreferencias.
- Nivel y naturaleza compatibles con las reglas del perfil.
- Cuenta agrupadora no admite apuntes.
- Fechas válidas y vigencias coherentes/no solapadas cuando corresponda.
- Enumeraciones y booleanos pertenecen al catálogo permitido.
- Aplicar límites de tamaño, filas y longitud adecuados a ARM32.
- No eliminar cuentas con apuntes, saldos, documentos o referencias históricas.
- No cambiar identidad interna de cuentas existentes.
- Cambios de código con movimientos se bloquean; se propone cuenta sucesora y correspondencia.
- Cambios de naturaleza, clasificación, imputabilidad o dimensiones exigen evaluación y aprobación.
- La desactivación comprueba movimientos, reglas y documentos pendientes.
- La importación nunca reescribe apuntes, saldos ni reglas históricas.

## 8. Clasificación de diferencias

| Diferencia | Resultado |
|---|---|
| Cuenta nueva válida | Alta en nueva versión |
| Cambio de nombre/descripción | Cambio versionado |
| Cambio de código sin movimientos ni dependencias | Revisión y correspondencia |
| Cambio de código con movimientos | Bloqueo; crear sucesora y migración controlada |
| Cuenta ausente en el CSV | No se elimina automáticamente |
| Desactivación sin dependencias | Propuesta de desactivación |
| Desactivación con movimientos/dependencias | Bloqueo o revisión |
| Duplicado, ciclo o padre ausente | Error bloqueante |
| Cuenta oficial modificada por plantilla | Comparación normativa y aprobación |

Por defecto, la importación será atómica: ante errores bloqueantes no se aplicará ninguna fila. No habrá importación parcial silenciosa.

## 9. Seguridad y auditoría

- Permisos independientes para exportar, importar, aprobar y administrar.
- La vista previa puede realizarla un usuario sin capacidad de confirmar.
- La aplicación de cambios requiere autorización y, cuando corresponda, segundo aprobador.
- En red local, el servidor es autoridad final y repite validaciones al aplicar.
- El archivo se trata como entrada no confiable, con límites y validación estricta.
- Al exportar se neutralizarán celdas que hojas de cálculo interpreten como fórmulas, sin alterar los códigos almacenados.
- La auditoría registra autor, aprobador, fecha, organización, versiones origen/destino, huella, cambios y errores.

## 10. Criterios de aceptación

1. Importación válida crea la versión prevista.
2. Reimportar el mismo archivo produce cero cambios funcionales.
3. Se conservan ceros iniciales y códigos largos.
4. Se detectan duplicados y equivalencias tras normalización.
5. Se rechazan ciclos, padres ausentes y niveles inconsistentes.
6. Cuentas agrupadoras o fuera de vigencia no aceptan apuntes.
7. Vista previa distingue altas, cambios, desactivaciones y conflictos.
8. Cancelar no modifica el catálogo.
9. Una cuenta con movimientos no se elimina ni cambia de identidad.
10. Cambio de código con movimientos queda bloqueado y propone sucesora.
11. Desactivación comprueba reglas y documentos pendientes.
12. Error bloqueante impide aplicación parcial.
13. Exportación e importación de una misma versión no producen diferencias.
14. Se conservan versiones históricas y consultas a fecha.
15. Dos usuarios concurrentes no aplican cambios incompatibles.
16. El servidor rechaza una vista previa obsoleta si el catálogo cambió.
17. Archivos excesivos/maliciosos se rechazan sin agotar recursos.
18. Auditoría identifica autor, aprobador y versión aplicada.

## 11. Decisiones pendientes

- Perfil normativo y catálogo que servirá de primera plantilla.
- Codificación y estructura exacta del nomenclador del piloto.
- Dimensiones obligatorias por cuenta.
- Tamaño máximo de CSV y estrategia de vista previa en ARM32.
- Política de doble aprobación.
- Versión definitiva del esquema y manifiesto.
- Correspondencias con sistemas anteriores autorizados.
- Condiciones de distribución de plantillas oficiales.

El contrato de intercambio puede especificarse e implementarse de forma neutral. Los códigos y plantillas oficiales permanecen fuera de producción hasta validación del perfil de la entidad.



## 12. Versionado del contrato y control de concurrencia

La versión inicial del esquema CSV se identificará con un código estable (por ejemplo, contamovil-chart-v1). El identificador definitivo se congelará junto con los dominios permitidos y las reglas de compatibilidad.

La importación será una propuesta de nueva versión, no una edición directa del catálogo activo. El plan vigente continuará disponible mientras se analiza y aprueba el archivo. Antes de aplicar, el servidor comprobará que la versión base del catálogo no haya cambiado desde la vista previa; si cambió, la propuesta quedará obsoleta y deberá recalcularse.

La aplicación de una versión nueva será atómica. Se conservarán la versión anterior, el archivo fuente o paquete, su huella, el resumen de diferencias, aprobaciones y resultado. Una importación idéntica no deberá generar versiones duplicadas innecesarias.

Cada asiento conservará la identidad de la cuenta y la versión del plan utilizadas al contabilizar. Los informes históricos no sustituirán códigos antiguos por los actuales sin mostrar la correspondencia aplicable al período.

## 13. Sucesión de cuentas y migración entre planes

Una cuenta con movimientos no se borrará, fusionará, reclasificará ni cambiará de identidad automáticamente. Si debe sustituirse, se creará una cuenta sucesora y una relación explícita con fecha efectiva, motivo, aprobador y tipo de correspondencia. Los apuntes históricos no se trasladarán silenciosamente.

La migración entre planes es un proceso distinto de importar CSV: requiere copia de seguridad, mapeo, validación, vista previa, conciliación de saldos y auxiliares, aprobación, aplicación y pruebas de informes históricos. La importación de un catálogo nunca modifica movimientos contables.

## 14. Rendimiento y equivalencia de modalidades

El análisis, validación y vista previa deberán ejecutarse sin bloquear la interfaz ni superar los límites de memoria acordados para ARM32. Se establecerán límites de tamaño, filas, longitud de campos y tiempo de procesamiento mediante pruebas con catálogos representativos.

La misma batería de validaciones deberá producir resultados equivalentes en Android individual y en el servidor de red local. La autoridad final de aplicación en red local corresponde al servidor; una propuesta preparada con una versión obsoleta no podrá confirmarse.

