package com.deltax72.itcourses.presentation.navigation.views

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.presentation.navigation.states.BottomNavigationState
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarActiveState
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItem
import com.deltax72.itcourses.presentation.navigation.states.NavigationBarItems
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.caption
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun BottomNavigationBarView(
    state: BottomNavigationState?,
) {
    when (state?.activeState) {
        is NavigationBarActiveState.Enabled -> {
            Column(
                verticalArrangement = Arrangement.Top
            ) {
                HorizontalDivider(
                    color = MaterialTheme.colors.stroke,
                    modifier = Modifier
                        .height(1.5.dp)
                        .fillMaxWidth()
                )
                NavigationBar(
                    containerColor = MaterialTheme.colors.darkGray,
                    contentColor = MaterialTheme.colors.lightGray,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                ) {
                    state.items.items.forEach { item ->
                        val isSelected = state.selectedItem.screen == item.screen
                        NavigationBarItem(
                            selected = isSelected,
                            onClick = {
                                item.onEvent()
                            },
                            icon = {
                                Icon(
                                    contentDescription = item.title,
                                    imageVector = ImageVector.vectorResource(
                                        id = item.icon!!
                                    ),
                                    tint =
                                        if (isSelected) MaterialTheme.colors.green
                                        else MaterialTheme.colors.white,
                                    modifier = Modifier
                                        .padding(horizontal = 16.dp)
                                        .size(32.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = item.title,
                                    style = MaterialTheme.typography.caption
                                )
                            },
                            colors = NavigationBarItemDefaults.colors(
                                selectedTextColor = MaterialTheme.colors.green,
                                indicatorColor = MaterialTheme.colors.lightGray
                            ),
                        )
                    }
                }
            }
        }
        else -> {}
    }
}

@Preview
@Composable
fun BottomNavigationBarView_Preview() {
    PreviewBox {
        BottomNavigationBarView(
            BottomNavigationState(
                activeState = NavigationBarActiveState.Enabled,
                items = NavigationBarItems.BottomMain(
                    null
                ),
                selectedItem = NavigationBarItem.Main(),
            ),
        )
    }
}