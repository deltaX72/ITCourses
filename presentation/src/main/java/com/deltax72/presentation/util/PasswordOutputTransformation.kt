package com.deltax72.presentation.util

import androidx.compose.foundation.text.input.OutputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.runtime.Stable

@Stable
data object PasswordOutputTransformation: OutputTransformation {
    override fun TextFieldBuffer.transformOutput() {
        val str: StringBuilder = StringBuilder()

        repeat(length) { i ->
            str.append("*")
        }

        replace(0, length, str.toString())
    }

}