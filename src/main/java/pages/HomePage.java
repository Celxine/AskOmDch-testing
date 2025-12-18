package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;

    private By storeLink = By.xpath("//ul[@id='ast-hf-menu-1']//a[contains(text(),'Store')]");
    private By accountLink = By.xpath("//ul[@id='ast-hf-menu-1']//a[contains(text(),'Account')]");
    private By contactLink = By.xpath("//ul[@id='ast-hf-menu-1']//a[contains(text(),'Contact')]");
    private By menLink = By.linkText("Men");
    private By womenLink = By.linkText("Women");


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public StorePage clickStore() {
        driver.findElement(storeLink).click();
        return new StorePage(driver);
    }

    public AccountPage clickAccount() {
        driver.findElement(accountLink).click();
        return new AccountPage(driver);
    }

    public ContactPage clickContact() {
        driver.findElement(contactLink).click();
        return new ContactPage(driver);
    }

    public StorePage clickMenCategory() {
        driver.findElement(menLink).click();
        return new StorePage(driver);
    }

    public StorePage clickWomenCategory() {
        driver.findElement(womenLink).click();
        return new StorePage(driver);
    }

    public String getTitle() {
        return driver.getTitle();
    }

}