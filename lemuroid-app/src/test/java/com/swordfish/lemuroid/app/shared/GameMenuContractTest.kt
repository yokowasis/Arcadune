package com.swordfish.lemuroid.app.shared

import org.junit.Assert.assertEquals
import org.junit.Test

class GameMenuContractTest {
    @Test
    fun nextFrameSpeedCyclesThroughSupportedStepsAndWrapsToNormal() {
        // 8x systems (GBA, SNES, NES, DS, PSX, etc.) -> 7 fast-forward steps, fractions first.
        val steps8x = GameMenuContract.speedsUpTo(8).filter { it > 1.0 }
        assertEquals(listOf(1.25, 1.5, 1.75, 2.0, 4.0, 6.0, 8.0), steps8x)
        assertEquals(1.25, GameMenuContract.nextFrameSpeed(1.0, max = 8), 0.0)
        assertEquals(1.5, GameMenuContract.nextFrameSpeed(1.25, max = 8), 0.0)
        assertEquals(1.75, GameMenuContract.nextFrameSpeed(1.5, max = 8), 0.0)
        assertEquals(2.0, GameMenuContract.nextFrameSpeed(1.75, max = 8), 0.0)
        assertEquals(4.0, GameMenuContract.nextFrameSpeed(2.0, max = 8), 0.0)
        assertEquals(6.0, GameMenuContract.nextFrameSpeed(4.0, max = 8), 0.0)
        assertEquals(8.0, GameMenuContract.nextFrameSpeed(6.0, max = 8), 0.0)
        assertEquals(1.0, GameMenuContract.nextFrameSpeed(8.0, max = 8), 0.0)

        // 6x systems (N64) -> 6 fast-forward steps.
        val steps6x = GameMenuContract.speedsUpTo(6).filter { it > 1.0 }
        assertEquals(listOf(1.25, 1.5, 1.75, 2.0, 4.0, 6.0), steps6x)
        assertEquals(1.0, GameMenuContract.nextFrameSpeed(6.0, max = 6), 0.0)

        // 4x systems (PSP, Dreamcast, Saturn) -> 5 fast-forward steps.
        val steps4x = GameMenuContract.speedsUpTo(4).filter { it > 1.0 }
        assertEquals(listOf(1.25, 1.5, 1.75, 2.0, 4.0), steps4x)
        assertEquals(1.0, GameMenuContract.nextFrameSpeed(4.0, max = 4), 0.0)
    }

    @Test
    fun speedLabelsDropTheDecimalForWholeSpeeds() {
        assertEquals("1X", GameMenuContract.formatSpeed(1.0))
        assertEquals("1.25X", GameMenuContract.formatSpeed(1.25))
        assertEquals("1.5X", GameMenuContract.formatSpeed(1.5))
        assertEquals("1.75X", GameMenuContract.formatSpeed(1.75))
        assertEquals("2X", GameMenuContract.formatSpeed(2.0))
        assertEquals("8X", GameMenuContract.formatSpeed(8.0))
    }

    @Test
    fun progressiveDotCountMatchesCurrentSpeedWithinCap() {
        // Mirrors BaseGameScreenViewModel: dots mark whole speeds only, at least one while fast-forwarding.
        fun activeDots(
            speed: Double,
            max: Int,
        ): Int {
            val steps = GameMenuContract.speedsUpTo(max).filter { it > 1.0 && it % 1.0 == 0.0 }
            if (speed <= 1.0 || steps.isEmpty()) return 0
            return steps.count { it <= speed }.coerceIn(1, steps.size)
        }

        // 6x cap (3 total dots): 1x -> 0, fractions and 2x -> 1, 4x -> 2, 6x -> 3
        assertEquals(0, activeDots(1.0, max = 6))
        assertEquals(1, activeDots(1.25, max = 6))
        assertEquals(1, activeDots(1.75, max = 6))
        assertEquals(1, activeDots(2.0, max = 6))
        assertEquals(2, activeDots(4.0, max = 6))
        assertEquals(3, activeDots(6.0, max = 6))

        // 8x cap (4 total dots)
        assertEquals(0, activeDots(1.0, max = 8))
        assertEquals(1, activeDots(1.5, max = 8))
        assertEquals(2, activeDots(4.0, max = 8))
        assertEquals(3, activeDots(6.0, max = 8))
        assertEquals(4, activeDots(8.0, max = 8))
    }
}
