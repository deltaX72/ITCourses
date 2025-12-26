package com.deltax72.itcourses.presentation.screens.main.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.R
import com.deltax72.itcourses.data.database.models.CourseModel
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.buttonSmall
import com.deltax72.itcourses.presentation.ui.theme.caption
import com.deltax72.itcourses.presentation.ui.theme.colors

@Composable
fun CourseCardView(
    modifier: Modifier = Modifier,
    course: CourseModel = CourseModel(),
    onBookmarkClicked: (Long) -> Unit = {}
) {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start,
        modifier = modifier
            .clip(
                shape = RoundedCornerShape(16.dp)
            )
            .background(
                color = MaterialTheme.colors.darkGray
            )
    ) {
        Box(
            contentAlignment = Alignment.TopStart,
            modifier = Modifier
        ) {
            Column(
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.End,
                modifier = Modifier
                    .paint(
                        painter = painterResource(
                            id = R.drawable.image_preview_course
                        ),
                        contentScale = ContentScale.Crop
                    )
                    .padding(8.dp)
                    .height(114.dp)
                
            ) {
                BookmarkView(
                    course = course,
                    onBookmarkClicked = onBookmarkClicked
                )

                Box(
                    contentAlignment = Alignment.BottomStart,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    CourseInfoView(
                        course = course,
                        modifier = Modifier
                            .wrapContentSize()
                    )
                }
            }
        }

        CourseDescriptionView(
            course = course,
            modifier = Modifier
                .wrapContentSize()
        )
    }
}

@Preview
@Composable
fun CourseCardView_Preview() {
    PreviewBox {
        CourseCardView(

        )
    }
}

//Image(
//painter = painterResource(
//id = R.drawable.image_preview_course
//),
//contentDescription = "",
//contentScale = ContentScale.Crop,
//modifier = Modifier
//.fillMaxWidth()
//.clip(
//shape = RoundedCornerShape(16.dp)
//)
//)