package com.morepp.gema.provider

import com.morepp.gema.data.TrackEntity

data class ProviderCapabilities(
    val search: Boolean,
    val browse: Boolean,
    val metadataResolution: Boolean,
    val streamResolution: Boolean,
    val playlistRead: Boolean,
    val playlistWrite: Boolean,
    val authenticationRequired: Boolean
)

sealed interface ProviderAuthenticationState {
    data object NotRequired : ProviderAuthenticationState
    data object SignedOut : ProviderAuthenticationState
    data object SignedIn : ProviderAuthenticationState
    data object Expired : ProviderAuthenticationState
}

data class ProviderRetryHint(
    val retryable: Boolean,
    val retryAfterMillis: Long? = null
)

sealed interface ProviderError {
    data object Unavailable : ProviderError
    data object Unauthorized : ProviderError
    data object RateLimited : ProviderError
    data object NetworkUnavailable : ProviderError
    data class UnsupportedCapability(val capability: String) : ProviderError
    data class InvalidResponse(val reason: String) : ProviderError
}

sealed interface ProviderResult<out T> {
    data class Success<T>(val value: T) : ProviderResult<T>
    data class Failure(
        val error: ProviderError,
        val retryHint: ProviderRetryHint = ProviderRetryHint(retryable = false)
    ) : ProviderResult<Nothing>
}

interface MusicProvider {
    val id: String
    val capabilities: ProviderCapabilities
    val authenticationState: ProviderAuthenticationState

    suspend fun browse(): ProviderResult<List<TrackEntity>>
    suspend fun search(query: String): ProviderResult<List<TrackEntity>>
    suspend fun resolveMetadata(providerTrackId: String): ProviderResult<TrackEntity>
    suspend fun resolveStream(providerTrackId: String): ProviderResult<String>
    suspend fun readPlaylist(providerPlaylistId: String): ProviderResult<List<TrackEntity>>
    suspend fun writePlaylist(providerPlaylistId: String, tracks: List<TrackEntity>): ProviderResult<Unit>
}
