package ru.vladislav.naujava;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.vladislav.naujava.pages.LoginPage;
import ru.vladislav.naujava.pages.PersonsListPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class LoginLogoutTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private LoginPage loginPage;
    private PersonsListPage personsListPage;

    @BeforeAll
    void setupAll() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeEach
    void setup() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @Test
    void testSuccessfulLoginAndLogout() {
        driver.get("http://localhost:8080/login");
        loginPage = new LoginPage(driver);

        assertEquals("Вход в систему", loginPage.getPageTitle());

        loginPage.login("admin", "admin");

        personsListPage = new PersonsListPage(driver);
        assertEquals("Generated Persons List", personsListPage.getPageTitle());
        assertTrue(personsListPage.isUserAuthenticated());
        assertEquals("Generated Persons List", personsListPage.getPageHeader());

        personsListPage.clickLogout();

        loginPage = new LoginPage(driver);
        assertTrue(loginPage.isLogoutMessageDisplayed());
        assertEquals("Вход в систему", loginPage.getPageTitle());
    }

    @Test
    void testFailedLogin() {
        driver.get("http://localhost:8080/login");
        loginPage = new LoginPage(driver);

        loginPage.login("wronguser", "wrongpassword");

        assertTrue(loginPage.isErrorMessageDisplayed());
        assertEquals("Вход в систему", loginPage.getPageTitle());
    }

    @AfterEach
    void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}