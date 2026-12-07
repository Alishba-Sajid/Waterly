package com.example.waterly.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.waterly.domain.repository.WaterRepository
import kotlinx.coroutines.launch

class ResetWaterDataViewModel(
    private val waterRepository: WaterRepository
) : ViewModel() {

    fun resetWaterData() {
        viewModelScope.launch {
            waterRepository.deleteAllEntries()
        }
    }
}
