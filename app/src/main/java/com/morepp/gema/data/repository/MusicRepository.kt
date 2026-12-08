package com.morepp.gema.data.repository

import com.morepp.gema.data.local.TrackDao
import com.morepp.gema.data.local.TrackEntity
import com.morepp.gema.data.provider.MusicProvider
import com.morepp.gema.data.provider.ProviderResult
import kotlinx.coroutines.flow.Flow

class MusicRepository(private val provider: MusicProvider, private val trackDao: TrackDao) {
    val library: Flow<List<TrackEntity>> = trackDao.observeAll()

    suspend fun initializeMockLibrary() {
        if (trackDao.count() == 0) {
            when (val result = provider.discover()) {
                is ProviderResult.Success -> trackDao.insertAll(result.value)
                is ProviderResult.Failure -> Unit
            }
        }
    }

    suspend fun discover(): ProviderResult<List<TrackEntity>> = provider.discover()
    suspend fun search(query: String): ProviderResult<List<TrackEntity>> = provider.search(query)
}
