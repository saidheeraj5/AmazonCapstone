package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class SearchPage {

    WebDriver driver;
    WaitUtils wait;

    public SearchPage(WebDriver driver) {

        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    By searchBox = By.id("twotabsearchtextbox");
    By searchButton = By.id("nav-search-submit-button");
    By searchResults = By.xpath("//div[@data-component-type='s-search-result']");

    public void enterSearchText(String text) {

        wait.waitForElement(searchBox).clear();
        wait.waitForElement(searchBox).sendKeys(text);
    }

    public void clickSearch() {

        wait.waitForElement(searchButton).click();
    }

    public boolean isResultsPageDisplayed() {

        return driver.getTitle().contains("Amazon");
    }

    public boolean areProductsListed() {

        return driver.findElements(searchResults).size() > 0;
    }
}
