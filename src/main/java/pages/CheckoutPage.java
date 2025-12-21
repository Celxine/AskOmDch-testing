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


    private void typeText(By field, String text) {
        driver.findElement(field).clear();
        driver.findElement(field).sendKeys(text);
    }

    public void enterBillingDetails(String fName, String lName, String address, String city, String zip, String email) {
        typeText(firstNameField, fName);
        typeText(lastNameField, lName);
        typeText(addressField, address);
        typeText(cityField, city);
        typeText(postcodeField, zip);
        typeText(emailField, email);
    }

    public String getPageTitle() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeading)).getText();
    }
}