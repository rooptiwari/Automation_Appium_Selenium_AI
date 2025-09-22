package Mobile_UI.testrunners;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import Mobile_UI.stepdefinitions.prebuilt_steps.AIHelper;
import Mobile_UI.stepdefinitions.prebuilt_steps.FeatureFileWriter;
import Mobile_UI.stepdefinitions.prebuilt_steps.UACLoader;

public class GenerateFeatures {
    public static void generate() {
         try {

            UACLoader loader = new UACLoader();

            String uacDes = loader.get("uac.login.desc");
             String plateform = loader.get("plateform");
            if (uacDes == null || uacDes.isEmpty() ) {
                throw new IllegalArgumentException("No UAC found for feature : " + uacDes);
            }
             if (plateform == null || plateform.isEmpty() ) {
                 throw new IllegalArgumentException("No plateform found for feature : " + plateform);
             }

            String response = AIHelper.getGherkinFromUAC(uacDes , plateform);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);//parse json

            FeatureFileWriter.writeFeature(root, uacDes, plateform);

            System.out.println(" Feature file generated successfully ");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}













//public class GenerateFeatures {
//    public static void main(String[] args) {
//        try {
//            // 1) Hardcoded UAC (later you can read from DB, .txt, ya properties file)
//            String uacDes = "If an item of type 'service' exists, it must be accompanied by an item of type 'speed_option'.";
//
//            // 2) Call OpenAI
//            String response = AIHelper.getGherkinFromUAC(uacDes);
//
//            // 3) Parse JSON response
//            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.readTree(response);
//
//            // 4) Write into .feature file (pass BOTH arguments)
//            FeatureFileWriter.writeFeature(root, uacDes);
//
//            System.out.println("✅ Feature file generated successfully!");
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}
