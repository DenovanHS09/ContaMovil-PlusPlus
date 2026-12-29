# Especificación funcional del nomenclador de cuentas y CSV

> Documento complementario del Plan Maestro y del Diseño del núcleo de Contabilidad General. Define el comportamiento esperado para administrar e intercambiar nomencladores. No incorpora un catálogo oficial ni sustituye la validación del perfil normativo de la entidad.

**Estado:** especificación funcional preliminar.  
**Prioridad:** núcleo contable.  
**Modalidad:** Android individual y red local; el mismo contrato deberá servir a Windows cuando se incorpore.  
**Principio:** el nomenclador pertenece a la organización contable y tiene versiones con vigencia.

## 1. Objetivo

Permitir que cada organización utilice su propio plan de cuentas, cargue un nomenclador desde CSV, exporte su catálogo y controle los cambios sin perder historia ni alterar cuentas que ya tengan movimientos.

La aplicación podrá ofrecer plantillas normativas verificadas como punto de partida, pero nunca impondrá un catálogo único e inmutable a todas las entidades. Una plantilla oficial deberá identificar sujeto, fuente, versión y vigencia.

## 2. Propiedad y alcance

- Cada plan de cuentas pertenece a una organización contable y a un perfil normativo determinado.
- El catálogo podrá tener varias versiones con fechas de vigencia, pero solo una versión aplicable por organización y fecha para el ámbito correspondiente.
- El identificador interno de cuenta será estable y distinto del código visible.
- El código se almacenará como texto para conservar ceros iniciales, longitud y formato.
- Los subcódigos de análisis creados por la entidad deberán distinguirse de cuentas oficiales y de dimensiones auxiliares.
- Las UEB no tendrán planes jurídicamente independientes por defecto: la asignación de plan y facultades dependerá de la estructura y autorizaciones de la entidad.

## 3. Formato CSV de intercambio

### 3.1 Reglas generales

- Codificación UTF-8; se admitirá BOM al importar.
- Primera fila con encabezados obligatorios.
- Se admitirán delimitadores coma y punto y coma; el importador detectará el delimitador y permitirá confirmarlo en la vista previa.
- Los campos con delimitadores, comillas o saltos de línea se escaparán conforme a RFC 4180.
- Los finales de línea CRLF o LF serán aceptados.
- No se interpretarán códigos, identificadores, fechas ni valores booleanos según formato regional del dispositivo.
- El archivo incluirá una versión de esquema en metadatos o en una cabecera de control acordada; el formato elegido se documentará y no dependerá del nombre del archivo.

### 3.2 Columnas propuestas

| Columna | Obligatoria | Significado |
|---|---|---|
| account_code | Sí | Código visible, tratado siempre como texto |
| account_name | Sí | Denominación de la cuenta |
| parent_code | No | Código de la cuenta superior; vacío solo para raíz |
| account_level | No | Nivel esperado; se valida contra la jerarquía |
| nature | Sí | Naturaleza deudora/acreedora u otra clasificación validada del perfil |
| account_class | Sí | Clasificación dentro del nomenclador/perfil |
| account_type | Sí | Tipo de cuenta según catálogo de tipos del perfil |
| is_postable | Sí | Indica si admite apuntes |
| is_active | Sí | Estado propuesto en esta versión |
| valid_from | Sí | Inicio de vigencia ISO 8601, año-mes-día |
| valid_to | No | Fin de vigencia; vacío significa sin fecha de fin declarada |
| requires_third_party | No | Requiere análisis de tercero |
| requires_document | No | Requiere referencia documental |
| requires_cost_center | No | Requiere centro de costo |
| required_dimensions | No | Lista de dimensiones en formato de lista versionado |
| currency_policy | No | Política de moneda permitida, según catálogo validado |
| normative_reference | No | Identificador de fuente normativa o política interna |
| account_description | No | Uso/contenido o explicación aprobada |
| external_reference | No | Identificador externo estable para correspondencia de sistemas |

La lista final de columnas, dominios permitidos y campos obligatorios se cerrará con el perfil normativo del piloto. Los valores de nature, account_class, account_type, booleanos y currency_policy usarán códigos estables documentados, no traducciones de interfaz.

### 3.4 Manifiesto de integridad y extensiones

La exportación completa podrá acompañarse de un manifiesto JSON separado que identifique la versión del formato, organización y perfil, versión del catálogo, fecha de exportación, versión de aplicación, cantidad de registros, huella SHA-256 del CSV, codificación, delimitador y referencias normativas declaradas. El manifiesto permitirá comprobar integridad y procedencia; no constituye firma digital ni certificación.

