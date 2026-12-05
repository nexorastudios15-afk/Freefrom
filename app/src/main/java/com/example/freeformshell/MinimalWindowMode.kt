package com.example.freeformshell

import android.content.Context

/**
 * Opsi tambahan (add-only) untuk mode window minimalis:
 *  - minimal_titlebar : title bar cuma tombol "-" dan "X", style monochrome
 *  - edge_to_bubble   : geser window ke tepi kiri/kanan layar -> jadi bubble bulat (ala HiOS)
 * Dua-duanya default ON. Matikan dari Settings untuk balik ke perilaku lama.
 */
object MinimalWindowMode {
    private const val PREFS = "freeform_settings"
    const val KEY_MINIMAL_TITLEBAR = "minimal_titlebar"
    const val KEY_EDGE_BUBBLE = "edge_to_bubble"

    /** Jarak dari tepi layar (dp) yang memicu perubahan jadi bubble. */
    const val EDGE_TRIGGER_DP = 28

    fun isMinimalTitleBar(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY_MINIMAL_TITLEBAR, true)

    fun isEdgeBubble(context: Context): Boolean =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(KEY_EDGE_BUBBLE, true)
}
