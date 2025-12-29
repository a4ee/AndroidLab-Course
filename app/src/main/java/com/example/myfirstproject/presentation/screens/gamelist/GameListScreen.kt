package com.example.myfirstproject.presentation.screens.gamelist

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfirstproject.R
import com.example.myfirstproject.domain.model.Game
import com.example.myfirstproject.domain.repository.SortType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameListScreen(
    modifier: Modifier = Modifier,
    viewModel: GameListViewModel = viewModel(),
    onNavigateToAddGame: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val sheetState = rememberModalBottomSheetState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.my_games)) },
                actions = {
                    TextButton(onClick = { viewModel.processCommand(GameListCommand.ShowSortSheet) }) {
                        Text(stringResource(R.string.sorting))
                    }
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(Icons.Default.Person, contentDescription = stringResource(R.string.profile))
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToAddGame) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.add_game))
            }
        }
    ) { paddingValues ->
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else if (state.games.isEmpty()) {
                Text(
                    text = stringResource(R.string.no_games),
                    modifier = Modifier.align(Alignment.Center),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp)
                ) {
                    items(state.games, key = { it.id }) { game ->
                        GameItem(
                            game = game,
                            onDelete = { viewModel.processCommand(GameListCommand.DeleteGame(game)) }
                        )
                    }
                }
            }
        }

        if (state.showSortSheet) {
            ModalBottomSheet(
                onDismissRequest = { viewModel.processCommand(GameListCommand.HideSortSheet) },
                sheetState = sheetState
            ) {
                SortingBottomSheet(
                    currentSortType = state.sortType,
                    onSortTypeSelected = { sortType ->
                        viewModel.processCommand(GameListCommand.ChangeSortType(sortType))
                    }
                )
            }
        }
    }
}

@Composable
fun GameItem(
    game: Game,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = game.title,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = stringResource(R.string.year_label, game.createYear),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = stringResource(R.string.score_label, game.score),
                    style = MaterialTheme.typography.bodyMedium
                )
                if (game.description.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = game.description,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = stringResource(R.string.delete),
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}

@Composable
fun SortingBottomSheet(
    currentSortType: SortType,
    onSortTypeSelected: (SortType) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.sorting),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        SortOption(stringResource(R.string.sort_default), SortType.DEFAULT, currentSortType, onSortTypeSelected)
        SortOption(stringResource(R.string.sort_by_title), SortType.BY_TITLE, currentSortType, onSortTypeSelected)
        SortOption(stringResource(R.string.sort_by_year), SortType.BY_YEAR, currentSortType, onSortTypeSelected)
        SortOption(stringResource(R.string.sort_by_score), SortType.BY_SCORE, currentSortType, onSortTypeSelected)

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SortOption(
    title: String,
    sortType: SortType,
    currentSortType: SortType,
    onSortTypeSelected: (SortType) -> Unit
) {
    TextButton(
        onClick = { onSortTypeSelected(sortType) },
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                color = if (sortType == currentSortType)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.onSurface
            )
            if (sortType == currentSortType) {
                Text(stringResource(R.string.checkmark), color = MaterialTheme.colorScheme.primary)
            }
        }
    }
}

