package Mobile_UI.webdriver;

import Mobile_UI.config.Configuration;
import Mobile_UI.config.ConfigurationManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.PerformsTouchActions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;

import java.time.Duration;
import java.util.*;

public class DriverManagerUtils {
    public static final Logger LOGGER = LoggerFactory.getLogger(DriverManager.class);
    private static final long TIME_OUT_IN_SECONDS = 30;
    public static Map<String, String> HandleMyWindows = new HashMap<>();
    public static final int EXPLICIT_TIMEOUT = 5;
    RemoteWebDriver driver;
    private String appPackageOrBundle;
    private int amount = 0;
    private int max_scrolls = 5;

    private Dimension windowSize;
    private final Duration SCROLL_DUR = Duration.ofMillis(1000);
    private double SCROLL_RATIO = 0.8;
    private final int ANDROID_SCROLL_DIVISOR = 3;
    private static final PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

    public static Configuration configuration = ConfigurationManager.getConfiguration();

    public DriverManagerUtils(RemoteWebDriver driver) {
        this.driver = driver;
    }

    public void navigateTo(String url) {
        driver.get(url);
        verifyPageLoaded();
        LOGGER.info("Navigated to the (\"" + url + "\")");

    }

    private static void sleep(Integer seconds) {
        long secondsLong = (long) seconds;
        try {
            Thread.sleep(secondsLong);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void navigate(String url) {
        driver.navigate().to(url);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(TIME_OUT_IN_SECONDS));
        verifyPageLoaded();
    }

    public void navigateBack() {
        driver.navigate().back();
        verifyPageLoaded();
        LOGGER.info("Navigate back on the page");
    }

    public void navigateForward() {
        driver.navigate().forward();
        verifyPageLoaded();
        LOGGER.info("Navigate forward on the page");
    }

    public void refreshPage() {
        LOGGER.info("CALLED: navigateForward()");
        driver.navigate().refresh();
        verifyPageLoaded();
    }

    // HANDLING WINDOWS
    public void switchToNewWindow() {
        System.out.println(driver.getWindowHandles());
        for (String winHandle : driver.getWindowHandles()) {
            driver.switchTo().window(winHandle);
            LOGGER.info("Switched to the new windows");
        }
    }

    public void closeWindowByName(String windowTitle) {
        LOGGER.info("Switching to the windows by title: " + windowTitle);
        driver.switchTo().window(windowTitle);
        LOGGER.info("Closing windows: " + windowTitle);
        driver.close();
    }


    public void windowHandle(String WindowsName) {
        if (HandleMyWindows.containsKey(WindowsName)) {
            driver.switchTo().window(HandleMyWindows.get(WindowsName));
            LOGGER.info(String.format("I go to Windows: %s with value: %s ", WindowsName, HandleMyWindows.get(WindowsName)));
        } else {
            for (String winHandle : driver.getWindowHandles()) {
                HandleMyWindows.put(WindowsName, winHandle);
                System.out.println("The New window" + WindowsName + "is saved in scenario with value" + this.HandleMyWindows.get(WindowsName));
                LOGGER.info("The New window" + WindowsName + "is saved in scenario with value" + this.HandleMyWindows.get(WindowsName));
                driver.switchTo().window(winHandle);
            }

        }
    }

    public void zoomTillElementDisplay(WebElement webElement) {
        webElement.sendKeys(Keys.chord(Keys.CONTROL, "0"));
    }

    public void scrollPage(String to) throws Exception {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        if (to.equals("top")) {
            LOGGER.info("Scrolling to the top of the page");
            jse.executeScript("scroll(0, -250);");

        } else if (to.equals("end")) {
            LOGGER.info("Scrolling to the end of the page");
            jse.executeScript("scroll(0, 250);");
        }
    }

    public void verifyPageLoaded() {
        String GetActual = driver.getCurrentUrl();
        LOGGER.info(String.format("Checking if %s page is loaded.", GetActual));
        new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT)).until(
                webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));
    }

    public void openNewTabWithURL(String urlToOpen) {
        LOGGER.info("Open New tab with URL: " + urlToOpen);
        WebDriver newTab = driver.switchTo().newWindow(WindowType.TAB);
        newTab.get(urlToOpen);
    }

    public void ScrolltoBottomofPage() {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Dimension size = driver.manage().window().getSize();
        int startX = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Collections.singletonList(swipe));

    }

    public void scrollToElement(WebElement webElement) throws Exception {
        if ((driver instanceof AndroidDriver) || (driver instanceof IOSDriver)) {
            scrollToMobileElement(webElement);
        }
/* else if ((driver instanceof IOSDriver)) {
            scrollToMobileElementIos(webElement);
        }*/
        else {
            JavascriptExecutor jse = (JavascriptExecutor) driver;
//            LOGGER.info("Scrolling to element: " + webElement.getTagName());
            jse.executeScript("arguments[0].scrollIntoView();", webElement);
        }
    }

    public void switchToFrame(WebElement webElement) {
        LOGGER.info("Switching to frame: " + webElement.getTagName());
        driver.switchTo().frame(webElement);
    }

    public void switchToParentFrame() {
        LOGGER.info("Switching to parent frame");
        driver.switchTo().parentFrame();
    }

    public void switchToDefaultContent() {
        LOGGER.info("Switching to default content");
        driver.switchTo().parentFrame();
    }

    public void clickJSElement(WebElement webElement) {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        LOGGER.info("Scrolling to element: " + webElement.getTagName());
        jse.executeScript("arguments[0].click()", webElement);
        LOGGER.info("Click the web element");
    }

    public void doubleClickTheElement(WebElement webElement) {
        Actions action = new Actions(driver);
        action.moveToElement(webElement).doubleClick().perform();
        LOGGER.info("Double click on element: " + webElement.getTagName());
    }


    public void waitForElementPresent(WebElement elementLocator) throws Exception {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));
        LOGGER.info("Waiting for the element: " + elementLocator.getTagName() + " to be present");
        w.until(ExpectedConditions.presenceOfElementLocated((By) elementLocator));
    }

    public void waitForElementVisible(WebElement elementLocator) throws Exception {
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));
        LOGGER.info("Waiting for the element: " + elementLocator.getTagName() + " to be visible");
        w.until(ExpectedConditions.visibilityOfElementLocated((By) elementLocator));
    }

    /**
     * Method to get page title
     *
     * @return String
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Function to find element and highlight
     *
     * @param driver     Web driver object
     * @param webElement web element to identify
     * @param color      highlighting element
     */

    public void findElementAndHighlight(RemoteWebDriver driver, WebElement webElement, String color) {
        try {
            explicitlyWaitForElement(driver, webElement);
            if (driver instanceof JavascriptExecutor) {
                LOGGER.info("Highlighting: " + webElement);
                ((JavascriptExecutor) driver).executeScript("arguments[0].style.border='3px solid " + color + "'",
                        webElement);
            }
        } catch (NoSuchElementException e) {
            LOGGER.error("Element highlight method could not find the locator: " + webElement);
        } catch (Exception e) {
            LOGGER.error("Some error occurred while highlighting the locator: " + webElement);
        }
    }

    /**
     * Function to wait for presence of the element
     *
     * @param driver  Web driver object
     * @param locator web element to identify
     * @return
     */
    public WebElement explicitlyWaitForElement(RemoteWebDriver driver, WebElement locator) {
        WebElement foundLocator = null;
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIME_OUT_IN_SECONDS));
            wait.ignoring(StaleElementReferenceException.class);
            foundLocator = wait.until(ExpectedConditions.visibilityOf(locator));
        } catch (TimeoutException e) {
            handleException(e, locator);
        }
        return foundLocator;
    }

    public String getAlertText() {
        String alertMessage = null;
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alertMessage = alert.getText();
            LOGGER.info("The alert was accepted successfully.");
        } catch (Throwable e) {
            LOGGER.error("Error came while waiting for the alert popup. " + e.getMessage());
        }
        return alertMessage;
    }

    public void acceptTheAlert() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.accept();
            LOGGER.info("The alert was accepted successfully.");
        } catch (Throwable e) {
            LOGGER.error("Error came while waiting for the alert popup. " + e.getMessage());
        }
    }

    public void dismissTheAlert() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            alert.dismiss();
            LOGGER.info("The alert was dismissed successfully.");
        } catch (Throwable e) {
            LOGGER.error("Error came while waiting for the alert popup. " + e.getMessage());
        }
    }

    /**
     * Checks if checkbox is checked.
     *
     * @param webElement locator of the web element
     * @return Returns true if the checkbox is checked.
     */
    public boolean isElementSelected(WebElement webElement) {
        boolean isSelected = webElement.isSelected();
        LOGGER.info("Checked: " + isSelected);
        return isSelected;
    }

    /**
     * Deselects a element only if its selected.
     *
     * @param webElement locator of the web element
     */
    public static void unselectCheckbox(WebElement webElement) {
        if (webElement.isSelected()) {
            webElement.click();
        }
        LOGGER.info("CALLED: clickCheckbox()");
    }

    /**
     * Checks if Switch is checked.
     * Note : iOS switch stores the element state attribute nested inside the toggle switch hence getting the
     * state require multi step check.
     *
     * @param webElement locator of the web element
     * @return Returns true if the switch is checked.
     */
    public boolean isElementChecked(WebElement webElement) {
        boolean isOn = false;
        if (driver instanceof IOSDriver) {
            String value = webElement.getAttribute("value");
            if (value != null) {

                // For iOS, first check if there's a nested switch element
                List<WebElement> nestedSwitches;
                try {
                    // Look for nested XCUIElementTypeSwitch elements
                    nestedSwitches = webElement.findElements(By.xpath(".//XCUIElementTypeSwitch"));
                } catch (Exception e) {
                    nestedSwitches = new ArrayList<>();
                }
                if (!nestedSwitches.isEmpty()) {
                    // If there are nested switches, check the last one (most likely the one that changes)
                    WebElement nestedSwitch = nestedSwitches.get(nestedSwitches.size() - 1);
                    value = nestedSwitch.getAttribute("value");
                    if (value != null) {
                        isOn = value.equals("1") || value.equalsIgnoreCase("true");
                    }
                } else {
                    // No nested switches, check the parent itself
                    value = webElement.getAttribute("value");
                    if (value != null) {
                        isOn = value.equals("1") || value.equalsIgnoreCase("true");
                    }
                }

                isOn = Integer.parseInt(value) == 1;
            }
        } else if (driver instanceof AndroidDriver) {
            String isSelected = webElement.getAttribute("checked");
            if (isSelected != null) {
                isOn = Boolean.parseBoolean(isSelected) || isSelected.equalsIgnoreCase("true");
            }
        }
        return isOn;
    }

    /**
     * Function to wait for frame and switch to it
     *
     * @param driver  Web driver object
     * @param locator web element to identify
     */
    public void explicitlyWaitForFrame(RemoteWebDriver driver, WebElement locator) {
        try {
            WebDriverWait wait = (WebDriverWait) new WebDriverWait(driver, Duration.ofSeconds(TIME_OUT_IN_SECONDS));
            wait.ignoring(StaleElementReferenceException.class);
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
        } catch (TimeoutException e) {
            handleException(e, locator);
        }
    }

    /**
     * Navigate to specific url
     *
     * @param url Url to navigate
     */
    public void navigateToURL(String url) {
        driver.get(url);
    }

    /**
     * Function to handle exception
     *
     * @param e       exception
     * @param locator web element to identify
     */
    private void handleException(TimeoutException e, WebElement locator) {
        throw new RuntimeException(" " + locator.toString() + " " + TIME_OUT_IN_SECONDS + " " + driver.getCurrentUrl());
    }


    /**
     * Function to validate web page tile
     *
     * @param expected Expected Title of web page
     */
    public void validateTitle(String expected) {
        String actualText = driver.getTitle();
        Assert.assertEquals(actualText, expected);
    }

    /**
     * Function to click the element
     *
     * @param driver Webdriver object
     * @param ele    web element to identify
     */
    public void clickElement(RemoteWebDriver driver, WebElement ele) {
        try {
            findElementAndHighlight(driver, ele, "red");
            ele.click();
        } catch (NoSuchElementException e) {
            handleException(e);
        } catch (StaleElementReferenceException e) {
            findElementAndHighlight(driver, ele, "red");
            ele.click();
        }
    }

    public void opennotification(RemoteWebDriver driver) {
        try {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            androidDriver.openNotifications();
        } catch (NoSuchElementException e) {
            handleException(e);
        } catch (StaleElementReferenceException e) {

        }
    }

    public void homescreenClick(RemoteWebDriver driver) {
        try {
            if (driver instanceof AndroidDriver) {
                AndroidDriver androidDriver = (AndroidDriver) driver;

                // Go to the home screen
                androidDriver.pressKey(new KeyEvent(
                        AndroidKey.HOME));


            } else if (driver instanceof IOSDriver) {

            }

        } catch (NoSuchElementException e) {
            handleException(e);
        } catch (StaleElementReferenceException e) {
            // Handle if an element is no longer in the DOM
        }
    }

    public void devicesettingClick(RemoteWebDriver driver) {
        try {
            if (driver instanceof AndroidDriver) {
                AndroidDriver androidDriver = (AndroidDriver) driver;
                // Open the Settings app (com.android.settings is the package name for Android settings)
                androidDriver.activateApp("com.android.settings");

            } else if (driver instanceof IOSDriver) {

            }

        } catch (NoSuchElementException e) {
            handleException(e);
        } catch (StaleElementReferenceException e) {
            // Handle if an element is no longer in the DOM
        }
    }


    public void AppNotificationSettingToggle() {
        try {
            Thread.sleep(5000);
            AndroidDriver androidDriver = (AndroidDriver) driver;
            WebElement element4 = androidDriver.findElement(By.xpath("//android.view.View[@content-desc=\"NotificationListener Tester\"]"));
            element4.click();
            Thread.sleep(2000);
            WebElement element5 = androidDriver.findElement(By.xpath("//android.view.View[@content-desc=\"NotificationListener Tester\"]"));
            element5.click();


        } catch (NoSuchElementException e) {
            handleException(e);
        } catch (StaleElementReferenceException e) {
            //findElementAndHighlight(driver, ele, "red");
            //ele.click();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public void clicknotification(RemoteWebDriver driver) {
        try {
            List<WebElement> notifications = driver.findElements(By.id("android:id/text"));
            if (!notifications.isEmpty()) {
                notifications.get(0).click();  // Clicks the first notification
            } else {
                System.out.println("No notifications found to click.");
            }
        } catch (NoSuchElementException e) {
            handleException(e);
        } catch (StaleElementReferenceException e) {
            //findElementAndHighlight(driver, ele, "red");
            //ele.click();
        }
    }

    // protected void handleException(NoSuchElementException e) {
    //     Assert.fail(e.getMessage() + " on page " + driver.getCurrentUrl());
    // }

    protected void handleException(NoSuchElementException e) {
        if (driver instanceof AndroidDriver) {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            try {
                String pkg = androidDriver.getCurrentPackage();
                String activity = androidDriver.currentActivity();
                Assert.fail(e.getMessage() + " while in package: " + pkg + ", activity: " + activity);
            } catch (Exception ex) {
                Assert.fail(e.getMessage() + " (Could not retrieve activity info: " + ex.getMessage() + ")");
            }
        } else {
            Assert.fail(e.getMessage());
        }
    }

    /**
     * function to wait for element to be clickable
     *
     * @param driver     Webdriver object
     * @param webElement By object to identify
     * @return returns element
     */
    public WebElement explicitlyWaitForClickable(RemoteWebDriver driver, WebElement webElement) {
        WebElement foundLocator;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIME_OUT_IN_SECONDS));
        wait.ignoring(StaleElementReferenceException.class);
        foundLocator = wait.until(ExpectedConditions.elementToBeClickable(webElement));
        return foundLocator;
    }

    /**
     * Method to hover on element
     *
     * @param driver     : String : Locator type (id, name, class, xpath, css)
     * @param webElement : String : Locator value
     */
    public void hoverOverElement(RemoteWebDriver driver, WebElement webElement) {
        Actions action = new Actions(driver);
        action.moveToElement(webElement).perform();
    }

    /**
     * Function to switch to default content/window
     */
    public void switchToDefaultWindow() {
        driver.switchTo().defaultContent();
    }


    /**
     * Function to type value
     *
     * @param driver Webdriver object
     * @param ele    By object to identify
     * @param value  Input to be entered
     */
    public void enterText(RemoteWebDriver driver, WebElement ele, String value) {
        try {
            findElementAndHighlight(driver, ele, "red");
            ele.click();
            ele.clear();
            ele.sendKeys(value);
        } catch (NoSuchElementException e) {
            handleException(e);
        }
    }

    /**
     * Function to clear the value from the text box
     *
     * @param driver Webdriver object
     * @param ele    By object to identify
     */
    public void clearText(RemoteWebDriver driver, WebElement ele) {
        try {
            findElementAndHighlight(driver, ele, "red");
            ele.click();
            ele.clear();
        } catch (NoSuchElementException e) {
            handleException(e);
        }
    }

    public String getElementText(RemoteWebDriver driver, WebElement ele) {
        String elementText = null;
        try {
            findElementAndHighlight(driver, ele, "red");
            elementText = ele.getText();
            if (elementText.equals("")) {
                elementText = ele.getAttribute("content-desc");
            }
        } catch (NoSuchElementException e) {
            handleException(e);
        }
        return elementText;
    }

    /**
     * @param: String locator. This method verifies if the element is displayed.
     */
    public boolean isElementDisplayed(WebElement element) {
        boolean isDisplayed;
        try {
            LOGGER.info(String.format("Waiting Element: %s", element.getTagName()));
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT));
            //By elementLocator = toByVal(element);
            isDisplayed = wait.until(ExpectedConditions.visibilityOf(element)).isDisplayed();

        } catch (Exception e) {
            isDisplayed = false;
            return isDisplayed;
        }
        LOGGER.info(String.format("%s visibility is: %s", element, isDisplayed));
        return isDisplayed;
    }

    /**
     * Method to return element status - enabled?
     *
     * @param webElement : Web element to check
     * @return Boolean
     */
    public boolean isElementEnabled(WebElement webElement) {
        if (isElementDisplayed(webElement)) {
            return webElement.isEnabled();
        }
        return false;
    }

    public void selectOptionDropdownByText(WebElement element, String option) throws Exception {
        LOGGER.info(String.format("Waiting Element: %s", element));
        Select opt = new Select(element);
        LOGGER.info("Select option: " + option + "by text");
        opt.selectByVisibleText(option);
    }

    public void selectOptionFromDropdown(WebElement elementToSelect, String optionBy, String option) {
        LOGGER.info(String.format("Waiting Element: %s", elementToSelect.getTagName()));
        Select selectList = new Select(elementToSelect);
        switch (optionBy) {
            case "selectByIndex":
                selectList.selectByIndex(Integer.parseInt(option) - 1);
                break;
            case "selectByValue":
                selectList.selectByValue(option);
                break;
            case "selectByText":
                selectList.selectByVisibleText(option);
                break;
        }
    }

    public void waitForTheCurrentPageToLoad() {
        String getCurrentPage = driver.getCurrentUrl();
        LOGGER.info(String.format("Checking if %s page is loaded.", getCurrentPage));
        new WebDriverWait(driver, Duration.ofSeconds(EXPLICIT_TIMEOUT)).until(
                webDriver -> ((JavascriptExecutor) webDriver).executeScript("return document.readyState").equals("complete"));

    }

    /**
     * Function to replace a string
     *
     * @param regex       regular expression to replace
     * @param actualValue value to be replaced
     * @return updated string
     */
    public String getStringFormat(String regex, String actualValue) {
        return String.format(regex, actualValue);
    }

    /**
     * Function to dynamically generate the webElement by substituting strings
     *
     * @param driver            Webdriver object
     * @param locator           Webelement
     * @param runtimeValue      value to be passed during the run time
     * @param substitutionValue value to be substituted
     * @return
     */
    public WebElement prepareWebElementWithDynamicValue(RemoteWebDriver driver, String locator, String runtimeValue,
                                                        String substitutionValue) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIME_OUT_IN_SECONDS));

        WebElement we = null;
        try {
            if (locator.equalsIgnoreCase("id")) {

                we = driver.findElement(By.id(getStringFormat(runtimeValue, substitutionValue)));

            } else if (locator.equalsIgnoreCase("class")) {
                we = driver.findElement(By.className(getStringFormat(runtimeValue, substitutionValue)));
            } else if (locator.equalsIgnoreCase("name")) {
                we = driver.findElement(By.name(getStringFormat(runtimeValue, substitutionValue)));
            } else if (locator.equalsIgnoreCase("css")) {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(getStringFormat(runtimeValue, substitutionValue))));
                we = driver.findElement(By.cssSelector(getStringFormat(runtimeValue, substitutionValue)));
            } else if (locator.equalsIgnoreCase("xpath")) {
                wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(getStringFormat(runtimeValue, substitutionValue))));
                we = driver.findElement(By.xpath(getStringFormat(runtimeValue, substitutionValue)));
            } else if (locator.equalsIgnoreCase("linktext")) {
                we = driver.findElement(By.linkText(getStringFormat(runtimeValue, substitutionValue)));
            } else {
                return null;
            }

        } catch (NoSuchElementException ignore) {
            handleException(ignore);
        }
        return we;
    }

    /**
     * Covert web element into By object
     *
     * @param webElement
     * @return elment locator
     */
    private By toByVal(WebElement webElement) {
        String[] data = null;
        if (driver instanceof AndroidDriver || webElement.toString().contains("Proxy element for: DefaultElementLocator")) {
            data = webElement.toString().replaceAll("Proxy element for: DefaultElementLocator '", "").trim().split(":");
        } else {
            data = (webElement.toString().split("->")[1].replaceFirst("(?s)(.*)\\]", "$1" + "")).split(":");
        }
        if (data.length <= 1) {
//            data = webElement.toString().split(" -> ")[1].replace("]", "").split(": ");
            data = (webElement.toString().split("->")[1].replaceFirst("(?s)(.*)\\]", "$1" + "")).split(":");
        }

        String locator = data[0].replaceAll("By.", "").trim();
        String term = data[1].replaceAll("'", "").trim();
        switch (locator) {
            case "xpath":
                return By.xpath(term);
            case "css selector":
                return By.cssSelector(term);
            case "id":
                return By.id(term);
            case "tag name":
                return By.tagName(term);
            case "name":
                return By.name(term);
            case "link text":
                return By.linkText(term);
            case "class name":
                return By.className(term);
        }
        return (By) webElement;
    }

    void scrollToMobileElement(WebElement element) {
        amount = 0;
        By by = toByVal(element);
        List<WebElement> ele = driver.findElements(by);
        scrollToMobileEle(ScrollDirection.UP, by);
        if (ele.size() == 0) {
            while (true) {
                amount++;
                scrollToMobileEle(ScrollDirection.DOWN, by);
                ele = driver.findElements(by);
                if ((ele.size() != 0 && ele.get(0).isDisplayed()) || (amount > max_scrolls)) {
                    break;
                }
            }
        } else if (ele.size() == 1 && !ele.get(0).isDisplayed()) {
            while (true) {
                amount++;
                scrollToMobileEle(ScrollDirection.DOWN, by);
                ele = driver.findElements(by);
                if ((ele.size() != 0 && ele.get(0).isDisplayed()) || (amount > max_scrolls)) {
                    break;
                }
            }
        }
    }

    private void scrollToMobileEle(ScrollDirection dir, By by) {
        Boolean driverType = driver instanceof AndroidDriver;
        if (driverType) {
            if (dir == ScrollDirection.DOWN) {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollToEnd(1);"));
            } else if (dir == ScrollDirection.UP) {
                driver.findElement(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true)).scrollToBeginning(10);"));
            }
        } else {
            HashMap<String, Object> scrollObject = new HashMap<String, Object>();
            scrollObject.put("direction", dir.name().toLowerCase());
            if (dir != ScrollDirection.UP) {
//                RemoteWebElement ele = (RemoteWebElement) driver.findElement(by);
//                scrollObject.put("elementId", ele.getId());
//                scrollObject.put("toVisible", true);
//                scrollObject.put("direct", true);
            }
            driver.executeScript("mobile: scroll", scrollObject);

        }
    }

    public void tapElementCenter(RemoteWebDriver driver, WebElement element) {
        Point center = getElementCenter(element);

        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), center.getX(), center.getY()));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(tap));
    }

    /**
     * Performs tap action on the center of the element. Works with iOS toggle switch where other click and tap
     * actions fail
     *
     * @param driver
     * @param element
     */
    public void tapElement(RemoteWebDriver driver, WebElement element) {
        Point center = getElementCenter(element);
        new TouchAction((PerformsTouchActions) driver).tap(PointOption.point(center.x, center.y)).perform();
    }

    // Long press at center of a given element
    public void longPressElement(WebElement element, Duration holdDuration) {
        Point center = getElementCenter(element);

        Sequence longPress = new Sequence(finger, 1);
        longPress.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), center.getX(), center.getY()));
        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(longPress));
    }

    // Generic swipe inside an element in a given direction
    public void swipeWithinElement(WebElement element, String direction) {
        Point location = element.getLocation();
        Dimension size = element.getSize();

        int startX = location.getX() + size.getWidth() / 2;
        int startY = location.getY() + size.getHeight() / 2;
        int endX = startX;
        int endY = startY;

        switch (direction.toLowerCase()) {
            case "left":
                startX = location.getX() + (int) (size.getWidth() * 0.9);
                endX = location.getX() + (int) (size.getWidth() * 0.1);
                break;
            case "right":
                startX = location.getX() + (int) (size.getWidth() * 0.1);
                endX = location.getX() + (int) (size.getWidth() * 0.9);
                break;
            case "up":
                startY = location.getY() + (int) (size.getHeight() * 0.9);
                endY = location.getY() + (int) (size.getHeight() * 0.1);
                break;
            case "down":
                startY = location.getY() + (int) (size.getHeight() * 0.1);
                endY = location.getY() + (int) (size.getHeight() * 0.9);
                break;
        }

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));

    }

    //Swipe by coordinates (manual)
    public void swipeByCoordinates(RemoteWebDriver driver, int startX, int startY, int endX, int endY) {
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }

    // Helper to get element center
    private static Point getElementCenter(WebElement element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int centerX = location.getX() + size.getWidth() / 2;
        int centerY = location.getY() + size.getHeight() / 2;
        return new Point(centerX, centerY);
    }

    /**
     * Performs a back button action based on the platform (Android or iOS).
     * For Android, it simulates pressing the device back button.
     * For iOS, it uses a navigation back gesture or navigation bar back button.
     *
     * @return Returns true if the back operation was successful
     */
    public boolean performBackAction() {

        boolean success = false;
        try {
            String platformName = driver.getCapabilities().getCapability("platformName").toString().toLowerCase();
            if (platformName.equals("android")) {
                ((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));
                LOGGER.info("Performed Android back button press");
                success = true;

            } else if (platformName.equals("ios")) {
                // iOS doesn't have a physical back button, so we have options:
                // Option 1: Try to find and tap the back button in navigation bar
                try {
                    // Common iOS back button locators
                    List<WebElement> backButtons = driver.findElements(By.xpath(
                            "//XCUIElementTypeButton[contains(@name, 'Back') or contains(@label, 'Back')]"));

                    if (!backButtons.isEmpty()) {
                        backButtons.get(0).click();
                        LOGGER.info("Clicked iOS back button in navigation bar");
                        success = true;

                    } else {
                        Dimension size = driver.manage().window().getSize();
                        int startX = 10; // Start near the left edge
                        int endX = (int) (size.width * 0.8); // Go to 80% of screen width
                        int y = size.height / 2; // Middle of screen height
                        new TouchAction((PerformsTouchActions) driver)
                                .press(PointOption.point(startX, y))
                                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
                                .moveTo(PointOption.point(endX, y))
                                .release()
                                .perform();

                        LOGGER.info("Performed iOS back gesture (left to right swipe)");
                        success = true;
                    }

                } catch (Exception e) {
                    success = false;
                }

            } else {
                LOGGER.warn("Unsupported platform for back action: " + platformName);
            }

        } catch (Exception e) {
            LOGGER.error("Error performing back action: " + e.getMessage());
        }

        return success;
    }

    public boolean checkIfElementSelected(WebElement webElement) {

        if (driver instanceof AndroidDriver) {
            String value = webElement.getAttribute("selected");

            boolean isOn = false;
            if (value != null) {

                String isSelected = webElement.getAttribute("selected");
                if (isSelected != null) {
                    isOn = Boolean.parseBoolean(isSelected) || isSelected.equalsIgnoreCase("true");

                }
            }
            return isOn;
        } else {
            String value = webElement.getAttribute("value");

            boolean isOn = false;
            if (value != null) {

                String isSelected = webElement.getAttribute("value");
                if (isSelected != null) {
                    isOn = Integer.parseInt(isSelected) == 1 || isSelected.equalsIgnoreCase("1");

                }
            }
            return isOn;
        }

    }

    public enum ScrollDirection {
        UP, DOWN, LEFT, RIGHT
    }

    public void setAppOrientation(String orientation) {
        // Set the target orientation based on input
        ScreenOrientation targetOrientation;
        if ("landscape".equalsIgnoreCase(orientation)) {
            targetOrientation = ScreenOrientation.LANDSCAPE;
        } else if ("portrait".equalsIgnoreCase(orientation)) {
            targetOrientation = ScreenOrientation.PORTRAIT;
        } else {
            throw new IllegalArgumentException("Invalid orientation: " + orientation);
        }

        // Rotate screen based on the driver type (Android or iOS)
        if (driver instanceof AndroidDriver) {
            AndroidDriver androidDriver = (AndroidDriver) driver;
            androidDriver.rotate(targetOrientation);
        } else if (driver instanceof IOSDriver) {
            IOSDriver iosDriver = (IOSDriver) driver;
            iosDriver.rotate(targetOrientation);
        } else {
            throw new UnsupportedOperationException("Rotation not supported on this driver type");
        }
    }

    public void setUserSetOrientation(String mode) {
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        String script = String.format(
                "browserstack_executor: {\"action\": \"adbShell\", \"arguments\": {\"command\" : \"wm fixed-to-user-rotation %s\" }}",
                mode
        );
        jse.executeScript(script);
    }

    public void terminateApp(RemoteWebDriver driver) {

        String appPackageOrBundle;

        if (driver instanceof AndroidDriver) {
            Object pkg = driver.getCapabilities().getCapability("appium:appPackage");
            if (pkg == null) {
                throw new IllegalStateException("appPackage capability is not set for Android");
            }
            appPackageOrBundle = pkg.toString();
        } else if (driver instanceof IOSDriver) {
            Object bundle = driver.getCapabilities().getCapability("appium:bundleId");
            if (bundle == null) {
                throw new IllegalStateException("bundleId capability is not set for iOS");
            }
            appPackageOrBundle = bundle.toString();
        } else {
            throw new UnsupportedOperationException("Unsupported platform");
        }

        ((io.appium.java_client.InteractsWithApps) driver).terminateApp(appPackageOrBundle);

    }

    public void activateApp(RemoteWebDriver driver) {
        String appPackageOrBundle;

        if (driver instanceof AndroidDriver) {
            Object pkg = driver.getCapabilities().getCapability("appium:appPackage");
            if (pkg == null) {
                throw new IllegalStateException("appPackage capability is not set for Android");
            }
            appPackageOrBundle = pkg.toString();
        } else if (driver instanceof IOSDriver) {
            Object bundle = driver.getCapabilities().getCapability("appium:bundleId");
            if (bundle == null) {
                throw new IllegalStateException("bundleId capability is not set for iOS");
            }
            appPackageOrBundle = bundle.toString();
        } else {
            throw new UnsupportedOperationException("Unsupported platform");
        }

        ((io.appium.java_client.InteractsWithApps) driver).activateApp(appPackageOrBundle);
    }



    public void swipeFromElementToScreenEdge(WebElement element, String direction) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Point location = element.getLocation();
        Dimension size = element.getSize();

        // Screen size
        Dimension screenSize = driver.manage().window().getSize();
        int screenWidth = screenSize.getWidth();
        int screenHeight = screenSize.getHeight();

        // Start coordinates
        int startX = location.getX() + size.getWidth() / 2;
        int startY = location.getY() + size.getHeight() / 2;

        // End coordinates (initialized as start)
        int endX = startX;
        int endY = startY;

        switch (direction.toLowerCase()) {
            case "left":
                // Start near right edge of element, swipe to left screen edge
                startX = location.getX() + (int)(size.getWidth() * 0.9);
                endX = 0;
                break;
            case "right":
                // Start near left edge of element, swipe to right screen edge
                startX = location.getX() + (int)(size.getWidth() * 0.1);
                endX = screenWidth;
                break;
            case "up":
                // Start near bottom edge of element, swipe to top screen edge
                startY = location.getY() + (int)(size.getHeight() * 0.9);
                endY = 0;
                break;
            case "down":
                // Start near top edge of element, swipe to bottom screen edge
                startY = location.getY() + (int)(size.getHeight() * 0.1);
                endY = screenHeight;
                break;
            default:
                throw new IllegalArgumentException("Invalid swipe direction: " + direction);
        }

        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }
}
