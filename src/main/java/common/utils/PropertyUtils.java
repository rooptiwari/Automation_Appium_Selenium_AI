package common.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyUtils {

    static Properties properties = new Properties();

    static {
        String projectPath = System.getProperty("user.dir");
        loadProperties(projectPath + "\\src\\test\\resources\\user-details.properties");  // Provide the default properties file path here
    }

    private static void loadProperties(String filePath) {
        try (FileInputStream fileInputStream = new FileInputStream(filePath)) {
            properties.load(fileInputStream);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Failed to load properties file: " + filePath);
        }
    }

    public static String readProperty(String key) {
        return properties.getProperty(key);
    }

    public static void writeProperty(String key, String value) {
        properties.setProperty(key, value);
    }

}
