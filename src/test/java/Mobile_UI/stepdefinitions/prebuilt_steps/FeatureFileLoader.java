package Mobile_UI.stepdefinitions.prebuilt_steps;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FeatureFileLoader {

    private static final String FEATURE_FILE_PATH = "src/test/resources/ExampleFF.json";

    public static String load() throws IOException {
        return new String(Files.readAllBytes(Paths.get(FEATURE_FILE_PATH)));
    }
}
