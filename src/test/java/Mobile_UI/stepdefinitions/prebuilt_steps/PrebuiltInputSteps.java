
package Mobile_UI.stepdefinitions.prebuilt_steps;

import common.utils.DateUtils;
import common.utils.PropertyUtils;
import Mobile_UI.context.TestContext;
import Mobile_UI.stepdefinitions.BaseSetup;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class PrebuiltInputSteps extends BaseSetup {

//    private static final Logger LOGGER = LoggerFactory.getLogger(ui.stepdefinitions.prebuilt_steps.PrebuiltBrowserSteps.class);
    TestContext testContext;
//    TestManagerContext testManagerContext;

    public PrebuiltInputSteps(TestContext context) {
        super(context);
        this.testContext = context;
//        this.testManagerContext = testManagerContext;

    }

    @When("I enter the value {string} into the {string} on the {string}")
    public void iEnterTheValueInToTheFieldOnThePage(String valueToEnter, String elementName, String pageClassName) {
        WebElement element = loadWebElement(elementName, pageClassName);
        driverManagerUtils.enterText(driver, element, valueToEnter);
    }

    @When("I enter the data for the following fields on the {string}")
    public void iEnterValuesInToTheFieldsOnThePage(String pageClassName, DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> column : rows) {
            WebElement webElement = loadWebElement(column.get("fieldName"), pageClassName);
            driverManagerUtils.enterText(driver, webElement, column.get("data"));
        }
    }

    @When("I click the {string} on the {string}")
    public void iClickTheElementOnThePage(String elementName, String pageClassName) {
        driverManagerUtils.clickElement(driver, loadWebElement(elementName, pageClassName));
    }

    @When("I tap the {string} on the {string}")
    public void itapTheElementOnThePage(String elementName, String pageClassName) {
        driverManagerUtils.tapElementCenter(driver, loadWebElement(elementName, pageClassName));
    }

    @When("I tap following elements on the {string}")
    public void itapTheElementsOnThePage(String pageClassName, DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> column : rows) {
            WebElement webElement = loadWebElement(column.get("fieldName"), pageClassName);
            driverManagerUtils.tapElementCenter(driver, webElement);
        }
    }

    @When("I click the following elements on the {string}")
    public void iClickTheElementsOnThePage(String pageClassName, DataTable dataTable) {
        List<Map<String, String>> rows = dataTable.asMaps(String.class, String.class);
        for (Map<String, String> column : rows) {
            WebElement webElement = loadWebElement(column.get("fieldName"), pageClassName);
            driverManagerUtils.clickElement(driver, webElement);
        }
    }

    @When("I click the {string} using java script executor on the {string}")
    public void ClickJSElement(String elementName, String pageClassName) throws Exception {
        driverManagerUtils.clickJSElement(loadWebElement(elementName, pageClassName));
    }

    @When("I double click the {string} on the {string}")
    public void iDoubleClickTheElementOnThePage(String elementName, String pageClassName) {
        driverManagerUtils.doubleClickTheElement(loadWebElement(elementName, pageClassName));
    }


    @When("I select the {string} option type with value {string} from the {string} dropdown menu on the {string}")
    public void iSelectFromDropDown(String optionType, String optionValue, String elementName, String pageClassName) {
        WebElement element = loadWebElement(elementName, pageClassName);
        driverManagerUtils.selectOptionFromDropdown(element, optionType, optionValue);
    }

    @When("I accept the alert")
    public void acceptAlert() {
        driverManagerUtils.acceptTheAlert();
    }

    @When("I dismiss the alert")
    public void dismissAlert() {
        driverManagerUtils.dismissTheAlert();
    }

    @When("I enter the date as today with {int} days into the {string} on the {string}")
    public void enterDate(int days, String elementName, String pageClassName) {
        String dateFormatPattern = "yyyy-MM-dd";
        WebElement element = loadWebElement(elementName, pageClassName);
        String dateValue = DateUtils.getDate(days, dateFormatPattern);
        driverManagerUtils.enterText(driver, element, dateValue);
//        LOGGER.info("Enter the date: {}", dateValue);
    }

    @When("I clear the {string} on {string}")
    public void iClearTextboxOn(String elementName, String pageClassName) {
        WebElement element = loadWebElement(elementName, pageClassName);
        driverManagerUtils.clearText(driver, element);
    }

    @When("I hide the keyboard")
    public void hideKeyboard() {
        try {
            if (driver instanceof AndroidDriver) {
                ((AndroidDriver) driver).hideKeyboard();
            } else {
                ((IOSDriver) driver).hideKeyboard();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @When("I click the element with text {string} on the {string}")
    public void clickElementWithTheTextDisplayedOnPage(String expectedText, String pageType) {
        SoftAssertions softly = new SoftAssertions();

        if (driver instanceof AndroidDriver) {
            try {
                WebElement element = driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().textContains(\"" + expectedText + "\").instance(0))"));
                element.click();
            } catch (NoSuchElementException e) {
                WebElement element = driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().descriptionContains(\"" + expectedText + "\").instance(0))"));
                element.click();
            } catch (Exception e) {
                softly.fail(expectedText + " not found on page " + pageType);
                System.out.println(expectedText + " not found on " + pageType);
            }
        } else if (driver instanceof IOSDriver) {
            boolean found = false;
            int maxScrolls = 5; // Limit scroll attempts to avoid infinite loop
            int attempt = 0;

            while (!found && attempt < maxScrolls) {
                try {
                    WebElement element = driver.findElement(By.xpath("//*[contains(@label, '" + expectedText + "')] | //*[contains(@value, '\" + expectedText + \"')]"));
                    element.click();
                    found = true;
                    softly.assertThat(element).isNotNull();
                } catch (Exception e) {
                    Map<String, Object> args = new HashMap<>();
                    args.put("direction", "down");
                    args.put("predicateString", "value CONTAINS '" + expectedText + "'");
                    args.put("toVisible", true);
                    driver.executeScript("mobile: scroll", args);
                    attempt++;
                    if (attempt == maxScrolls) {
                        softly.fail(expectedText + " not found on page " + pageType);
                    }
                }
            }
        }
    }

    @Given("the app is installed and launched")
    public void the_app_is_installed_and_launched() {
        System.out.println("App launched successfully.");
    }

    @Given("the device is on the home screen")
    public void the_device_is_on_the_home_screen() {
        driverManagerUtils.homescreenClick(driver);
    }

    @Given("the user is on the settings page of device")
    public void the_user_is_on_the_settings_page_of_device() {
        driverManagerUtils.devicesettingClick(driver);
    }

    @When("I toggle notifications for the {string} app")
    public void i_toggle_notifications_for_the_app(String string) {
        driverManagerUtils.AppNotificationSettingToggle();
    }

    @When("a user waits")
    public void a_user_waits() throws InterruptedException {
        Thread.sleep(5000);
    }

    @When("the notification text should be opened")
    public void the_notification_text_should_be_opened() {
        driverManagerUtils.opennotification(driver);
    }

    @When("I click on the notification")
    public void i_click_on_the_notification() {
        driverManagerUtils.clicknotification(driver);
    }

    @When("I set the app orientation to {string}")
    public void i_set_the_app_orientation_to(String orientation) {
        driverManagerUtils.setAppOrientation(orientation);
    }

    @When("I set user-set orientation to {string}")
    public void I_enable_user_orientation_on_Android(String mode) {
        driverManagerUtils.setUserSetOrientation(mode);
    }


    @When("I will kill the app")
    public void i_will_kill_the_app() {
        driverManagerUtils.terminateApp(driver);
    }

    @When("I will activate the app")
    public void i_will_activate_the_app() {
        driverManagerUtils.activateApp(driver);
    }

    public void iEnterDataInTheField() throws IOException {
        String platform = driver.getCapabilities().getCapability("platformName").toString().toLowerCase();

        if (platform.equals("android")) {
            List<WebElement> elem = driver.findElements(By.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View"));
            for (WebElement element1 : elem) {
                element1.click();

                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_1));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_2));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_3));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_4));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_5));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_6));
                break;
            }

        } else if (platform.equals("ios")) {
            List<WebElement> pinField = driver.findElements(By.xpath("//XCUIElementTypeTextField[@name='PIN Digit']"));

            for (WebElement element1 : pinField) {
                element1.click();
                String pinValue = "123456"; // Example PIN value, can be parameterized
                for (int i = 0; i < 6; i++) {
//                    System.out.println("Entering : " + pinValue.charAt(i));
                    tapIosKey(String.valueOf(pinValue.charAt(i)));
                }
                break;
            }
        } else {
            throw new UnsupportedOperationException("Unsupported platform: " + platform);
        }
    }

    public void iEnterDataInTheFieldincorrect() throws IOException {
        String platform = driver.getCapabilities().getCapability("platformName").toString().toLowerCase();

        if (platform.equals("android")) {
            List<WebElement> elem = driver.findElements(By.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/" +
                            "android.view.View/android.view.View/android.view.View"));

            for (WebElement element1 : elem) {
                element1.click();

                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_1));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_2));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_3));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_4));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_5));
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.DIGIT_6));
                break;
            }

        } else if (platform.equals("ios")) {
            List<WebElement> pinField = driver.findElements(By.xpath("//XCUIElementTypeTextField[@name='PIN Digit']"));

            for (WebElement element1 : pinField) {
                element1.click();
                String pinValue = "123458"; // Example PIN value, can be parameterized
                for (int i = 0; i < 6; i++) {
//                    System.out.println("Entering : " + pinValue.charAt(i));
                    tapIosKey(String.valueOf(pinValue.charAt(i)));
                }
                break;
            }
        } else {
            throw new UnsupportedOperationException("Unsupported platform: " + platform);
        }
    }

    public void tapIosKey(String keyLabel) {
        try {
            WebElement key = driver.findElement(By.xpath("//XCUIElementTypeKey[@name='" + keyLabel + "']"));
            key.click();
        } catch (Exception e) {
            System.out.println("Key not found on iOS keyboard: " + keyLabel + "\n" + e.getMessage());
        }
    }

    @When("I press back button on device")
    public void iPressBack() {
        driverManagerUtils.performBackAction();
    }

    @When("I change the value in the {string} dropdown for {string}  in the {string} and store it in {string}")
    public void iChangeTheValueInTheDropdownForInTheAndStoreItIn(String elementName, String dropDown, String pageClassName, String key) {
        WebElement select = loadWebElement(elementName, pageClassName);
//        String prevSelectedElement = select.getText();
        String prevSelectedElement = "Male";
        select.click();
        if (driver instanceof IOSDriver) {
            String xpath = "//*[@name='%s']//XCUIElementTypeButton";
            List<WebElement> dropDownElements = driver.findElements(By.xpath(String.format(xpath, dropDown)));
            List<String> dropDownValues = new ArrayList<>();
            dropDownElements.forEach(e -> dropDownValues.add(e.getText()));
            if (dropDownValues.get(dropDownValues.size() - 1).equals("Cancel")) {
                dropDownValues.remove(dropDownValues.size() - 1);
            }

            List<String> filteredList = dropDownValues.stream()
                    .filter(str -> !str.equals(prevSelectedElement))
                    .collect(Collectors.toList());

            Random random = new Random();
            int randomIndex = random.nextInt(filteredList.size());
            String selectedValue = filteredList.get(randomIndex);
            PropertyUtils.writeProperty(key, selectedValue);
            clickElementWithTheTextDisplayedOnPage(selectedValue, pageClassName);
        }
    }



    @And("I click on the calendar date that is {int} days before today")
    public void clickOnCalendarDateNDaysBeforeToday(int daysBefore) {
        // Step 1: Get date N days before
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_YEAR, -daysBefore);

        // Step 2: Extract day (e.g., "7")
        SimpleDateFormat dayFormatter = new SimpleDateFormat("d", Locale.ENGLISH);
        String day = dayFormatter.format(calendar.getTime());

        // Step 3: Check if current date is less than 11 and target date is in previous month
        Calendar currentCalendar = Calendar.getInstance();
        int currentDay = currentCalendar.get(Calendar.DAY_OF_MONTH);
        int targetDay = Integer.parseInt(day);

        boolean needToNavigateBack = false;

        // If current day < 11 and target day > current day, it means target is in previous month
        if (currentDay < 11 && targetDay > currentDay) {
            needToNavigateBack = true;
            System.out.println("Current day (" + currentDay + ") < 11 and target day (" + targetDay + ") > current day. Need to navigate to previous month.");
        }

        // Step 4: Navigate back if needed
        if (needToNavigateBack) {
            try {
                // XPath for back button - adjust this based on your app's back button
                String backButtonXpath = "//XCUIElementTypeButton[@name='Previous Month']"; // Adjust this XPath as needed
                WebElement backButton = driver.findElement(By.xpath(backButtonXpath));
                backButton.click();
                System.out.println("Clicked back button to navigate to previous month");

                // Optional: Add a small wait for the calendar to update
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println("Could not find or click back button: " + e.getMessage());
            }
        }

        // Step 5: Build dynamic XPath
        String xpath = "//XCUIElementTypeStaticText[@name=\"" + day + "\"]";
        System.out.println("Clicking on calendar date: " + day + " using XPath: " + xpath);

        // Step 6: Locate and click the element
        try {
            WebElement calendarDate = driver.findElement(By.xpath(xpath));
            calendarDate.click();
            System.out.println("Successfully clicked on date: " + day);
        } catch (Exception e) {
            System.out.println("Could not find or click calendar date: " + e.getMessage());
            throw e;
        }

    }
}