Se podrán admitir columnas de extensión con prefijo x_ si el perfil de importación las declara. Las extensiones desconocidas no se interpretarán como reglas contables ni se descartarán silenciosamente: se conservarán como metadatos solo cuando la organización lo permita. Los datos importados se tratarán siempre como contenido no confiable.

### 3.3 Ejemplo ilustrativo no oficial

El siguiente ejemplo muestra únicamente la forma del archivo; los códigos y nombres son ficticios y no constituyen un nomenclador contable cubano:

    account_code,account_name,parent_code,account_level,nature,account_class,account_type,is_postable,is_active,valid_from,valid_to
    1000,ACTIVO,,1,DEBIT,ASSET,GROUP,false,true,2027-01-01,
    1001,Efectivo,1000,2,DEBIT,ASSET,DETAIL,true,true,2027-01-01,

El ejemplo no deberá utilizarse como plantilla de producción ni para generar asientos.

## 4. Exportación

La exportación permitirá seleccionar organización, versión, fecha de referencia y alcance (catálogo completo o cuentas activas, si la política lo permite). Incluirá:

- Encabezados y versión de esquema.
- Códigos conservados exactamente como texto.
- Jerarquía y atributos configurados.
- Vigencia y estado.
- Referencias normativas/políticas disponibles.
- Identificador externo, si existe y puede exportarse.
- Fecha, organización y versión del plan en metadatos.

La exportación será reproducible: exportar una versión sin cambios y volver a importarla deberá producir una previsualización sin diferencias funcionales. Los campos calculados o internos no editables se marcarán o excluirán explícitamente para evitar que el usuario los modifique por accidente.

## 5. Flujo de importación

1. Seleccionar organización y plan de cuentas de destino.
2. Seleccionar archivo CSV.
3. Detectar codificación, delimitador, esquema y encabezados.
4. Validar sintaxis y tipos sin escribir datos.
5. Resolver cuentas existentes mediante clave estable del catálogo o combinación inequívoca de código y ámbito.
6. Validar jerarquía, cuentas superiores, vigencias, naturaleza, tipos y restricciones.
7. Detectar altas, cambios, desactivaciones, cuentas desconocidas y conflictos.
8. Mostrar resumen y detalle de diferencias antes de aplicar.
9. Exigir confirmación de usuario autorizado.
10. Aplicar como una operación controlada, registrar auditoría y crear nueva versión del plan.
11. Mostrar resultado, errores y referencia de la versión creada.

La vista previa deberá indicar explícitamente que todavía no se han modificado datos. Cancelar antes de confirmar no tendrá efectos persistentes.

## 6. Validaciones

### 6.1 Estructura

- Encabezados obligatorios presentes y sin duplicados.
- Columnas desconocidas identificadas; el comportamiento será definido por versión de esquema.
- Códigos no vacíos, sin espacios invisibles ni conversiones numéricas.
- Duplicados exactos y duplicados tras normalización detectados.
- Fechas válidas, rangos coherentes y vigencias no solapadas cuando corresponda.
- Valores booleanos y enumeraciones pertenecientes al catálogo permitido.
- Límites de tamaño, filas y longitud para proteger memoria y rendimiento en ARM32.

### 6.2 Jerarquía

- Toda cuenta hija referencia una cuenta superior existente en el archivo o en el plan de destino.
- No se permiten ciclos ni autorreferencias.
- Los niveles deben ser coherentes con la jerarquía.
- Una cuenta agrupadora no recibe apuntes.
- Una cuenta imputable no puede tener descendientes activos incompatibles con la política del perfil.
- La naturaleza y clasificación de la hija deben ser compatibles con las reglas del plan.
- La profundidad máxima y estructura de códigos se definirán por nomenclador, no por una suposición universal.

### 6.3 Integridad histórica

- No se elimina una cuenta que tenga apuntes, saldos, documentos o referencias históricas.
- No se cambia la identidad interna de una cuenta existente.
- El cambio de código de una cuenta con movimientos se bloqueará en la primera versión; se propondrá una cuenta sucesora y relación de correspondencia.
- La desactivación de cuenta con movimientos se permitirá solo si no deja operaciones futuras inválidas y existe sustitución/configuración para los usos que la requieran.
- Cambios en naturaleza, clasificación, imputabilidad o requisitos analíticos de cuentas con movimientos requerirán evaluación de impacto y aprobación; no se aplicarán silenciosamente.
- El importador no reescribirá apuntes, saldos ni reglas históricas.
- Una cuenta con documentos pendientes o reglas activas puede tener dependencias aunque aún no tenga movimientos; estas también se comprobarán.

