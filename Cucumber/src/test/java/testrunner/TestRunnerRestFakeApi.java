package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "./src/test/java/Feature/restfakeapi.feature",
    glue = "StepDefinition",
    plugin = {"pretty", "html:target/FakeRest_Report.html"},
    monochrome = true
)


public class TestRunnerRestFakeApi extends AbstractTestNGCucumberTests {

}
