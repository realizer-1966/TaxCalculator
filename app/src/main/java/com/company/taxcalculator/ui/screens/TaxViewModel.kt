package com.company.taxcalculator.ui.screens

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import com.company.taxcalculator.domain.model.TaxResult
import com.company.taxcalculator.domain.usecase.CalculateTaxUseCase

class TaxViewModel : ViewModel() {
    private val calculateTaxUseCase = CalculateTaxUseCase()
    var totalIncome by mutableStateOf("")
    var totalDeductions by mutableStateOf("")
    var taxCredits by mutableStateOf("")
    var taxResult by mutableStateOf<TaxResult?>(null)
    var currentStep by mutableStateOf(0)

    fun nextStep() { if (currentStep < 2) currentStep++ }
    fun prevStep() { if (currentStep > 0) currentStep-- }
    fun calculateFinalTax() {
        val income = totalIncome.toLongOrNull() ?: 0L
        val deductions = totalDeductions.toLongOrNull() ?: 0L
        val credits = taxCredits.toLongOrNull() ?: 0L
        taxResult = calculateTaxUseCase(income, deductions, credits)
        currentStep = 2
    }
}
