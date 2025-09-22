package Mobile_UI.stepdefinitions;

//import api.stepdefs.TestManagerContext;
import Mobile_UI.capabilities.*;
import Mobile_UI.config.DataManagerImpl;
import Mobile_UI.connectors.IDeviceConnector;
//import ui.connectors.cloudConnectors.BrowserStackConnector;
//import ui.connectors.cloudConnectors.PerfectoConnector;
import Mobile_UI.connectors.localConnectors.LocalDeviceConnector;
import Mobile_UI.context.TestContext;
import Mobile_UI.reporter.AllureManager;
import Mobile_UI.webdriver.SelectWebDriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import Mobile_UI.capabilities.AppiumOptions;
import Mobile_UI.capabilities.Capabilities;
import Mobile_UI.capabilities.PlatformDesiredCapabilities;

import java.io.File;
import java.util.HashMap;

import static Mobile_UI.config.ConfigurationManager.getConfiguration;

public class Hooks extends BaseSetup {

    private static final Logger LOGGER = LoggerFactory.getLogger(Hooks.class);
    private RemoteWebDriver driver;
    private final TestContext testContext;
//    TestManagerContext testManagerContext;
    private DesiredCapabilities caps = new DesiredCapabilities();
    private Capabilities capabilities;
    private PlatformDesiredCapabilities platform;
    private IDeviceConnector iDeviceConnector;
    private final DataManagerImpl dataManager = new DataManagerImpl();
    private AppiumOptions appiumOptions;
    private String scenarioName;

    public Hooks(TestContext testContext) {
        super(testContext);
        this.testContext = testContext;
//        this.testManagerContext = testManagerContext;
        this.driver = testContext.getDriverManager().getDriver();
    }

    @Before
    public void preConditionForUITests() throws Exception {
        capabilities = dataManager.getObjectData(System.getProperty("user.dir") + "/src/test/resources/config/desired_capabilities.json", Capabilities.class);
        AllureManager.setAllureEnvironmentInformation();
        setupDriver();
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        scenarioName = scenario.getName();
    }

    private void setupDriver() throws Exception {
        String platformType = getConfiguration().platform();
        String target = getConfiguration().target();

        if ("mobile".equalsIgnoreCase(platformType)) {
            setupMobileDriver(target);
        } else if ("web".equalsIgnoreCase(platformType)) {
            setupWebDriver();
        } else {
            LOGGER.error("Invalid platform configuration: {}", platformType);
            Assert.fail("Platform must be either 'web' or 'mobile'");
        }
        if ("remote".equalsIgnoreCase(target)) {
            driver.executeScript("browserstack_executor: {\"action\":\"setSessionName\", \"arguments\": {\"name\":\"" + scenarioName + "\"}}");
        }
    }

    private void setupMobileDriver(String target) throws Exception {
        passCapabilities();
        if ("local".equalsIgnoreCase(target)) {
            iDeviceConnector = new LocalDeviceConnector();
            driver = appiumOptions.setDriver(platform.getUrl(), appiumOptions);
            if ("true".equalsIgnoreCase(getConfiguration().isMobileWeb())) {
                //System.setProperty("webdriver.chrome.driver", "/opt/homebrew/bin/chromedriver");
                driver.get(getConfiguration().url());
            }
        } else if ("remote".equalsIgnoreCase(target)) {
//            setupRemoteConnector();
//            driver = iDeviceConnector.connect(platform, capabilities.getCloud(), caps, driver);
        } else {
            LOGGER.error("Invalid target configuration: {}", target);
            Assert.fail("Target must be either 'local' or 'remote'");
        }
        testContext.getDriverManager().addDriver(driver);
        testContext.getDriverManager().setDriver(driver);
    }

//    private void setupRemoteConnector() {
//        String cloudPlatform = getConfiguration().cloudPlatform();
//        if ("perfecto".equalsIgnoreCase(cloudPlatform)) {
//            iDeviceConnector = new PerfectoConnector();
//        } else if ("browserstack".equalsIgnoreCase(cloudPlatform)) {
////            iDeviceConnector = new BrowserStackConnector();
//        } else {
//            LOGGER.error("Invalid cloud platform configuration: {}", cloudPlatform);
//            Assert.fail("Cloud platform must be either 'perfecto' or 'browserstack'");
//        }
//    }

    private void setupWebDriver() {
        driver = new SelectWebDriverFactory().createInstance(getConfiguration().browser());
        testContext.getDriverManager().addDriver(driver);
        testContext.getDriverManager().setDriver(driver);
        if (driver == null) {
            LOGGER.error("Driver initialization failed");
            Assert.fail("Driver should not be null");
        }
        driver.get(getConfiguration().url());
    }

    @After
    public void postConditionForUITests(Scenario scenario) {
        if (scenario.isFailed()) {
            captureScreenshot(scenario);
        }
        LOGGER.info("Stopping Driver: {}", driver);
        if (driver != null) {
            driver.quit();
        }
    }

    private void captureScreenshot(Scenario scenario) {
        final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", scenario.getName());
//        AllureManager.saveScreenshotPNG(driver);
    }

