package ru.kduskov.utils;

import com.mifmif.common.regex.Generex;

import java.util.Random;

public class TestDataUtils {
    private static final String NAME_PATTERN = "[A-Z]{1}[a-z]{4,10}";
    private static final String ADDRESS_PATTERN = "[A-Z]{1}[a-z]{4,10}";
    private static final String ZIP_CODE_PATTERN = "\\d{6}";
    private static final String PHONE_NUMBER_PATTERN = "(1\\s?)?(\\(\\d{3}\\)|\\d{3})[\\s.-]\\d{3}[\\s.-]\\d{4}";
    private static final String SSN_PATTERN = "(?!666|000|9\\d{2})\\d{3}-(?!00)\\d{2}-(?!0000)\\d{4}";
    private static final String PASSWORD_PATTERN = "[A-Za-z0-9]{8,14}";

    public static String generateUsername() {
        return new Generex(NAME_PATTERN).getMatchedString(new Random().nextInt(5));
    }
    public static String generateFirstName() {
        return new Generex(NAME_PATTERN).getMatchedString(new Random().nextInt(5));
    }
    public static String generateLastName() {
        return new Generex(NAME_PATTERN).getMatchedString(new Random().nextInt(5));
    }
    public static String generateAddress() {
        return new Generex(ADDRESS_PATTERN).getMatchedString(new Random().nextInt(5));
    }
    public static String generateCity() {
        return new Generex(ADDRESS_PATTERN).getFirstMatch();
    }
    public static String generateState() {
        return new Generex(ADDRESS_PATTERN).getFirstMatch();
    }
    public static String generateZipCode() {
        return new Generex(ZIP_CODE_PATTERN).getFirstMatch();
    }
    public static String generatePhoneNumber() {
        return new Generex(PHONE_NUMBER_PATTERN).getFirstMatch();
    }
    public static String generateSSN() {
        return new Generex(SSN_PATTERN).getFirstMatch();
    }

    public static String generatePassword() {
        return new Generex(PASSWORD_PATTERN).getFirstMatch();
    }


}
