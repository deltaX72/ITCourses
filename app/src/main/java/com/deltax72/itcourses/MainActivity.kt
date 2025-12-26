package com.deltax72.itcourses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.deltax72.itcourses.presentation.ui.theme.ITCoursesTheme
import com.deltax72.itcourses.presentation.navigation.Navigation
import com.deltax72.itcourses.presentation.navigation.NavigationViewModel
import org.koin.androidx.compose.koinViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ITCoursesTheme {
                Navigation(
                    koinViewModel<NavigationViewModel>()
                )
            }
        }
    }
}