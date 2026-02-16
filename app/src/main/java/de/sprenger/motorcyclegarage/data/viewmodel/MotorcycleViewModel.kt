package de.sprenger.motorcyclegarage.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.sprenger.motorcyclegarage.data.model.Motorcycle
import de.sprenger.motorcyclegarage.data.repository.MotorcycleRepository
import kotlinx.coroutines.launch

class MotorcycleViewModel(private val repository: MotorcycleRepository): ViewModel() {
    val motorcycleList = repository.getAllMotorcycles()

    fun addMotorcycle(motorcycle: Motorcycle){
        viewModelScope.launch {
            repository.addMotorcycles(motorcycle)
        }
    }

    fun updateMotorcycle(motorcycle: Motorcycle){
        viewModelScope.launch {
            repository.updateMotorcycles(motorcycle)
        }
    }

    fun deleteMotorcycle(motorcycle: Motorcycle) {
        viewModelScope.launch {
            repository.deleteMotorcycle(motorcycle)
        }
    }
}