package com.example.cluttermanager.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.cluttermanager.data.local.Converters
import com.example.cluttermanager.data.model.Category
import com.example.cluttermanager.data.model.FamilyMember
import com.example.cluttermanager.data.model.InventoryRecord
import com.example.cluttermanager.data.model.Item
import com.example.cluttermanager.data.model.StorageLocation

@Database(
    entities = [
        Item::class,
        Category::class,
        StorageLocation::class,
        InventoryRecord::class,
        FamilyMember::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun itemDao(): ItemDao
    abstract fun categoryDao(): CategoryDao
    abstract fun storageLocationDao(): StorageLocationDao
    abstract fun inventoryRecordDao(): InventoryRecordDao
    abstract fun familyMemberDao(): FamilyMemberDao
}
