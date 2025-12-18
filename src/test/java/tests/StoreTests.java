package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.StorePage;

public class StoreTests extends BaseTests {

    @Test
    public void testAddProductToCart() {
        StorePage storePage = homePage.clickStore();
        storePage.addFirstProductToCart();
        CartPage cartPage = storePage.goToCart();
        Assert.assertTrue(cartPage.isProductInCart());
    }
    @Test
    public void testFilterByMenCategory() {
        StorePage storePage = homePage.clickMenCategory();
        // Verify we are on the Men category page
        Assert.assertTrue(driver.getCurrentUrl().contains("product-category/men"),
                "Did not land on the Men's category page!");
    }
}
