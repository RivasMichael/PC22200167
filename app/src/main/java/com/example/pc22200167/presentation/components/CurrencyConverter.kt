package com.example.pc22200167.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
// Se usa un icono que no requiere dependencias extra
import androidx.compose.material.icons.filled.  ImportExport
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrencyConverter(onBackClick: () -> Unit) {
    val conversionRate = 3.80
    val conversionOptions = listOf("USD to PEN", "PEN to USD")
    var amount by remember { mutableStateOf("") }
    var selectedConversion by remember { mutableStateOf(conversionOptions[0]) }
    var convertedAmount by remember { mutableStateOf<Double?>(null) }
    var isAmountError by remember { mutableStateOf(false) }

    val currencies = selectedConversion.split(" to ")
    val fromCurrency = currencies[0]
    val toCurrency = currencies[1]

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Currency Converter") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Volver"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = amount,
                onValueChange = {
                    amount = it
                    isAmountError = false
                 },
                label = { Text("Enter amount") },
                trailingIcon = { Text(fromCurrency) },
                isError = isAmountError,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Icon(
                imageVector = Icons.Default.ImportExport,
                contentDescription = "Swap currencies"
            )

            OutlinedTextField(
                value = convertedAmount?.let { "%.2f".format(it) } ?: "...",
                onValueChange = {},
                readOnly = true,
                label = { Text("Converted amount") },
                trailingIcon = { Text(toCurrency) },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Conversion Rate: 1 USD = $conversionRate PEN")

            Column {
                conversionOptions.forEach { text ->
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (text == selectedConversion),
                                onClick = {
                                    selectedConversion = text
                                    convertedAmount = null // Limpiar el resultado anterior
                                },
                                role = Role.RadioButton
                            )
                            .padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (text == selectedConversion),
                            onClick = null
                        )
                        Text(
                            text = text,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }


            Button(
                onClick = {
                    val amountAsDouble = amount.toDoubleOrNull()
                    if (amountAsDouble == null || amountAsDouble <= 0) {
                        isAmountError = true
                        convertedAmount = null
                    } else {
                        isAmountError = false
                        convertedAmount = if (selectedConversion == "USD to PEN") {
                            amountAsDouble * conversionRate
                        } else {
                            amountAsDouble / conversionRate
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Convert")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CurrencyConverterPreview() {
    CurrencyConverter(onBackClick = {})
}
