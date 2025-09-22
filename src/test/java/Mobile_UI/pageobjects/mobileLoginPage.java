package Mobile_UI.pageobjects;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class mobileLoginPage extends AbstractPageObject {

    @FindBy(xpath = "//android.widget.Button[@text='Verify']")
    public static WebElement verify;


    @FindBy(xpath = "//android.widget.TextView[@text=\"PRODUCTS\"]")
    public static WebElement Title;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='test-Username']")
    public static WebElement usernameInput;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='test-Password']")
    public static WebElement passwordInput;

    @FindBy(xpath = "(//android.view.ViewGroup[@content-desc=\"test-ADD TO CART\"])[1]")
    public static WebElement addToCart;

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='test-Cart']")
    public static WebElement goToCart;

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='test-CHECKOUT']")
    public static WebElement checkout;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='test-First Name']")
    public static WebElement fName;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='test-Last Name']")
    public static WebElement lName;

    @FindBy(xpath = "//android.widget.EditText[@content-desc='test-Zip/Postal Code']")
    public static WebElement postalCode;

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='test-CONTINUE']")
    public static WebElement clickContinue;

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='test-FINISH']")
    public static WebElement clickFinish;

    @FindBy(xpath = "//android.view.ViewGroup[@content-desc='test-LOGIN']")
    public static WebElement loginButton;

    @FindBy(css = "h3[data-test='error']")
    public static WebElement loginButtonError;

    @FindBy(xpath = "//android.widget.LinearLayout[@resource-id=\"com.render.render_android:id/btnLogin\"]")
    public static WebElement signUp;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='input28']")
    public static WebElement username;

    @FindBy(xpath = "//android.widget.Button[@text=\"Next\"]")
    public static WebElement nextButton;

    @FindBy(xpath = "//android.widget.EditText[@resource-id='input60']")
    public static WebElement password;

    //android.view.ViewGroup[@content-desc="test-Error message"]
    @FindBy(xpath = "//android.widget.TextView[@text=\"Username and password do not match any user in this service.\"]")
    public static WebElement errormessage;

}
