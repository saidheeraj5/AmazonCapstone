package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class ProductDetailsPage {

    WebDriver driver;
    By price = By.xpath("//div[@id='corePriceDisplay_desktop_feature_div']//span[@class='a-price-whole']");

    public ProductDetailsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openFirstProduct() {

        String source = driver.getPageSource();

        int start = source.indexOf("/dp/");
        String link = source.substring(start, start + 15);

        driver.get("https://www.amazon.in" + link);

        try { Thread.sleep(4000); } catch(Exception e){}
    }

    public boolean isProductPageOpened() {

        return driver.getCurrentUrl().contains("dp");
    }

    public boolean isTitleDisplayed() {

        return driver.getTitle().length() > 0;
    }

    public boolean isPriceDisplayed() {
    	return driver.findElement(price).isDisplayed();

      //  return driver.getPageSource().contains("₹");
    }

    public boolean isImageDisplayed() {

        return driver.getPageSource().contains("image");
    }

    public boolean isDescriptionDisplayed() {

        return driver.getPageSource().toLowerCase().contains("about");
    }
}
