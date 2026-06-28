package com.example.cluttermanager.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.cluttermanager.data.model.StorageLocation
import kotlinx.coroutines.flow.Flow

@Dao
interface StorageLocationDao {
    @Query("SELECT * FROM storage_locations ORDER BY name")
    fun getAllLocations(): Flow<List<StorageLocation>>

    @Query("SELECT * FROM storage_locations WHERE id = :id")
    suspend fun getLocationById(id: Long): StorageLocation?

    @Query("SELECT * FROM storage_locations WHERE parentId IS NULL")
    fun getRootLocations(): Flow<List<StorageLocation>>

    @Query("SELECT * FROM storage_locations WHERE parentId = :parentId")
    fun getChildLocations(parentId: Long): Flow<List<StorageLocation>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(location: StorageLocation): Long

    @Update
    suspend fun update(location: StorageLocation)

    @Delete
    suspend fun delete(location: StorageLocation)
}
