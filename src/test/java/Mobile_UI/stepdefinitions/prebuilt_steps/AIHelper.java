package Mobile_UI.stepdefinitions.prebuilt_steps;


import okhttp3.*;
import java.io.IOException;
import com.fasterxml.jackson.core.io.JsonStringEncoder;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import java.util.concurrent.TimeUnit;

public class AIHelper {
//    private static final String API_KEY = ConfigLoader.get("openai.api.key");

     static  String API_KEY;
    static String ORG_ID;
    static String PROJECT_ID;

    private static final OkHttpClient client = new OkHttpClient();

    public static String getGherkinFromUAC(String uacText, String plateform) throws IOException {
        String safePomElementMapping;

        MediaType mediaType = MediaType.parse("application/json");

        // here we load Step definition and change in a perfect String so it safly convert into json later
        String stepDefinitions = StepDefinitionLoader.load();
        String safeStepDefinitions = new String(JsonStringEncoder.getInstance()
                .quoteAsString(stepDefinitions));


        if(plateform.equalsIgnoreCase("web")){
            String pomElementMapping = webPomElementMappingLoader.load();
             safePomElementMapping = new String(JsonStringEncoder.getInstance()
                    .quoteAsString(pomElementMapping));
        }else{
            String pomElementMapping = PomElementMappingLoader.load();
             safePomElementMapping = new String(JsonStringEncoder.getInstance()
                    .quoteAsString(pomElementMapping));

        }

        String inputData = InputDataLoader.load();
        String safeinputData = new String(JsonStringEncoder.getInstance()
                .quoteAsString(inputData));
        String featureJson = FeatureFileLoader.load();
        String safeFeature = new String(JsonStringEncoder.getInstance().quoteAsString(featureJson));
        String json = "{"
                + "\"model\": \"gpt-4o-mini\","
                + "\"temperature\": 0,"
                + "\"messages\": ["
                + "  {\"role\": \"system\", \"content\": \"You are a BDD feature file generator. "
                + "Return a single JSON object exactly matching this schema: "
                + "{ featureName:string, scenarios:[{ title:string, steps:[{keyword:'Given|When|Then|And', pomClass:string, locator:string, text:string}] }] }. "
                + "Follow these strict rules when generating scenarios: "
                + "1. Step text must match EXACTLY with one of the Step Definitions provided in Given/When/Then/And JSON arrays. "
                + "2. Always wrap string parameters with double quotes to match {string}. "
                + "3. Test input values come ONLY from the provided Input Data JSON. "
                + "4. Reference variables (locators) come ONLY from the provided POM element mapping JSON. "
                + "5. POM class names come ONLY from the provided POM class mapping JSON. "
                + "6. Step text must align EXACTLY with the provided Step Definitions JSON (do not rephrase). "
                + "7. Map UAC (user acceptance criteria) → into steps using those mappings. "
                + "8. Do not invent new values, locators, or classes. "
                + "9. Step mapping: Given → input actions, When → main action, And → supporting actions, Then → expected outcomes. "
                + "10. Use the sample feature file ONLY as a STYLE reference (format, wording), not as a data source. "
                + "11. Use ONLY the provided POM mapping JSON to get class names. Do NOT use example feature class names. "
                + "12. Input parameter values must depend on the execution platform: "
                + "    - If platform = 'mobile', then pick ONLY keys starting with 'mobile_' from Input Data JSON. "
                + "    - If platform = 'web', then pick ONLY keys starting with 'web_' from Input Data JSON. "
                + "    - Do not mix mobile_ and web_ values together. "
                + " so platform is '" + plateform + "' \\n ."
                + "13. Output must be only valid JSON, no prose, no explanation.\"},"
                + "  {\"role\": \"user\", \"content\": \"Here is the data you MUST use:\\n"
                + "Step Definitions: " + safeStepDefinitions + " \\n"
                + "POM Elements: " + safePomElementMapping + " \\n"
                + "Input Data: " + safeinputData + " \\n"
                + "UAC: " + uacText + " \\n"
                + "this is example only do not use any data from this (style reference only): " + safeFeature + "\"}"
                + "]"
                + "}";


        RequestBody body = RequestBody.create(mediaType, json);
        Request request = new Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")
                .post(body)
                .addHeader("Authorization", "Bearer " + API_KEY)
                .addHeader("OpenAI-Organization", ORG_ID)
                .addHeader("OpenAI-Project", PROJECT_ID)
                .addHeader("Content-Type", "application/json")
                .build();

        OkHttpClient client = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(60, TimeUnit.SECONDS)
                .readTimeout(120, TimeUnit.SECONDS)
                .build();
// Execute request with updated client
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Unexpected code " + response);
            }
            String result = response.body().string();
            return result;
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }


