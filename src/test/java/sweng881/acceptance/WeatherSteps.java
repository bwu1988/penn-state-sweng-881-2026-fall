package sweng881.acceptance;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.json.JSONObject;

/*
 * Step definitions for the weather API response feature.
 */
public class WeatherSteps {

    private String response;
    private JSONObject result;

    @Given("the weather API returns the response:")
    public void theWeatherApiReturnsTheResponse(String text) {
        response = text;
    }

    @When("the developer parses the response into a JSONObject")
    public void parseTheResponse() {
        result = new JSONObject(response);
    }

    @Then("{string} should be the string {string}")
    public void valueIsString(String key, String expected) {
        assertEquals(expected, result.getString(key));
    }

    @Then("{string} should be the number {int}")
    public void valueIsNumber(String key, int expected) {
        assertEquals(expected, result.getInt(key));
    }

    @Then("{string} should be the decimal {double}")
    public void valueIsDecimal(String key, double expected) {
        assertEquals(expected, result.getDouble(key), 1e-9);
    }

    @Then("the response should have no {string} field")
    public void responseHasNoField(String key) {
        assertFalse(result.has(key));
    }

    @Then("{string} should be null")
    public void valueIsNull(String key) {
        assertTrue(result.has(key));
        assertTrue(result.isNull(key));
    }
}
