package com.example.kotfile

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FileListScreen(
    vm: FileViewModel = viewModel(),
    onExit: () -> Unit
) {
    val state by vm.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) { vm.open() }
    BackHandler { if (!vm.goUp()) onExit() }

    Scaffold(
        topBar = {TopAppBar(title = {Text(state.currentPath, maxLines = 1)})}
    ) { padding ->
        LazyColumn(Modifier.padding(padding)) {
            items(state.files, key = {it.path}) { item ->
                ListItem(
                    headlineContent = {Text(item.name)},
                    leadingContent = {Text(if (item.isDirectory) "📁" else "📄")},
                    modifier = Modifier.clickable(enabled = item.isDirectory) {
                        vm.open(item.path)
                    }
                )
            }
        }

    }
}