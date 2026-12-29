package com.slideindex.app.ui

import android.content.Context
import com.slideindex.app.R
import com.slideindex.app.macro.Macro

/** Localize legacy generated names for display without changing stored user data. */
internal fun localizedMacroName(context: Context, name: String): String =
    if (name.isBlank() || name == Macro.FALLBACK_NAME) context.getString(R.string.macro_unnamed_localized) else name

internal fun localizedWheelName(context: Context, name: String): String {
    val ordinal = Regex("^轮盘([0-9]+)$").matchEntire(name)?.groupValues?.get(1)
    return when {
        ordinal != null -> "${context.getString(R.string.quick_wheel_label_fallback)} $ordinal"
        name.isBlank() -> context.getString(R.string.quick_wheel_label_fallback)
        else -> name
    }
}
