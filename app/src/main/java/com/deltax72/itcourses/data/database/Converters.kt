package com.deltax72.itcourses.data.database

import androidx.room.TypeConverter
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.data.database.models.CoursesItem
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject
import org.koin.core.qualifier.named

class Converters: KoinComponent {
    private val moshi: Moshi by inject<Moshi>(
        qualifier = named("moshi")
    )

    private val coursesType = Types.newParameterizedType(List::class.java, CourseModel::class.java)
    private val coursesAdapter = moshi.adapter<List<CourseModel>>(coursesType)

    @TypeConverter
    fun stringToCourses(
        string: String
    ) = coursesAdapter.fromJson(string).orEmpty()

    @TypeConverter
    fun coursesToString(
        courses: List<CourseModel>
    ) = coursesAdapter.toJson(courses)

    private val coursesItemAdapter = moshi.adapter(CoursesItem::class.java)

    @TypeConverter
    fun stringToItem(
        string: String
    ) = coursesItemAdapter.fromJson(string)

    @TypeConverter
    fun itemToString(
        coursesItem: CoursesItem
    ) = coursesItemAdapter.toJson(coursesItem)
}