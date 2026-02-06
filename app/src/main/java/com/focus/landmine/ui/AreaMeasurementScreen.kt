package com.focus.landmine.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.focus.landmine.ui.theme.GreenPrimary
import com.focus.landmine.ui.theme.BackgroundColor

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AreaMeasurementScreen(onBack: () -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("আয়তক্ষেত্র", "ত্রিভুজ ক্ষেত্র")
    
    var length by remember { mutableStateOf("40") }
    var width by remember { mutableStateOf("20") }
    
    var sideA by remember { mutableStateOf("30") }
    var sideB by remember { mutableStateOf("40") }
    var sideC by remember { mutableStateOf("50") }

    val dimensionOptions = (1..500).map { it.toString() }

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundColor)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            TopAppBar(
                title = { Text("জমি পরিমাপ", color = Color.White) },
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

            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = GreenPrimary,
                contentColor = Color.White,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = Color.White
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, color = Color.White) }
                    )
                }
            }

            // Visual Drawing Area
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .padding(24.dp)
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                if (selectedTab == 0) {
                    RectangleVisualizer(length.toFloatOrNull() ?: 0f, width.toFloatOrNull() ?: 0f)
                } else {
                    TriangleVisualizer(
                        sideA.toFloatOrNull() ?: 0f,
                        sideB.toFloatOrNull() ?: 0f,
                        sideC.toFloatOrNull() ?: 0f
                    )
                }
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        if (selectedTab == 0) {
                            UnitDropdown("দৈর্ঘ্য (ফুট)", length, dimensionOptions, { length = it })
                            Spacer(modifier = Modifier.height(16.dp))
                            UnitDropdown("প্রস্থ (ফুট)", width, dimensionOptions, { width = it })
                        } else {
                            UnitDropdown("আইল ১ (ফুট)", sideA, dimensionOptions, { sideA = it })
                            Spacer(modifier = Modifier.height(12.dp))
                            UnitDropdown("আইল ২ (ফুট)", sideB, dimensionOptions, { sideB = it })
                            Spacer(modifier = Modifier.height(12.dp))
                            UnitDropdown("আইল ৩ (ফুট)", sideC, dimensionOptions, { sideC = it })
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                val areaSqFt = if (selectedTab == 0) {
                    val l = length.toDoubleOrNull() ?: 0.0
                    val w = width.toDoubleOrNull() ?: 0.0
                    l * w
                } else {
                    val a = sideA.toDoubleOrNull() ?: 0.0
                    val b = sideB.toDoubleOrNull() ?: 0.0
                    val c = sideC.toDoubleOrNull() ?: 0.0
                    if (a + b > c && a + c > b && b + c > a) {
                        val s = (a + b + c) / 2
                        kotlin.math.sqrt(s * (s - a) * (s - b) * (s - c))
                    } else 0.0
                }

                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = GreenPrimary),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text("মোট ক্ষেত্রফল:", color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
                            Text(
                                String.format("%.2f বর্গফুট", areaSqFt),
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                String.format("%.3f শতাংশ", areaSqFt / 435.6),
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 20.sp
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }
}

@Composable
fun RectangleVisualizer(length: Float, width: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val strokeWidth = 4.dp.toPx()
        val canvasWidth = size.width
        val canvasHeight = size.height
        
        val maxVal = maxOf(length, width, 1f)
        val rectWidth = (length / maxVal) * (canvasWidth * 0.8f)
        val rectHeight = (width / maxVal) * (canvasHeight * 0.8f)
        
        val topLeftX = (canvasWidth - rectWidth) / 2
        val topLeftY = (canvasHeight - rectHeight) / 2
        
        drawRect(
            color = GreenPrimary,
            topLeft = Offset(topLeftX, topLeftY),
            size = androidx.compose.ui.geometry.Size(rectWidth, rectHeight),
            style = Stroke(width = strokeWidth)
        )
        
        // Bengali Labels for drawing could be complex with DrawScope, keeping it simple for now.
    }
}

@Composable
fun TriangleVisualizer(a: Float, b: Float, c: Float) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        if (a + b > c && a + c > b && b + c > a) {
            val canvasWidth = size.width
            val canvasHeight = size.height
            
            // Scaled triangle vertices calculation
            val maxSide = maxOf(a, b, c)
            val scale = (minOf(canvasWidth, canvasHeight) * 0.7f) / maxSide
            
            val sa = a * scale
            val sb = b * scale
            val sc = c * scale
            
            val cosA = (sb * sb + sc * sc - sa * sa) / (2 * sb * sc)
            val sinA = kotlin.math.sqrt(1 - cosA * cosA)
            
            val p1 = Offset(canvasWidth/2 - sc/2, canvasHeight/2 + (sb * sinA)/3)
            val p2 = Offset(p1.x + sc, p1.y)
            val p3 = Offset(p1.x + sb * cosA, p1.y - sb * sinA)
            
            val path = Path().apply {
                moveTo(p1.x, p1.y)
                lineTo(p2.x, p2.y)
                lineTo(p3.x, p3.y)
                close()
            }
            
            drawPath(path, color = GreenPrimary, style = Stroke(width = 4.dp.toPx()))
        }
    }
}
