package com.example.appzelda.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.appzelda.R

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DetailScreen(
    category: com.example.appzelda.data.Category,
    entryId: Int,
    viewModel: CompendiumViewModel,
    onBack: () -> Unit
) {
    val states by viewModel.states.collectAsState()
    LaunchedEffect(category) { viewModel.load(category) }
    val entry = (states[category] as? ListState.Success)?.items?.firstOrNull { it.id == entryId }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            ZeldaTopBar(title = entry?.name?.toTitleCase().orEmpty(), onBack = onBack)
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when {
                entry != null -> Column(Modifier.verticalScroll(rememberScrollState())) {
                    // Cabecera con degradado verde
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        MaterialTheme.colorScheme.primary,
                                        MaterialTheme.colorScheme.background
                                    )
                                )
                            )
                            .padding(top = 24.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        EntryImage(entry, size = 220.dp)
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = entry.name.toTitleCase(),
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center
                        )
                    }

                    Column(
                        Modifier.padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        DetailCard(
                            icon = Icons.Filled.Category,
                            title = stringResource(R.string.detail_category)
                        ) {
                            Text(
                                entry.category.toTitleCase(),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                        DetailCard(
                            icon = Icons.Filled.Description,
                            title = stringResource(R.string.detail_description)
                        ) {
                            Text(
                                entry.description ?: stringResource(R.string.no_description),
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                        DetailCard(
                            icon = Icons.Filled.Place,
                            title = stringResource(R.string.detail_locations)
                        ) {
                            if (entry.commonLocations.isEmpty()) {
                                Text(
                                    stringResource(R.string.no_locations),
                                    style = MaterialTheme.typography.bodyLarge
                                )
                            } else {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    entry.commonLocations.forEach { LocationChip(it) }
                                }
                            }
                        }
                        Spacer(Modifier.height(8.dp))
                    }
                }
                states[category] is ListState.Error -> ErrorView(
                    messageRes = (states[category] as ListState.Error).messageRes,
                    onRetry = { viewModel.load(category, force = true) },
                    modifier = Modifier.align(Alignment.Center)
                )
                else -> CircularProgressIndicator(Modifier.align(Alignment.Center))
            }
        }
    }
}

@Composable
private fun DetailCard(
    icon: ImageVector,
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(3.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(Modifier.height(8.dp))
            content()
        }
    }
}

@Composable
private fun LocationChip(text: String) {
    Surface(
        shape = RoundedCornerShape(50),
        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )
    }
}
