package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    plugin = {"pretty", "html:target/cucumber-reports/cucumber.html"},
	    features = "src/test/resources/features/Login.feature",
	    glue = "stepDefinition"
	)
public class testngrunner extends AbstractTestNGCucumberTests {

}