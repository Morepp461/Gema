package com.morepp.gema.core

import uniffi.gema_mobile_ffi.TrackInput
import uniffi.gema_mobile_ffi.normalizeTrack

object NativeCore {
    init {
        System.loadLibrary("gema_mobile_ffi")
    }

    fun normalize(title: String, artist: String, album: String?): TrackInput =
        normalizeTrack(TrackInput(title = title, artist = artist, album = album))
}
