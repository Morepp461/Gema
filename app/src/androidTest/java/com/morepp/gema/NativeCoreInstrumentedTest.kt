package com.morepp.gema

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.morepp.gema.core.NativeCore
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NativeCoreInstrumentedTest {
    @Test
    fun rustFunctionIsCallableThroughGeneratedKotlinBinding() {
        val normalized = NativeCore.normalize("  Gema Track  ", "  Gema Artist  ", "  Album  ")
        assertEquals("Gema Track", normalized.title)
        assertEquals("Gema Artist", normalized.artist)
        assertEquals("Album", normalized.album)
    }
}
