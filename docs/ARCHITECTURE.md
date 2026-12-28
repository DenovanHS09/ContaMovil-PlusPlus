# Arquitectura inicial

## Principios

1. **Android primero.** Windows se evaluará cuando Android esté suficientemente avanzado y estable. Las reglas de dominio evitarán acoplarse a Android para facilitar una futura expansión.
2. **Contabilidad General es el núcleo.** Plan de cuentas, comprobantes, partida doble, períodos, libros y estados financieros constituyen la base del sistema.
3. **Módulos desacoplados.** Facturación, Inventarios, Caja y bancos, Cobros y pagos, Gastos y Activos fijos exponen contratos de dominio; no escriben directamente en las tablas internas de otros módulos.
4. **Operaciones coordinadas.** Un servicio central valida y coordina las operaciones que afectan varios módulos. Una confirmación debe aplicar todos sus efectos o ninguno.
5. **Trazabilidad e idempotencia.** Cada operación conserva origen, estado y efectos. Las claves únicas de origen impiden contabilizaciones o movimientos duplicados.
6. **Historial íntegro.** Las anulaciones se representan mediante reversos o ajustes auditables; no se elimina el historial contable.
7. **Offline y local.** La aplicación no depende de una cuenta en la nube ni de servicios externos para sus funciones esenciales.
8. **Seguridad por diseño.** La base de datos local se cifra con SQLCipher y la clave se protege mediante Android Keystore.
9. **Diseño Material You.** Material 3 es el sistema visual principal, con colores dinámicos del sistema cuando estén disponibles y una paleta de respaldo coherente.
10. **Iconografía Tabler.** Tabler Icons es la familia de iconos estándar; se prioriza la variante outline para mantener una interfaz limpia y consistente.
11. **Ligereza y fluidez.** Interfaces compactas, jerarquía visual clara, animaciones discretas y componentes eficientes. Evitar dependencias visuales innecesarias y pantallas sobrecargadas.

## Módulos actuales

- `:app`: aplicación Android y punto de entrada.
- `:core:domain`: tipos y reglas puras de dominio.
- `:core:database`: Room 3, SQLCipher y persistencia local.
- `:core:designsystem`: sistema Material You/Material 3, colores dinámicos, componentes compartidos e iconografía Tabler.

## Módulos funcionales previstos

- `:feature:accounting`: núcleo de Contabilidad General.
- `:feature:invoicing`: facturación.
- `:feature:inventory`: inventarios.
- `:feature:cashbank`: caja y bancos.
- `:feature:receipts-payments`: cobros y pagos.
- `:feature:expenses`: gastos.
- `:feature:fixed-assets`: activos fijos.

No se contempla un módulo de Compras.

## Coordinación de operaciones

Una factura confirmada no debe limitarse a guardar un documento. El flujo previsto es:

1. Validar integridad, fecha, período y datos del documento.
2. Verificar existencias y reglas aplicables.
3. Calcular importes con aritmética decimal exacta.
4. Preparar movimientos de inventario y comprobante contable.
5. Aplicar todos los efectos dentro de una transacción local coordinada.
6. Registrar identificador de origen, resultado y vínculos entre documento, movimientos y comprobante.

Las operaciones con efectos múltiples deben ser idempotentes. Si una operación falla, no puede quedar una factura confirmada sin sus efectos correspondientes ni un movimiento de inventario sin el asiento requerido.

Los períodos cerrados bloquean nuevas contabilizaciones ordinarias. Cualquier reapertura requerirá autorización explícita y registro de auditoría.

## Persistencia y seguridad

- Room 3 gestiona el esquema y las consultas.
- SQLCipher cifra el archivo de base de datos.
- Android Keystore protege la clave aleatoria de SQLCipher mediante AES-GCM.
- Los esquemas de Room se versionan y se conservan para diseñar y probar migraciones.
- Los respaldos portátiles se diseñarán como archivos cifrados independientes de la clave local.
- No se habilita la copia automática del archivo de base de datos para evitar restaurar datos cifrados sin su clave protegida.

## Importes y precisión

No se utilizarán `Float` ni `Double` para importes contables. El dominio inicial introduce `DecimalAmount` basado en `BigDecimal`, sin imponer dos decimales globales. La escala y el redondeo se decidirán explícitamente por moneda, concepto y operación. Esto permite conservar precios unitarios de hasta cinco decimales cuando corresponda.

## Futuro Windows

La expansión a Windows no forma parte de esta etapa. Se mantendrán independientes las reglas de dominio, los contratos de operaciones y la lógica contable para que una futura interfaz de escritorio pueda reutilizarlos sin duplicar reglas.

## Diseño y experiencia de usuario

Material You (Material 3) es la base obligatoria de toda la interfaz Android. En Android 12 y posteriores se priorizan los colores dinámicos del sistema; en versiones anteriores se utiliza la paleta Quantum de respaldo. Los componentes deben respetar formas, estados, accesibilidad, contraste y escalas tipográficas de Material 3.

Tabler Icons será la familia de iconos de la aplicación. Se prioriza el estilo outline, con tamaños y grosores consistentes. El diseño debe ser ligero, compacto y fluido, con animaciones breves y funcionales, evitando efectos costosos, exceso de tarjetas o elementos decorativos.
