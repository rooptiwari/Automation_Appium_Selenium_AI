package ui.connectors;


import ui.capabilities.Cloud;
import ui.capabilities.PlatformDesiredCapabilities;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public interface IDeviceConnector {
     RemoteWebDriver connect(PlatformDesiredCapabilities platform, Cloud cloud, DesiredCapabilities capabilities, RemoteWebDriver driver) throws Exception ;
}
