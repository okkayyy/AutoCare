package pl.merito.storchylo.autocare.data.container

import android.content.Context
import pl.merito.storchylo.autocare.data.database.AppDatabase
import pl.merito.storchylo.autocare.data.dao.CarDao

class AppContainer(context: Context) {

    private val database = AppDatabase.getDatabase(context)

    val carDao: CarDao = database.carDao()
}