package com.example.cluttermanager.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.cluttermanager.data.model.InventoryRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface InventoryRecordDao {
    @Query("SELECT * FROM inventory_records ORDER BY createdAt DESC")
    fun getAllRecords(): Flow<List<InventoryRecord>>

    @Query("SELECT * FROM inventory_records WHERE itemId = :itemId ORDER BY createdAt DESC")
    fun getRecordsByItem(itemId: Long): Flow<List<InventoryRecord>>

    @Query("SELECT * FROM inventory_records WHERE type = :type ORDER BY createdAt DESC")
    fun getRecordsByType(type: String): Flow<List<InventoryRecord>>

    @Insert
    suspend fun insert(record: InventoryRecord): Long

    @Query("SELECT COUNT(*) FROM inventory_records WHERE type = 'INVENTORY'")
    suspend fun getInventoryCount(): Int
}
