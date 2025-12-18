package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;

    private By cartItem = By.cssSelector(".cart_item");
    private By removeButton = By.cssSelector("a.remove");
    private By emptyCartMessage = By.cssSelector(".cart-empty.woocommerce-info");
    private By checkoutButton = By.cssSelector(".checkout-button");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public CheckoutPage proceedToCheckout() {
        driver.findElement(checkoutButton).click();
        return new CheckoutPage(driver);
    }
    public boolean isProductInCart() {
        return driver.findElements(cartItem).size() > 0;
    }

    public void removeItem() {
        driver.findElement(removeButton).click();
    }

    public String getEmptyCartMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).getText();
    }
}