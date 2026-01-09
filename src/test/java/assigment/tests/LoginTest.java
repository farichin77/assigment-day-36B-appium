package assigment.tests;

import assigment.core.BaseTest;
import assigment.core.ConfigReader;
import assigment.core.DriverManager;
import pages.GlobalPage;
import pages.LoginPage;
import pages.ProductPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void successLogin() {
        GlobalPage globalPage = new GlobalPage(DriverManager.getDriver());
        LoginPage loginPage = new LoginPage(DriverManager.getDriver());
        ProductPage productPage = new ProductPage(DriverManager.getDriver());

        globalPage.clickViewMenu();
        globalPage.clickLoginMenuItem();

        loginPage.login(ConfigReader.getUsername(), ConfigReader.getPassword());

        Assert.assertTrue(productPage.isTitlePresent());
    }

}