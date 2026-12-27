package com.contamovilplusplus.core.domain.money

import org.junit.Assert.assertEquals
import org.junit.Test
import java.math.RoundingMode

class DecimalAmountTest {
    @Test
    fun preservesFiveDecimalPlacesWithoutFloatingPointLoss() {
        val total = DecimalAmount.of("12.34567") + DecimalAmount.of("0.00003")

        assertEquals("12.34570", total.toPlainString())
    }

    @Test
    fun roundsOnlyWhenExplicitlyRequested() {
        val amount = DecimalAmount.of("7.123456")

        assertEquals("7.123456", amount.toPlainString())
        assertEquals("7.12346", amount.rounded(5, RoundingMode.HALF_UP).toPlainString())
    }

    @Test
    fun comparesNumericallyAcrossDifferentScales() {
        assertEquals(0, DecimalAmount.of("5.0").compareTo(DecimalAmount.of("5.00000")))
    }
}
