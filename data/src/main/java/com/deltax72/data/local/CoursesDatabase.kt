package com.deltax72.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.deltax72.data.local.entity.CourseEntity
import com.deltax72.data.local.source.CourseLocalDataSource

@Database(
    entities = [
        CourseEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class CoursesDatabase: RoomDatabase() {
    abstract val courseDataSource: CourseLocalDataSource

    companion object {
        @Volatile
        private var INSTANCE: CoursesDatabase? = null

        const val DATABASE_NAME = "app.db"

        fun getDatabase(context: Context): CoursesDatabase {
            synchronized(this) {
                try {
                    return INSTANCE!!
                } catch (e: NullPointerException) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        CoursesDatabase::class.java,
                        DATABASE_NAME
                    )
                        .fallbackToDestructiveMigration(false)
                        .build()
                    INSTANCE?.openHelper?.writableDatabase
                    return INSTANCE!!
                }
            }
        }
    }
}