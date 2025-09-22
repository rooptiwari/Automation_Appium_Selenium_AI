package Mobile_UI.stepdefinitions.prebuilt_steps;

import java.nio.file.Files;
import java.nio.file.Paths;

public class InputDataLoader {
    private static final String STEP_DEFINITION_PATH = "src/test/resources/InputData.json";

    public static String load() {
        try {
            return new String(Files.readAllBytes(Paths.get(STEP_DEFINITION_PATH)));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load step-definitions.json", e);
        }
    }
}
