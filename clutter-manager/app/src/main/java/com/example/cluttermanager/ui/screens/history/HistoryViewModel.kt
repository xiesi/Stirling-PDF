package com.example.cluttermanager.ui.screens.history

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cluttermanager.data.model.InventoryRecord
import com.example.cluttermanager.data.repository.InventoryRecordRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HistoryViewModel @Inject constructor(
    private val inventoryRecordRepository: InventoryRecordRepository
) : ViewModel() {

    private val _records = MutableStateFlow<List<InventoryRecord>>(emptyList())
    val records: StateFlow<List<InventoryRecord>> = _records.asStateFlow()

    private val _filteredRecords = MutableStateFlow<List<InventoryRecord>>(emptyList())
    val filteredRecords: StateFlow<List<InventoryRecord>> = _filteredRecords.asStateFlow()

    init {
        loadRecords()
    }

    private fun loadRecords() {
        viewModelScope.launch {
            inventoryRecordRepository.getAllRecords().collect { records ->
                _records.value = records
                _filteredRecords.value = records
            }
        }
    }

    fun filterByType(type: String) {
        viewModelScope.launch {
            inventoryRecordRepository.getRecordsByType(type).collect { records ->
                _filteredRecords.value = records
            }
        }
    }

    fun resetFilter() {
        _filteredRecords.value = _records.value
    }
}
