package sweng881;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.json.JSONException;
import org.json.JSONTokener;
import org.junit.Test;

/*
 * Edge Coverage tests for the control flow graph of JSONTokener.nextString(char).
 * Each input is the text after the opening quote. t01 to t08 cover all 14 edges.
 * t09 fails because nextString accepts a signed number after backslash u.
 */
public class NextStringGraphTest {

    private static String read(String text) {
        return new JSONTokener(text).nextString('"');
    }

    private static void assertReadFails(String text, String messagePart) {
        JSONException e = assertThrows(JSONException.class, () -> read(text));
        assertTrue(e.getMessage(), e.getMessage().contains(messagePart));
    }

    @Test
    public void t01_closingQuoteOnly_returnsEmpty() {
        assertEquals("", read("\""));
    }

    @Test
    public void t02_plainCharacter_isCopied() {
        assertEquals("a", read("a\""));
    }

    @Test
    public void t03_backslashT_becomesTab() {
        assertEquals("\t", read("\\t\""));
    }

    @Test
    public void t04_unknownEscape_throwsIllegalEscape() {
        assertReadFails("\\x\"", "Escape sequence");
    }

    @Test
    public void t05_backslashU0041_becomesA() {
        assertEquals("A", read("\\u0041\""));
    }

    @Test
    public void t06_nonHexAfterBackslashU_throwsIllegalEscape() {
        assertReadFails("\\uZZZZ\"", "4 digit hexadecimal number");
    }

    @Test
    public void t07_fewerThanFourCharactersAfterBackslashU_throwsBoundsError() {
        assertReadFails("\\u00", "Substring bounds error");
    }

    @Test
    public void t08_lineFeed_throwsUnterminatedString() {
        assertReadFails("\n", "Unterminated string");
    }

    @Test
    public void t09_signedNumberAfterBackslashU_throwsIllegalEscape() {
        assertReadFails("\\u-001\"", "4 digit hexadecimal number");
    }
}
