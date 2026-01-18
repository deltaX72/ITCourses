package com.deltax72.data

import com.deltax72.data.local.entity.CourseEntity
import com.deltax72.data.remote.model.CourseDTO
import com.deltax72.domain.model.course.CourseModel

fun CourseEntity.toDomain() = CourseModel(
    id = id,
    title = title,
    text = text,
    price = price,
    rate = rate,
    startDate = startDate,
    hasLike = hasLike,
    publishDate = publishDate,
)

fun CourseModel.toDTO() = CourseEntity(
    id = id,
    title = title,
    text = text,
    price = price,
    rate = rate,
    startDate = startDate,
    hasLike = hasLike,
    publishDate = publishDate,
)

fun CourseDTO.toDomain() = CourseModel(
    id = id,
    title = title,
    text = text,
    price = price,
    rate = rate,
    startDate = startDate,
    hasLike = hasLike,
    publishDate = publishDate,
)