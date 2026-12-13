package com.example.factoid.data

import android.content.Context
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProPreferences(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(
        "factoid_pro_prefs",
        Context.MODE_PRIVATE
    )

    private val _isPro = MutableStateFlow(prefs.getBoolean(KEY_IS_PRO, false))
    val isPro: StateFlow<Boolean> = _isPro.asStateFlow()

    fun setPro(value: Boolean) {
        prefs.edit().putBoolean(KEY_IS_PRO, value).apply()
        _isPro.value = value
    }

    companion object {
        private const val KEY_IS_PRO = "is_pro"
    }
}
