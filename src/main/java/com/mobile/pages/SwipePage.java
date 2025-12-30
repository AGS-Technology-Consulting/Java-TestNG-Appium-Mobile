package com.mobile.pages;

import com.mobile.utils.LoggerUtil;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class SwipePage extends BasePage {
    
    // Locators
    private By swipeTab = AppiumBy.accessibilityId("Swipe");
    private By card = AppiumBy.androidUIAutomator(
        "new UiSelector().className(\"android.view.ViewGroup\").instance(9)"
    );
    private By cardTitle = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"FULLY OPEN SOURCE\")"
    );
    
    public void navigateToSwipeScreen() {
        LoggerUtil.step("Navigating to Swipe screen");
        click(swipeTab);
        waitFor(1);
    }
    
    public void swipeLeft() {
        LoggerUtil.step("Swiping left");
        driver.executeScript("mobile: swipeGesture", 
            new java.util.HashMap<String, Object>() {{
                put("left", 100);
                put("top", 500);
                put("width", 600);
                put("height", 400);
                put("direction", "left");
                put("percent", 0.75);
            }});
        waitFor(1);
    }
    
    public void swipeRight() {
        LoggerUtil.step("Swiping right");
        driver.executeScript("mobile: swipeGesture", 
            new java.util.HashMap<String, Object>() {{
                put("left", 100);
                put("top", 500);
                put("width", 600);
                put("height", 400);
                put("direction", "right");
                put("percent", 0.75);
            }});
        waitFor(1);
    }
    
    public boolean isCardVisible() {
        return isVisible(cardTitle);
    }
    
    public String getCardText() {
        if (isVisible(cardTitle)) {
            return getText(cardTitle);
        }
        return "";
    }
}
