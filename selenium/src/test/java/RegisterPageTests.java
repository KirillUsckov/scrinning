import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import ru.kduskov.pageObject.RegisterPage;
import ru.kduskov.pageObject.WelcomePage;
import ru.kduskov.utils.TestDataUtils;

import static ru.kduskov.config.ConfigClass.BASE_URL;

public class RegisterPageTests {
    private WebDriver driver;
    private RegisterPage registerPage;
    private WelcomePage welcomePage;

    public RegisterPageTests() {
        System.setProperty("webdriver.edge.driver", "drivers/msedgedriver.exe");

        Proxy proxy = new Proxy();
        proxy.setHttpProxy("127.0.0.1:10801");
        proxy.setSslProxy("127.0.0.1:10801");

        // Настройки Edge
        EdgeOptions options = new EdgeOptions();
        options.setCapability("proxy", proxy);

        // Дополнительные аргументы для Edge
        options.addArguments("--ignore-certificate-errors");
        options.addArguments("--disable-web-security");
        options.addArguments("--inprivate"); // режим инкогнито
        options.addArguments("--disable-extensions");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        this.driver = new EdgeDriver(options);
        registerPage = new RegisterPage(driver);
        welcomePage = new WelcomePage(driver);
    }

    @Test
    public void successfulRegistrationTest() {
        driver.get(BASE_URL);

        registerPage.waitForPageOpened();

        registerPage.enterFirstName(TestDataUtils.generateFirstName());
        registerPage.enterLastName(TestDataUtils.generateLastName());
        registerPage.enterAddress(TestDataUtils.generateAddress());
        registerPage.enterCity(TestDataUtils.generateCity());
        registerPage.enterState(TestDataUtils.generateCity());
        registerPage.enterZipCode(TestDataUtils.generateZipCode());
        registerPage.enterPhoneNumber(TestDataUtils.generatePhoneNumber());
        registerPage.enterSSN(TestDataUtils.generateSSN());
        String username = TestDataUtils.generateUsername();
        registerPage.enterUsername(username);
        String password= TestDataUtils.generatePassword();
        registerPage.enterPassword(password);
        registerPage.enterConfirmPassword(password);

        registerPage.clickRegisterButton();

        welcomePage.waitForPageOpened();
        String welcomeMessage = welcomePage.getMessageLabelText();
        Assertions.assertThat(welcomeMessage).isEqualTo("Welcome " + username);
    }

    @Test
    public void unsuccessfulRegistrationTestWithNoData() {
        driver.get(BASE_URL);

        registerPage.waitForPageOpened();

        registerPage.clickRegisterButton();

        String fnError = "First name is required.";
        String lnError = "Last name is required.";
        String adrrError = "Address is required.";
        String cityError = "City is required.";
        String stateError = "State is required.";
        String zipCodeError = "Zip Code is required.";
        String ssnerror = "Social Security Number is required.";
        String usernameError = "Username is required.";
        String passwordError = "Password is required.";
        String confirmPassError = "Password confirmation is required.";

        Assertions.assertThat(registerPage.getFirstNameError()).isEqualTo(fnError);
        Assertions.assertThat(registerPage.getLastNameError()).isEqualTo(lnError);
        Assertions.assertThat(registerPage.getAddressError()).isEqualTo(adrrError);
        Assertions.assertThat(registerPage.getCityError()).isEqualTo(cityError);
        Assertions.assertThat(registerPage.getStateError()).isEqualTo(stateError);
        Assertions.assertThat(registerPage.getZipCodeError()).isEqualTo(zipCodeError);
        Assertions.assertThat(registerPage.getSSNError()).isEqualTo(ssnerror);
        Assertions.assertThat(registerPage.getUsernameError()).isEqualTo(usernameError);
        Assertions.assertThat(registerPage.getPasswordError()).isEqualTo(passwordError);
        Assertions.assertThat(registerPage.getConfirmPasswordError()).isEqualTo(confirmPassError);
    }

    /**
     * 1. Проверить ошибки при введение не всех параметров
     * 2. Нужно проверить формат ввода данных - по требованиям
     */

    @AfterEach
    public void quit() {
        driver.manage().deleteAllCookies();
        driver.quit();
    }
}
