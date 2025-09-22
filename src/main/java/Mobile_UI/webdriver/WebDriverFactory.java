package Mobile_UI.webdriver;

import Mobile_UI.custom_exceptions.HeadlessNotSupportedException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.AbstractDriverOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import static Mobile_UI.config.ConfigurationManager.getConfiguration;
import static java.lang.Boolean.TRUE;

public enum WebDriverFactory {

    CHROME {
        @Override
        public RemoteWebDriver createDriver() {
            return new ChromeDriver(getOptions());
        }

        @Override
        public ChromeOptions getOptions() {
            ChromeOptions chromeOptions = new ChromeOptions();
            chromeOptions.addArguments(START_MAXIMIZED);
            chromeOptions.addArguments("--disable-infobars");
            chromeOptions.addArguments("--disable-notifications");
            chromeOptions.addArguments("--remote-allow-origins=*");
//            chromeOptions.setHeadless(getConfiguration().headless());
            return chromeOptions;
        }
    }, FIREFOX {
        @Override
        public RemoteWebDriver createDriver() {
            return new FirefoxDriver(getOptions());
        }

        @Override
        public FirefoxOptions getOptions() {
            FirefoxOptions firefoxOptions = new FirefoxOptions();
            firefoxOptions.addArguments(START_MAXIMIZED);
//            firefoxOptions.setHeadless(getConfiguration().headless());
            return firefoxOptions;
        }
    }, EDGE {
        @Override
        public RemoteWebDriver createDriver() {
            return new EdgeDriver(getOptions());
        }

        @Override
        public EdgeOptions getOptions() {
            EdgeOptions edgeOptions = new EdgeOptions();
            edgeOptions.addArguments(START_MAXIMIZED);
            return edgeOptions;
        }
    }, SAFARI {
        @Override
        public RemoteWebDriver createDriver() {
        return new SafariDriver(getOptions());
        }

        @Override
        public SafariOptions getOptions() {
            SafariOptions safariOptions = new SafariOptions();
            safariOptions.setAutomaticInspection(false);

            if (TRUE.equals(getConfiguration().headless()))
                throw new HeadlessNotSupportedException(safariOptions.getBrowserName());

            return safariOptions;
        }
    };
    private static final String START_MAXIMIZED = "--start-maximized";

    public abstract RemoteWebDriver createDriver();

    public abstract AbstractDriverOptions<?> getOptions();
}
