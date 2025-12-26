package com.deltax72.itcourses.utils

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class ToastManager {
    private val _messageState: MutableStateFlow<String?> =
        MutableStateFlow(null)

    fun show(message: String) {
        _messageState.update {
            message
        }
    }

    private fun clear() {
        _messageState.update {
            null
        }
    }

    @Composable
    fun Show(context: Context) {
        LaunchedEffect(_messageState) {
            _messageState.value?.let {
                Toast.makeText(
                    context,
                    _messageState.value,
                    Toast.LENGTH_LONG
                ).show()
            }
            clear()
        }
    }
}