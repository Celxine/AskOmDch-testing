package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ContactPage;

public class ContactTests extends BaseTests {

    @Test
    public void testContactFormVisible() {
        ContactPage contactPage = homePage.clickContact();
        Assert.assertTrue(contactPage.isContactFormVisible());
    }
}
