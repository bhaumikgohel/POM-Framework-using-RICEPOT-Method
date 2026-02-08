package com.crm.pages;

import com.crm.utils.ElementUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private WebDriver driver;
    private ElementUtil elementUtil;

    @FindBy(xpath = "//div[@id='main-nav']")
    private WebElement sideNav;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.elementUtil = new ElementUtil(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isHomePageLoaded() {
        return elementUtil.isElementDisplayed(sideNav);
    }
}
