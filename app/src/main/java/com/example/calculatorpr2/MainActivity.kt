package com.example.calculatorpr2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Create
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculatorpr2.math.FormState
import com.example.calculatorpr2.math.calculate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CalculatorApp()
        }
    }
}

@Preview()
@Composable
fun Prev(){
    CalculatorApp()
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorApp() {
    var result by remember { mutableStateOf("") }
    val formState = remember { mutableStateOf(FormState()) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("PW2 Calculator", fontSize = 22.sp) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            CalculatorForm(
                formState = formState.value,
                onCalculate = { result = calculate(formState.value) },
                result = result
            )
        }
    }
}

@Composable
fun CalculatorForm(
    formState: FormState,
    onCalculate: () -> Unit,
    result: String
) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Розрахунок витрат палива",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.primary
        )

        OutlinedTextField(
            value = formState.coalAmount.value,
            onValueChange = { formState.coalAmount.value = it },
            label = { Text("Вугілля марки ГР, т") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = formState.oilAmount.value,
            onValueChange = { formState.oilAmount.value = it },
            label = { Text("Мазут марки 40, т") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = formState.gasAmount.value,
            onValueChange = { formState.gasAmount.value = it },
            label = { Text("Газ (Уренгой–Ужгород), м³") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = onCalculate,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(Icons.Default.Create, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Розрахувати", fontSize = 18.sp)
        }

        if (result.isNotEmpty()) {
            Card(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainer
                )
            ) {
                Text(
                    text = "Результат:\n$result",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}
