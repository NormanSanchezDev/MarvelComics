package dev.normansanchez.mc_core.localizable

import android.content.Context
import androidx.annotation.PluralsRes
import androidx.annotation.StringRes

interface Localizable {
    /**
     * Returns the translated string for the given key.
     */
    fun localized(@StringRes key: Int, vararg args: Any): String

    /**
     * Returns the plural translated string for the given key.
     */
    fun localizedPlural(@PluralsRes key: Int, quantity: Int, vararg args: Any): String
}

class AndroidLocalizable(private val context: Context): Localizable {
    override fun localized(key: Int, vararg args: Any): String =
        context.getString(key, *args)

    override fun localizedPlural(key: Int, quantity: Int, vararg args: Any): String =
        context.resources.getQuantityString(key, quantity, *args)
}