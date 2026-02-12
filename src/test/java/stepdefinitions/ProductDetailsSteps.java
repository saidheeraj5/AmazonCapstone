package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductDetailsPage;

public class ProductDetailsSteps {

    WebDriver driver = DriverSetup.getDriver();
    ProductDetailsPage page = new ProductDetailsPage(driver);

    @When("User clicks first product")
    public void open_first_product() {

        page.openFirstProduct();
    }

    @Then("Verify product details page is opened")
    public void verify_page() {

        Assert.assertTrue(page.isProductPageOpened());
    }

    @Then("Verify product title is displayed")
    public void verify_title() {

        Assert.assertTrue(page.isTitleDisplayed());
    }

    @Then("Verify product price is displayed")
    public void verify_price() {

        Assert.assertTrue(page.isPriceDisplayed());
    }

    @Then("Verify product images are displayed")
    public void verify_images() {

        Assert.assertTrue(page.isImageDisplayed());
    }

    @Then("Verify product description is displayed")
    public void verify_desc() {

        Assert.assertTrue(page.isDescriptionDisplayed());
    }
}
