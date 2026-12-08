package com.morepp.gema.provider

import com.morepp.gema.data.TrackEntity

class LocalMockProvider : MusicProvider {
    override val id: String = "gema.mock"
    override val authenticationState = ProviderAuthenticationState.NotRequired
    override val capabilities = ProviderCapabilities(
        search = true,
        browse = true,
        metadataResolution = true,
        streamResolution = false,
        playlistRead = false,
        playlistWrite = false,
        authenticationRequired = false
    )

    private val catalog = listOf(
        TrackEntity("mock-001", "Midnight Signals", "Gema Sessions", "First Light", null, "mock-001", 214_000),
        TrackEntity("mock-002", "Afterglow", "Northbound", "Afterglow", null, "mock-002", 196_000),
        TrackEntity("mock-003", "Paper Skies", "The Quiet Hours", "Open Windows", null, "mock-003", 231_000),
        TrackEntity("mock-004", "Satellite Heart", "June Avenue", "Orbit", null, "mock-004", 205_000),
        TrackEntity("mock-005", "Slow Motion", "Gema Sessions", "First Light", null, "mock-005", 188_000)
    )

    override suspend fun browse(): ProviderResult<List<TrackEntity>> =
        ProviderResult.Success(catalog)

    override suspend fun search(query: String): ProviderResult<List<TrackEntity>> =
        ProviderResult.Success(
            catalog.filter {
                it.title.contains(query, ignoreCase = true) ||
                    it.artist.contains(query, ignoreCase = true) ||
                    (it.album?.contains(query, ignoreCase = true) == true)
            }
        )

    override suspend fun resolveMetadata(providerTrackId: String): ProviderResult<TrackEntity> =
        catalog.firstOrNull { it.providerId == providerTrackId }
            ?.let { ProviderResult.Success(it) }
            ?: ProviderResult.Failure(ProviderError.InvalidResponse("Unknown mock track"))

    override suspend fun resolveStream(providerTrackId: String): ProviderResult<String> =
        ProviderResult.Failure(ProviderError.UnsupportedCapability("streamResolution"))

    override suspend fun readPlaylist(providerPlaylistId: String): ProviderResult<List<TrackEntity>> =
        ProviderResult.Failure(ProviderError.UnsupportedCapability("playlistRead"))

    override suspend fun writePlaylist(
        providerPlaylistId: String,
        tracks: List<TrackEntity>
    ): ProviderResult<Unit> =
        ProviderResult.Failure(ProviderError.UnsupportedCapability("playlistWrite"))
}
