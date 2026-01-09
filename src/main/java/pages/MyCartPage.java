package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class MyCartPage extends BasePage {
    public MyCartPage(AndroidDriver driver) {
        super(driver);
    }
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/titleTV")
    private WebElement titleText;

    public String getTitleText() {
        return titleText.getText();
    }
}
