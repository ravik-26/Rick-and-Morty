package com.example.rickandmorty.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.ui.theme.RickAndMortyTheme
import com.example.rickandmorty.data.network.model.Location

@Composable
fun ListScreen(
    onItemClick: (Int) -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ListViewModel = hiltViewModel()
) {
    val characters = viewModel.characters.collectAsLazyPagingItems()
    ListScreenContent(
        characters = characters,
        onItemClick = onItemClick,
        onLogoutClick = onLogoutClick,
        modifier = modifier
    )
}

@Composable
fun ListScreenContent(
    characters: LazyPagingItems<Character>,
    onItemClick: (Int) -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Scaffold(modifier = modifier.fillMaxSize(), floatingActionButton = {
        Button(
            modifier = Modifier,
            onClick = onLogoutClick
        ) {
            Text(text = "Logout")
        }
    }) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when (characters.loadState.refresh) {
                is LoadState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is LoadState.Error -> {
                    Text(
                        text = "Something went wrong",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    CharacterList(
                        characters = characters,
                        onItemClick = onItemClick
                    )
                }
            }
        }
    }
}

@Composable
fun CharacterList(
    characters: LazyPagingItems<Character>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(characters.itemCount) { index ->
            val character = characters[index]
            character?.let {
                CharacterListItem(
                    character = it,
                    onItemClick = onItemClick
                )
            }
        }
    }
}

@Composable
fun CharacterListItem(
    character: Character,
    onItemClick: (Int) -> Unit,
) {
    ListItem(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onItemClick(character.id) },
        headlineContent = { Text(text = character.name) },
        supportingContent = { Text(text = character.location.name) }
    )
}

@Preview(showBackground = true)
@Composable
private fun ListScreenPreview() {
    RickAndMortyTheme {
        ListScreen(
            onItemClick = {},
            onLogoutClick = {}
        )
    }
}
