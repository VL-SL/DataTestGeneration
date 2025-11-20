package ru.vladislav.naujava.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {

    private WebDriver driver;

    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(name = "email")
    private WebElement emailInput;

    @FindBy(name = "fullName")
    private WebElement fullNameInput;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement registerButton;

    @FindBy(xpath = "//div[@style='color: red;']")
    private WebElement errorMessage;

    @FindBy(linkText = "Войти")
    private WebElement loginLink;

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void enterEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void enterFullName(String fullName) {
        fullNameInput.clear();
        fullNameInput.sendKeys(fullName);
    }

    public void clickRegister() {
        registerButton.click();
    }

    public void register(String username, String password, String email, String fullName) {
        enterUsername(username);
        enterPassword(password);
        enterEmail(email);
        enterFullName(fullName);
        clickRegister();
    }

    public boolean isErrorMessageDisplayed() {
        return errorMessage.isDisplayed();
    }

    public String getErrorMessage() {
        return errorMessage.getText();
    }

    public void goToLogin() {
        loginLink.click();
    }
}