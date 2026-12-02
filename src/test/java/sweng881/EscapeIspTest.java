package sweng881;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.json.XML;
import org.junit.Test;

/*
 * Input space partitioning tests for XML.escape(String), using Base Choice Coverage.
 * Each test checks the escaped text, then checks that XML.unescape gives back the input.
 * t07 fails because of upstream issue #1089.
 */
public class EscapeIspTest {

    private static void assertEscapesAndReadsBack(String input, String expected) {
        String escaped = XML.escape(input);
        assertEquals(expected, escaped);
        assertEquals("XML.unescape did not return the input", input, XML.unescape(escaped));
    }

    @Test
    public void t01_reservedCharacter_becomesEntity() {
        assertEscapesAndReadsBack("a<b", "a&lt;b");
    }

    @Test
    public void t02_nullString_throwsNullPointerException() {
        assertThrows(NullPointerException.class, () -> XML.escape(null));
    }

    @Test
    public void t03_emptyString_staysEmpty() {
        assertEscapesAndReadsBack("", "");
    }

    @Test
    public void t04_lettersOnly_stayUnchanged() {
        assertEscapesAndReadsBack("ab", "ab");
    }

    @Test
    public void t05_emojiAboveFFFF_staysUnchanged() {
        assertEscapesAndReadsBack("\uD83D\uDE00", "\uD83D\uDE00");
    }

    @Test
    public void t06_tabLineFeedCarriageReturn_becomeNumericReferences() {
        assertEscapesAndReadsBack("\t\n\r", "&#x9;&#xa;&#xd;");
    }

    @Test
    public void t07_otherControlCharacter_becomesNumericReference() {
        assertEscapesAndReadsBack("\u0001", "&#x1;");
    }
}
