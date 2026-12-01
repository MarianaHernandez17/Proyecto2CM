package com.example.appzelda.data

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BugReport
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Shield
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.appzelda.R

enum class Category(
    val apiName: String,
    @StringRes val titleRes: Int,
    val icon: ImageVector
) {
    CREATURES("creatures", R.string.category_creatures, Icons.Filled.Pets),
    EQUIPMENT("equipment", R.string.category_equipment, Icons.Filled.Shield),
    MATERIALS("materials", R.string.category_materials, Icons.Filled.Eco),
    MONSTERS("monsters", R.string.category_monsters, Icons.Filled.BugReport),
    TREASURE("treasure", R.string.category_treasure, Icons.Filled.Diamond)
}