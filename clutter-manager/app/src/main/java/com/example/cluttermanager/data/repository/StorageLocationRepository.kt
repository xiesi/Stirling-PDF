package com.example.cluttermanager.data.repository

import com.example.cluttermanager.data.local.StorageLocationDao
import com.example.cluttermanager.data.model.StorageLocation
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class StorageLocationRepository @Inject constructor(
    private val storageLocationDao: StorageLocationDao
) {
    fun getAllLocations(): Flow<List<StorageLocation>> = storageLocationDao.getAllLocations()

    suspend fun getLocationById(id: Long): StorageLocation? = storageLocationDao.getLocationById(id)

    fun getRootLocations(): Flow<List<StorageLocation>> = storageLocationDao.getRootLocations()

    fun getChildLocations(parentId: Long): Flow<List<StorageLocation>> = storageLocationDao.getChildLocations(parentId)

    suspend fun insert(location: StorageLocation): Long = storageLocationDao.insert(location)

    suspend fun update(location: StorageLocation) = storageLocationDao.update(location)

    suspend fun delete(location: StorageLocation) = storageLocationDao.delete(location)
}
