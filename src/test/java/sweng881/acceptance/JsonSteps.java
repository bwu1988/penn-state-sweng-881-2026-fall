package sweng881.acceptance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.math.BigDecimal;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONParserConfiguration;

/*
 * Step definitions for the JSON parsing and number reading features.
 */
public class JsonSteps {

    private String text;
    private Exception error;
    private Object result;

    @Given("the JSON text {string}")
    public void theJsonText(String jsonText) {
        text = jsonText;
    }

    @When("I parse the text as a JSON object")
    public void parseAsObject() {
        parse(() -> new JSONObject(text));
    }

    @When("I parse the text as a JSON object in strict mode")
    public void parseAsObjectStrict() {
        parse(() -> new JSONObject(text, new JSONParserConfiguration().withStrictMode()));
    }

    @When("I parse the text as a JSON array in strict mode")
    public void parseAsArrayStrict() {
        parse(() -> new JSONArray(text, new JSONParserConfiguration().withStrictMode()));
    }

    @When("I read {string} as an int")
    public void readAsInt(String key) {
        result = new JSONObject(text).getInt(key);
    }

    @When("I read {string} as a long")
    public void readAsLong(String key) {
        result = new JSONObject(text).getLong(key);
    }

    @When("I read {string} as a BigDecimal")
    public void readAsBigDecimal(String key) {
        result = new JSONObject(text).getBigDecimal(key);
    }

    @Then("parsing fails with a message that contains {string}")
    public void parsingFails(String messagePart) {
        assertNotNull("parsing did not fail", error);
        assertTrue(error.getMessage(), error.getMessage().contains(messagePart));
    }

    @Then("the result is {long}")
    public void resultIs(long expected) {
        assertEquals(expected, ((Number) result).longValue());
    }

    @Then("the result is exactly {string}")
    public void resultIsExactly(String expected) {
        assertEquals(new BigDecimal(expected), result);
        assertEquals(expected, result.toString());
    }

    private void parse(Runnable parser) {
        try {
            parser.run();
        } catch (JSONException e) {
            error = e;
        }
    }
}
