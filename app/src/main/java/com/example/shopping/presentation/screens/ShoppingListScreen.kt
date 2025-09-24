package com.example.shoppinglist.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.shopping.presentation.components.ItemCard
import com.example.shoppinglist.data.ShoppingItem
import com.example.shopping.presentation.components.AddItemDialog
import com.example.shopping.viewmodel.ShoppingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreen(viewModel: ShoppingViewModel) {
    val items by viewModel.items.collectAsState()

    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<ShoppingItem?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "List Shows",
                            style = MaterialTheme.typography.titleLarge,
                            fontSize =30.sp,
                            color = Color.Black
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("Add")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(items) { item ->
                    ItemCard(
                        item = item,
                        onDelete = { viewModel.deleteItem(it) },
                        onEdit = {
                            editingItem = it
                            showEditDialog = true
                        }
                    )
                }
            }
        }
    }

    // Add new item
    if (showAddDialog) {
        AddItemDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, quantity ->
                viewModel.addItem(name, quantity)
                showAddDialog = false
            }
        )
    }

    // Edit existing item
    if (showEditDialog && editingItem != null) {
        AddItemDialog(
            initialName = editingItem!!.name,
            initialQuantity = editingItem!!.quantity,
            onDismiss = { showEditDialog = false },
            onAdd = { name, quantity ->
                viewModel.updateItem(
                    editingItem!!.copy(name = name, quantity = quantity)
                )
                showEditDialog = false
            }
        )
    }
}

// Fake ViewModel for preview
class FakeShoppingViewModel {
    var items = mutableStateListOf(
        ShoppingItem(1, "Apples", 5),
        ShoppingItem(2, "Bananas", 3),
        ShoppingItem(3, "Oranges", 2)
    )

    fun deleteItem(item: ShoppingItem) { items.remove(item) }
    fun addItem(name: String, quantity: Int) {
        items.add(ShoppingItem(items.size + 1, name, quantity))
    }
    fun updateItem(item: ShoppingItem) {
        val index = items.indexOfFirst { it.id == item.id }
        if (index >= 0) items[index] = item
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListScreenPreviewContent(viewModel: FakeShoppingViewModel) {
    val items = viewModel.items

    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<ShoppingItem?>(null) }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "List Shows",
                            style = MaterialTheme.typography.titleLarge,
                            fontSize =30.sp,
                            color = Color.Black
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Text("Add")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            LazyColumn(modifier = Modifier.fillMaxSize()) {

                items(items) { item ->
                    ItemCard(
                        item = item,
                        onDelete = { viewModel.deleteItem(it) },
                        onEdit = {
                            editingItem = it
                            showEditDialog = true
                        }
                    )
                }
            }
        }
    }

    // Add new item dialog
    if (showAddDialog) {
        AddItemDialog(
            onDismiss = { showAddDialog = false },
            onAdd = { name, quantity ->
                viewModel.addItem(name, quantity)
                showAddDialog = false
            }
        )
    }

    // Edit existing item dialog
    if (showEditDialog && editingItem != null) {
        AddItemDialog(
            initialName = editingItem!!.name,
            initialQuantity = editingItem!!.quantity,
            onDismiss = { showEditDialog = false },
            onAdd = { name, quantity ->
                viewModel.updateItem(editingItem!!.copy(name = name, quantity = quantity))
                showEditDialog = false
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ShoppingListScreenPreview() {
    val fakeViewModel = FakeShoppingViewModel()
    ShoppingListScreenPreviewContent(fakeViewModel)
}