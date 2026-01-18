package com.deltax72.presentation.navigation.bottombar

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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.presentation.navigation.NavigationManager
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationStateModel
import com.deltax72.presentation.navigation.bottombar.state.NavigationBarActiveState
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationItemModel
import com.deltax72.presentation.navigation.bottombar.model.BottomNavigationBarModel
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.theme.caption
import com.deltax72.presentation.ui.theme.colors

@Composable
fun BottomNavigationBarView(
    state: BottomNavigationStateModel?,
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
        val manager = NavigationManager(
            context = null
        )

        BottomNavigationBarView(
            BottomNavigationStateModel(
                activeState = NavigationBarActiveState.Enabled,
                items = BottomNavigationBarModel.BottomMainModel(
                    navigationManager = manager
                ),
                selectedItem = BottomNavigationItemModel.Home(
                    navigationManager = manager
                ),
            ),
        )
    }
}