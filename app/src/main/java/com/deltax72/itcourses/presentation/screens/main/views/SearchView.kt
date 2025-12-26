package com.deltax72.itcourses.presentation.screens.main.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.itcourses.R
import com.deltax72.itcourses.presentation.ui.PreviewBox
import com.deltax72.itcourses.presentation.ui.theme.colors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchView(
    modifier: Modifier = Modifier,
    onFilterButtonClicked: () -> Unit = {}
) {
    val searchBarState = rememberSearchBarState()

    Row(
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
    ) {
        SearchBar(
            state = searchBarState,
            inputField = {
                SearchBarDefaults.InputField(
                    query = "",
                    onQueryChange = {

                    },
                    onSearch = {

                    },
                    placeholder = {
                        Text(
                            text = "Search courses...",
                            color = MaterialTheme.colors.white50,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    },
                    leadingIcon = {
                        Image(
                            painter = painterResource(
                                id = R.drawable.ic_search
                            ),
                            contentDescription = ""
                        )
                    },
                    expanded = false,
                    onExpandedChange = {

                    },
                    modifier = Modifier
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 8.dp)
                .weight(1f)
        )

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .background(
                    shape = CircleShape,
                    color = MaterialTheme.colors.darkGray
                )
                .clickable(
                    enabled = true,
                    onClick = onFilterButtonClicked
                )
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.ic_filter
                ),
                contentDescription = "",
                modifier = Modifier
                    .padding(16.dp)
                    .size(24.dp)
            )
        }
    }
}

@Preview
@Composable
fun SearchView_Preview() {
    PreviewBox {
        SearchView(

        )
    }
}

/*
Column(
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .background(
                    color = MaterialTheme.colors.lightGray
                )
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = modifier
                    .wrapContentSize()
                    .padding(16.dp)
                    .background(
                        color = MaterialTheme.colors.lightGray
                    )
                    .paint(
                        painter = painterResource(
                            id = R.drawable.ic_search
                        ),
                    )
            ) {}
        }

        TextField(
            state = rememberTextFieldState(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colors.lightGray,
                unfocusedContainerColor = MaterialTheme.colors.lightGray,

                focusedTextColor = MaterialTheme.colors.white,

                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                errorIndicatorColor = Color.Transparent,
            ),
            contentPadding = PaddingValues(
                horizontal = 16.dp
            ),
            placeholder = {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                ) {
                    Text(
                        text = "123",
                        color = MaterialTheme.colors.white50,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier
                            .fillMaxWidth()
                    )
                }
            },
            lineLimits = TextFieldLineLimits.SingleLine,
            textStyle = MaterialTheme.typography.bodyMedium,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        )

//        Box(
//            contentAlignment = Alignment.Center,
//            modifier = Modifier
//                .fillMaxSize()
//                .background(
//                    shape = CircleShape,
//                    color = MaterialTheme.colors.darkGray
//                )
//                .weight(1f)
//                .paint(
//                    painter = painterResource(
//                        id = R.drawable.ic_filter
//                    ),
//                )
//        ) {}
 */
