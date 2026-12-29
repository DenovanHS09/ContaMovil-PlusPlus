# Especificación funcional del nomenclador de cuentas contables

> Documento complementario del Plan Maestro. Define el intercambio CSV del plan de cuentas por organización. No incluye un catálogo oficial de cuentas ni sustituye la validación de la entidad.

**Estado:** especificación funcional propuesta; pendiente de validar con el formato real del nomenclador de la entidad piloto.

## 1. Objetivo

Permitir que cada organización utilice su propio plan de cuentas, importándolo y exportándolo en un formato abierto y verificable. La importación no depende de un catálogo universal compilado en la aplicación ni altera registros históricos. Siempre se ejecuta con vista previa y confirmación; no se realizan fusiones automáticas ni borrados destructivos.

## 2. Formato de archivo

- CSV UTF-8; se acepta BOM UTF-8.
- Delimitador coma por defecto; se podrá detectar punto y coma o tabulador y pedir confirmación si hay ambigüedad.
- Encabezados en primera fila, con nombres de campos estables.
- Códigos de cuenta y subcuenta se tratan siempre como texto para preservar ceros iniciales.
- Fechas ISO 8601 (AAAA-MM-DD).
- Se rechazan fórmulas de hojas de cálculo y contenido ejecutable.
- Se aplican reglas de escape de comillas y separadores compatibles con RFC 4180.

## 3. Esquema lógico

| Campo | Obligatorio | Uso |
|---|---|---|
| account_code | Sí | Código completo, preservado como texto |
| account_name | Sí | Denominación oficial/configurada |
| parent_code | Según jerarquía | Cuenta superior; vacío para raíz |
| level | Sí | Nivel jerárquico declarado |
| account_type | Sí | Clasificación: activo, pasivo, patrimonio, ingreso, gasto u otra clase autorizada |
| account_class | Según perfil | Clasificación normativa/funcional del nomenclador |
| currency_policy | No | Política de moneda permitida según perfil |
| required_dimensions | No | Dimensiones analíticas obligatorias según catálogo versionado |
| external_reference | No | Identificador externo estable para correspondencia con otro sistema |
| normal_balance | Sí | Deudor o acreedor según perfil |
| posting_allowed | Sí | Indica si admite imputación |
| status | Sí | Activa o inactiva |
| valid_from / valid_to | Recomendado/opcional | Vigencia |
| requires_third_party | No | Requiere auxiliar de tercero |
| requires_document | No | Requiere documento auxiliar |
| requires_cost_center | No | Requiere centro de costo |
| requires_currency | No | Requiere análisis por moneda |
| requires_quantity | No | Requiere análisis por cantidad |
| description | No | Uso/contenido y observaciones |
| normative_profile | Recomendado | Identificador del perfil normativo |
| source_reference | Recomendado | Norma, manual o acto interno que respalda la cuenta |

Se permitirán campos de extensión con prefijo x_. Las extensiones desconocidas se conservarán como metadatos solo si la organización las habilita; no se interpretarán como reglas contables. El código de cuenta será único dentro del catálogo y período de vigencia. El nombre no será identificador.

## 4. Manifiesto y versión del paquete

La exportación completa podrá incluir un manifiesto JSON separado con versión del formato, identificador de organización/perfil, versión del catálogo, fecha de exportación, versión de aplicación, cantidad de filas, SHA-256 del CSV, codificación, delimitador, referencias normativas y estado de validación. El manifiesto comprueba integridad y procedencia, pero no constituye firma digital ni certificación.

## 5. Flujo de importación

1. Seleccionar el CSV y mostrar nombre, tamaño y codificación detectada.
2. Analizar encabezados, delimitador y formato sin modificar la base de datos.
3. Permitir mapear columnas cuando el archivo use otros nombres.
4. Validar filas, jerarquía, códigos, vigencias y relaciones.
5. Comparar con el catálogo activo y versiones históricas.
6. Mostrar altas, actualizaciones, cambios estructurales, desactivaciones, advertencias y conflictos.
7. Por defecto, cualquier conflicto bloqueante impide aplicar el paquete completo. La exclusión voluntaria de filas solo se permitirá si la vista previa demuestra que no rompe jerarquías, perfiles ni dependencias.
8. Solicitar confirmación con resumen de impacto y autorización.
9. Aplicar el paquete como nueva versión en una transacción controlada.
10. Registrar auditoría, huella del archivo, resultado y responsable.
11. Permitir consultar o exportar el informe de importación.

Si se interrumpe antes de confirmar, no debe quedar un catálogo parcialmente aplicado. Si se pierde la respuesta después de confirmar, se recuperará el resultado mediante el identificador idempotente de importación.

## 6. Reglas de validación

### 6.1 Estructura
- Encabezados requeridos presentes y no duplicados.
- No se aceptan filas corruptas, tipos inválidos, longitudes excesivas ni caracteres de control.
- Codificación y delimitador deben interpretarse sin pérdida.
- No se admiten fórmulas ni contenido ejecutable.

### 6.2 Códigos y jerarquía
- Código no vacío, sin espacios invisibles ni caracteres de control.
- Código único dentro del paquete.
- Cuenta superior existente en el paquete o en el catálogo y compatible.
- No se permiten ciclos en la jerarquía.
- El nivel debe concordar con la relación padre/hijo.
- Cuenta agrupadora no puede ser imputable si el perfil lo prohíbe.
- No se infiere la naturaleza contable solo por el prefijo del código.

