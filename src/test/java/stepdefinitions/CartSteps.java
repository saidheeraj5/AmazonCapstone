package stepdefinitions;

import org.testng.Assert;

import base.DriverSetup;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CartSteps {

    CartPage cart = new CartPage(DriverSetup.getDriver());

    @When("User opens first product")
    public void open_product() {
        cart.openFirstProduct();
    }

    @When("User adds product to cart")
    public void add_cart() {
        cart.addToCart();
    }

    @Then("Verify product added to cart")
    public void verify_added() {
        Assert.assertTrue(cart.isProductAdded());
    }

    @When("User removes product from cart")
    public void remove_product() {
    	cart.removeFromCart();


    }

    @Then("Verify cart is empty")
    public void verify_cart_is_empty() {
        Assert.assertTrue(cart.isCartEmpty());
}
}