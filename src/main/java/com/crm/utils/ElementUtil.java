package com.crm.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ElementUtil {
    private WebDriver driver;
    private WebDriverWait wait;

    public ElementUtil(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void waitForVisibility(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            throw new RuntimeException("Element not visible: " + e.getMessage());
        }
    }

    public void waitForClickability(WebElement element) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
        } catch (Exception e) {
            throw new RuntimeException("Element not clickable: " + e.getMessage());
        }
    }

    public void doClick(WebElement element) {
        try {
            waitForClickability(element);
            element.click();
        } catch (Exception e) {
            throw new RuntimeException("Failed to click element: " + e.getMessage());
        }
    }

    public void doSendKeys(WebElement element, String value) {
        try {
            waitForVisibility(element);
            element.clear();
            element.sendKeys(value);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send keys to element: " + e.getMessage());
        }
    }

    public String doGetText(WebElement element) {
        try {
            waitForVisibility(element);
            return element.getText();
        } catch (Exception e) {
            throw new RuntimeException("Failed to get text from element: " + e.getMessage());
        }
    }

    public boolean isElementDisplayed(WebElement element) {
        try {
            waitForVisibility(element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
