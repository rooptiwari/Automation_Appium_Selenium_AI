package Web_UI.pageobjects;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import Mobile_UI.pageobjects.AbstractPageObject;

public class webLoginPage extends AbstractPageObject {

    @FindBy(xpath = "//*[@id='user-name']")
    public static WebElement usernameInput;

    @FindBy(xpath = "//div[text()='Swag Labs']")
    public static WebElement Title;

    @FindBy(id = "password")
    public static WebElement passwordInput ;

    @FindBy(xpath = "//input[@id='login-button']")
    public static WebElement loginButton ;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    public static WebElement addToCart;

    @FindBy(id = "shopping_cart_container")
    public static WebElement goToCart;

    @FindBy(id = "checkout")
    public static WebElement checkout;

    @FindBy(id = "first-name")
    public static WebElement fName;

    @FindBy(id = "last-name")
    public static WebElement lName;

    @FindBy(id = "postal-code")
    public static WebElement postalCode;

    @FindBy(id = "continue")
    public static WebElement clickContinue;

    @FindBy(xpath = "finish")
    public static WebElement clickFinish;
}
