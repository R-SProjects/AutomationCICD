package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src/test/java/cucumber",
		glue = "rahulshettyacademy/stepDefinitionsImpl",
		monochrome = true,tags="@Regress",
		plugin = { "pretty","html:target/cucumber.html"})
public class TestNgRunner extends AbstractTestNGCucumberTests {
	

}
