package Web_UI.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import Mobile_UI.testrunners.GenerateFeatures;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"Mobile_UI.stepdefinitions"},
        tags = "@web",
        plugin = {"pretty", "html:target/cucumber-html-report.html", "json:target/cucumber.json"}
)
public class webTestRunner extends AbstractTestNGCucumberTests {
    @BeforeSuite
    public void beforeSuite() {
        System.out.println("Generating features file before test execution");
        GenerateFeatures.generate();
    }

    @Override
    @DataProvider
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
