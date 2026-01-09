package assigment.tests;

import assigment.core.DriverManager;
import assigment.core.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddToCartPage;
import pages.GlobalPage;
import pages.MyCartPage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest {
    @Test
    public void addToCartTest() {
        // click product image
        ProductPage productPage = new ProductPage(DriverManager.getDriver());
        productPage.clickFirstProductImage();
        // swipe to add to cart button and click add to cart
        AddToCartPage addToCartPage = new AddToCartPage(DriverManager.getDriver());
        addToCartPage.swipeToAddToCart();
        addToCartPage.clickAddToCart();
        // go to cart sidebar
        GlobalPage globalPage = new GlobalPage(DriverManager.getDriver());
        globalPage.clickCartSidebar();
        //assert product title in my cart
        MyCartPage myCartPage = new MyCartPage(DriverManager.getDriver());
        Assert.assertEquals(
                myCartPage.getTitleText(),
                "Sauce Labs Backpack",
                "Title backpack tidak ditemukan di My Cart"
        );
    }
}
