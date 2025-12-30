package com.mobile.pages;

import com.mobile.config.DriverManager;
import com.mobile.utils.LoggerUtil;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Base Page for Mobile
 * Common methods for all mobile page objects
 */
public class BasePage {
    protected AppiumDriver driver;
    protected WebDriverWait wait;
    protected int timeout = 30;
    
    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
    }
    
    // Wait methods
    protected WebElement waitForElement(By locator) {
        LoggerUtil.debug("Waiting for element: " + locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    
    protected WebElement waitForElementClickable(By locator) {
        LoggerUtil.debug("Waiting for element to be clickable: " + locator);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }
    
    // Click methods
    public void click(By locator) {
        WebElement element = waitForElementClickable(locator);
        LoggerUtil.info("Clicking on: " + locator);
        element.click();
    }
    
    // Type methods
    public void type(By locator, String text) {
        WebElement element = waitForElement(locator);
        element.clear();
        LoggerUtil.info("Typing '" + text + "' into: " + locator);
        element.sendKeys(text);
    }
    
    // Get text
    public String getText(By locator) {
        WebElement element = waitForElement(locator);
        LoggerUtil.debug("Getting text from: " + locator);
        return element.getText();
    }
    
    // Visibility checks
    public boolean isVisible(By locator) {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    
    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
    
    // Screenshot
    public String takeScreenshot(String testName) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        String fileName = testName + "_" + timestamp + ".png";
        String filePath = "screenshots/" + fileName;
        
        try {
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(screenshotFile, new File(filePath));
            LoggerUtil.info("Screenshot saved: " + filePath);
            return filePath;
        } catch (IOException e) {
            LoggerUtil.error("Failed to take screenshot: " + e.getMessage());
            return null;
        }
    }
    
    // Wait
    protected void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Scroll methods
    public void scrollDown() {
        LoggerUtil.info("Scrolling down");
        driver.executeScript("mobile: scrollGesture", 
            new java.util.HashMap<String, Object>() {{
                put("left", 100);
                put("top", 100);
                put("width", 200);
                put("height", 200);
                put("direction", "down");
                put("percent", 3.0);
            }});
    }
    
    public void scrollToElement(By locator) {
        LoggerUtil.info("Scrolling to element: " + locator);
        WebElement element = driver.findElement(locator);
        driver.executeScript("mobile: scrollGesture", 
            new java.util.HashMap<String, Object>() {{
                put("elementId", ((RemoteWebElement) element).getId());
                put("direction", "down");
                put("percent", 3.0);
            }});
    }
    
    // Clear field
    public void clearField(By locator) {
        WebElement element = waitForElement(locator);
        LoggerUtil.debug("Clearing field: " + locator);
        element.clear();
    }
    
    // Element state
    public boolean isEnabled(By locator) {
        WebElement element = waitForElement(locator);
        return element.isEnabled();
    }
    
    // Attribute
    public String getAttribute(By locator, String attribute) {
        WebElement element = waitForElement(locator);
        return element.getAttribute(attribute);
    }
}