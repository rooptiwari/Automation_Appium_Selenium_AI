package Mobile_UI.stepdefinitions.prebuilt_steps;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import Mobile_UI.testrunners.TagReader;

import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;

public class FeatureFileWriter {
    private static final ObjectMapper M = new ObjectMapper();
    private static final Path META = Paths.get("src/test/resources/generated-metadata.json");

    public static void writeFeature(JsonNode featureJson, String sourceText, String plateForm) throws Exception {

        String content = featureJson
                .get("choices").get(0)
                .get("message").get("content")
                .asText();
        JsonNode innerJson = M.readTree(content);

        String featureName = sanitizeFileName(innerJson.get("featureName").asText());
        Path p = Paths.get("src/test/resources/features/" + featureName + ".feature");


        StringBuilder sb = new StringBuilder();


        String uniqueTag = TagReader.getCurrentTag(plateForm);
        sb.append(uniqueTag).append(System.lineSeparator());

        sb.append("Feature: ").append(featureName)
                .append(System.lineSeparator()).append(System.lineSeparator());

        for (JsonNode scenario : innerJson.get("scenarios")) {
            sb.append("  Scenario: ").append(scenario.get("title").asText())
                    .append(System.lineSeparator());
            for (JsonNode step : scenario.get("steps")) {
                sb.append("    ").append(step.get("keyword").asText())
                        .append(" ").append(step.get("text").asText())
                        .append(System.lineSeparator());
            }
            sb.append(System.lineSeparator());
        }

        Files.createDirectories(p.getParent());


        Files.writeString(p, sb.toString(),
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);


        String hash = sha1(sourceText);
        Map<String, String> meta = readMeta();
        meta.put(hash, p.toString());
        M.writeValue(META.toFile(), meta);

        System.out.println("✅ Feature file written/updated: " + p);
        System.out.println("   Tag added: " + uniqueTag);
    }

    private static String generateUniqueTag() {

        return "@Feature_" + UUID.randomUUID().toString().replace("-", "").substring(0, 8);
    }

    private static Map<String, String> readMeta() {
        try {
            if (!Files.exists(META)) return new HashMap<>();
            return M.readValue(META.toFile(), Map.class);
        } catch (Exception e) { return new HashMap<>(); }
    }

    private static String sha1(String input) throws Exception {
        MessageDigest m = MessageDigest.getInstance("SHA-1");
        byte[] b = m.digest(input.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (byte by : b) sb.append(String.format("%02x", by));
        return sb.toString();
    }

    private static String sanitizeFileName(String input) {
        return input.replaceAll("[^a-zA-Z0-9-_\\.]", "_");
    }
}
