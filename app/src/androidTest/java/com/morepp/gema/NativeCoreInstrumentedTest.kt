package com.morepp.gema

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.morepp.gema.nativecore.NativeCore
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NativeCoreInstrumentedTest {
    @Test fun rustFunctionIsCallableFromKotlin() {
        val result = NativeCore.normalize("  Gema  ", " Artist ")
        assertEquals("Gema", result.title)
        assertEquals("Artist", result.artist)
    }
}
