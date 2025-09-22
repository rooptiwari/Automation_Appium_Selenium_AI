package Mobile_UI.pageobjects;

import Mobile_UI.context.TestContext;
import org.openqa.selenium.support.pagefactory.AjaxElementLocatorFactory;

import static Mobile_UI.config.ConfigurationManager.getConfiguration;
import static org.openqa.selenium.support.PageFactory.initElements;

public class AbstractPageObject {

    TestContext testContext;

    protected AbstractPageObject(TestContext testContext) {
        this.testContext = testContext;
        initElements(new AjaxElementLocatorFactory(testContext.getDriverManager().getDriver(), getConfiguration().timeout()), this);
    }

    public AbstractPageObject() {
    }
}
