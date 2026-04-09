package testrunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/Feature/ninzafile.feature",
    glue = "StepDefinition",
    plugin = {"pretty", "html:target/NinzaHRM_Report.html"},
    monochrome = true
)
public class TestRunnerninza  extends AbstractTestNGCucumberTests {

}
