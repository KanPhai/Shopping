package com.example.shopping.presentation.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.shoppinglist.data.ShoppingItem

@Composable
fun ItemCard(
    item: ShoppingItem,
    onDelete: (ShoppingItem) -> Unit,
    onEdit: (ShoppingItem) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Item info
            Column {
                Text(
                    text = item.name,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Quantity: ${item.quantity}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            // Edit/Delete buttons
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = "✏️",
                    modifier = Modifier.clickable { onEdit(item) }
                )
                Text(
                    text = "🗑️",
                    modifier = Modifier.clickable { onDelete(item) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ItemCardPreview() {
    MaterialTheme {
        ItemCard(
            item = ShoppingItem(id = 1, name = "Apples", quantity = 5),
            onDelete = { println("Deleted!") },
            onEdit = { println("Edited!") }
        )
    }
}
