package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.StorePage;

public class FunctionalTests extends BaseTests {

    @Test
    public void testEmptyCartMessage() {
        StorePage storePage = homePage.clickStore();
        storePage.addFirstProductToCart();
        CartPage cartPage = storePage.goToCart();

        cartPage.removeItem();

        String message = cartPage.getEmptyCartMessage();
        Assert.assertTrue(message.contains("Your cart is currently empty"),
                "Empty cart message did not appear!");
    }

    @Test
    public void testFilterByWomenCategory() {
        homePage.clickWomenCategory();
        Assert.assertTrue(driver.getCurrentUrl().contains("women"),
                "URL does not contain 'women' after filtering!");
    }
}