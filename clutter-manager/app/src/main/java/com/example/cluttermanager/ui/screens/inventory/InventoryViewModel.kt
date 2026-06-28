package com.example.cluttermanager.ui.screens.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cluttermanager.data.model.Item
import com.example.cluttermanager.data.repository.ItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InventoryViewModel @Inject constructor(
    private val itemRepository: ItemRepository
) : ViewModel() {

    private val _items = MutableStateFlow<List<Item>>(emptyList())
    val items: StateFlow<List<Item>> = _items.asStateFlow()

    private val _filteredItems = MutableStateFlow<List<Item>>(emptyList())
    val filteredItems: StateFlow<List<Item>> = _filteredItems.asStateFlow()

    init {
        loadItems()
    }

    private fun loadItems() {
        viewModelScope.launch {
            itemRepository.getAllItems().collect { items ->
                _items.value = items
                _filteredItems.value = items
            }
        }
    }

    fun filterByCategory(categoryId: Long) {
        viewModelScope.launch {
            itemRepository.getItemsByCategory(categoryId).collect { items ->
                _filteredItems.value = items
            }
        }
    }

    fun filterByLocation(locationId: Long) {
        viewModelScope.launch {
            itemRepository.getItemsByLocation(locationId).collect { items ->
                _filteredItems.value = items
            }
        }
    }

    fun searchItems(query: String) {
        viewModelScope.launch {
            itemRepository.searchItems(query).collect { items ->
                _filteredItems.value = items
            }
        }
    }

    fun resetFilter() {
        _filteredItems.value = _items.value
    }
}
