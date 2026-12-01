package com.example.appzelda.data

import com.google.gson.Gson
import com.google.gson.JsonElement
import kotlinx.coroutines.CancellationException

class CompendiumRepository(private val api: HyruleApi = ApiClient.service) {

    private val gson = Gson()

    suspend fun getCategory(category: Category): Result<List<CompendiumEntry>> =
        try {
            val response = api.getCategory(category.apiName)
            val entries = flatten(response.data)
                .mapNotNull { it.toEntry() }
                .sortedBy { it.name.lowercase() }
            Result.success(entries)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }

    /** Soporta data como lista o como objeto con listas anidadas. */
    private fun flatten(element: JsonElement?): List<EntryDto> = when {
        element == null || element.isJsonNull -> emptyList()
        element.isJsonArray -> element.asJsonArray.mapNotNull {
            if (it.isJsonObject) gson.fromJson(it, EntryDto::class.java) else null
        }
        element.isJsonObject -> element.asJsonObject.entrySet().flatMap { flatten(it.value) }
        else -> emptyList()
    }
}