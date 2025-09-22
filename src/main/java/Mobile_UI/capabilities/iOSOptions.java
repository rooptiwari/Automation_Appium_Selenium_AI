package Mobile_UI.capabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class iOSOptions implements AppiumOptions{

    private static final Logger LOGGER = LoggerFactory.getLogger(iOSOptions.class);

    private final XCUITestOptions options;

    public iOSOptions() {
        options = new XCUITestOptions();
    }

    @Override
    public void setDeviceName(String deviceName) {
        options.setDeviceName(deviceName);
    }

    @Override
    public void setAutomationName(String automationName) {
        options.setAutomationName(automationName);
    }

    @Override
    public void setPlatformVersion(String platformVersion) {
        options.setPlatformVersion(platformVersion);
    }

    @Override
    public void setPlatformName(String platformName) {
        options.setPlatformName(platformName);
    }

    @Override
    public void setUuid(String uuid) {
        options.setUdid(uuid);
    }

    @Override
    public void setBundleId(String bundleId) {
        options.setBundleId(bundleId);
    }

    @Override
    public void setAppActivity(String appActivity) {
        LOGGER.error("this method is for Android");
    }

    @Override
    public void setAppPackage(String appPackage) {
        LOGGER.error("this method is for Android");
    }

    @Override
    public AppiumDriver setDriver(String url, AppiumOptions appiumOptions) throws MalformedURLException {
        try {
            return new IOSDriver(new URL(url), options);
        }
        catch (Exception e) {
            LOGGER.error(Arrays.toString(e.getStackTrace()));
        }
        return  null;
    }

    @Override
    public void setCustCap(String cap, String val) {
        options.setCapability(cap, val);
    }

    @Override
    public void setApp(String appPath) {
        options.setApp(appPath);
    }
    @Override
    public void setCustCap(String cap, boolean val) {
        options.setCapability(cap, val);
    }
}
