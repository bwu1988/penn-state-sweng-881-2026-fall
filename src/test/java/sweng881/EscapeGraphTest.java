package sweng881;

import static org.junit.Assert.assertEquals;

import org.json.XML;
import org.junit.Test;

/*
 * Edge Coverage tests for the control flow graph of XML.escape(String).
 * The graph is in the project report. Each test name says which branch it covers.
 */
public class EscapeGraphTest {

    @Test
    public void t01_emptyString_skipsLoop() {
        assertEquals("", XML.escape(""));
    }

    @Test
    public void t02_reservedCharacter_takesEntityBranch() {
        assertEquals("&lt;", XML.escape("<"));
    }

    @Test
    public void t03_plainLetter_isCopied() {
        assertEquals("a", XML.escape("a"));
    }

    @Test
    public void t04_controlCharacter_takesControlCheckBranch() {
        assertEquals("&#x1;", XML.escape("\u0001"));
    }

    @Test
    public void t05_characterNotAllowedInXml_takesValidityCheckBranch() {
        assertEquals("&#xfffe;", XML.escape("\uFFFE"));
    }
}
