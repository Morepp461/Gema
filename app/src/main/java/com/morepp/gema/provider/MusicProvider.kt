package com.morepp.gema.provider

import com.morepp.gema.data.TrackEntity

data class ProviderCapabilities(
    val search: Boolean,
    val browse: Boolean,
    val streamResolution: Boolean,
    val playlistRead: Boolean,
    val playlistWrite: Boolean,
    val authenticationRequired: Boolean
)

sealed interface ProviderError {
    data object Unavailable : ProviderError
    data object Unauthorized : ProviderError
    data object RateLimited : ProviderError
    data class UnsupportedCapability(val capability: String) : ProviderError
    data class InvalidResponse(val reason: String) : ProviderError
}

sealed interface ProviderResult<out T> {
    data class Success<T>(val value: T) : ProviderResult<T>
    data class Failure(val error: ProviderError) : ProviderResult<Nothing>
}

interface MusicProvider {
    val id: String
    val capabilities: ProviderCapabilities
    suspend fun browse(): ProviderResult<List<TrackEntity>>
    suspend fun search(query: String): ProviderResult<List<TrackEntity>>
}
