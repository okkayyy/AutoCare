package pl.merito.storchylo.autocare.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import pl.merito.storchylo.autocare.data.dao.CarDao
import pl.merito.storchylo.autocare.data.entity.Car

@Database(
    entities = [Car::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun carDao(): CarDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "autocare_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}