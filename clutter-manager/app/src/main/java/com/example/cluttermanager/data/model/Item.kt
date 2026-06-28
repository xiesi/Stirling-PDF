package com.example.cluttermanager.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "items")
data class Item(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val categoryId: Long? = null,
    val storageLocationId: Long,
    val quantity: Int = 1,
    val imageUrl: String? = null,
    val description: String? = null,
    val purchaseDate: LocalDateTime? = null,
    val expiryDate: LocalDateTime? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val icon: String? = null,
    val color: String? = null
)

@Entity(tableName = "storage_locations")
data class StorageLocation(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val type: String, // 房间、柜子、抽屉等
    val parentId: Long? = null,
    val description: String? = null
)

@Entity(tableName = "inventory_records")
data class InventoryRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val itemId: Long,
    val type: String, // ADD, REMOVE, INVENTORY
    val quantity: Int,
    val imageUrl: String? = null,
    val note: String? = null,
    val createdAt: LocalDateTime = LocalDateTime.now()
)

@Entity(tableName = "family_members")
data class FamilyMember(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val avatarUrl: String? = null,
    val role: String // OWNER, ADMIN, MEMBER
)
