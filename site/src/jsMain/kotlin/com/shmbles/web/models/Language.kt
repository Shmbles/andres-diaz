package com.shmbles.web.models

import androidx.compose.runtime.compositionLocalOf

enum class Language(val code: String) {
    EN("EN"),
    ES("ES");

    fun toggled(): Language = if (this == EN) ES else EN
}

data class LocalizedText(
    val en: String,
    val es: String
) {
    fun of(lang: Language): String = if (lang == Language.ES) es else en
}

val LocalLanguage = compositionLocalOf { Language.EN }
