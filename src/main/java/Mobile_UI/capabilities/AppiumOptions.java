package Mobile_UI.capabilities;

import io.appium.java_client.AppiumDriver;
import java.net.MalformedURLException;

public interface AppiumOptions {

    void setCustCap(String cap, String val);

    void setCustCap(String cap, boolean val);

    void setApp(String appPath);
    void setDeviceName(String deviceName);

    void setAutomationName(String automationName);

    void setPlatformVersion(String platformVersion);

    void setPlatformName(String platformName);

    void setUuid(String uuid);

    void setBundleId(String bundleId);

    void setAppActivity(String appActivity);

    void setAppPackage(String appPackage);

    AppiumDriver setDriver(String url, AppiumOptions appiumOptions) throws MalformedURLException;

}
