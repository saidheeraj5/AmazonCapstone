package pages;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import utils.WaitUtils;

public class CartPage {

    WebDriver driver;
    WaitUtils wait;

    // FIRST PRODUCT CONTAINER (not h2/a)
    By firstProduct = By.xpath("(//div[@data-component-type='s-search-result']//h2//span)[1]");

    By addToCartBtn = By.id("add-to-cart-button");
    By cartCount = By.id("nav-cart-count");
    By deleteBtn = By.xpath("//button[contains(@aria-label,'Delete')]");
   



    

    public CartPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    public void openFirstProduct() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));


        WebElement product = wait.until(ExpectedConditions.elementToBeClickable(firstProduct));

        product.click();

        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
    }


    public void addToCart() {

        By addToCartBtn = By.xpath("(//input[@id='add-to-cart-button' and @type = 'submit'])[2]");

        wait.waitForPresence(addToCartBtn);

        WebElement btn = driver.findElement(addToCartBtn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", btn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);
    }



   

    public boolean isProductAdded() {

        WaitUtils.waitForVisibility(driver, cartCount);

        String count = driver.findElement(cartCount).getText();
      

        return  Integer.parseInt(count)>0;
    }


    public void removeFromCart() {

        wait.waitForElement(deleteBtn);

        WebElement delete = driver.findElement(deleteBtn);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", delete);
    }

    public String getCartCount() {
        return wait.waitForElement(cartCount)
                .getText();
        
    }


    public boolean isCartEmpty() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        return wait.until(driver ->
                driver.findElement(cartCount).getText().trim().equals("0"));
    }



}
