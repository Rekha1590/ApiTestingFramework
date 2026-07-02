import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
            features = "src/test/Resources/features/User.feature",
            glue = "Stepdefinitions",
            plugin = {
                    "pretty",
                    "html:target/cucumber-report.html"
            },
            monochrome = true)

    public class TestRunner extends AbstractTestNGCucumberTests{

    }



