package de.sprenger.motorcyclegarage.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import de.sprenger.motorcyclegarage.data.model.Motorcycle
import de.sprenger.motorcyclegarage.data.model.MotorcycleDao

@Database(entities = [Motorcycle::class], version = 1, exportSchema = false)
abstract class MotorcycleDatabase: RoomDatabase() {
    abstract fun motorcycleDao(): MotorcycleDao
}