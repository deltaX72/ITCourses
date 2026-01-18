package com.deltax72.presentation.ui.screen.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.domain.model.course.CourseModel
import com.deltax72.presentation.R
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.theme.caption
import com.deltax72.presentation.ui.theme.colors
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun CourseInfoView(
    modifier: Modifier = Modifier,
    course: CourseModel = CourseModel()
) {
    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.Top,
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .wrapContentSize()
                .padding(
                    end = 4.dp
                )
                .background(
                    shape = RoundedCornerShape(size = 12.dp),
                    color = MaterialTheme.colors.glass
                )
                .padding(
                    vertical = 4.dp,
                    horizontal = 6.dp,
                )
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.ic_star_fill
                ),
                contentDescription = "",
                modifier = Modifier
                    .padding(
                        end = 4.dp
                    )
            )

            Text(
                text = course.rate,
                color = MaterialTheme.colors.white,
                style = MaterialTheme.typography.caption
            )
        }

        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.Top,
            modifier = Modifier
                .wrapContentSize()
                .background(
                    shape = RoundedCornerShape(size = 12.dp),
                    color = MaterialTheme.colors.glass
                )
                .padding(
                    vertical = 4.dp,
                    horizontal = 6.dp,
                )
        ) {
            val dateFormatter = DateTimeFormatter
                .ofPattern(stringResource(R.string.date_formatter_pattern))

            val formattedDate = LocalDate
                .parse(course.publishDate, dateFormatter)
            
            val result = DateTimeFormatter
                .ofPattern(stringResource(R.string.formatted_date_pattern))
                .withLocale(Locale(
                    stringResource(R.string.language_code),
                    stringResource(R.string.country_code)
                ))
                .format(formattedDate)

            Text(
                text = result,
                color = MaterialTheme.colors.white,
                style = MaterialTheme.typography.caption,
            )
        }
    }
}

@Preview
@Composable
fun CourseInfoView_Preview() {
    PreviewBox {
        CourseInfoView(
            course = CourseModel(
                rate = "4.9",
                publishDate = "2024-05-22"
            )
        )
    }
}