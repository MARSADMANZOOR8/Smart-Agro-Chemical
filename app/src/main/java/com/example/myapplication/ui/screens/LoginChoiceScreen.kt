package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoginChoiceScreen(onCEOClick: () -> Unit, onSOClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome to Smart Agro", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = onCEOClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login as CEO")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onSOClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login as Sales Officer")
        }
    }
}
