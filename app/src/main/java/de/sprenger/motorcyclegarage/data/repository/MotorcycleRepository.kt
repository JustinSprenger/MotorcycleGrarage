package de.sprenger.motorcyclegarage.data.repository

import de.sprenger.motorcyclegarage.data.model.Motorcycle
import de.sprenger.motorcyclegarage.data.model.MotorcycleDao
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MotorcycleRepository(private val motorcycleDao: MotorcycleDao) {
    fun getAllMotorcycles(): Flow<List<Motorcycle>> {
        return motorcycleDao.getAllMotorcycles().map { it ->
            it.sortedWith(compareBy<Motorcycle> {it.manufacturer}.thenBy { it.model })
        }
    }

    suspend fun updateMotorcycles(motorcycles: Motorcycle){
        motorcycleDao.update(motorcycles)
    }

    suspend fun addMotorcycles(motorcycles: Motorcycle){
        motorcycleDao.add(motorcycles)
    }

    suspend fun deleteMotorcycle(motorcycles: Motorcycle){
        motorcycleDao.delete(motorcycles)
    }
}