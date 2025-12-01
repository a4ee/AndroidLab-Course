package com.example.myfirstproject.screen

import android.content.Context
import android.widget.Toast
import androidx.activity.contextaware.ContextAware
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myfirstproject.Dispatcher
import com.example.myfirstproject.R
import com.example.myfirstproject.viewmodel.MainScreenViewModel
import com.example.myfirstproject.viewmodel.UiEvent
import kotlinx.coroutines.launch


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    viewModel: MainScreenViewModel = viewModel()
){
    val state = viewModel.state.collectAsState()
    val context: Context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { event ->
            when (event) {
                is UiEvent.ShowToast -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }
                is UiEvent.ShowSnackbar -> {
                    scope.launch {
                        snackbarHostState.showSnackbar(event.message)
                    }
                }
                is UiEvent.ResetSettings -> {
                    Toast.makeText(context, context.getString(R.string.setting_reset), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            Box(
                modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
                contentAlignment = Alignment.Center,

           ) {
                if (state.value.isLoading) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        LinearProgressIndicator(
                            color = MaterialTheme.colorScheme.primary,
                            progress = {
                                if (state.value.coroutineCount > 0) {
                                    state.value.completedCoroutines.toFloat() / state.value.coroutineCount.toFloat()
                                } else {
                                    0f
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        if (state.value.showCancelButton) {
                            Button(
                                onClick = {
                                    viewModel.cancelCoroutines()
                                    Toast.makeText(
                                        context,
                                        "${context.getString(R.string.canceled_coroutine_count)} ${state.value.coroutineCount - state.value.completedCoroutines}",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.primary
                                )
                            ) {
                                Text(text = stringResource(R.string.canceled))
                            }
                        }
                    }
                } else {
                    Button(
                        onClick = { viewModel.startCoroutines() },
                        enabled = !state.value.isLoading,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                    ) {
                        Text(text = stringResource(R.string.courutine_start))
                    }
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(start = 8.dp, end = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CourutineSlider(
                modifier = modifier,
                value = state.value.coroutineCount.toFloat(),
                onValueChange = { newValue -> viewModel.updateCoroutineCount(newValue)},
                valueRange = 10f..100f,
                steps = 18
                )
            Text(
                text = state.value.coroutineCount.toString(),
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                fontSize = 30.sp
                )
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {expanded = !expanded}
            ) {
                TextField(
                    value = state.value.selectedDispatcher.name,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {expanded = false}
                ) {
                    Dispatcher.entries.forEach { dispatcher ->
                        DropdownMenuItem(
                            text = {Text(dispatcher.name)},
                            onClick = {
                                viewModel.updateSelectedDispatcher(dispatcher)
                                expanded = false
                            }
                        )
                    }
                }
            }
            SwitchRow(
                text = stringResource(R.string.sequential_run),
                checked = state.value.isSequential,
                onCheckedChange = {viewModel.setSequentialMode(it)}
            )
            SwitchRow(
                text = stringResource(R.string.parallel_run),
                checked = state.value.isParallel,
                onCheckedChange = {viewModel.setParallelMode(it)}
            )
            SwitchRow(
                text = stringResource(R.string.lazy_run),
                checked = state.value.isLazy,
                onCheckedChange = {viewModel.setLazyMode(it)}
            )

        }
    }

}



@Composable
fun CourutineSlider(
    modifier: Modifier = Modifier,
    value: Float,
    onValueChange: (Float) -> Unit,
    valueRange: ClosedFloatingPointRange<Float>,
    steps: Int
    ){
        Slider(
            modifier = modifier,
            value = value,
            onValueChange = onValueChange,
            valueRange = valueRange,
            steps = steps,
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary,
                inactiveTrackColor = MaterialTheme.colorScheme.secondary
            )
        )
}

@Composable
fun SwitchRow(
    text: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
){
    Row(modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween){
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onPrimaryContainer,
            fontSize = 16.sp)
        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = MaterialTheme.colorScheme.tertiary,
                checkedTrackColor = MaterialTheme.colorScheme.primary,
                uncheckedThumbColor = MaterialTheme.colorScheme.secondary,
                uncheckedTrackColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
        )

    }
}

