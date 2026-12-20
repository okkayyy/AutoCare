package pl.merito.storchylo.autocare.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import pl.merito.storchylo.autocare.data.dao.CarDao
import pl.merito.storchylo.autocare.data.entity.Car

class CarViewModel(
    private val carDao: CarDao
) : ViewModel() {

    val cars: StateFlow<List<Car>> =
        carDao.getAllCars().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addCar(car: Car) {
        viewModelScope.launch {
            carDao.insertCar(car)
        }
    }

    fun updateCar(car: Car) {
        viewModelScope.launch {
            carDao.updateCar(car)
        }
    }

    fun deleteCar(carId: Long) {
        viewModelScope.launch {
            carDao.softDeleteCar(carId)
        }
    }
}