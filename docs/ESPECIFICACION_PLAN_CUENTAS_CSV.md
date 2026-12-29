# Especificación funcional: nomencladores y planes de cuentas CSV

**Estado:** especificación funcional preliminar.  
**Dependencias:** Diseño del núcleo de Contabilidad General; perfil normativo; seguridad, auditoría y arquitectura LAN.  
**Límite:** define el intercambio y la validación técnica del catálogo, no un nomenclador oficial cubano ni la autorización para cambiar cuentas de una entidad real.

## 1. Objetivo

Permitir que cada organización utilice su propio plan de cuentas, importe nomencladores desde CSV y exporte su catálogo sin quedar atada a una lista compilada en la aplicación. La importación deberá ser segura, previsible, auditable y no alterará movimientos contables existentes.

El plan de cuentas y el paquete normativo de referencia se mantendrán separados. Una plantilla oficial puede servir como punto de partida, pero el plan efectivo de la entidad será una versión adoptada y aprobada por sus responsables.

## 2. Conceptos y propiedad

- **Paquete normativo:** catálogo publicado por una autoridad para un sujeto y período determinados.
- **Plan de cuentas de la organización:** catálogo adoptado por una organización, posiblemente adaptado dentro de lo permitido.
- **Versión del plan:** instantánea inmutable de códigos, cuentas, jerarquía, naturaleza, vigencias y requisitos analíticos.
- **Cuenta:** identidad interna estable; el código visible puede tener vigencias o correspondencias históricas.
- **Subcuenta/análisis:** niveles o desgloses que exige el nomenclador o la política de la entidad.
- **Importación:** propuesta de una nueva versión, no edición directa del plan activo.
- **Correspondencia:** relación explícita entre cuenta de origen y cuenta destino durante una migración.

El código no será la clave primaria. Se conservará como texto para mantener ceros iniciales, longitud y formatos. No se convertirá a número ni se eliminarán separadores o ceros.

## 3. Formato CSV

El formato de intercambio será UTF-8. La versión inicial del contrato será contamovil-chart-v1. El manifiesto identificará organización/ámbito, nombre del plan, versión, fecha de generación, fuente, cantidad de registros y hash del archivo.

Campos mínimos:

| Campo | Obligatorio | Descripción |
|---|---|---|
| account_code | Sí | Código exacto como texto |
| account_name | Sí | Denominación |
| parent_code | No | Código de la cuenta superior |
| level | Sí | Nivel jerárquico |
| account_type | Sí | Clasificación del catálogo según vocabulario del perfil |
| nature | Sí | Deudora, acreedora u otra clasificación permitida |
| posting_allowed | Sí | Si admite imputaciones |
| active | Sí | Estado de uso |
| valid_from | Sí | Inicio de vigencia |
| valid_to | No | Fin de vigencia |
| requires_third_party | No | Exige tercero |
| requires_document | No | Exige documento auxiliar |
| requires_cost_center | No | Exige centro de costo |
| requires_currency | No | Exige dimensión monetaria |
| requires_analysis | No | Exige análisis/subcuenta |
| description | No | Uso, contenido y notas |
| normative_reference | No | Referencia de norma o política |
| external_id | No | Identificador de catálogo de origen |

Los vocabularios de account_type, nature y valores booleanos se definirán en un contrato versionado. El importador no traducirá ni adivinará valores desconocidos. El usuario podrá elegir delimitador si la detección automática resulta ambigua. Los códigos, cuentas y documentos se tratarán como texto.

## 4. Flujo de importación

1. Seleccionar el archivo y el ámbito de destino.
2. Detectar formato, codificación, separador y versión; informar ambigüedades.
3. Analizar el CSV sin modificar el plan activo.
4. Validar estructura, filas, duplicados y jerarquía.
5. Comparar con la versión activa y clasificar altas, cambios, desactivaciones y conflictos.
6. Mostrar vista previa con detalle por fila y resumen por tipo de cambio.
7. Permitir descargar un informe de errores y advertencias.
8. Exigir aprobación de un usuario con permiso específico.
9. Revalidar que la versión activa no cambió desde la vista previa.
10. Crear la nueva versión de forma atómica.
11. Registrar auditoría, hash, origen, usuario, fecha y resultado.
12. Mantener la versión anterior disponible para consulta y comparación.

La importación no debe bloquear el uso del plan vigente mientras se prepara y valida la propuesta.

## 5. Validaciones estructurales

- Cabecera completa y versión soportada.
- Códigos no vacíos, únicos dentro del plan y conservados exactamente.
- Denominaciones no vacías.
- Nivel coherente con la jerarquía.
- Cuenta superior existente, activa y de nivel compatible.
- Sin ciclos jerárquicos ni autorreferencias.
- Cuentas agrupadoras no imputables.
- Cuentas imputables no pueden tener descendientes incompatibles con la estructura.
- Naturaleza y tipo dentro de los vocabularios admitidos por el perfil.
- Fechas válidas y vigencias no contradictorias.
- Valores booleanos inequívocos.
- Sin filas truncadas, columnas adicionales inesperadas o caracteres de control.
- No se admiten fórmulas, macros, scripts ni instrucciones ejecutables.

## 6. Comparación con el plan vigente

La vista previa clasificará cada fila:

