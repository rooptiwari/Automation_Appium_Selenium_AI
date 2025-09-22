package Mobile_UI.capabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.MalformedURLException;
import java.net.URL;

public class AndroidOptions implements AppiumOptions {

    private static final Logger LOGGER = LoggerFactory.getLogger(AndroidOptions.class);
    private final UiAutomator2Options options;

    public AndroidOptions() {
        options = new UiAutomator2Options();
    }

    @Override
    public void setCustCap(String cap, String val) {
        options.setCapability(cap, val);
    }

    @Override
    public void setCustCap(String cap, boolean val) {
        options.setCapability(cap, val);
    }

    @Override
    public void setApp(String appPath) {
        options.setApp(appPath);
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

    public void setPlatformName(String platformName) {
        options.setPlatformName(platformName);
    }

    @Override
    public void setUuid(String uuid) {
        LOGGER.error("this method is for iOS");
    }

    @Override
    public void setBundleId(String bundleId) {
        LOGGER.error("this method is for iOS");
    }

    public void setAppPackage(String appPackage) {
        options.setAppPackage(appPackage);

    }

    @Override
    public AppiumDriver setDriver(String url, AppiumOptions appiumOptions) throws MalformedURLException {
        return new AndroidDriver(new URL(url), options);  // Assuming 'options' is predefined
    }

    public void setAppActivity(String appActivity) {
        options.setAppActivity(appActivity);
    }

    public UiAutomator2Options getOptions() {
        return options;
    }


}
