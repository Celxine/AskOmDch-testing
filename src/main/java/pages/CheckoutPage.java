package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;

    private By firstNameField = By.id("billing_first_name");
    private By lastNameField = By.id("billing_last_name");
    private By addressField = By.id("billing_address_1");
    private By cityField = By.id("billing_city");
    private By postcodeField = By.id("billing_postcode");
    private By emailField = By.id("billing_email");
    private By pageHeading = By.cssSelector(".has-text-align-center, .entry-title");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterBillingDetails(String fName, String lName, String address, String city, String zip, String email) {
        driver.findElement(firstNameField).sendKeys(fName);
        driver.findElement(lastNameField).sendKeys(lName);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(cityField).sendKeys(city);
        driver.findElement(postcodeField).sendKeys(zip);
        driver.findElement(emailField).sendKeys(email);
    }

    public String getPageTitle() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading)).getText();
    }
}