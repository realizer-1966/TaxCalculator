package com.company.taxcalculator.domain.model

data class TaxBracket(val upperLimit: Long, val rate: Double, val deduction: Long)
data class TaxResult(
    val totalIncome: Long,
    val taxableIncome: Long,
    val calculatedTax: Long,
    val finalTax: Long,
    val localTax: Long,
    val totalAmount: Long,
    val appliedRate: Double
)