### 6.3 Vigencia y estado
- La fecha final no puede ser anterior a la inicial.
- No debe haber intervalos incompatibles solapados para el mismo código.
- Una cuenta fuera de vigencia no admite nuevas contabilizaciones.
- Desactivar una cuenta no borra su historial.

### 6.4 Compatibilidad con movimientos
- Una cuenta con movimientos no se elimina.
- No se cambia el identificador interno de una cuenta con apuntes históricos.
- Cambios de código con movimientos requieren versionado, correspondencia histórica y autorización.
- Cambios de naturaleza, clasificación, imputabilidad o requisitos analíticos exigen evaluación de impacto.
- La importación no puede cambiar saldos, apuntes, comprobantes, períodos ni reglas.
- No se reasignan automáticamente apuntes antiguos.

## 7. Clasificación del resultado

- **Altas:** códigos nuevos compatibles.
- **Actualizaciones descriptivas:** nombre, descripción o metadatos sin alterar identidad ni tratamiento.
- **Cambios estructurales:** jerarquía, naturaleza, imputabilidad, vigencia o requisitos analíticos.
- **Desactivaciones:** cuentas que dejan de estar disponibles para operaciones nuevas.
- **Sin cambios:** filas idénticas.
- **Conflictos bloqueantes:** duplicados, ciclos, cambios incompatibles, cuentas con movimientos sujetas a cambio estructural o perfiles contradictorios.
- **Advertencias:** campos opcionales ausentes o metadatos no reconocidos.

Los cambios estructurales requieren aprobación especial. Los conflictos bloqueantes no se aplican hasta corregirse. La importación será atómica por defecto; solo se admitirá excluir filas si el usuario lo solicita expresamente y el subconjunto resultante conserva íntegra la jerarquía y todas las dependencias.

## 8. Exportación

Se permitirá exportar el catálogo vigente, catálogo con cuentas inactivas y vigencias, versiones históricas autorizadas, CSV interoperable con manifiesto e informe de diferencias entre versiones. No se incluirán saldos, terceros ni movimientos; esos datos pertenecen a procesos separados. Se conservarán ceros iniciales, acentos, nombres y jerarquías.

## 9. Seguridad y auditoría

- Solo roles autorizados pueden importar, aprobar o exportar.
- La vista previa no altera datos.
- La aprobación registra usuario, dispositivo, fecha, alcance y versión.
- Se conserva huella del archivo, versión origen/destino, resumen y resultado.
- Los archivos se tratan como datos no confiables; no se ejecutan macros, fórmulas, scripts ni enlaces.
- En red local, la importación se procesa en el nodo autoritativo; un cliente desconectado no aplica su catálogo al servidor.

## 10. Compatibilidad y migración

El formato tendrá versiones. Una versión nueva deberá leer paquetes anteriores compatibles o entregar un informe de migración explícito. Los campos desconocidos no se descartan silenciosamente. Importar un catálogo no autoriza a migrar saldos o movimientos; la migración contable requiere correspondencias, saldos, auxiliares, documentos pendientes y conciliación propios.

## 11. Criterios de aceptación

1. Importar un CSV válido conserva códigos con ceros iniciales.
2. Archivos con coma, punto y coma y BOM no pierden caracteres.
3. Duplicados se detectan antes de aplicar.
4. Cuenta superior inexistente o ciclo bloquean el paquete.
5. Cuenta agrupadora no acepta apuntes.
6. Cuenta inactiva conserva historial y no admite nuevos apuntes.
7. Una cuenta con movimientos no puede borrarse.
8. Cambiar la naturaleza de una cuenta con movimientos genera conflicto bloqueante.
9. La vista previa distingue altas, cambios, desactivaciones y advertencias.
10. Cancelar deja el catálogo intacto.
11. La importación confirmada es atómica y reintentable sin duplicación.
12. El manifiesto permite comprobar huella y número de filas.
13. La exportación reproduce catálogo y jerarquía sin pérdida.
14. La exportación histórica respeta permisos.
15. Los errores identifican fila, campo y motivo sin exponer datos ajenos.
16. El proceso respeta el límite de memoria acordado para ARM32.
17. Dos administradores concurrentes no sobrescriben cambios sin detectar la versión base.
18. La importación no altera saldos, asientos ni comprobantes existentes.
19. La exclusión de filas no válidas nunca deja cuentas huérfanas ni reglas apuntando a cuentas ausentes.
20. El catálogo conserva atributos de moneda y dimensiones obligatorias cuando el perfil los requiera.

## 12. Decisiones pendientes

- Convención exacta de códigos y subcuentas de la entidad piloto.
- Campos y jerarquía reales exigidos por el perfil normativo.
- Política de cambios de código y correspondencias.
- Tamaño máximo y estrategia de vista previa en ARM32.
- Si las altas descriptivas requieren doble aprobación.
- Formato del manifiesto y política de autenticidad.
- Campos de análisis obligatorios por cuenta.
- Paquetes oficiales que se podrán distribuir y condiciones de licencia.

El contrato CSV puede implementarse de forma neutral una vez aprobado el modelo de datos. La plantilla normativa y las cuentas incluidas requieren validación del perfil de la entidad.
