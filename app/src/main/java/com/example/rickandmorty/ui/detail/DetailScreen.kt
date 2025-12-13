package com.example.rickandmorty.ui.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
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
import com.example.rickandmorty.data.network.model.Location
import com.example.rickandmorty.domain.model.Character
import com.example.rickandmorty.ui.theme.RickAndMortyTheme
import com.example.rickandmorty.util.Resource

@Composable
fun DetailScreen(
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    DetailScreenContent(
        uiState = uiState,
        modifier = modifier
    )
}


@Composable
fun DetailScreenContent(uiState: Resource<Character>, modifier: Modifier) {
    Scaffold(modifier = modifier.fillMaxSize()) { paddingValues ->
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
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = uiState.data.name)
                    Text(text = uiState.data.gender)
                    Text(text = uiState.data.location.name)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailScreenSuccessPreview() {
    val character = Character(
        id = 1,
        name = "Rick Sanchez",
        gender = "Male",
        image = "",
        location = Location(name = "Citadel of Ricks", url = "")
    )
    RickAndMortyTheme {
        DetailScreenContent(
            uiState = Resource.Success(character),
            modifier = Modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailScreenErrorPreview() {
    RickAndMortyTheme {
        DetailScreenContent(
            uiState = Resource.Error("Something went wrong"),
            modifier = Modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun DetailScreenLoadingPreview() {
    RickAndMortyTheme {
        DetailScreenContent(
            uiState = Resource.Loading(),
            modifier = Modifier
        )
    }
}
