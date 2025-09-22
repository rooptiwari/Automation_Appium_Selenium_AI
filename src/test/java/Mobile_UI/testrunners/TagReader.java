package Mobile_UI.testrunners;

import Web_UI.runners.webTestRunner;
import io.cucumber.testng.CucumberOptions;

public class TagReader {
    public static String getCurrentTag(String plateForm) {
        CucumberOptions options;
        if(plateForm.equalsIgnoreCase("web")){
             options = webTestRunner.class.getAnnotation(CucumberOptions.class);
        }else{
            options = MobTestRunner.class.getAnnotation(CucumberOptions.class);
        }
        if (options != null && !options.tags().isEmpty()) {
            return options.tags(); // yaha pura string return karega
        }
        return null;
    }

//    public static void main(String[] args) {
//        System.out.println("Current Tag: " + getCurrentTag());
//    }
}
