package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Feature/featurefile.feature",
    glue = "StepDefinition",
    plugin = {"pretty", "html:target/report.html"},
    monochrome = true
)

public class Testrunner extends AbstractTestNGCucumberTests{

}
