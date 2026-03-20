package com.example.myapplication.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onSplashFinished: (String?) -> Unit) {
    LaunchedEffect(key1 = true) {
        delay(2000) // Simulate loading
        onSplashFinished(null) // Navigate to login choice
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Placeholder for logo_smart_agro.png
        // Image(painter = painterResource(id = R.drawable.logo_smart_agro), contentDescription = "Logo")
        Text(text = "Smart Agro Chemical")
        Spacer(modifier = Modifier.height(16.dp))
        LinearProgressIndicator(modifier = Modifier.width(200.dp))
    }
}
