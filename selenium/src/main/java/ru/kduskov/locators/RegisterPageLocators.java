package ru.kduskov.locators;

import org.openqa.selenium.By;

public class RegisterPageLocators {
    public final static By FIRST_NAME_INPUT = By.id("customer.firstName");
    public final static By  LAST_NAME_INPUT = By.id("customer.lastName");
    public final static By ADDRESS_INPUT = By.id("customer.address.street");
    public final static By CITY_INPUT = By.id("customer.address.city");
    public final static By STATE_INPUT = By.id("customer.address.state");
    public final static By ZIP_CODE_INPUT = By.id("customer.address.zipCode");
    public final static By PHONE_NUMBER_INPUT = By.id("customer.phoneNumber");
    public final static By SSN_INPUT = By.id("customer.ssn");
    public final static By USERNAME_INPUT = By.id("customer.username");
    public final static By PASSWORD_INPUT = By.id("customer.password");
    public final static By REPEATED_PASSWORD_INPUT = By.id("repeatedPassword");
    public final static By REGISTER_BUTTON = By.xpath("//form[@id='customerForm']//input[@type='submit']");

    public static class Errors {
        public final static By FIRST_NAME_ERROR_LABEL = By.id("customer.firstName.errors");
        public final static By  LAST_NAME_ERROR_LABEL = By.id("customer.lastName.errors");
        public final static By ADDRESS_ERROR_LABEL = By.id("customer.address.street.errors");
        public final static By CITY_ERROR_LABEL = By.id("customer.address.city.errors");
        public final static By STATE_ERROR_LABEL = By.id("customer.address.state.errors");
        public final static By ZIP_CODE_ERROR_LABEL = By.id("customer.address.zipCode.errors");
        public final static By PHONE_NUMBER_ERROR_LABEL = By.id("customer.phoneNumber.errors");
        public final static By SSN_ERROR_LABEL = By.id("customer.ssn.errors");
        public final static By USERNAME_ERROR_LABEL = By.id("customer.username.errors");
        public final static By PASSWORD_ERROR_LABEL = By.id("customer.password.errors");
        public final static By REPEATED_PASSWORD_ERROR_LABEL = By.id("repeatedPassword.errors");
        public final static By REGISTER_BUTTON = By.xpath("//form[@id='customerForm']//input[@type='submit']");

    }
}
