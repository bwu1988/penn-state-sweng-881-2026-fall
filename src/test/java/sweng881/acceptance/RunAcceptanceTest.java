package sweng881.acceptance;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

/*
 * Runs every feature file under src/test/resources/features with JUnit.
 */
@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "sweng881.acceptance",
        plugin = {"pretty", "html:target/cucumber-report.html"})
public class RunAcceptanceTest {
}
