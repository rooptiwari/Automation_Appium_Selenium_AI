package Mobile_UI.connectors.localConnectors;

import Mobile_UI.capabilities.Cloud;
import Mobile_UI.capabilities.PlatformDesiredCapabilities;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import Mobile_UI.connectors.IDeviceConnector;

import java.net.URL;
import java.time.Duration;

public class LocalDeviceConnector implements IDeviceConnector {

    public DesiredCapabilities capabilities;

    @Override
    public RemoteWebDriver connect(PlatformDesiredCapabilities platform,Cloud cloud, DesiredCapabilities capabilities, RemoteWebDriver driver) throws Exception {
        if(capabilities.getPlatformName().toString().equalsIgnoreCase("android"))
        {
            driver = new AndroidDriver(new URL(platform.getUrl()), capabilities);
        }
        else {
            driver = new IOSDriver(new URL(platform.getUrl()),capabilities);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }
}

