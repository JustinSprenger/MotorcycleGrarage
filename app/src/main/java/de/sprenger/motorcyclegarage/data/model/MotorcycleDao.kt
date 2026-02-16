package de.sprenger.motorcyclegarage.data.model

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MotorcycleDao {
    @Insert
    suspend fun add(motorcycle: Motorcycle)

    @Update
    suspend fun update(motorcycle: Motorcycle)

    @Delete
    suspend fun delete(motorcycle: Motorcycle)

    @Query("SELECT * FROM motorcycle_table")
    fun getAllMotorcycles(): Flow<List<Motorcycle>>

    @Query("SELECT * FROM motorcycle_table WHERE id = :id ORDER BY manufacturer ASC")
    fun getMotorcycleById(id: Int): Flow<Motorcycle>
}
