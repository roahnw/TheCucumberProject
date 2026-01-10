import io.cucumber.testng.*;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        tags = "@SmokeTest", // Tags to filter scenarios
        features = {"src/test/java/com/qa/bdd/feature"}, // Path to feature files
        glue = {"com.qa.bdd"}, // Package containing step definitions
        plugin = {
                "pretty", // Prints Gherkin steps in the console
                "html:target/cucumber-reports.html", // Generates an HTML report
                "json:target/cucumber-reports.json" // Generates a JSON report
        },
        monochrome = true // Makes console output more readable
)
public class Runner extends AbstractTestNGCucumberTests {
}