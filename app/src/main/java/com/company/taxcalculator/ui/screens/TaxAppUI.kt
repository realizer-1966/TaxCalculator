package com.company.taxcalculator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color

@Composable
fun TaxCalculatorApp(viewModel: TaxViewModel) {
    Scaffold(topBar = { CenterAlignedTopAppBar(title = { Text("종합소득세 계산기") }) }) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize().padding(20.dp)) {
            when (viewModel.currentStep) {
                0 -> IncomeInputScreen(viewModel)
                1 -> DeductionInputScreen(viewModel)
                2 -> ResultScreen(viewModel)
            }
        }
    }
}

@Composable
fun IncomeInputScreen(viewModel: TaxViewModel) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {
        Text("Step 1: 소득 입력", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(value = viewModel.totalIncome, onValueChange = { viewModel.totalIncome = it }, label = { Text("총수입금액 (원)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = { viewModel.nextStep() }, modifier = Modifier.fillMaxWidth()) { Text("다음 단계로") }
    }
}

@Composable
fun DeductionInputScreen(viewModel: TaxViewModel) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {
        Text("Step 2: 공제 항목 입력", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(20.dp))
        OutlinedTextField(value = viewModel.totalDeductions, onValueChange = { viewModel.totalDeductions = it }, label = { Text("총 소득공제액 (원)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(10.dp))
        OutlinedTextField(value = viewModel.taxCredits, onValueChange = { viewModel.taxCredits = it }, label = { Text("세액공제액 (원)") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(30.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            TextButton(onClick = { viewModel.prevStep() }) { Text("이전으로") }
            Button(onClick = { viewModel.calculateFinalTax() }) { Text("계산하기") }
        }
    }
}

@Composable
fun ResultScreen(viewModel: TaxViewModel) {
    val result = viewModel.taxResult
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxSize()) {
        Text("Step 3: 예상 납부 세액", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(30.dp))
        if (result != null) {
            Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("최종 납부 합계", fontSize = 18.sp)
                    Text("${result.totalAmount} 원", fontSize = 32.sp, color = Color.Blue)
                    Divider(modifier = Modifier.padding(vertical = 15.dp))
                    Text("결정세액: ${result.finalTax} 원")
                    Text("지방소득세: ${result.localTax} 원")
                    Text("적용 최고세율: ${(result.appliedRate * 100).toInt()}%")
                }
            }
        }
        Spacer(modifier = Modifier.height(30.dp))
        Button(onClick = { viewModel.currentStep = 0 }, modifier = Modifier.fillMaxWidth()) { Text("처음부터 다시 계산") }
    }
}
