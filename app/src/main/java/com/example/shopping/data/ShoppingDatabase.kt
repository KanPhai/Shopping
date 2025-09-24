package com.example.shopping.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.shoppinglist.data.ShoppingItem

@Database(entities = [ShoppingItem::class], version = 1, exportSchema = false)
abstract class ShoppingDatabase : RoomDatabase() {
    abstract fun shoppingDao(): ShoppingDao
}