- **Alta:** cuenta nueva sin colisión con una identidad existente.
- **Sin cambios:** misma definición efectiva.
- **Cambio no estructural:** modificación permitida de descripción o metadatos no históricos.
- **Cambio estructural:** cambio de naturaleza, jerarquía, tipo, imputabilidad, vigencia o requisitos analíticos.
- **Desactivación:** cuenta que deja de estar disponible para nuevas imputaciones.
- **Conflicto:** código reutilizado para otra identidad, duplicado, padre incompatible o modificación prohibida.
- **Cuenta protegida:** cuenta con movimientos o referencias históricas cuya modificación afectaría la interpretación del pasado.

Una cuenta con movimientos nunca se borrará, fusionará, reclasificará ni cambiará de identidad automáticamente. La desactivación podrá impedir nuevos apuntes, pero preservará la consulta y los informes históricos. Una sucesora se registrará mediante relación explícita con fecha efectiva, motivo, aprobador y regla de correspondencia; los movimientos antiguos no se trasladarán silenciosamente.

La importación no podrá modificar asientos, saldos, comprobantes, períodos ni reglas de contabilización ya aplicadas.

## 7. Conflictos y resolución

Los conflictos bloqueantes no se resolverán por última escritura gana. El sistema mostrará fila/campo, código, valor del archivo, valor vigente, motivo y consecuencia potencial.

Las soluciones posibles serán corregir el archivo, excluir la fila, definir una correspondencia explícita o preparar una operación administrativa separada. No existirá una opción para forzar cambios sobre cuentas protegidas por movimientos.

Si la versión activa cambia después de generar la vista previa, la propuesta queda obsoleta y debe recalcularse antes de aplicar.

## 8. Exportación

La exportación ofrecerá versión activa completa, diferencias entre versiones, plantilla vacía, informe de cuentas protegidas/inactivas/sucesoras y metadatos de norma, organización, fecha y hash.

La exportación preservará códigos como texto, jerarquía, vigencias y referencias. No incluirá saldos ni datos de movimientos salvo que exista otra exportación expresamente autorizada.

## 9. Seguridad y auditoría

Permisos diferenciados para consultar/exportar, preparar importación, aprobar importación, administrar correspondencias, desactivar cuentas y administrar paquetes normativos.

La misma persona no podrá aprobar su propia importación cuando la política de segregación lo exija. El servidor validará permisos y ámbito organizativo al aplicar la nueva versión.

La auditoría conservará archivo original o paquete, hash, versión de formato, usuario, dispositivo, fecha, cambios propuestos, conflictos, aprobación, versión resultante y errores. El procesamiento limitará tamaño, filas y memoria para proteger dispositivos ARM32.

## 10. Compatibilidad histórica y migraciones

Cada asiento conservará la identidad de cuenta y versión del plan utilizada al contabilizar. Los informes históricos utilizarán la correspondencia que corresponda al período y no sustituirán códigos antiguos por los actuales sin indicarlo.

Una migración entre planes tendrá un proceso propio: copia de seguridad, mapeo, validación, vista previa, conciliación, aprobación, aplicación y prueba de saldos. No es equivalente a importar un CSV sobre el plan activo.

La desactivación de una cuenta no altera su saldo ni impide consultar su historia. Una cuenta sucesora podrá utilizarse para operaciones futuras desde la fecha efectiva aprobada.

## 11. Criterios de aceptación

1. El importador conserva códigos con ceros iniciales y no los convierte en números.
2. Un CSV con códigos duplicados se rechaza con localización de filas.
3. Una jerarquía circular se detecta antes de aplicar cambios.
4. Una cuenta agrupadora no admite imputaciones.
5. Una cuenta con movimientos no puede borrarse ni cambiar de identidad.
6. La modificación de una cuenta protegida exige un procedimiento administrativo separado y trazable.
7. La vista previa muestra altas, cambios, desactivaciones y conflictos.
8. Una propuesta no cambia el plan activo hasta la aprobación.
9. Si el plan activo cambia tras la vista previa, la propuesta debe recalcularse.
10. Un conflicto bloqueante impide aplicar parcialmente el archivo.
11. La importación aplicada genera una nueva versión y conserva la anterior.
12. La exportación puede reconstruir la versión importada, incluyendo jerarquía y metadatos.
13. Una importación repetida e idéntica no crea versiones duplicadas sin necesidad.
14. Un fallo durante la aplicación no deja el plan parcialmente actualizado.
15. El historial identifica origen, hash, aprobador y resultado.
16. Los informes históricos conservan el código y la definición aplicados en su período.
17. El parseo y la vista previa no bloquean la interfaz ni superan límites de memoria acordados para ARM32.
18. La misma batería de validaciones produce resultados equivalentes en la modalidad individual y en el servidor.

## 12. Decisiones pendientes

- Nomenclador y sujeto normativo de la primera entidad piloto.
- Vocabularios exactos de tipos, naturaleza y análisis.
- Campos obligatorios específicos de cada perfil.
- Política para cambios de código y códigos sucesores.
- Tamaño máximo del archivo y número de filas tras pruebas ARM32.
- Formato final del manifiesto y exportación.
- Requisitos jurídicos de conservación y firma de aprobación.
- Posibilidad y reglas de compartir una plantilla entre varias organizaciones.

La especificación permite desarrollar un importador neutral con datos sintéticos, pero no autoriza a distribuir un catálogo oficial sin verificar sus fuentes y su ámbito.
