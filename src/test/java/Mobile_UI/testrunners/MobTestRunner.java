package Mobile_UI.testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

@Test
@CucumberOptions(
        plugin = {
                "io.qameta.allure.cucumber6jvm.AllureCucumber6Jvm",
                "pretty",
                "html:target/cucumber-report/report.html",
                "json:target/cucumber-report/cucumber.json",
                "pretty",
                "html:target/cucumber-report/cucumber-pretty",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
                "json:target/cucumber-report/CucumberTestReport.json"
        },
        monochrome = false,
        features = "src/test/resources/",
        glue = {"Mobile_UI.stepdefinitions"},
        tags = "@SwaglabByAI"
)
public class MobTestRunner extends AbstractTestNGCucumberTests {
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


