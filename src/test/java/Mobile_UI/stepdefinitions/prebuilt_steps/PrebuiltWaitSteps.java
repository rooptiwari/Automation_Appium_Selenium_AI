package Mobile_UI.stepdefinitions.prebuilt_steps;

//import api.stepdefs.TestManagerContext;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebElement;
import Mobile_UI.context.TestContext;
import Mobile_UI.stepdefinitions.BaseSetup;
import io.cucumber.java.en.When;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.junit.Assert;

public class PrebuiltWaitSteps extends BaseSetup {

    RemoteWebDriver driver;
    TestContext testContext;
//    TestManagerContext testManagerContext;

    public PrebuiltWaitSteps(TestContext testContext) {
        super(testContext);
        this.testContext = testContext;
//        this.testManagerContext = testManagerContext;
        driver = testContext.getDriverManager().getDriver();
    }

    /** Wait for an element to be present for a specific period of time */
    @When("^I wait for element \"(.*)\" to be present on the \"(.*)\"")
    public void waitForElementPresent(String elementName,String pageClassName) throws Exception
    {
        driverManagerUtils.waitForElementPresent(loadWebElement(elementName, pageClassName));
    }

    /**Wait for an element to be visible for a specific period of time */
    @When("^I wait element \"(.*?)\" to be visible on the \"(.*)\"")
    public void waitForElementVisible(String elementName, String pageClassName) throws Exception
    {
        driverManagerUtils.waitForElementVisible(loadWebElement(elementName, pageClassName));
    }

    @Then("^I verify that text \"([^\"]*)\" is displayed in element \"([^\"]*)\" on class \"([^\"]*)\"$")
    public void verifyTextInElement(String expectedText, String elementName, String className) throws Exception {


        WebElement element = loadWebElement(elementName, className);


//        // Dynamically load the class
//        Class<?> clazz = Class.forName("your.project.pages." + className);
//
//        // Get the field (WebElement reference) by its variable name
//        Field field = clazz.getDeclaredField(elementName);
//        field.setAccessible(true);
//
//        // Get WebElement instance
//        WebElement element = (WebElement) field.get(null); // static fields assumed

        // Get actual text from the element
        String actualText = element.getText().trim();

        // Assertion
        Assert.assertEquals("❌ Text does not match for element: " + elementName, expectedText, actualText);

        System.out.println("✅ Text verification passed for element: " + elementName +
                " | Expected: " + expectedText + " | Actual: " + actualText);
    }
}
