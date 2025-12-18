package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class EndToEndTests extends BaseTests {
    @Test
    public void testFullCheckoutFlow() {
        StorePage storePage = homePage.clickStore();
        storePage.addFirstProductToCart();

        CartPage cartPage = storePage.goToCart();
        Assert.assertTrue(cartPage.isProductInCart(), "Product was not added to cart!");

        CheckoutPage checkoutPage = cartPage.proceedToCheckout();
        checkoutPage.enterBillingDetails(
                "Go", "Girlll", "23 Street", "New York", "10001", "Girl@example.com"
        );
        Assert.assertEquals(checkoutPage.getPageTitle(), "Checkout",
                "Page title does not match!");

        Assert.assertTrue(driver.getCurrentUrl().contains("checkout"),
                "URL did not transition to the checkout endpoint!");
    }
}