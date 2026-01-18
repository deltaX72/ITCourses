package com.deltax72.presentation.viewmodel

interface EventHandler <E> {
    fun onEvent(event: E)
    fun onEvent(event: () -> E)
    fun onEvent(vararg events: E)
    fun onEvent(vararg events: () -> E)
}