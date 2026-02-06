package Runner;

	import io.cucumber.testng.CucumberOptions;
	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import  StepDefinition.AmazonShoppingSteps;

	@CucumberOptions(
	    features = "src/test/resources/Features/AmazonShoppingFlow.feature",
	    glue = {"StepDefinition"},
	    plugin = {"pretty", "html:target/cucumber-reports"},
	    monochrome = true
	)
	public class AmazonTestRunner extends AbstractTestNGCucumberTests {
	}

