package com.elara.luxury.ui.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.elara.luxury.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigate: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2000)
        onNavigate()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CreamLight),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Logo "E" in gold box
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(Gold),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "E",
                    fontFamily = FontFamily.Serif,
                    fontWeight = FontWeight.Light,
                    fontSize = 40.sp,
                    color = White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "ELARA",
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium,
                fontSize = 28.sp,
                letterSpacing = 8.sp,
                color = CharcoalBlack
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "L U X U R Y",
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Light,
                fontSize = 11.sp,
                letterSpacing = 4.sp,
                color = MediumGray
            )
        }
    }
}
