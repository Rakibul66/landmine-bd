package com.focus.landmine.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focus.landmine.ui.theme.GreenPrimary
import com.focus.landmine.ui.theme.BackgroundColor
import com.focus.landmine.ui.theme.OrangeIncomplete

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KhatianScreen(onBack: () -> Unit) {
    var ownerName by remember { mutableStateOf("") }
    var ana by remember { mutableStateOf("0") }
    var gonda by remember { mutableStateOf("0") }
    var kora by remember { mutableStateOf("0") }
    var kranti by remember { mutableStateOf("0") }
    var til by remember { mutableStateOf("0") }

    val owners = remember { mutableStateListOf<OwnerShare>() }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(innerPadding)
        ) {
            TopAppBar(
                title = { Text("খতিয়ান ও অংশ যাচাই", color = Color.White) },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.padding(4.dp).background(Color.White.copy(alpha = 0.15f), CircleShape)
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "পিছনে", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(
                        onClick = { /* Print */ },
                        modifier = Modifier.padding(4.dp).background(Color.White.copy(alpha = 0.15f), CircleShape)
                    ) {
                        Icon(Icons.Default.Print, contentDescription = "প্রিন্ট", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = GreenPrimary)
            )

            Column(modifier = Modifier.padding(16.dp)) {
                // Summary Progress Card (BMI Style)
                KhatianSummaryCard(owners)

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("মালিক যোগ করুন", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        OutlinedTextField(
                            value = ownerName,
                            onValueChange = { ownerName = it },
                            label = { Text("মালিকের নাম") },
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = GreenPrimary,
                                unfocusedBorderColor = Color.LightGray
                            )
                        )
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("আনা: ", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                            Text(ana, fontSize = 18.sp, color = GreenPrimary, fontWeight = FontWeight.Bold)
                            Text(" (০ - ১৬)", fontSize = 12.sp, color = Color.Gray, modifier = Modifier.padding(start = 4.dp))
                        }
                        Slider(
                            value = ana.toFloat(),
                            onValueChange = { ana = it.toInt().toString() },
                            valueRange = 0f..16f,
                            steps = 15,
                            colors = SliderDefaults.colors(
                                thumbColor = GreenPrimary,
                                activeTrackColor = GreenPrimary,
                                inactiveTrackColor = GreenPrimary.copy(alpha = 0.2f)
                            )
                        )
                        
                        Spacer(modifier = Modifier.height(12.dp))
                        
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            UnitDropdown("গন্ডা", gonda, (0..19).map { it.toString() }, { gonda = it }, Modifier.weight(1f))
                            UnitDropdown("কড়া", kora, (0..3).map { it.toString() }, { kora = it }, Modifier.weight(1f))
                        }
                        
                        Spacer(modifier = Modifier.height(8.dp))
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            UnitDropdown("ক্রান্তি", kranti, (0..2).map { it.toString() }, { kranti = it }, Modifier.weight(1f))
                            UnitDropdown("তিল", til, (0..19).map { it.toString() }, { til = it }, Modifier.weight(1f))
                            
                            Button(
                                onClick = {
                                    if (ownerName.isNotBlank()) {
                                        owners.add(OwnerShare(ownerName, ana, gonda, kora, kranti, til))
                                        ownerName = ""; ana = "0"; gonda = "0"; kora = "0"; kranti = "0"; til = "0"
                                    }
                                },
                                modifier = Modifier.weight(1.2f).height(52.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary, contentColor = Color.White)
                            ) {
                                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("যোগ", fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
                    items(owners) { owner ->
                        OwnerCard(owner)
                    }
                }
            }
        }
    }
}

@Composable
fun KhatianSummaryCard(owners: List<OwnerShare>) {
    val totalAna = calculateTotalAna(owners)
    val progress = (totalAna / 16.0).coerceIn(0.0, 1.0).toFloat()
    
    val animatedProgress by animateFloatAsState(targetValue = progress)
    
    val statusColor by animateColorAsState(
        targetValue = when {
            totalAna >= 16.0 -> GreenPrimary
            totalAna > 0 -> OrangeIncomplete
            else -> Color.Gray
        }
    )

    val statusText = when {
        totalAna >= 16.0 -> "১৬ আনা সম্পূর্ণ"
        totalAna > 0 -> "১৬ আনার কম (অসম্পূর্ণ)"
        else -> "কোনো মালিক যোগ করা হয়নি"
    }

    val remainingAna = (16.0 - totalAna).coerceAtLeast(0.0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "মোট খতিয়ান অংশ",
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                    Text(
                        text = String.format("%.4f আনা", totalAna),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = statusColor
                    )
                }
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(statusColor.copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = statusColor, modifier = Modifier.size(24.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Progress Bar
            LinearProgressIndicator(
                progress = { animatedProgress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(5.dp)),
                color = statusColor,
                trackColor = Color(0xFFEEEEEE)
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = statusText,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = statusColor
                )
                if (totalAna < 16.0 && totalAna > 0) {
                    Text(
                        text = String.format("বাকি: %.2f আনা", remainingAna),
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UnitDropdown(label: String, value: String, options: List<String>, onValueChange: (String) -> Unit, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = {},
            readOnly = true,
            label = { Text(label, fontSize = 10.sp) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GreenPrimary,
                unfocusedBorderColor = Color.LightGray
            ),
            textStyle = LocalTextStyle.current.copy(fontSize = 14.sp)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onValueChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@Composable
fun OwnerCard(owner: OwnerShare) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(owner.name, fontWeight = FontWeight.Bold)
            Text(
                "${owner.ana}আ ${owner.gonda}গ ${owner.kora}ক ${owner.kranti}ক্র ${owner.til}তি",
                color = GreenPrimary,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

data class OwnerShare(
    val name: String,
    val ana: String,
    val gonda: String,
    val kora: String,
    val kranti: String,
    val til: String
)

fun calculateTotalAna(owners: List<OwnerShare>): Double {
    var totalTil = 0.0
    owners.forEach {
        val a = it.ana.toDoubleOrNull() ?: 0.0
        val g = it.gonda.toDoubleOrNull() ?: 0.0
        val k = it.kora.toDoubleOrNull() ?: 0.0
        val kr = it.kranti.toDoubleOrNull() ?: 0.0
        val t = it.til.toDoubleOrNull() ?: 0.0
        totalTil += ((((a * 20 + g) * 4 + k) * 3 + kr) * 20 + t)
    }
    return (totalTil / (20 * 4 * 3 * 20))
}
