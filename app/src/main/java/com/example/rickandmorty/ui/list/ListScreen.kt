package com.example.rickandmorty.ui.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.rickandmorty.util.Resource
import com.example.rickandmorty.data.network.model.Location
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.ui.theme.RickAndMortyTheme

@Composable
fun ListScreen(
    onItemClick: (Int) -> Unit,
    onLogoutClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    ListScreenContent(
        uiState = uiState,
        onItemClick = onItemClick,
        onLogoutClick = onLogoutClick,
        modifier = modifier
    )
}

@Composable
fun ListScreenContent(
    uiState: Resource<List<Character>>,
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
        when (uiState) {
            is Resource.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.padding(paddingValues)
                    )
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = uiState.message,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }

            is Resource.Success -> {
                CharacterList(
                    characters = uiState.data,
                    onItemClick = onItemClick,
                    modifier = Modifier.padding(paddingValues)
                )
            }
        }
    }
}

@Composable
fun CharacterList(
    characters: List<Character>,
    onItemClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = characters,
            key = { it.id }
        ) { character ->
            CharacterListItem(
                character = character,
                onItemClick = onItemClick
            )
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
            .clickable {
                onItemClick(character.id)
            },
        headlineContent = {
            Text(text = character.name)
        },
        supportingContent = {
            Text(text = character.location.name)
        }
    )
}


@Preview(showBackground = true)
@Composable
private fun ListScreenSuccessPreview() {
    val characters = listOf(
        Character(
            id = 1,
            name = "Rick Sanchez",
            gender = "Male",
            image = "",
            location = Location(name = "Citadel of Ricks", url = "")
        ),
        Character(
            id = 2,
            name = "Morty Smith",
            gender = "Male",
            image = "",
            location = Location(name = "Citadel of Ricks", url = "")
        )
    )
    RickAndMortyTheme {
        ListScreenContent(
            uiState = Resource.Success(characters),
            onItemClick = {},
            onLogoutClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ListScreenErrorPreview() {
    RickAndMortyTheme {
        ListScreenContent(
            uiState = Resource.Error("Something went wrong"),
            onItemClick = {},
            onLogoutClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ListScreenLoadingPreview() {
    RickAndMortyTheme {
        ListScreenContent(
            uiState = Resource.Loading(),
            onItemClick = {},
            onLogoutClick = {}
        )
    }
}
