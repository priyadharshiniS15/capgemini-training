package testrunner;import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Feature/ninzaEmployee.feature",
    glue = "StepDefinition",
    plugin = {"pretty", "html:target/ninza_Employee-report.html"},
    monochrome = true
)

public class ninza_Employee_model_Runner  extends AbstractTestNGCucumberTests {

}


