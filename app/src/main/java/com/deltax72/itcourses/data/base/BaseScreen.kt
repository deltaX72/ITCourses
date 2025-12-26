package com.deltax72.itcourses.data.base

import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.Lifecycle
import com.deltax72.itcourses.presentation.navigation.NavigationViewModel
import com.deltax72.itcourses.utils.rememberLifecycleEvent

@Composable
inline fun <
        reified E: BaseContract.Event,
        reified S: BaseContract.ViewState,
> BaseScreen(
    navigationViewModel: NavigationViewModel,
    viewModel: BaseViewModel<E, S>,
    content: NavigationViewModel.(
        lifecycleEvent: Lifecycle.Event,
        state: S,
    ) -> Unit
) {
    val state by viewModel.state.collectAsState()

    val lifecycleEvent = rememberLifecycleEvent()

    val context = LocalContext.current

    val toastMessage by viewModel.toastMessage.collectAsState()

    navigationViewModel.apply {
        LaunchedEffect(toastMessage) {
            toastMessage?.let {
                Toast.makeText(
                    context,
                    it,
                    Toast.LENGTH_LONG
                ).show()
            }
            clearToastMessage()
        }

        content(lifecycleEvent, state)
    }
}