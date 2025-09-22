package Mobile_UI.connectors;


import Mobile_UI.capabilities.Cloud;
import Mobile_UI.capabilities.PlatformDesiredCapabilities;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

public interface IDeviceConnector {
     RemoteWebDriver connect(PlatformDesiredCapabilities platform, Cloud cloud, DesiredCapabilities capabilities, RemoteWebDriver driver) throws Exception ;
}
