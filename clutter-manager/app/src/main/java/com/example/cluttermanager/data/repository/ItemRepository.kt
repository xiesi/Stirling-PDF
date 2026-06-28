package com.example.cluttermanager.data.repository

import com.example.cluttermanager.data.local.ItemDao
import com.example.cluttermanager.data.model.Item
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ItemRepository @Inject constructor(
    private val itemDao: ItemDao
) {
    fun getAllItems(): Flow<List<Item>> = itemDao.getAllItems()

    suspend fun getItemById(id: Long): Item? = itemDao.getItemById(id)

    fun getItemsByLocation(locationId: Long): Flow<List<Item>> = itemDao.getItemsByLocation(locationId)

    fun getItemsByCategory(categoryId: Long): Flow<List<Item>> = itemDao.getItemsByCategory(categoryId)

    fun searchItems(query: String): Flow<List<Item>> = itemDao.searchItems(query)

    suspend fun insert(item: Item): Long = itemDao.insert(item)

    suspend fun update(item: Item) = itemDao.update(item)

    suspend fun delete(item: Item) = itemDao.delete(item)

    suspend fun decreaseQuantity(itemId: Long, amount: Int) = itemDao.decreaseQuantity(itemId, amount)

    suspend fun increaseQuantity(itemId: Long, amount: Int) = itemDao.increaseQuantity(itemId, amount)
}
