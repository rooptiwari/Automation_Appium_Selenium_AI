package Mobile_UI.context;

import Mobile_UI.webdriver.DriverManager;

import java.util.HashMap;
import java.util.Map;

public class TestContext {

    DriverManager driverManager;

    private Map<String, Object> dataMap = new HashMap<>();

    public TestContext() {
        driverManager = new DriverManager();
    }

    public DriverManager getDriverManager() {
        return driverManager;
    }

    public void set(String key, Object value) {
        dataMap.put(key, value);
    }

    public Object get(String key) {
        return dataMap.get(key);
    }

    public boolean containsKey(String key) {
        return dataMap.containsKey(key);
    }

}
