package sweng881;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.json.JSONArray;
import org.json.JSONException;
import org.junit.Test;

/*
 * Input space partitioning tests for JSONArray.getInt(int), using Base Choice Coverage.
 * The base test reads a whole number at a valid index. Each other test changes either
 * the index or the stored value.
 */
public class GetIntIspTest {

    private static int getFirst(String json) {
        return new JSONArray(json).getInt(0);
    }

    @Test
    public void t01_wholeNumberAtValidIndex_returnsIt() {
        assertEquals(10, getFirst("[10,20,30]"));
    }

    @Test
    public void t02_negativeIndex_throws() {
        assertThrows(JSONException.class, () -> new JSONArray("[10,20,30]").getInt(-1));
    }

    @Test
    public void t03_indexEqualToLength_throws() {
        assertThrows(JSONException.class, () -> new JSONArray("[10,20,30]").getInt(3));
    }

    @Test
    public void t04_numberWithFraction_returnsTruncatedInt() {
        assertEquals(10, getFirst("[10.5,20,30]"));
    }

    @Test
    public void t05_numberAboveIntRange_returnsWrappedInt() {
        assertEquals(-1294967296, getFirst("[3000000000,20,30]"));
    }

    @Test
    public void t06_stringHoldingInt_returnsParsedInt() {
        assertEquals(10, getFirst("[\"10\",20,30]"));
    }

    @Test
    public void t07_stringHoldingFraction_throws() {
        assertThrows(JSONException.class, () -> getFirst("[\"10.5\",20,30]"));
    }

    @Test
    public void t08_booleanValue_throws() {
        assertThrows(JSONException.class, () -> getFirst("[true,20,30]"));
    }
}
