package com.github.ursteiner.todofx.service.integration

import com.github.ursteiner.todofx.constants.AvailableLanguages
import com.github.ursteiner.todofx.constants.TranslationKeys
import com.github.ursteiner.todofx.service.LanguageServiceImpl
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import kotlin.enums.enumEntries

class LanguageServiceImplTest {

    private val testCandidate = LanguageServiceImpl.getInstance("en")

    @Test
    fun testGetFirstSelectTaskInTableEnglish() {
        assertEquals(
            "Please first select a Task in the table!",
            testCandidate.getTranslationForKey(
                TranslationKeys.FIRST_SELECT_TASK_IN_TABLE
            )
        )
    }

    @Test
    fun testSpanishTranslations() {
        try {
            testCandidate.setLanguage(AvailableLanguages.fromAbbreviation("es"))
            assertEquals("Tareas", testCandidate.getTranslationForKey(TranslationKeys.TASKS))
            assertEquals("Categorías", testCandidate.getTranslationForKey(TranslationKeys.CATEGORIES))
            assertEquals(TranslationKeys.entries.size, testCandidate.getAmountOfTranslations())
            TranslationKeys.entries.forEach { key ->
                val text = testCandidate.getTranslationForKey(key)
                assertTrue(text.isNotBlank() && text != key.name, key.name)
            }
        } finally {
            testCandidate.setLanguage(AvailableLanguages.ENGLISH)
        }
    }

    @Test
    fun testLanguageLookup() {
        assertEquals(AvailableLanguages.GERMAN, AvailableLanguages.fromAbbreviation("de"))
        assertEquals(AvailableLanguages.ENGLISH, AvailableLanguages.fromAbbreviation("en"))
        assertEquals(AvailableLanguages.ENGLISH, AvailableLanguages.fromAbbreviation("unknown"))
    }

    @Test
    fun testAllKeysAreTranslated() {
        //In case there is no translation, the key is returned.
        //So if the key is returned we are missing a translation.
        enumEntries<TranslationKeys>().forEach {
            assertNotEquals(
                it.name,
                testCandidate.getTranslationForKey(it)
            )
        }
    }

    @Test
    fun testEnumAndJsonFileHaveSameAmountOfProperties() {
        assertEquals(
            enumEntries<TranslationKeys>().size,
            testCandidate.getAmountOfTranslations()
        )
    }
}