package Mobile_UI.stepdefinitions.prebuilt_steps;
import Mobile_UI.config.Configuration;
import Mobile_UI.config.ConfigurationManager;
import Mobile_UI.context.TestContext;
import Mobile_UI.custom_exceptions.InvalidCommonStepSelectionException;
import Mobile_UI.stepdefinitions.BaseSetup;

import io.cucumber.java.en.Then;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import static org.hamcrest.CoreMatchers.*;
import static org.hamcrest.MatcherAssert.assertThat;


public class PrebuiltDataAssertionSteps extends BaseSetup {

    private static final Logger LOGGER = LoggerFactory.getLogger(PrebuiltDataAssertionSteps.class);
    public static Configuration configuration = ConfigurationManager.getConfiguration();
    TestContext testContext;
//    TestManagerContext testManagerContext;


    public PrebuiltDataAssertionSteps(TestContext testContext) {
        super(testContext);
        this.testContext = testContext;
//        this.testManagerContext = testManagerContext;
    }

    @Then("^I verify that the text: \"(.*)\" (exactly|partially) matches the current page title$")
    public void verifyThePageTitle(String expectedPageTitle, String assertionType) {
        String actualPageTitle = driverManagerUtils.getPageTitle();
        switch (assertionType) {
            case "exactly":
                assertThat("Page title is not matching", actualPageTitle, is(equalTo(expectedPageTitle)));
                break;
            case "partially":
                assertThat("Page tile is not matching", actualPageTitle, containsString(expectedPageTitle));
                break;
            default:
                throw new InvalidCommonStepSelectionException(assertionType);
        }
    }
}
