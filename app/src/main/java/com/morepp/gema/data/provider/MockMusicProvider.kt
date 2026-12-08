package com.morepp.gema.data.provider

import com.morepp.gema.data.local.TrackEntity

class MockMusicProvider : MusicProvider {
    override val id: String = "local-mock"
    override val capabilities = setOf(
        ProviderCapability.SEARCH,
        ProviderCapability.DISCOVERY,
        ProviderCapability.TRACK_METADATA
    )

    private val tracks = listOf(
        TrackEntity("mock-001", "mock:001", "Midnight City", "M83", "Hurry Up, We're Dreaming", 244000, null, 1_735_689_600_000),
        TrackEntity("mock-002", "mock:002", "Sunset Lover", "Petit Biscuit", "Presence", 215000, null, 1_735_689_500_000),
        TrackEntity("mock-003", "mock:003", "A Moment Apart", "ODESZA", "A Moment Apart", 236000, null, 1_735_689_400_000),
        TrackEntity("mock-004", "mock:004", "Intro", "The xx", "xx", 126000, null, 1_735_689_300_000)
    )

    override suspend fun discover(): ProviderResult<List<TrackEntity>> = ProviderResult.Success(tracks)

    override suspend fun search(query: String): ProviderResult<List<TrackEntity>> {
        if (query.isBlank()) return ProviderResult.Success(emptyList())
        return ProviderResult.Success(tracks.filter {
            it.title.contains(query.trim(), ignoreCase = true) ||
                it.artist.contains(query.trim(), ignoreCase = true) ||
                (it.album?.contains(query.trim(), ignoreCase = true) == true)
        })
    }
}
