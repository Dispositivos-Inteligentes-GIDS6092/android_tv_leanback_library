package mx.utng.smarthealthmonitor.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import mx.utng.smarthealthmonitor.data.model.LecturaFC

@Database(entities = [LecturaFC::class], version = 1, exportSchema = false)
abstract class SmartHealthDatabase : RoomDatabase() {
    abstract fun lecturaDao(): LecturaFCDao

    companion object {
        @Volatile
        private var INSTANCE: SmartHealthDatabase? = null

        fun getDatabase(context: Context): SmartHealthDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    SmartHealthDatabase::class.java,
                    "smarthealth_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
