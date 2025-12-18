package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomeTests extends BaseTests {

    @Test
    public void testHomePageTitle() {
        Assert.assertTrue(homePage.getTitle().contains("AskOmDch"));
    }
}
