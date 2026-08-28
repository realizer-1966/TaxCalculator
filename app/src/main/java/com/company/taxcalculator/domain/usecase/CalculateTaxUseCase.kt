package com.company.taxcalculator.domain.usecase

import com.company.taxcalculator.domain.model.TaxBracket
import com.company.taxcalculator.domain.model.TaxResult

class CalculateTaxUseCase {
    private val taxBrackets = listOf(
        TaxBracket(14000000, 0.06, 0),
        TaxBracket(50000000, 0.15, 1260000),
        TaxBracket(88000000, 0.24, 6240000),
        TaxBracket(150000000, 0.35, 15440000),
        TaxBracket(300000000, 0.38, 19940000),
        TaxBracket(500000000, 0.40, 25940000),
        TaxBracket(1000000000, 0.42, 35940000),
        TaxBracket(Long.MAX_VALUE, 0.45, 65940000)
    )

    operator fun invoke(totalIncome: Long, totalDeductions: Long, taxCredits: Long = 0): TaxResult {
        val taxableIncome = (totalIncome - totalDeductions).coerceAtLeast(0)
        val bracket = taxBrackets.first { taxableIncome <= it.upperLimit }
        val calculatedTax = (taxableIncome * bracket.rate).toLong() - bracket.deduction
        val finalTax = (calculatedTax - taxCredits).coerceAtLeast(0)
        val localTax = (finalTax * 0.1).toLong()
        return TaxResult(totalIncome, taxableIncome, calculatedTax, finalTax, localTax, finalTax + localTax, bracket.rate)
    }
}
