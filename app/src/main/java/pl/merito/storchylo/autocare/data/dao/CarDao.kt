package pl.merito.storchylo.autocare.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import pl.merito.storchylo.autocare.data.entity.Car

@Dao
interface CarDao {

    // Pobiera wszystkie aktywne samochody i obserwuje zmiany.
    @Query("SELECT * FROM cars WHERE isDeleted = 0 ORDER BY createdAt DESC")
    fun getAllCars(): Flow<List<Car>>

    // Pobiera jeden samochód na podstawie identyfikatora.
    @Query("SELECT * FROM cars WHERE id = :carId AND isDeleted = 0")
    suspend fun getCarById(carId: Long): Car?

    // Dodaje nowy samochód.
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertCar(car: Car): Long

    // Aktualizuje dane samochodu.
    @Update
    suspend fun updateCar(car: Car)

    // Usuwa samochód fizycznie z bazy.
    @Delete
    suspend fun deleteCarPermanently(car: Car)

    // Usuwa samochód logicznie.
    @Query(
        """
        UPDATE cars
        SET isDeleted = 1, deletedAt = :deletedAt
        WHERE id = :carId
        """
    )
    suspend fun softDeleteCar(carId: Long, deletedAt: Long = System.currentTimeMillis())

    // Pobiera również samochody usunięte logicznie.
    @Query("SELECT * FROM cars ORDER BY createdAt DESC")
    fun getAllCarsIncludingDeleted(): Flow<List<Car>>
}