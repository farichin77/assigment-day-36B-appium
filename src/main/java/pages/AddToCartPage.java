package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class AddToCartPage extends BasePage {
    public AddToCartPage(AndroidDriver driver) {
        super(driver);
    }
    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartBt")
    private WebElement cartButton;


    public void swipeToAddToCart() {
        swipeUntilResourceIdVisible("com.saucelabs.mydemoapp.android:id/cartBt");
    }

    public void clickAddToCart() {
        cartButton.click();
    }

}
