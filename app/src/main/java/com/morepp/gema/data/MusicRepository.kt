package com.morepp.gema.data

import androidx.room.withTransaction
import com.morepp.gema.provider.MusicProvider
import com.morepp.gema.provider.ProviderResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class MusicRepository(
    private val database: GemaDatabase,
    private val provider: MusicProvider
) {
    private val dao = database.trackDao()

    val library: Flow<List<TrackEntity>> = dao.observeAll()
    val saved: Flow<List<TrackEntity>> = dao.observeSaved()

    suspend fun initialize() = withContext(Dispatchers.IO) {
        database.withTransaction {
            if (dao.count() == 0) {
                when (val result = provider.browse()) {
                    is ProviderResult.Success -> dao.upsertAll(result.value)
                    is ProviderResult.Failure -> error("Initial local catalog could not be loaded: ${result.error}")
                }
            }
        }
    }

    fun search(query: String): Flow<List<TrackEntity>> = dao.search(query)

    suspend fun refreshDiscovery(): Result<Unit> = withContext(Dispatchers.IO) {
        when (val result = provider.browse()) {
            is ProviderResult.Success -> {
                dao.upsertAll(result.value)
                Result.success(Unit)
            }
            is ProviderResult.Failure -> Result.failure(IllegalStateException("Provider error: ${result.error}"))
        }
    }

    suspend fun setSaved(trackId: String, saved: Boolean) = withContext(Dispatchers.IO) {
        dao.setSaved(trackId, saved)
    }
}
