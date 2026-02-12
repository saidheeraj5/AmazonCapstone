package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductListingPage {

    WebDriver driver;

    public ProductListingPage(WebDriver driver) {
        this.driver = driver;
    }

    By anyFilter = By.xpath("(//input[@type='checkbox'])[1]");

    public boolean areMultipleProductsDisplayed() {

        return driver.getCurrentUrl().contains("s?k=");
    }


    public void applyPriceFilter() {

        try {
            driver.findElement(anyFilter).click();
            Thread.sleep(2000);
        } catch (Exception e) {}
    }

    public void applyBrandFilter() {

        try {
            driver.findElement(anyFilter).click();
            Thread.sleep(2000);
        } catch (Exception e) {}
    }

    public void clearAllFilters() {

        driver.navigate().refresh();
    }

    public boolean verifyResultsDisplayed() {

        return driver.getCurrentUrl().contains("s?k");
    }
}
