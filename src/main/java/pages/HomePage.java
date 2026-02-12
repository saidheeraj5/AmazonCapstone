package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class HomePage {

    WebDriver driver;
    WaitUtils wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        wait = new WaitUtils(driver);
    }

    By searchBox = By.id("twotabsearchtextbox");

    By categoryMenu = By.id("nav-hamburger-menu");

    By banners = By.id("desktop-banner");

    By locationPopup = By.id("glow-ingress-block");

    public boolean getUrl() {
        return driver.getCurrentUrl().contains("amazon");
    }

    public boolean isSearchBoxDisplayed() {
        return wait.waitForElement(searchBox).isDisplayed();
    }

    public boolean isCategoryMenuDisplayed() {
        return wait.waitForElement(categoryMenu).isDisplayed();
    }

    public boolean isBannerDisplayed() {
        return driver.findElements(banners).size() > 0;
    }

    public void handleLocationPopup() {

        try {
            wait.waitForElement(locationPopup).click();
        } catch (Exception e) {
            System.out.println("Location popup not displayed");
        }
    }
}
