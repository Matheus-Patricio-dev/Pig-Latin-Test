package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTestTest {

    @Test
    void shouldReturnEmptyWhenTextIsEmpty() {
        assertEquals("", Main.translate(""));
    }

    @Test
    void shouldReturnNullWhenTextIsNull() {
        assertNull(Main.translate(null));

    }

    @Test
    void shouldTranslateSimpleWords() {
        assertEquals("topsay", Main.translate("stop"));
        assertEquals("oodfay", Main.translate("food"));
    }

    @Test
    void shouldUseYayWhenWordHasNoConsonants() {
        assertEquals("Iyay", Main.translate("I"));
    }

    @Test
    void shouldPreserveCapitalization() {
        assertEquals("Ellohay", Main.translate("Hello"));
    }

    @Test
    void shouldPreservePunctuation() {
        assertEquals("Ellohay, orldway!", Main.translate("Hello, world!"));
    }

    @Test
    void shouldTranslateFullSentence() {
        assertEquals("Topsay, oodfay!", Main.translate("Stop, food!"));
    }
}