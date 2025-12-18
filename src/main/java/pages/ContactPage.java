package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ContactPage {
    private WebDriver driver;
    private By contactFormContainer = By.cssSelector(".wpforms-container");

    public ContactPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isContactFormVisible() {
        System.out.println("DEBUG: Selenium is on: " + driver.getCurrentUrl());

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement form = wait.until(ExpectedConditions.presenceOfElementLocated(contactFormContainer));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", form);

            return form.isDisplayed();
        } catch (Exception e) {
            System.out.println("DEBUG: Still can't find form. Error: " + e.getMessage());
            return false;
        }
    }
}