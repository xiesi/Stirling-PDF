package com.example.cluttermanager.ui.screens.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cluttermanager.data.model.Category
import com.example.cluttermanager.data.model.Item
import com.example.cluttermanager.data.model.StorageLocation
import com.example.cluttermanager.data.repository.CategoryRepository
import com.example.cluttermanager.data.repository.ItemRepository
import com.example.cluttermanager.data.repository.StorageLocationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddItemViewModel @Inject constructor(
    private val itemRepository: ItemRepository,
    private val categoryRepository: CategoryRepository,
    private val storageLocationRepository: StorageLocationRepository
) : ViewModel() {

    private val _categories = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _categories.asStateFlow()

    private val _locations = MutableStateFlow<List<StorageLocation>>(emptyList())
    val locations: StateFlow<List<StorageLocation>> = _locations.asStateFlow()

    private val _saveSuccess = MutableStateFlow(false)
    val saveSuccess: StateFlow<Boolean> = _saveSuccess.asStateFlow()

    init {
        loadCategories()
        loadLocations()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            categoryRepository.getAllCategories().collect { categories ->
                _categories.value = categories
            }
        }
    }

    private fun loadLocations() {
        viewModelScope.launch {
            storageLocationRepository.getAllLocations().collect { locations ->
                _locations.value = locations
            }
        }
    }

    fun saveItem(
        name: String,
        categoryId: Long?,
        storageLocationId: Long,
        quantity: Int,
        imageUrl: String?,
        description: String?
    ) {
        viewModelScope.launch {
            val item = Item(
                name = name,
                categoryId = categoryId,
                storageLocationId = storageLocationId,
                quantity = quantity,
                imageUrl = imageUrl,
                description = description
            )
            itemRepository.insert(item)
            _saveSuccess.value = true
        }
    }

    fun resetSaveSuccess() {
        _saveSuccess.value = false
    }
}
