package de.sprenger.motorcyclegarage.data.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import de.sprenger.motorcyclegarage.data.repository.MotorcycleRepository

class ViewModelFactory(private val repository: MotorcycleRepository): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return MotorcycleViewModel(repository) as T
    }
}