package de.sprenger.motorcyclegarage.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "motorcycle_table")
class Motorcycle(
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,

    @ColumnInfo(name = "manufacturer")
    var manufacturer: Manufacturer = Manufacturer.NONE,

    @ColumnInfo(name = "model")
    var model: MotorcycleModel = MotorcycleModel.NONE,

    @ColumnInfo(name = "power")
    var power: Int = 0,

    @ColumnInfo(name = "type")
    var type: MotorcycleType = MotorcycleType.NONE,

    @ColumnInfo(name = "constructionyear")
    var constructionyear: Int = 0
)