//    public static String getGherkinFromUAC(String uacText) throws IOException {
//        MediaType mediaType = MediaType.parse("application/json");
//        String json = "{"
//                + "\"model\": \"gpt-4o-mini\","
//                + "\"temperature\": 0,"
//                + "\"messages\": ["
//                + "  {\"role\": \"system\", \"content\": \"You are a generator that MUST return a single JSON object exactly matching this schema: "
//                + "{ featureName:string, scenarios:[{ title:string, steps:[{keyword:'Given|When|Then', text:string}] }] } "
//                + "Return no explanation, only valid JSON.\"},"
//                + "  {\"role\": \"user\", \"content\": \"Convert this acceptance criteria into Gherkin JSON: " + uacText + "\"}"
//                + "]"
//                + "}";
//
//        RequestBody body = RequestBody.create(mediaType, json);
//        Request request = new Request.Builder()
//                .url("https://api.openai.com/v1/chat/completions")
//                .post(body)
//                .addHeader("Authorization", "Bearer " + API_KEY)
//                .addHeader("OpenAI-Organization", ORG_ID)
//                .addHeader("OpenAI-Project", PROJECT_ID)
//                .addHeader("Content-Type", "application/json")
//                .build();
//
//        try (Response response = client.newCall(request).execute()) {
//            if (!response.isSuccessful()) {
//                throw new IOException("Unexpected code " + response);
//            }
//            String result = response.body().string();
//            return result;
//        }
//    }



}


//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.databind.node.ArrayNode;
//import com.fasterxml.jackson.databind.node.ObjectNode;
//
//import java.net.http.*;
//import java.net.URI;
//import java.time.Duration;
//
//public class AIHelper {
//    private static final ObjectMapper M = new ObjectMapper();
//    private static final String ENDPOINT = "https://api.openai.com/v1/chat/completions";
//
//    public static JsonNode callOpenAI(String systemPrompt, String userPrompt, String model) throws Exception {
//        String apiKey = System.getenv("OPENAI_API_KEY");
//        if (apiKey == null) throw new IllegalStateException("Set OPENAI_API_KEY env var.");
//
//        ObjectNode payload = M.createObjectNode();
//        payload.put("model", model);
//        ArrayNode messages = payload.putArray("messages");
//        messages.addObject().put("role", "system").put("content", systemPrompt);
//        messages.addObject().put("role", "user").put("content", userPrompt);
//        payload.put("temperature", 0);
//
//        HttpRequest req = HttpRequest.newBuilder()
//                .uri(URI.create(ENDPOINT))
//                .header("Authorization", "Bearer " + apiKey)
//                .header("Content-Type", "application/json")
//                .timeout(Duration.ofSeconds(60))
//                .POST(HttpRequest.BodyPublishers.ofString(M.writeValueAsString(payload)))
//                .build();
//
//        HttpResponse<String> resp = HttpClient.newHttpClient().send(req, HttpResponse.BodyHandlers.ofString());
//        JsonNode root = M.readTree(resp.body());
//        String content = root.path("choices").get(0).path("message").path("content").asText();
//
//        // try parse content as JSON
//        try {
//            return M.readTree(content);
//        } catch (Exception e) {
//            // fallback: extract first {...} block
//            int start = content.indexOf("{");
//            int end = content.lastIndexOf("}");
//            if (start >= 0 && end > start) {
//                String jsonOnly = content.substring(start, end + 1);
//                return M.readTree(jsonOnly);
//            } else {
//                throw new RuntimeException("OpenAI returned non-JSON response: " + content);
//            }
//        }
//    }
//}
