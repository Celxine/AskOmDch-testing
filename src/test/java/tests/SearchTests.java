package tests;

import base.BaseTests;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.StorePage;

public class SearchTests extends BaseTests {

    @Test
    public void testSearchForSpecificProduct() {
        StorePage storePage = homePage.clickStore();
        String searchTerm = "Blue";


        // test storepage
        storePage.searchForProduct(searchTerm);

        Assert.assertTrue(storePage.getFirstProductTitle().contains(searchTerm),
                "Search result does not match keywords!");
    }
}