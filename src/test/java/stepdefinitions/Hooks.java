package stepdefinitions;

import org.openqa.selenium.WebDriver;

import base.DriverSetup;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import utils.ScreenshotUtil;

public class Hooks {

    WebDriver driver;

    @After
    public void tearDown(Scenario scenario) {

        driver = DriverSetup.getDriver();

        if (scenario.isFailed()) {

            ScreenshotUtil.takeScreenshot(driver, scenario.getName());
        }

        DriverSetup.quitDriver();
    }
}
