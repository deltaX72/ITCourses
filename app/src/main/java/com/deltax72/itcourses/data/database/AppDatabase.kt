package com.deltax72.itcourses.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.data.database.models.CoursesItem
import com.deltax72.itcourses.data.screens.main.MainContract

@Database(
    entities = [
        CourseModel::class,
        CoursesItem::class
    ],
    version = 1,
    exportSchema = true,
)
abstract class AppDatabase: RoomDatabase() {
    abstract val courseDataSource: CourseModel.LocalDataSource

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        const val DATABASE_NAME = "app.db"

        fun getDatabase(context: Context): AppDatabase {
            synchronized(this) {
                try {
                    return INSTANCE!!
                } catch (e: NullPointerException) {
                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        AppDatabase::class.java,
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