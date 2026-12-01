package com.example.appzelda.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.BrokenImage
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.appzelda.R
import com.example.appzelda.data.Category
import com.example.appzelda.data.CompendiumEntry

fun String.toTitleCase(): String =
    split(" ").joinToString(" ") { word -> word.replaceFirstChar { it.titlecase() } }

@Composable
fun EntryListScreen(
    category: Category,
    viewModel: CompendiumViewModel,
    onEntryClick: (CompendiumEntry) -> Unit,
    onBack: () -> Unit
) {
    val states by viewModel.states.collectAsState()
    val state = states[category] ?: ListState.Loading
    var query by rememberSaveable { mutableStateOf("") }

    LaunchedEffect(category) { viewModel.load(category) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = { ZeldaTopBar(title = stringResource(category.titleRes), onBack = onBack) }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (val s = state) {
                ListState.Loading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                is ListState.Error -> ErrorView(
                    messageRes = s.messageRes,
                    onRetry = { viewModel.load(category, force = true) },
                    modifier = Modifier.align(Alignment.Center)
                )
                is ListState.Success -> {
                    if (s.items.isEmpty()) {
                        Text(
                            stringResource(R.string.empty_list),
                            Modifier.align(Alignment.Center)
                        )
                    } else {
                        val filtered = remember(s.items, query) {
                            s.items.filter { it.name.contains(query.trim(), ignoreCase = true) }
                        }
                        Column(Modifier.fillMaxSize()) {
                            OutlinedTextField(
                                value = query,
                                onValueChange = { query = it },
                                singleLine = true,
                                shape = RoundedCornerShape(16.dp),
                                placeholder = { Text(stringResource(R.string.search_hint)) },
                                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                                trailingIcon = {
                                    if (query.isNotEmpty()) {
                                        IconButton(onClick = { query = "" }) {
                                            Icon(
                                                Icons.Filled.Clear,
                                                stringResource(R.string.clear_search)
                                            )
                                        }
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(start = 16.dp, end = 16.dp, top = 12.dp)
                            )
                            if (filtered.isEmpty()) {
                                Box(Modifier.fillMaxSize(), Alignment.Center) {
                                    Text(stringResource(R.string.no_results))
                                }
                            } else {
                                LazyColumn(
                                    contentPadding = PaddingValues(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    items(filtered, key = { it.id }) { entry ->
                                        EntryRow(entry) { onEntryClick(entry) }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EntryRow(entry: CompendiumEntry, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Row(
            Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            EntryImage(entry, size = 76.dp)
            Spacer(Modifier.width(16.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    text = entry.name.toTitleCase(),
                    style = MaterialTheme.typography.titleMedium
                )
                if (entry.category.isNotBlank()) {
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = entry.category.toTitleCase(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            Icon(
                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

@Composable
fun EntryImage(entry: CompendiumEntry, size: Dp, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(14.dp)
    SubcomposeAsyncImage(
        model = entry.imageUrl,
        contentDescription = stringResource(R.string.entry_image_description, entry.name),
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(shape)
            .border(2.dp, MaterialTheme.colorScheme.secondary, shape),
        loading = {
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                CircularProgressIndicator(Modifier.size(24.dp), strokeWidth = 2.dp)
            }
        },
        error = {
            Box(Modifier.fillMaxSize(), Alignment.Center) {
                Icon(Icons.Filled.BrokenImage, contentDescription = null)
            }
        }
    )
}

@Composable
fun ErrorView(messageRes: Int, onRetry: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TriforceIcon(width = 40.dp, color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(16.dp))
        Text(
            text = stringResource(messageRes),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(Modifier.height(16.dp))
        Button(onClick = onRetry) { Text(stringResource(R.string.retry)) }
    }
}