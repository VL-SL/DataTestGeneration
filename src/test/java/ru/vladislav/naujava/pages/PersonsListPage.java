package ru.vladislav.naujava.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class PersonsListPage {

    private WebDriver driver;

    @FindBy(xpath = "//span[@sec\\:authentication='name']")
    private WebElement usernameDisplay;

    @FindBy(xpath = "//form[@th\\:action='@{/logout}']//input[@type='submit']")
    private WebElement logoutButton;

    @FindBy(xpath = "//form[@th\\:action='@{/api/reports}']//input[@type='submit']")
    private WebElement createReportButton;

    @FindBy(xpath = "//table//tr[position()>1]")
    private List<WebElement> personRows;

    @FindBy(tagName = "h1")
    private WebElement pageHeader;

    public PersonsListPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public String getUsername() {
        return usernameDisplay.getText();
    }

    public void clickLogout() {
        logoutButton.click();
    }

    public void clickCreateReport() {
        createReportButton.click();
    }

    public int getPersonsCount() {
        return personRows.size();
    }

    public String getPageHeader() {
        return pageHeader.getText();
    }

    public boolean isUserAuthenticated() {
        return usernameDisplay.isDisplayed();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
