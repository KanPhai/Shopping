package com.example.shopping.viewmodel

import com.example.shopping.repository.ShoppingRepository
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.data.ShoppingItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

open class ShoppingViewModel(private val repository: ShoppingRepository) : ViewModel() {

    open val items: StateFlow<List<ShoppingItem>> =
        repository.getAllItems()
            .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addItem(name: String, quantity: Int) {
        viewModelScope.launch {
            repository.insertItem(ShoppingItem(name = name, quantity = quantity))
        }
    }

    fun updateItem(item: ShoppingItem) {
        viewModelScope.launch {
            repository.updateItem(item)
        }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch {
            repository.deleteItem(item)
        }
    }
}
