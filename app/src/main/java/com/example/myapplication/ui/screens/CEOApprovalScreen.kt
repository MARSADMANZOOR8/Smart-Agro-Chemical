package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.SaleTransaction
import com.example.myapplication.model.TransactionStatus

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CEOApprovalScreen(onBack: () -> Unit) {
    // Mock data for sales transactions
    val transactions = remember {
        mutableStateListOf(
            SaleTransaction("1", "SO_001", "John Doe", "P_001", "Urea Fertilizer", 50, 50000.0, "2023-12-01"),
            SaleTransaction("2", "SO_002", "Jane Smith", "P_002", "Pesticide X", 10, 15000.0, "2023-12-05")
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Approval Hub") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            items(transactions) { transaction ->
                ApprovalCard(
                    transaction = transaction,
                    onApprove = { /* Update Firestore Status */ },
                    onDecline = { /* Update Firestore Status */ },
                    onCounter = { newPrice, newDate ->
                        // Logic for Counter-Offer
                    }
                )
            }
        }
    }
}

@Composable
fun ApprovalCard(
    transaction: SaleTransaction,
    onApprove: () -> Unit,
    onDecline: () -> Unit,
    onCounter: (Double, String) -> Unit
) {
    var showCounterDialog by remember { mutableStateOf(false) }
    var counterPrice by remember { mutableStateOf(transaction.amount.toString()) }

    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "SO: ${transaction.soName}", style = MaterialTheme.typography.titleMedium)
            Text(text = "Product: ${transaction.productName}")
            Text(text = "Quantity: ${transaction.quantity}")
            Text(text = "Proposed Price: $${transaction.amount}")
            Text(text = "Delivery Date: ${transaction.deliveryDate}")
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Button(onClick = onApprove, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)) {
                    Text("Approve")
                }
                OutlinedButton(onClick = { showCounterDialog = true }) {
                    Text("Counter")
                }
                Button(onClick = onDecline, colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)) {
                    Text("Decline")
                }
            }
        }
    }

    if (showCounterDialog) {
        AlertDialog(
            onDismissRequest = { showCounterDialog = false },
            title = { Text("Make Counter Offer") },
            text = {
                Column {
                    OutlinedTextField(
                        value = counterPrice,
                        onValueChange = { counterPrice = it },
                        label = { Text("New Price") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onCounter(counterPrice.toDoubleOrNull() ?: transaction.amount, transaction.deliveryDate)
                    showCounterDialog = false
                }) {
                    Text("Send Counter")
                }
            },
            dismissButton = {
                TextButton(onClick = { showCounterDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
