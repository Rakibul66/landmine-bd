package com.focus.landmine.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focus.landmine.ui.theme.GreenPrimary
import com.focus.landmine.ui.theme.BackgroundColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitConverterScreen(onBack: () -> Unit) {
    var inputValue by remember { mutableStateOf("") }
    var selectedUnit by remember { mutableStateOf("শতাংশ") }
    val units = listOf("শতাংশ", "কাঠা", "বিঘা", "একর", "বর্গফুট")

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(innerPadding)
        ) {
            TopAppBar(
                title = { Text("ইউনিট কনভার্টার", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "পিছনে", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Print */ }) {
                        Icon(Icons.Default.Print, contentDescription = "প্রিন্ট", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenPrimary)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        OutlinedTextField(
                            value = inputValue,
                            onValueChange = { inputValue = it },
                            label = { Text("মান লিখুন") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        var expanded by remember { mutableStateOf(false) }
                        ExposedDropdownMenuBox(
                            expanded = expanded,
                            onExpandedChange = { expanded = !expanded }
                        ) {
                            OutlinedTextField(
                                value = selectedUnit,
                                onValueChange = {},
                                readOnly = true,
                                label = { Text("ইউনিট নির্বাচন করুন") },
                                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                                modifier = Modifier.menuAnchor().fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp)
                            )
                            ExposedDropdownMenu(
                                expanded = expanded,
                                onDismissRequest = { expanded = false }
                            ) {
                                units.forEach { unit ->
                                    DropdownMenuItem(
                                        text = { Text(unit) },
                                        onClick = {
                                            selectedUnit = unit
                                            expanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text("ফলাফল:", fontWeight = FontWeight.Bold, color = GreenPrimary, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(16.dp))

                val results = calculateResultsBengali(inputValue, selectedUnit)
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(results) { result ->
                        ResultRow(result.unit, result.value)
                    }
                }
            }
        }
    }
}

@Composable
fun ResultRow(label: String, value: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(label, fontWeight = FontWeight.Bold, color = Color.Black)
            Text(value, color = GreenPrimary, fontWeight = FontWeight.Bold)
        }
    }
}

data class ConversionResult(val unit: String, val value: String)

fun calculateResultsBengali(input: String, fromUnit: String): List<ConversionResult> {
    val value = input.toDoubleOrNull() ?: 0.0
    val sqFeetValue = when (fromUnit) {
        "শতাংশ" -> value * 435.6
        "কাঠা" -> value * 1.65 * 435.6
        "বিঘা" -> value * 33.0 * 435.6
        "একর" -> value * 100.0 * 435.6
        "বর্গফুট" -> value
        else -> 0.0
    }

    return listOf(
        ConversionResult("শতাংশ", String.format("%.4f", sqFeetValue / 435.6)),
        ConversionResult("কাঠা", String.format("%.4f", (sqFeetValue / 435.6) / 1.65)),
        ConversionResult("বিঘা", String.format("%.4f", (sqFeetValue / 435.6) / 33.0)),
        ConversionResult("একর", String.format("%.4f", (sqFeetValue / 435.6) / 100.0)),
        ConversionResult("বর্গফুট", String.format("%.4f", sqFeetValue))
    )
}
