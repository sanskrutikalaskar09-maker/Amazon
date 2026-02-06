package Runner;
import org.testng.annotations.Test;
import org.testng.annotations.Test;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;

@CucumberOptions(
    features = "src/test/resources/features/amazonhome.feature", 
    glue = "StepDefinitions/HomePage", 
    plugin = {"pretty", "html:target/cucumber-reports.html"}, 
    monochrome = true 
)
public class TestRunner extends AbstractTestNGCucumberTests {
    @Test
    public void runCucumberTests() {
       
    }
}
