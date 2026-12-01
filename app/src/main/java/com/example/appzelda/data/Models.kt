package com.example.appzelda.data

import com.google.gson.JsonElement
import com.google.gson.annotations.SerializedName

/** Respuesta cruda de la API: { "data": ... } */
data class CategoryResponse(val data: JsonElement?)

/** DTO tal como llega (todo nulable porque la API puede omitir campos). */
data class EntryDto(
    val id: Int?,
    val name: String?,
    val category: String?,
    val description: String?,
    @SerializedName("common_locations") val commonLocations: List<String>?,
    val image: String?
)

/** Modelo limpio que usa la UI. */
data class CompendiumEntry(
    val id: Int,
    val name: String,
    val category: String,
    val description: String?,
    val commonLocations: List<String>,
    val imageUrl: String?
)

fun EntryDto.toEntry(): CompendiumEntry? {
    val safeId = id ?: return null
    val safeName = name?.takeIf { it.isNotBlank() } ?: return null
    return CompendiumEntry(
        id = safeId,
        name = safeName,
        category = category.orEmpty(),
        description = description?.takeIf { it.isNotBlank() },
        commonLocations = commonLocations.orEmpty(),
        imageUrl = image?.takeIf { it.isNotBlank() }
    )
}