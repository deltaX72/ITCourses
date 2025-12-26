package com.deltax72.itcourses.presentation.screens.main.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.R
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.buttonSmall
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun CourseDescriptionView(
    modifier: Modifier = Modifier,
    course: CourseModel = CourseModel()
) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start,
        modifier = modifier
            .padding(
                top = 16.dp,
                bottom = 16.dp,
                start = 16.dp,
                end = 12.dp
            )
    ) {
        Text(
            text = course.title,
            color = MaterialTheme.colors.white,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier
        )

        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .wrapContentSize()
                .padding(
                    top = 12.dp
                )
        ) {
            Text(
                text = course.text,
                color = MaterialTheme.colors.white70,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom,
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                Text(
                    text = "${course.price} ₽",
                    color = MaterialTheme.colors.white,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier
                        .padding(
                            top = 10.dp
                        )
                )

                Row(
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                ) {
                    Text(
                        text = "Подробнее",
                        color = MaterialTheme.colors.green,
                        style = MaterialTheme.typography.buttonSmall,
                        modifier = Modifier
                    )

                    Image(
                        painter = painterResource(
                            id = R.drawable.ic_arrow_right_short_fill
                        ),
                        contentDescription = "",
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun CourseDescriptionView_Preview() {
    PreviewBox {
        CourseDescriptionView(
            course = CourseModel(
                title = "Java-разработчик с нуля",
                text = "Освойте backend-разработку и программирование на Java, фреймворки Spring и Maven, работу с базами данных и API. Создайте свой собственный проект, собрав портфолио и став востребованным специалистом для любой IT компании.",
                price = "999 ₽",
            )
        )
    }
}