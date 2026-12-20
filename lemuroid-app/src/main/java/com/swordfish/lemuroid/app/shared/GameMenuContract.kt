package com.swordfish.lemuroid.app.shared

object GameMenuContract {
    const val EXTRA_GAME = "EXTRA_GAME"
    const val EXTRA_SYSTEM_CORE_CONFIG = "EXTRA_SYSTEM_CORE_CONFIG"
    const val EXTRA_CURRENT_DISK = "EXTRA_CURRENT_DISK"
    const val EXTRA_DISKS = "EXTRA_DISKS"
    const val EXTRA_CORE_OPTIONS = "EXTRA_CORE_OPTIONS"
    const val EXTRA_ADVANCED_CORE_OPTIONS = "EXTRA_ADVANCED_CORE_OPTIONS"
    const val EXTRA_AUDIO_ENABLED = "EXTRA_AUDIO_ENABLED"
    const val EXTRA_FAST_FORWARD_SUPPORTED = "EXTRA_FAST_FORWARD_SUPPORTED"
    const val EXTRA_FAST_FORWARD = "EXTRA_FAST_FORWARD"
    const val EXTRA_CURRENT_TILT_CONFIG = "EXTRA_CURRENT_TILT_CONFIG"
    const val EXTRA_TILT_ALL_CONFIGS = "EXTRA_TILT_ALL_CONFIGS"

    const val RESULT_RESET = "RESULT_RESET"
    const val RESULT_SAVE = "RESULT_SAVE"
    const val RESULT_LOAD = "RESULT_LOAD"
    const val RESULT_QUIT = "RESULT_QUIT"
    const val RESULT_CHANGE_DISK = "RESULT_CHANGE_DISK"
    const val RESULT_EDIT_TOUCH_CONTROLS = "RESULT_EDIT_TOUCH_CONTROLS"
    const val RESULT_ENABLE_AUDIO = "RESULT_ENABLE_AUDIO"
    const val RESULT_ENABLE_FAST_FORWARD = "RESULT_ENABLE_FAST_FORWARD"
    const val RESULT_CHANGE_TILT_CONFIG = "RESULT_CHANGE_TILT_CONFIG"
    const val RESULT_FRAME_SPEED = "RESULT_FRAME_SPEED"
    const val RESULT_SET_HARDCORE = "RESULT_SET_HARDCORE"
    const val EXTRA_FRAME_SPEED = "EXTRA_FRAME_SPEED"
    const val EXTRA_MAX_FRAME_SPEED = "EXTRA_MAX_FRAME_SPEED"
    const val EXTRA_START_ROUTE = "EXTRA_START_ROUTE"
    const val START_ROUTE_FAST_FORWARD = "fast_forward"
    const val PREF_LAST_FRAME_SPEED = "arcadune_last_frame_speed"
    const val PREF_FAST_FORWARD_AUDIO_MODE = "arcadune_ff_audio_mode"

    /** The speeds fast-forward can run at: normal, then fractional steps, 2X, 4X, 6X and 8X. */
    val FRAME_SPEEDS = doubleArrayOf(1.0, 1.25, 1.5, 1.75, 2.0, 4.0, 6.0, 8.0)

    /** The speeds a system can use, up to [max] (some emulator cores crash above a certain speed). */
    fun speedsUpTo(max: Int): List<Double> = FRAME_SPEEDS.filter { it <= max }

    /** The next speed after [current]: 1.5X, 2X, 4X, 6X, 8X (up to [max]), then back to normal. */
    fun nextFrameSpeed(
        current: Double,
        max: Int = 8,
    ): Double {
        val speeds = speedsUpTo(max)
        return speeds.firstOrNull { it > current } ?: speeds.first()
    }

    /** "2X", "1.5X": whole speeds without a pointless decimal. */
    fun formatSpeed(speed: Double): String =
        when {
            speed % 1.0 == 0.0 -> "${speed.toInt()}X"
            else -> "${speed}X"
        }
}
