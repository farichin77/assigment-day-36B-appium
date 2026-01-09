package pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ProductPage extends BasePage {
  public ProductPage(AndroidDriver driver) {
    super(driver);
  }

  @AndroidFindBy(accessibility = "title")
  private WebElement title;

  @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Product Image'])[1]")
  private WebElement firstProductImage;


    public boolean isTitlePresent() {
    return title.isDisplayed();
  }

    public void clickFirstProductImage() {
        firstProductImage.click();
    }

}
