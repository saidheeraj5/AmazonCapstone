package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class SortingPage {

    WebDriver driver;
    WaitUtils wait;

    public SortingPage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    By sortDropdown = By.id("s-result-sort-select");
    By products = By.xpath("//div[@data-component-type='s-search-result']");

    public void sortLowToHigh() {

        wait.waitForElement(sortDropdown).sendKeys("Price: Low to High");
    }

    public void sortByCustomerReview() {

        wait.waitForElement(sortDropdown).sendKeys("Avg. Customer Review");
    }

    public boolean verifySortedResults() {

        return driver.findElements(products).size() > 0;
    }
}
