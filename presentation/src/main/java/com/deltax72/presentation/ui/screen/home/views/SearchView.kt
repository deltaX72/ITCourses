package com.deltax72.presentation.ui.screen.home.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.deltax72.presentation.R
import com.deltax72.presentation.util.PreviewBox
import com.deltax72.presentation.ui.theme.colors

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
                            text = stringResource(R.string.search_bar_placeholder),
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