package com.deltax72.itcourses.presentation.screens.main.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.R
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.button
import com.deltax72.itcourses.presentation.ui.theme.buttonSmall
import com.deltax72.itcourses.presentation.ui.theme.caption
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun MainViewDisplay(
    courses: List<CourseModel> = emptyList(),
    onBookmarkClicked: (Long) -> Unit = {},
    onFilterButtonClicked: () -> Unit = {}
) {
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
                text = "По дате добавления",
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
fun MainViewDisplay_Preview() {
    PreviewBox {
        MainViewDisplay(
            courses = listOf(
                CourseModel(

                )
            )
        )
    }
}