package com.morepp.gema.data.provider

import com.morepp.gema.data.local.TrackEntity

enum class ProviderCapability { SEARCH, DISCOVERY, TRACK_METADATA }

sealed interface ProviderError {
    data object Unavailable : ProviderError
    data object UnsupportedOperation : ProviderError
    data class InvalidResponse(val reason: String) : ProviderError
}

sealed interface ProviderResult<out T> {
    data class Success<T>(val value: T) : ProviderResult<T>
    data class Failure(val error: ProviderError) : ProviderResult<Nothing>
}

interface MusicProvider {
    val id: String
    val capabilities: Set<ProviderCapability>
    suspend fun discover(): ProviderResult<List<TrackEntity>>
    suspend fun search(query: String): ProviderResult<List<TrackEntity>>
}
