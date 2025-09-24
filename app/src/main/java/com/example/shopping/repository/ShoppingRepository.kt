package com.example.shopping.repository

import com.example.shopping.data.ShoppingDao
import com.example.shoppinglist.data.ShoppingItem
import kotlinx.coroutines.flow.Flow

open class ShoppingRepository(private val dao: ShoppingDao?) {

    fun getAllItems(): Flow<List<ShoppingItem>> =
        dao?.getAllItems() ?: kotlinx.coroutines.flow.flowOf(emptyList())

    suspend fun insertItem(item: ShoppingItem) {
        dao?.insertItem(item)
    }

    suspend fun updateItem(item: ShoppingItem) {
        dao?.updateItem(item)
    }

    suspend fun deleteItem(item: ShoppingItem) {
        dao?.deleteItem(item)
    }
}
