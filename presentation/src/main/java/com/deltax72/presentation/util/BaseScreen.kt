package com.deltax72.presentation.util

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import com.deltax72.presentation.viewmodel.BaseContract
import com.deltax72.presentation.viewmodel.BaseViewModel
import com.deltax72.presentation.navigation.NavigationManager

@Composable
inline fun <
        reified E: BaseContract.Event,
        reified S: BaseContract.ViewState,
> BaseScreen(
    navigationManager: NavigationManager,
    viewModel: BaseViewModel<E, S>,
    content: NavigationManager.(
        lifecycleEvent: Lifecycle.Event,
        state: S,
    ) -> Unit
) {
    val state by viewModel.state.collectAsState()

    val lifecycleEvent = rememberLifecycleEvent()

    val context = LocalContext.current

    val toastMessage by viewModel.toastMessage.collectAsState()

    navigationManager.apply {
        LaunchedEffect(toastMessage) {
            toastMessage?.let {
                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_LONG
                ).show()
            }
            viewModel.clearToastMessage()
        }

        content(
            lifecycleEvent,
            state
        )
    }
}