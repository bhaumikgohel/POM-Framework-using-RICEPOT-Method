package com.crm.tests;

import com.crm.pages.HomePage;
import com.crm.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTest extends BaseTest {
    protected LoginPage loginPage;
    protected HomePage homePage;

    @BeforeMethod(alwaysRun = true)
    public void preparePages() {
        loginPage = new LoginPage(getDriver());
    }

    @Test(priority = 1)
    public void testValidLogin() {
        try {
            homePage = loginPage.doLogin(
                config.getProperty("username"), 
                config.getProperty("password")
            );
            
            Assert.assertTrue(homePage.isHomePageLoaded(), "Home page was not loaded after valid login.");
        } catch (Exception e) {
            Assert.fail("Valid login test failed: " + e.getMessage());
        }
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        try {
            loginPage.enterEmail("invalid_email@test.com");
            loginPage.enterPassword("WrongPassword");
            loginPage.clickLogin();
            
            Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid credentials.");
            String actualError = loginPage.getErrorMessageText();
            Assert.assertTrue(actualError.contains("Invalid login") || actualError.contains("Something went wrong"), "Error message text is unexpected.");
        } catch (Exception e) {
            Assert.fail("Invalid login test failed: " + e.getMessage());
        }
    }
}
