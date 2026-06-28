package com.example.cluttermanager.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.cluttermanager.data.model.Item
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Query("SELECT * FROM items ORDER BY updatedAt DESC")
    fun getAllItems(): Flow<List<Item>>

    @Query("SELECT * FROM items WHERE id = :id")
    suspend fun getItemById(id: Long): Item?

    @Query("SELECT * FROM items WHERE storageLocationId = :locationId")
    fun getItemsByLocation(locationId: Long): Flow<List<Item>>

    @Query("SELECT * FROM items WHERE categoryId = :categoryId")
    fun getItemsByCategory(categoryId: Long): Flow<List<Item>>

    @Query("SELECT * FROM items WHERE name LIKE '%' || :query || '%'")
    fun searchItems(query: String): Flow<List<Item>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: Item): Long

    @Update
    suspend fun update(item: Item)

    @Delete
    suspend fun delete(item: Item)

    @Query("UPDATE items SET quantity = quantity - :amount, updatedAt = datetime('now') WHERE id = :itemId")
    suspend fun decreaseQuantity(itemId: Long, amount: Int)

    @Query("UPDATE items SET quantity = quantity + :amount, updatedAt = datetime('now') WHERE id = :itemId")
    suspend fun increaseQuantity(itemId: Long, amount: Int)
}
