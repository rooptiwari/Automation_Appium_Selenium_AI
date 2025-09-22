package Mobile_UI.testrunners;

public class TestRunnerHelper {
    public static void updateTag(String newTag) {
        System.setProperty("cucumber.filter.tags", newTag);
        System.out.println("✅ TestRunner tag updated to: " + newTag);
    }
}
