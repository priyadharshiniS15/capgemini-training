package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Feature/CreateNinza.feature",
    glue = "StepDefinition",
    plugin = {"pretty", "html:target/cucumber-report.html"}
)
public class TestRunnerCreateNinza extends AbstractTestNGCucumberTests {

}