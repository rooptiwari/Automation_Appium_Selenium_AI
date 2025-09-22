package Mobile_UI.testrunners;


public class TagManager {
    private static String currentTag = "@swagdemo1"; // default tag

    public static void setTag(String tag) {
        currentTag = tag;
    }

    public static String getTag() {
        return currentTag;
    }
}
