package com.deltax72.presentation.ui.screen.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.deltax72.domain.model.course.CourseModel
import com.deltax72.presentation.R
import com.deltax72.presentation.ui.screen.home.views.CourseCardView
import com.deltax72.presentation.ui.theme.colors
import com.deltax72.presentation.util.PreviewBox
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Composable
fun FavoritesViewDisplay(
    coursesStateFlow: StateFlow<List<CourseModel>> = MutableStateFlow(emptyList()),
    onBookmarkClicked: (Long) -> Unit = {},
) {
    val courses by coursesStateFlow.collectAsStateWithLifecycle()

    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start,
        modifier = Modifier
            .fillMaxSize()
            .padding(
                horizontal = 16.dp,
                vertical = 16.dp
            )
    ) {
        Text(
            text = stringResource(R.string.favorites_header),
            color = MaterialTheme.colors.white,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(
                    bottom = 16.dp
                )
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(courses.size) { item ->
                CourseCardView(
                    course = courses[item],
                    onBookmarkClicked = onBookmarkClicked,
                    modifier = Modifier
                        .padding(
                            bottom = 16.dp
                        )
                )
            }
        }
    }
}

@Preview
@Composable
fun FavoritesViewDisplay_Preview() {
    PreviewBox {
        FavoritesViewDisplay(
            MutableStateFlow(listOf(
                CourseModel(
                    publishDate = "2024-01-01"
                ),
                CourseModel(
                    publishDate = "2024-01-01"
                )
            ))
        )
    }
}