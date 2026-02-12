package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductListingPage;

public class ProductListingSteps {

	WebDriver driver = DriverSetup.getDriver();

    ProductListingPage listing = new ProductListingPage(driver);

    @Then("Verify multiple products are displayed")
    public void verify_multiple_products() {

        Assert.assertTrue(listing.areMultipleProductsDisplayed());
    }

    @When("User applies price filter")
    public void apply_price_filter() {

        listing.applyPriceFilter();
    }

    @When("User applies brand filter")
    public void apply_brand_filter() {

        listing.applyBrandFilter();
    }

    @When("User clears all filters")
    public void clear_filters() {

        listing.clearAllFilters();
    }

    @Then("Verify filtered results are displayed")
    public void verify_filtered_results() {

        Assert.assertTrue(listing.verifyResultsDisplayed());
    }
}
