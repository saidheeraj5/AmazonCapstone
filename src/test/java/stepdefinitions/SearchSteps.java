package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchPage;

public class SearchSteps {

    WebDriver driver;
    SearchPage search;

    @When("User enters {string} in search box")
    public void user_enters_text(String text) {

        driver = DriverSetup.getDriver();
        search = new SearchPage(driver);

        search.enterSearchText(text);
    }

    @When("User clicks search button")
    public void user_clicks_search() {

        search.clickSearch();

        try {
            Thread.sleep(5000);
        } catch (Exception e) {}
    }


    @Then("Verify search results page is displayed")
    public void verify_results_page() {

        Assert.assertTrue(search.isResultsPageDisplayed());
    }

    @Then("Verify products are listed")
    public void verify_products_listed() {

        Assert.assertTrue(search.areProductsListed());
    }
}
