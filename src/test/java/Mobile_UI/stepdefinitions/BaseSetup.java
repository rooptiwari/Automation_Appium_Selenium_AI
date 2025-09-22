package Mobile_UI.stepdefinitions;

//import api.stepdefs.TestManagerContext;
import Mobile_UI.config.Configuration;
import Mobile_UI.config.ConfigurationManager;
import Mobile_UI.context.TestContext;
import Mobile_UI.webdriver.DriverManagerUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.lang.reflect.Field;
import java.time.Duration;
import java.util.List;

public class BaseSetup {

    public static Configuration configuration;
    private static final String WEB_UI_PAGEOBJECTS = "Web_UI.pageobjects.";
    private static final String MOBILE_UI_PAGEOBJECTS = "Mobile_UI.pageobjects.";

    TestContext testContext;
//    TestManagerContext testManagerContext;
    protected RemoteWebDriver driver;
    protected DriverManagerUtils driverManagerUtils;

    //prepares the mobile app and connects to the test driver.
    public BaseSetup(TestContext testContext) {
        this.testContext = testContext;
//        this.testManagerContext = context;
        driver = (RemoteWebDriver) testContext.getDriverManager().getDriver();
        configuration =  ConfigurationManager.getConfiguration();
        driverManagerUtils = new DriverManagerUtils(driver);
    }

    public WebElement loadWebElement(String elementName, String pageClassName) {
        return loadAndFindPageElement(elementName, pageClassName);
    }

//    private WebElement loadAndFindPageElement(String locatorName, String pageClassName) {
//       WebElement element = null;
//        Class<?> loadClass = null;
//        String[] prefixes = { WEB_UI_PAGEOBJECTS, MOBILE_UI_PAGEOBJECTS };
//        for (String prefix : prefixes) {
//            try {
//                loadClass = Class.forName(prefix + pageClassName);
//                break;
//            } catch (ClassNotFoundException ignored) {}
//        }
//
//        if (loadClass == null) {
//            throw new RuntimeException("Page class not found in any package: " + pageClassName);
//        }
//
//        PageFactory.initElements(driver, loadClass);
//        Field field = null;
//        try {
//            field = loadClass.getDeclaredField(locatorName);
//        } catch (NoSuchFieldException e) {
//            e.printStackTrace();
//        }
//        try {
//            element = (WebElement) field.get(null);
//        } catch (IllegalAccessException e) {
//            e.printStackTrace();
//        }
//        return element;
//    }

    private WebElement loadAndFindPageElement(String locatorName, String pageClassName) {
        WebElement element = null;
        Class<?> loadClass = null;
        String[] prefixes = { WEB_UI_PAGEOBJECTS, MOBILE_UI_PAGEOBJECTS };

        for (String prefix : prefixes) {
            try {
                loadClass = Class.forName(prefix + pageClassName);
                break;
            } catch (ClassNotFoundException ignored) {}
        }

        if (loadClass == null) {
            throw new RuntimeException("Page class not found: " + pageClassName);
        }

        try {

            Object pageObject = loadClass.getDeclaredConstructor().newInstance();

            PageFactory.initElements(driver, pageObject);

            Field field = loadClass.getDeclaredField(locatorName);
            field.setAccessible(true);

            element = (WebElement) field.get(pageObject);

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            element = wait.until(ExpectedConditions.visibilityOf(element));

        } catch (Exception e) {
            throw new RuntimeException("Failed to load element: " + locatorName + " from class: " + pageClassName, e);
        }

        return element;
    }


    public List<WebElement> loadAndFindPageElements(String locatorName, String pageClassName) {
        List<WebElement> elements = null;
        Class<?> loadClass = null;
        try {
            loadClass = Class.forName(WEB_UI_PAGEOBJECTS + pageClassName);
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        PageFactory.initElements(driver, loadClass);
        Field field = null;
        try {
            field = loadClass.getDeclaredField(locatorName);
        } catch (NoSuchFieldException e) {
            e.printStackTrace();
        }
        try {
            elements = (List<WebElement>) field.get(null);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
        return elements;
    }

    public String loadAndFindStringVariable(String variableName, String className) {
        String value = null;
        try {
            Class<?> loadClass = Class.forName(WEB_UI_PAGEOBJECTS + className);
            Field field = loadClass.getDeclaredField(variableName);
            field.setAccessible(true);
            value = (String) field.get(null);
        } catch (ClassNotFoundException | NoSuchFieldException | IllegalAccessException e) {
            e.printStackTrace();
        }
        return value;
    }



    public WebElement getElementByVisibleText(String text) {
        return driver.findElement(By.xpath("//*[@text='" + text + "']"));
    }
}
