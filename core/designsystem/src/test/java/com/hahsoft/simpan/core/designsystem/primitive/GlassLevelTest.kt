package com.hahsoft.simpan.core.designsystem.primitive

import org.junit.Assert.assertEquals
import org.junit.Test

class GlassLevelTest {
    @Test
    fun hasSubtleAndFloatingLevels() {
        assertEquals(listOf("Subtle", "Floating"), GlassLevel.entries.map { it.name })
    }
}
