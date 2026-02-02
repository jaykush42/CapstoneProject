package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/Features",
glue = {"StepDefinition","Hooks"},
plugin = {"pretty","html:target/Reports/CucumberReports.html"})

public class TestRunner extends AbstractTestNGCucumberTests {

}
