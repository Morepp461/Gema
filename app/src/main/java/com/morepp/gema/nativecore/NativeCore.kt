package com.morepp.gema.nativecore

import com.morepp.gema.nativecore.TrackInput
import com.morepp.gema.nativecore.normalizeTrack

object NativeCore {
    fun normalize(title: String, artist: String, album: String? = null): TrackInput =
        normalizeTrack(TrackInput(title = title, artist = artist, album = album))
}
