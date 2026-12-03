package ml.univ.moviefinder.util;

import org.junit.Test;

import static org.junit.Assert.*;

public class MovieFormatterTest {

    @Test
    public void valueOrDefault_null_returnsDefault() {
        assertEquals("Non renseigné", MovieFormatter.valueOrDefault(null));
    }

    @Test
    public void valueOrDefault_na_returnsDefault() {
        assertEquals("Non renseigné", MovieFormatter.valueOrDefault("N/A"));
    }

    @Test
    public void valueOrDefault_text_isTrimmed() {
        assertEquals("Batman", MovieFormatter.valueOrDefault("  Batman  "));
    }

    @Test
    public void hasPoster_na_isFalse() {
        assertFalse(MovieFormatter.hasPoster("N/A"));
        assertTrue(MovieFormatter.hasPoster("https://exemple.com/a.jpg"));
    }
}