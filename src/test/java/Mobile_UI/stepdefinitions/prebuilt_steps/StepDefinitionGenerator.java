package Mobile_UI.stepdefinitions.prebuilt_steps;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import com.fasterxml.jackson.databind.JsonNode;

public class StepDefinitionGenerator {
    public static void generate(JsonNode featureJson) throws IOException {
        String featureName = sanitize(featureJson.get("featureName").asText());
        Path p = Paths.get("src/test/java/stepdefs/" + featureName + "Steps.java");
        Set<String> uniqueSteps = new LinkedHashSet<>();

        for (JsonNode scenario : featureJson.get("scenarios")) {
            for (JsonNode step : scenario.get("steps")) {
                String keyword = step.get("keyword").asText();
                String text = step.get("text").asText();
                uniqueSteps.add(keyword + " " + text);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("package stepdefs;").append(System.lineSeparator()).append(System.lineSeparator());
        sb.append("import io.cucumber.java.en.*;").append(System.lineSeparator()).append(System.lineSeparator());
        sb.append("public class ").append(featureName).append("Steps {").append(System.lineSeparator());

        for (String s : uniqueSteps) {
            String[] parts = s.split(" ", 2);
            String kw = parts[0];
            String text = parts[1];
            String methodName = sanitizeMethodName(kw + " " + text);
            sb.append("    @").append(kw).append("(\"").append(escapeForAnnotation(text)).append("\")").append(System.lineSeparator());
            sb.append("    public void ").append(methodName).append("() {").append(System.lineSeparator());
            sb.append("        // TODO: implement").append(System.lineSeparator());
            sb.append("    }").append(System.lineSeparator()).append(System.lineSeparator());
        }

        sb.append("}").append(System.lineSeparator());
        Files.createDirectories(p.getParent());
        if (!Files.exists(p)) {
            Files.writeString(p, sb.toString(), StandardOpenOption.CREATE_NEW);
        } else {
            System.out.println("Step defs exist, skip: " + p);
        }
    }

    private static String sanitizeMethodName(String s) {
        return s.replaceAll("[^a-zA-Z0-9]", "_");
    }
    private static String escapeForAnnotation(String s) {
        return s.replace("\"", "\\\"");
    }
    private static String sanitize(String s) { return s.replaceAll("[^a-zA-Z0-9]", "_");}
}
