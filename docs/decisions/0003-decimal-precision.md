# ADR 0003: Aritmética decimal exacta

- **Estado:** aceptada para el dominio inicial.
- **Decisión:** representar cantidades mediante `BigDecimal` y persistirlas en una forma decimal exacta, nunca mediante coma flotante binaria.
- **Escala:** no asumir dos decimales para todos los conceptos. La escala y el modo de redondeo se definen por operación y regla contable.
- **Motivo:** importes contables, cantidades y precios unitarios pueden necesitar precisiones distintas. La pérdida de precisión debe evitarse y el redondeo debe ser explícito y auditable.
