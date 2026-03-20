package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SODashboard() {
    var showRequestForm by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("SO Dashboard") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showRequestForm = true }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Your Performance", style = MaterialTheme.typography.headlineSmall)
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Target: $100,000")
                    Text("Current Sales: $75,000")
                    LinearProgressIndicator(
                        progress = 0.75f,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                    )
                }
            }

            Text("Notifications", style = MaterialTheme.typography.titleMedium)
            // Mock notification
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
            ) {
                Text(
                    "CEO countered your offer for Urea Fertilizer. New Price: $48,000",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }

    if (showRequestForm) {
        SalesRequestDialog(onDismiss = { showRequestForm = false })
    }
}

@Composable
fun SalesRequestDialog(onDismiss: () -> Unit) {
    var productName by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("1000") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("New Sales Request") },
        text = {
            Column {
                OutlinedTextField(value = productName, onValueChange = { productName = it }, label = { Text("Product Name") })
                OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantity") })
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Proposed Price") })
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) { Text("Submit") }
        }
    )
}
