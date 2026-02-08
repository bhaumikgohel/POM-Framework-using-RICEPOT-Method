package com.crm.pages;

import com.crm.utils.ElementUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;
    private ElementUtil elementUtil;

    @FindBy(xpath = "//input[@name='email']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@name='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//div[contains(@class,'submit')]")
    private WebElement loginButton;

    @FindBy(xpath = "//div[contains(@class,'error')]")
    private WebElement errorMessage;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.elementUtil = new ElementUtil(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        elementUtil.doSendKeys(emailInput, email);
    }

    public void enterPassword(String password) {
        elementUtil.doSendKeys(passwordInput, password);
    }

    public void clickLogin() {
        elementUtil.doClick(loginButton);
    }

    public boolean isErrorMessageDisplayed() {
        return elementUtil.isElementDisplayed(errorMessage);
    }

    public String getErrorMessageText() {
        return elementUtil.doGetText(errorMessage);
    }

    public HomePage doLogin(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLogin();
        return new HomePage(driver);
    }
}
