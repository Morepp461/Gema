package com.morepp.gema.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "tracks", indices = [Index("title"), Index("artist")])
data class TrackEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artist: String,
    val album: String?,
    val artworkUrl: String?,
    val providerId: String?,
    val durationMs: Long?,
    val isSaved: Boolean = false,
    val sourceType: String = "provider"
)

@Entity(tableName = "albums", indices = [Index("title")])
data class AlbumEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artistId: String?,
    val artworkUrl: String?
)

@Entity(tableName = "artists", indices = [Index("name")])
data class ArtistEntity(
    @PrimaryKey val id: String,
    val name: String,
    val artworkUrl: String?
)

@Entity(tableName = "playlists")
data class PlaylistEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String?,
    val isEditable: Boolean
)

/** Each occurrence has its own identity, so duplicate tracks in a playlist remain distinct. */
@Entity(
    tableName = "playlist_track_occurrences",
    primaryKeys = ["occurrenceId"],
    indices = [Index(value = ["playlistId", "position"], unique = true), Index("trackId")]
)
data class PlaylistTrackOccurrenceEntity(
    val occurrenceId: String,
    val playlistId: String,
    val trackId: String,
    val position: Int
)
