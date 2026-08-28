package com.company.taxcalculator

import com.company.taxcalculator.domain.usecase.CalculateTaxUseCase
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class CalculateTaxTest {
    private lateinit var calculateTaxUseCase: CalculateTaxUseCase

    @Before
    fun setup() { calculateTaxUseCase = CalculateTaxUseCase() }

    @Test
    fun `저소득_구간_계산_검증`() {
        val result = calculateTaxUseCase(10_000_000L, 0L, 0L)
        assertEquals(660_000L, result.totalAmount)
    }

    @Test
    fun `중소득_구간_누진세_검증`() {
        val result = calculateTaxUseCase(60_000_000L, 0L, 0L)
        assertEquals(8_514_000L, result.totalAmount)
    }

    @Test
    fun `고소득_구간_최고세율_검증`() {
        val result = calculateTaxUseCase(200_000_000L, 0L, 0L)
        assertEquals(61_666_000L, result.totalAmount)
    }

    @Test
    fun `마이너스_과세표준_0원_처리_검증`() {
        val result = calculateTaxUseCase(10_000_000L, 20_000_000L, 0L)
        assertEquals(0L, result.totalAmount)
    }
}
