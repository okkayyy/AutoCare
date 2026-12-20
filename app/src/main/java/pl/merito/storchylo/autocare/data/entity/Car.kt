package pl.merito.storchylo.autocare.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cars")
data class Car(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val brand: String,

    val model: String,

    val productionYear: Int? = null,

    val engine: String? = null,

    val fuelType: String? = null,

    val bodyType: String? = null,

    val transmission: String? = null,

    val vin: String? = null,

    val registrationNumber: String? = null,

    val createdAt: Long = System.currentTimeMillis(),

    val updatedAt: Long = System.currentTimeMillis(),

    // Informacje potrzebne do usuwania logicznego.
    val isDeleted: Boolean = false,

    val deletedAt: Long? = null
)