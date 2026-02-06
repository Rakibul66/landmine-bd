package com.focus.landmine.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focus.landmine.ui.theme.GreenPrimary
import com.focus.landmine.ui.theme.BackgroundColor
import com.focus.landmine.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnaGondaScreen(onBack: () -> Unit) {
    var totalLand by remember { mutableStateOf("") }
    var ana by remember { mutableStateOf("") }
    var gonda by remember { mutableStateOf("") }
    var kora by remember { mutableStateOf("") }
    var kranti by remember { mutableStateOf("") }
    var til by remember { mutableStateOf("") }

    Scaffold {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
        ) {
            TopAppBar(
                title = { Text("আনা-গন্ডা হিসাব", color = Color.White) },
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

            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth()
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        OutlinedTextField(
                            value = totalLand,
                            onValueChange = { totalLand = it },
                            label = { Text("মোট জমির পরিমাণ") },
                            placeholder = { Text("যেকোনো ইউনিটে মান লিখুন (শতাংশ/বিঘা)") },
                            modifier = Modifier.fillMaxWidth(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                            shape = RoundedCornerShape(12.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "যেকোনো ইউনিটে মান লিখুন (শতাংশ/বিঘা)",
                            fontSize = 12.sp,
                            color = TextSecondary,
                            modifier = Modifier.padding(start = 4.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text("অংশ লিখুন (আনা, গন্ডা, ইত্যাদি):", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(12.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AnaGondaInput("আনা", ana, { ana = it }, Modifier.weight(1f))
                    AnaGondaInput("গন্ডা", gonda, { gonda = it }, Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AnaGondaInput("কড়া", kora, { kora = it }, Modifier.weight(1f))
                    AnaGondaInput("ক্রান্তি", kranti, { kranti = it }, Modifier.weight(1f))
                    AnaGondaInput("তিল", til, { til = it }, Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(32.dp))

                val calculatedResult = calculateShareAmount(totalLand, ana, gonda, kora, kranti, til)
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = GreenPrimary),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("হিসাবকৃত অংশের পরিমাণ", color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            calculatedResult,
                            color = Color.White,
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("(আপনার ইনপুট ইউনিটে)", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun AnaGondaInput(label: String, value: String, onValueChange: (String) -> Unit, modifier: Modifier = Modifier) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(12.dp),
        singleLine = true
    )
}

fun calculateShareAmount(total: String, ana: String, gonda: String, kora: String, kranti: String, til: String): String {
    val totalVal = total.toDoubleOrNull() ?: 0.0
    val anaVal = ana.toDoubleOrNull() ?: 0.0
    val gondaVal = gonda.toDoubleOrNull() ?: 0.0
    val koraVal = kora.toDoubleOrNull() ?: 0.0
    val krantiVal = kranti.toDoubleOrNull() ?: 0.0
    val tilVal = til.toDoubleOrNull() ?: 0.0

    val totalShareInTil = 16 * 20 * 4 * 3 * 20.0
    val currentShareInTil = ((((anaVal * 20 + gondaVal) * 4 + koraVal) * 3 + krantiVal) * 20 + tilVal)
    
    val shareFraction = currentShareInTil / totalShareInTil
    val result = totalVal * shareFraction
    
    return String.format("%.4f", result)
}
