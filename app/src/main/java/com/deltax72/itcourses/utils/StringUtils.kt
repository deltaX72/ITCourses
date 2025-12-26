package com.deltax72.itcourses.utils

fun String.isContainsNotCyrillicSymbols(): Boolean {
    if (isEmpty()) return false

    forEach {
        if (Character.UnicodeBlock.of(it) != Character.UnicodeBlock.CYRILLIC) {
            return true
        }
    }

    return false
}

fun String.isContainsCyrillicSymbols(): Boolean {
    if (isEmpty()) return false

    forEach {
        if (Character.UnicodeBlock.of(it) == Character.UnicodeBlock.CYRILLIC) {
            return true
        }
    }

    return false
}

fun isEmailValid(value: String) =
    "\\b[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}\\b".toRegex() in value