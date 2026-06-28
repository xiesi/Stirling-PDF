package com.example.cluttermanager.data.repository

import com.example.cluttermanager.data.local.InventoryRecordDao
import com.example.cluttermanager.data.model.InventoryRecord
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InventoryRecordRepository @Inject constructor(
    private val inventoryRecordDao: InventoryRecordDao
) {
    fun getAllRecords(): Flow<List<InventoryRecord>> = inventoryRecordDao.getAllRecords()

    fun getRecordsByItem(itemId: Long): Flow<List<InventoryRecord>> = inventoryRecordDao.getRecordsByItem(itemId)

    fun getRecordsByType(type: String): Flow<List<InventoryRecord>> = inventoryRecordDao.getRecordsByType(type)

    suspend fun insert(record: InventoryRecord): Long = inventoryRecordDao.insert(record)

    suspend fun getInventoryCount(): Int = inventoryRecordDao.getInventoryCount()
}
