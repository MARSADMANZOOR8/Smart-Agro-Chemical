package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.model.User

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CEODashboard(onViewApprovals: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CEO Command Center") },
                actions = {
                    IconButton(onClick = onViewApprovals) {
                        Icon(Icons.Default.Notifications, contentDescription = "Approvals")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text("Sales Officer Tracking", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(16.dp))
            
            // Mock data for SO tracking
            val salesOfficers = listOf(
                User("1", "John Doe", area = "North", currentSales = 75000.0),
                User("2", "Jane Smith", area = "South", currentSales = 45000.0)
            )

            LazyColumn {
                items(salesOfficers) { so ->
                    SOPerformanceCard(so)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { /* Logic for Global Pop-up */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Broadcast 'Coming Soon' Product")
            }
        }
    }
}

@Composable
fun SOPerformanceCard(so: User) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = so.name, style = MaterialTheme.typography.titleMedium)
            Text(text = "Area: ${so.area}", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
            val progress = (so.currentSales / so.target).toFloat()
            LinearProgressIndicator(
                progress = progress,
                modifier = Modifier.fillMaxWidth().height(8.dp),
                color = if (progress > 0.7) Color.Green else Color.Yellow
            )
            Text(
                text = "Sales: $${so.currentSales} / $${so.target}",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}
