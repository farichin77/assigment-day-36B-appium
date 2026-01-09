package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

public class BasePage {
  protected AppiumDriver driver;

  public BasePage(AppiumDriver driver) {
    this.driver = driver;
    PageFactory.initElements(
        new AppiumFieldDecorator(driver, Duration.ofSeconds(10)),
        this
    );
  }


    public void swipeUntilResourceIdVisible(String resourceId) {
        driver.findElement(AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true))" +
                        ".scrollIntoView(new UiSelector().resourceId(\"" + resourceId + "\"))"
        ));
    }

}
