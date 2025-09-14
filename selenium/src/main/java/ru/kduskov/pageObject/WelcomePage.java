package ru.kduskov.pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.kduskov.locators.RegisterPageLocators;
import ru.kduskov.locators.WelcomePageLocators;

import java.time.Duration;

public class WelcomePage {
    private WebDriver driver;

    public WelcomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForPageOpened() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfAllElementsLocatedBy((WelcomePageLocators.MESSAGE_LABEL)));
    }
    public String getWelcomeLabelText() {
        return driver.findElement(WelcomePageLocators.WELCOME_LABEL).getText();
    }

    public String getMessageLabelText() {
        return driver.findElement(WelcomePageLocators.MESSAGE_LABEL).getText();
    }
}
