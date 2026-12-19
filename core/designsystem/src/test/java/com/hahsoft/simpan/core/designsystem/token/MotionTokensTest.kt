package com.hahsoft.simpan.core.designsystem.token

import org.junit.Assert.assertEquals
import org.junit.Test

class MotionTokensTest {
    @Test
    fun motionDurationsMatchDesignSystem() {
        val motion = SimpanMotionTokens.default

        assertEquals(120, motion.stateChangeMs)
        assertEquals(220, motion.surfaceEnterMs)
        assertEquals(150, motion.surfaceExitMs)
    }

    @Test
    fun easingCurvesMatchDesignSystem() {
        val motion = SimpanMotionTokens.default

        assertEquals(0.6846f, motion.stateChangeEasing.transform(0.5f), EPSILON)
        assertEquals(0.8778f, motion.surfaceEnterEasing.transform(0.5f), EPSILON)
        assertEquals(0.3720f, motion.surfaceExitEasing.transform(0.5f), EPSILON)
    }

    @Test
    fun easingCurvesAreValid() {
        val motion = SimpanMotionTokens.default

        listOf(
            motion.stateChangeEasing,
            motion.surfaceEnterEasing,
            motion.surfaceExitEasing,
        ).forEach { easing ->
            assertEquals(0f, easing.transform(0f), EPSILON)
            assertEquals(1f, easing.transform(1f), EPSILON)
        }
    }

    private companion object {
        const val EPSILON = 0.001f
    }
}
