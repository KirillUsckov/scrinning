package ru.kduskov.locators;

import org.openqa.selenium.By;

public class WelcomePageLocators {
    public final static By WELCOME_LABEL = By.xpath("//div[@id='rightPanel']//h1[contains(text(),'Welcome')]");
    public final static By MESSAGE_LABEL = By.xpath("//div[@id='rightPanel']//p");

}
