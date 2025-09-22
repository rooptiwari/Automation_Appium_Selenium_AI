package Mobile_UI.stepdefinitions.prebuilt_steps;


import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class webPomElementMappingLoader {

    private static final String FILE_PATH = "src/test/resources/POM_web_Login.json";

    /**
     * Loads POM Element Mapping JSON as a string
     * @return JSON content as String
     * @throws IOException if file not found or can't be read
     */
    public static String load() throws IOException {
        return new String(Files.readAllBytes(Paths.get(FILE_PATH)));
    }
}
