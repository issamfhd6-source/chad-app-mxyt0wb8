package com.nafha.perfume

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nafha.perfume.viewmodel.PerfumeViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                EncyclopediaScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EncyclopediaScreen(vm: PerfumeViewModel = viewModel()) {
    val perfumes by vm.perfumes.collectAsState()
    val searchQuery by vm.searchQuery.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("موسوعة العطور") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showDialog = true }) {
                Icon(Icons.Default.Add, "إضافة")
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TextField(
                value = searchQuery,
                onValueChange = { vm.onSearch(it) },
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                placeholder = { Text("ابحث عن عطر أو عائلة...") },
                leadingIcon = { Icon(Icons.Default.Search, null) }
            )

            LazyColumn {
                items(perfumes) { perfume ->
                    Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(perfume.name, style = MaterialTheme.typography.headlineSmall)
                            Text("العائلة: ${perfume.family}", style = MaterialTheme.typography.bodyMedium)
                            Text("البراند: ${perfume.brand}", color = MaterialTheme.typography.bodySmall.color)
                            Text("المكونات: ${perfume.baseNotes}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        if (showDialog) {
            var name by remember { mutableStateOf("") }
            var family by remember { mutableStateOf("") }
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = { Text("إضافة عطر جديد") },
                text = {
                    Column {
                        TextField(value = name, onValueChange = { name = it }, label = { Text("اسم العطر") })
                        TextField(value = family, onValueChange = { family = it }, label = { Text("العائلة") })
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        vm.addPerfume(name, family, "مخصص")
                        showDialog = false
                    }) { Text("حفظ") }
                }
            )
        }
    }
}
