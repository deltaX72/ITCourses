package com.deltax72.presentation.ui.screen.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.deltax72.domain.model.course.CourseModel
import com.deltax72.presentation.R
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.screen.home.views.CourseCardView
import com.deltax72.presentation.ui.screen.home.views.SearchView
import com.deltax72.presentation.ui.theme.button
import com.deltax72.presentation.ui.theme.colors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@Composable
fun HomeViewDisplay(
    coursesStateFlow: StateFlow<List<CourseModel>> = MutableStateFlow(emptyList()),
    onBookmarkClicked: (Long) -> Unit = {},
    onFilterButtonClicked: () -> Unit = {}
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
        SearchView(
            modifier = Modifier,
            onFilterButtonClicked = onFilterButtonClicked
        )

        Row(
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    vertical = 16.dp
                )
        ) {
            Text(
                text = stringResource(R.string.sort_by_date_of_addition_text),
                color = MaterialTheme.colors.green,
                style = MaterialTheme.typography.button
            )

            Image(
                painter = painterResource(
                    id = R.drawable.ic_arrow_down_up
                ),
                contentDescription = "",
                alignment = Alignment.BottomEnd,
                modifier = Modifier
                    .padding(
                        start = 4.dp
                    )
            )
        }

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
fun HomeViewDisplay_Preview() {
    PreviewBox {
        HomeViewDisplay(
            coursesStateFlow = MutableStateFlow(listOf(
                CourseModel())
            )
        )
    }
}