package com.contamovilplusplus.core.domain.money

import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Cantidad decimal exacta para importes y magnitudes.
 *
 * No utiliza Float ni Double y no impone una escala monetaria global:
 * cada operación o tipo de dato puede conservar su precisión necesaria.
 * El redondeo solo ocurre cuando se solicita explícitamente.
 */
data class DecimalAmount private constructor(val value: BigDecimal) : Comparable<DecimalAmount> {

    operator fun plus(other: DecimalAmount) = of(value.add(other.value))

    operator fun minus(other: DecimalAmount) = of(value.subtract(other.value))

    operator fun times(multiplier: BigDecimal) = of(value.multiply(multiplier))

    fun rounded(scale: Int, mode: RoundingMode): DecimalAmount {
        require(scale >= 0) { "La escala no puede ser negativa." }
        return of(value.setScale(scale, mode))
    }

    fun toPlainString(): String = value.toPlainString()

    override fun compareTo(other: DecimalAmount): Int = value.compareTo(other.value)

    companion object {
        val ZERO: DecimalAmount = of("0")

        fun of(value: String): DecimalAmount = of(BigDecimal(value))

        fun of(value: BigDecimal): DecimalAmount = DecimalAmount(value)
    }
}
