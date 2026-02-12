package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SortingPage;

public class SortingSteps {

	WebDriver driver = DriverSetup.getDriver();

    SortingPage sorting = new SortingPage(driver);

    @When("User sorts products by Price Low to High")
    public void sort_low_high() {

        sorting.sortLowToHigh();
    }

    @When("User sorts products by Customer Review")
    public void sort_customer_review() {

        sorting.sortByCustomerReview();
    }

    @Then("Verify sorted results are displayed")
    public void verify_sorted_results() {

        Assert.assertTrue(sorting.verifySortedResults());
    }
}
