package Runner_;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


@RunWith(Cucumber.class)
@CucumberOptions(
        features = "C:/Users/hp/IdeaProjects/Selenium_maven_project/src/test/java/features",  // Path to your feature files
        glue = {"StepDefinition"}              // Package of your step defs
)
public class TestRunner {

}