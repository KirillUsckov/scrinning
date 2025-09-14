package ru.kduskov.pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.kduskov.locators.RegisterPageLocators;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    public void waitForPageOpened() {
        new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions.visibilityOfAllElementsLocatedBy((RegisterPageLocators.FIRST_NAME_INPUT)));
    }

    public void enterFirstName(String firstName) {
        driver.findElement(RegisterPageLocators.FIRST_NAME_INPUT).sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        driver.findElement(RegisterPageLocators.LAST_NAME_INPUT).sendKeys(lastName);
    }

    public void enterAddress(String address) {
        driver.findElement(RegisterPageLocators.ADDRESS_INPUT).sendKeys(address);
    }

    public void enterCity(String city) {
        driver.findElement(RegisterPageLocators.CITY_INPUT).sendKeys(city);
    }

    public void enterState(String state) {
        driver.findElement(RegisterPageLocators.STATE_INPUT).sendKeys(state);
    }

    public void enterZipCode(String zipCode) {
        driver.findElement(RegisterPageLocators.ZIP_CODE_INPUT).sendKeys(zipCode);
    }

    public void enterPhoneNumber(String phoneNumber) {
        driver.findElement(RegisterPageLocators.PHONE_NUMBER_INPUT).sendKeys(phoneNumber);
    }

    public void enterSSN(String ssn) {
        driver.findElement(RegisterPageLocators.SSN_INPUT).sendKeys(ssn);
    }

    public void enterUsername(String username) {
        driver.findElement(RegisterPageLocators.USERNAME_INPUT).sendKeys(username);
    }
    public void enterPassword(String password) {
        driver.findElement(RegisterPageLocators.PASSWORD_INPUT).sendKeys(password);
    }
    public void enterConfirmPassword(String password) {
        driver.findElement(RegisterPageLocators.REPEATED_PASSWORD_INPUT).sendKeys(password);
    }
    public void clickRegisterButton() {
        driver.findElement(RegisterPageLocators.REGISTER_BUTTON).click();
    }

    public String getFirstNameError() {
        return driver.findElement(RegisterPageLocators.Errors.FIRST_NAME_ERROR_LABEL).getText();
    }
    public String getLastNameError() {
        return driver.findElement(RegisterPageLocators.Errors.LAST_NAME_ERROR_LABEL).getText();
    }
    public String getAddressError() {
        return driver.findElement(RegisterPageLocators.Errors.ADDRESS_ERROR_LABEL).getText();
    }
    public String getCityError() {
        return driver.findElement(RegisterPageLocators.Errors.CITY_ERROR_LABEL).getText();
    }
    public String getStateError() {
        return driver.findElement(RegisterPageLocators.Errors.STATE_ERROR_LABEL).getText();
    }
    public String getPhoneNumberError() {
        return driver.findElement(RegisterPageLocators.Errors.PHONE_NUMBER_ERROR_LABEL).getText();
    }
    public String getZipCodeError() {
        return driver.findElement(RegisterPageLocators.Errors.ZIP_CODE_ERROR_LABEL).getText();
    }
    public String getSSNError() {
        return driver.findElement(RegisterPageLocators.Errors.SSN_ERROR_LABEL).getText();
    }
    public String getUsernameError() {
        return driver.findElement(RegisterPageLocators.Errors.USERNAME_ERROR_LABEL).getText();
    }
    public String getPasswordError() {
        return driver.findElement(RegisterPageLocators.Errors.PASSWORD_ERROR_LABEL).getText();
    }
    public String getConfirmPasswordError() {
        return driver.findElement(RegisterPageLocators.Errors.REPEATED_PASSWORD_ERROR_LABEL).getText();
    }
}