## 7. Clasificación de diferencias

| Diferencia | Resultado propuesto |
|---|---|
| Cuenta nueva válida | Alta en nueva versión |
| Cambio de nombre/descripción | Cambio versionado, con historial |
| Cambio de código sin movimientos ni referencias | Requiere confirmación y registro de correspondencia |
| Cambio de código con movimientos | Bloqueo; crear sucesora y proceso controlado |
| Cuenta que desaparece del CSV | No se elimina; se informa como no incluida |
| Desactivación explícita de cuenta sin dependencias | Propuesta de desactivación |
| Desactivación con movimientos o dependencias | Bloqueo o revisión obligatoria |
| Cuenta duplicada o jerarquía cíclica | Error bloqueante |
| Código desconocido o naturaleza incompatible | Error o conflicto según perfil |
| Cuenta oficial modificada por plantilla nueva | Comparación normativa y aprobación explícita |

Por defecto, la importación será atómica: si hay errores bloqueantes, no se aplicará ninguna fila. No habrá importación parcial silenciosa. Una futura modalidad de importación parcial requeriría diseño, autorización y reporte específico.

## 8. Seguridad y autorización

- Permiso independiente para exportar, importar, aprobar y administrar nomencladores.
- La vista previa puede ser realizada por un usuario sin capacidad de confirmar, si la política de la entidad lo permite.
- La aplicación de cambios requiere autorización y, cuando corresponda, aprobación por segundo responsable.
- En red local, el servidor será la autoridad final y repetirá las validaciones al aplicar.
- El archivo importado se tratará como entrada no confiable: límites de tamaño, validación estricta y protección frente a fórmulas ejecutables al exportar.
- Las exportaciones CSV neutralizarán celdas que comiencen con caracteres que hojas de cálculo interpreten como fórmulas, sin alterar los códigos contables almacenados.
- La auditoría registrará autor, aprobador, fecha, organización, versión origen/destino, huella del archivo, resumen de cambios y errores.

## 9. Pruebas de aceptación

1. Importar catálogo válido crea la versión prevista.
2. Reimportar la misma versión produce cero cambios funcionales.
3. Se conservan ceros iniciales y códigos largos.
4. Se detectan duplicados exactos y equivalentes por normalización.
5. Se rechazan ciclos, padres ausentes y niveles inconsistentes.
6. Se impide contabilizar en cuentas agrupadoras o fuera de vigencia.
7. La vista previa diferencia altas, cambios, desactivaciones y conflictos.
8. Cancelar la vista previa no modifica el plan.
9. Una cuenta con movimientos no puede eliminarse ni cambiar de identidad.
10. El cambio de código con movimientos queda bloqueado y propone sucesora/correspondencia.
11. La desactivación verifica reglas y documentos pendientes.
12. Un error bloqueante impide aplicar parcialmente el archivo.
13. El archivo exportado vuelve a importarse sin diferencias funcionales.
14. El sistema conserva versión anterior y permite consultar el plan vigente en una fecha histórica.
15. Dos usuarios concurrentes no pueden aplicar cambios incompatibles al mismo plan.
16. En red local, el servidor rechaza una vista previa obsoleta si el plan cambió antes de confirmar.
17. El archivo malicioso o excesivo se rechaza sin agotar recursos del dispositivo.
18. La auditoría permite identificar quién importó, aprobó y aplicó cada versión.

## 10. Decisiones pendientes

- Perfil normativo y catálogo oficial que servirá de primera plantilla.
- Codificación y estructura exacta del nomenclador de la entidad piloto.
- Dimensiones y análisis obligatorios por cuenta.
- Tamaño máximo del CSV y límites adecuados para ARM32.
- Política de doble aprobación.
- Esquema definitivo de metadatos y versión CSV.
- Compatibilidad con exportaciones históricas de ContaMovil y otras herramientas que el usuario autorice.
- Procedimiento de homologación cuando una entidad utilice códigos locales distintos del catálogo base.

Estas decisiones no bloquean el contrato funcional. Los códigos, ejemplos y plantillas oficiales permanecen fuera de producción hasta la validación correspondiente.
