package com.deltax72.presentation.ui.screen.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.domain.model.course.CourseModel
import com.deltax72.presentation.R
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.theme.colors

@Composable
fun BookmarkView(
    modifier: Modifier = Modifier,
    course: CourseModel = CourseModel(),
    onBookmarkClicked: (Long) -> Unit = {}
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .wrapContentSize()
            .background(
                shape = CircleShape,
                color = MaterialTheme.colors.glass
            )
            .clickable(
                enabled = true
            ) {
                onBookmarkClicked(course.id)
            }
    ) {
        Image(
            painter = painterResource(
                id =
                    if (course.hasLike) R.drawable.ic_bookmark_fill
                    else R.drawable.ic_bookmark
            ),
            contentDescription = "",
            modifier = Modifier
                .padding(6.dp)
                .size(16.dp)
        )
    }
}

@Preview
@Composable
fun BookmarkView_Preview() {
    PreviewBox {
        BookmarkView(

        )
    }
}