package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Feature/nizapojo.feature",
    glue = "StepDefinition",
    plugin = {"pretty", "html:target/cucumber-POJO-report.html"}
)
public class ninjaUsingPojoRunner extends AbstractTestNGCucumberTests {

}
