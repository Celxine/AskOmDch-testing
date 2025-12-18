package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class StorePage {
    private WebDriver driver;

    private By searchField = By.id("woocommerce-product-search-field-0");
    private By searchButton = By.cssSelector("button[value='Search']");
    private By productTitle = By.cssSelector(".woocommerce-loop-product__title");
    private By addToCartBtn = By.cssSelector("a.add_to_cart_button");
    private By viewCartLink = By.cssSelector("a.added_to_cart.wc-forward");

    public StorePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchForProduct(String text) {
        driver.findElement(searchField).sendKeys(text);
        driver.findElement(searchButton).click();
    }

    public String getFirstProductTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText();
    }

    public void addFirstProductToCart() {
        driver.findElement(addToCartBtn).click();
    }

    public CartPage goToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(viewCartLink)).click();
        return new CartPage(driver);
    }
}