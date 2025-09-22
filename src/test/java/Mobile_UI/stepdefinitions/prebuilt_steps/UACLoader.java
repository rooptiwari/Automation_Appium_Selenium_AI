package Mobile_UI.stepdefinitions.prebuilt_steps;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.util.*;

public class UACLoader {
    private final Properties props = new Properties();

    public UACLoader() throws IOException {
        try (InputStream in = Files.newInputStream(Paths.get("src/test/resources/uac.properties"))) {
            props.load(in);
        }
    }
    public Set<String> keys() {
        return props.stringPropertyNames();
    }
    public String get(String key) {
        return props.getProperty(key);
    }
}
