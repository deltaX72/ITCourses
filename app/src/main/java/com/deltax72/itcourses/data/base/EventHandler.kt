package com.deltax72.itcourses.data.base

interface EventHandler <E> {
    fun onEvent(event: E)
    fun onEvent(event: () -> E)
    fun onEvent(vararg events: E)
    fun onEvent(vararg events: () -> E)
}