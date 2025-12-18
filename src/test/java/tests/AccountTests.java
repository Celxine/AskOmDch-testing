package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AccountPage;

public class AccountTests extends BaseTests {

    @Test
    public void testLoginFormVisible() {
        AccountPage accountPage = homePage.clickAccount();
        Assert.assertTrue(accountPage.isLoginFormVisible());
    }
    @Test
    public void testInvalidLoginErrorMessage() {
        AccountPage accountPage = homePage.clickAccount();

        accountPage.login("fakeuser_123", "WrongPass123!");

        String error = accountPage.getErrorMessage();
        Assert.assertTrue(error.contains("Error") || error.contains("Unknown"),
                "The error message was not displayed for an invalid login attempt!");
    }

}
