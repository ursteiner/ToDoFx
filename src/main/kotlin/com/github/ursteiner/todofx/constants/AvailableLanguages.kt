package com.github.ursteiner.todofx.constants

enum class AvailableLanguages(val language: String, val abbreviation: String) {
    ENGLISH("English", "en"),
    GERMAN("German", "de"),
    SPANISH("Spanish", "es");

    companion object {
        fun fromAbbreviation(code: String): AvailableLanguages =
            entries.firstOrNull { it.abbreviation == code } ?: ENGLISH
    }
}