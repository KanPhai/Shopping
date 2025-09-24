package com.example.shopping.presentation

import com.example.shopping.repository.ShoppingRepository
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.shopping.data.ShoppingDatabase
import com.example.shopping.viewmodel.ShoppingViewModel
import com.example.shoppinglist.presentation.screens.ShoppingListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)

        // Initialize Room database
        val db = Room.databaseBuilder(
            applicationContext,
            ShoppingDatabase::class.java,
            "shopping_db"
        ).build()

        // Create repository
        val repository = ShoppingRepository(db.shoppingDao())

        // Create ViewModel with a safe factory
        val viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(ShoppingViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return ShoppingViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        )[ShoppingViewModel::class.java]

        // Set content with Compose
        setContent {
            ShoppingListScreen(viewModel)
        }
    }
}
