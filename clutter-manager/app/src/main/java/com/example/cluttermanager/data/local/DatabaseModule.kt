package com.example.cluttermanager.data.local

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "clutter_manager_database"
        ).build()
    }

    @Provides
    fun provideItemDao(database: AppDatabase): ItemDao = database.itemDao()

    @Provides
    fun provideCategoryDao(database: AppDatabase): CategoryDao = database.categoryDao()

    @Provides
    fun provideStorageLocationDao(database: AppDatabase): StorageLocationDao = database.storageLocationDao()

    @Provides
    fun provideInventoryRecordDao(database: AppDatabase): InventoryRecordDao = database.inventoryRecordDao()

    @Provides
    fun provideFamilyMemberDao(database: AppDatabase): FamilyMemberDao = database.familyMemberDao()
}
