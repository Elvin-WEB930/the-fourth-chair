package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        JournalEntryEntity::class,
        EpisodeProgressEntity::class,
        QuietSessionEntity::class,
        CachedEpisodeEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class FourthChairDatabase : RoomDatabase() {

    abstract fun fourthChairDao(): FourthChairDao

    companion object {
        @Volatile
        private var INSTANCE: FourthChairDatabase? = null

        fun getDatabase(context: Context): FourthChairDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    FourthChairDatabase::class.java,
                    "fourth_chair_db"
                ).fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