    public void passCapabilities() {
        caps.setCapability("autoLaunch", true);
        caps.setCapability("takesScreenshot", false);
        caps.setCapability("screenshotOnError", true);
        caps.setCapability("enableAppiumBehavior", true);
        caps.setCapability("openDeviceTimeout", 2);

        caps.setCapability("browserstack.networkLogs", "true"); // Capture network logs (to diagnose network issues)
        caps.setCapability("browserstack.proxy", "true"); // If using a proxy, enable this
        caps.setCapability("browserstack.local", "true");
        caps.setCapability("forcelocal", "true");
        caps.setCapability("setWebContentsDebuggingEnabled", true);
        caps.setCapability("autoGrantPermissions", true);

        caps.setCapability("browserstack.autoWebview", true);
        caps.setCapability("unicodeKeyboard", true);  // Enables Appium's Unicode IME
        caps.setCapability("resetKeyboard", true);

        String mobilePlatform = getConfiguration().mobilePlatform();
        if ("android".equalsIgnoreCase(mobilePlatform)) {
            setupAndroidCapabilities();
        } else if ("ios".equalsIgnoreCase(mobilePlatform)) {
            setupIOSCapabilities();
        } else {
            LOGGER.error("Invalid mobile platform configuration: {}", mobilePlatform);
            Assert.fail("Mobile platform must be either 'android' or 'ios'");
        }
    }

    private void setupAndroidCapabilities() {
        appiumOptions = new AndroidOptions();
        platform = capabilities.getAndroid();
        appiumOptions.setAppActivity(platform.getDevices().get(0).getAppActivity());
        //caps.setCapability("appActivity", platform.getDevices().get(0).getAppActivity());
        caps.setCapability("androidInstallTimeout", 180);
        caps.setCapability("platformName", "Android");
        setCommonCapabilities();
    }

    private void setupIOSCapabilities() {
        platform = capabilities.getIos();
        appiumOptions = new iOSOptions();
        appiumOptions.setUuid(platform.getDevices().get(0).getUuid());
        appiumOptions.setPlatformVersion(platform.getDevices().get(0).getOs_version());
        caps.setCapability("platformName", "iOS");
        caps.setCapability("platformVersion", platform.getDevices().get(0).getOs_version());
        caps.setCapability("iOSResign", true);
        caps.setCapability("browserName", "Safari");
        caps.setCapability("automationName", "XCUITest");
        caps.setCapability("ios_keychain_support", true);

        if (configuration.mobileDarkMode().equals("true")) {
            HashMap<String, Object> browserstackOptions = new HashMap<>();
            HashMap<String, Boolean> options = new HashMap<>();
            options.put("darkMode", true);
            browserstackOptions.put("updateIosDeviceSettings", options);
            caps.setCapability("bstack:options", browserstackOptions);
        }

        setCommonCapabilities();
    }

    private void setCommonCapabilities() {

        appiumOptions.setDeviceName(platform.getDevices().get(0).getDeviceName());
        appiumOptions.setPlatformName(platform.getDevices().get(0).getPlatformName());

        appiumOptions.setAutomationName(platform.getDevices().get(0).getAutomationName());

        caps.setCapability("model", platform.getDevices().get(0).getModel());
        caps.setCapability("automationName", platform.getDevices().get(0).getAutomationName());
        caps.setCapability("deviceName", platform.getDevices().get(0).getDeviceName());

        if ("true".equalsIgnoreCase(getConfiguration().isMobileWeb())) {
            caps.setCapability("browserName", platform.getDevices().get(0).getBrowserName());
            appiumOptions.setCustCap("browserName", platform.getDevices().get(0).getBrowserName());
            if ("android".equalsIgnoreCase(getConfiguration().mobilePlatform())) {
                appiumOptions.setCustCap("chromedriver_autodownload", true);
                appiumOptions.setCustCap("chromedriverExecutable", "/opt/homebrew/bin/chromedriver.exe");
            }
        } else if ("false".equalsIgnoreCase(getConfiguration().isMobileWeb())) {
            caps.setCapability("app", new File(System.getProperty("user.dir") + platform.getApp()).getPath());
            if ("ios".equalsIgnoreCase(getConfiguration().mobilePlatform())) {
                appiumOptions.setBundleId(platform.getDevices().get(0).getBundleId());
            }
            appiumOptions.setApp(System.getProperty("user.dir") + platform.getApp());
        } else {
            LOGGER.error("Invalid isMobileWeb configuration");
            Assert.fail("isMobileWeb must be either 'true' or 'false'");
        }

        if ("remote".equalsIgnoreCase(getConfiguration().target())) {
            setupCloudCapabilities();
        }
    }

    public void setupCloudCapabilities() {
        String cloudPlatform = getConfiguration().cloudPlatform();

        if ("browserstack".equalsIgnoreCase(cloudPlatform)) {
            setupBrowserStackCapabilities();
        } else if ("perfecto".equalsIgnoreCase(cloudPlatform)) {
            setupPerfectoCapabilities();
        } else {
            LOGGER.error("Invalid cloud platform configuration: {}", cloudPlatform);
            Assert.fail("Cloud platform must be either 'browserstack' or 'perfecto'");
        }
    }

    private void setupBrowserStackCapabilities() {
        if ((System.getProperty("deviceName")) != null) {
            caps.setCapability("deviceName", System.getProperty("deviceName" + System.getProperty("deviceNumber")));
            caps.setCapability("platformVersion", System.getProperty("os_version" + System.getProperty("deviceNumber")));
        } else {
            caps.setCapability("deviceName", platform.getCloudDevices().get(1).getDeviceName());
            caps.setCapability("platformVersion", platform.getCloudDevices().get(1).getOs_version());
        }

        caps.setCapability("unicodeKeyboard", true);
        caps.setCapability("resetKeyboard", true);
    }

    private void setupPerfectoCapabilities() {
        caps.setCapability("deviceName", platform.getCloudDevices().get(0).getDeviceName());
        caps.setCapability("os_version", platform.getCloudDevices().get(0).getOs_version());
    }
}
