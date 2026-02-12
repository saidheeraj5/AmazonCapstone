package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pages.HomePage;

public class HomeSteps {

    WebDriver driver;
    HomePage home;

    @Given("User launches browser")
    public void user_launches_browser() {

        driver = DriverSetup.getDriver();
        WebDriver driver = DriverSetup.getDriver();


        home = new HomePage(driver);
    }

    @Then("Verify home page title is displayed")
    public void verify_home_page_title() {

        Assert.assertTrue(home.getUrl());
    }

    @Then("Handle location popup if displayed")
    public void handle_location_popup() {

        home.handleLocationPopup();
    }

    @Then("Verify search box is displayed")
    public void verify_search_box() {

        Assert.assertTrue(home.isSearchBoxDisplayed());
    }

    @Then("Verify category navigation menu is displayed")
    public void verify_category_menu() {

        Assert.assertTrue(home.isCategoryMenuDisplayed());
    }

    @Then("Verify banners and deals section is displayed")
    public void verify_banners() {

        Assert.assertTrue(home.isBannerDisplayed());
    }

    @Then("Close browser")
    public void close_browser() {

        DriverSetup.quitDriver();
    }
}
