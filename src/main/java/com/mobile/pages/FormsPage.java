package com.mobile.pages;

import com.mobile.utils.LoggerUtil;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class FormsPage extends BasePage {
    
    // Locators
    private By formsTab = AppiumBy.accessibilityId("Forms");
    private By textInput = AppiumBy.accessibilityId("text-input");
    private By textInputResult = AppiumBy.accessibilityId("input-text-result");
    private By switchButton = AppiumBy.accessibilityId("switch");
    private By switchText = AppiumBy.accessibilityId("switch-text");
    private By dropdownButton = AppiumBy.accessibilityId("Dropdown");
    private By activeButton = AppiumBy.accessibilityId("button-Active");
    private By inactiveButton = AppiumBy.accessibilityId("button-Inactive");
    
    public void navigateToFormsScreen() {
        LoggerUtil.step("Navigating to Forms screen");
        click(formsTab);
        waitFor(1);
    }
    
    public void enterTextInput(String text) {
        LoggerUtil.step("Entering text: " + text);
        type(textInput, text);
    }
    
    public String getTextInputResult() {
        return getText(textInputResult);
    }
    
    public void toggleSwitch() {
        LoggerUtil.step("Toggling switch");
        click(switchButton);
    }
    
    public String getSwitchText() {
        return getText(switchText);
    }
    
    public void clickActiveButton() {
        LoggerUtil.step("Clicking Active button");
        click(activeButton);
    }
    
    public void clickInactiveButton() {
        LoggerUtil.step("Clicking Inactive button");
        click(inactiveButton);
    }
    
    public boolean isActiveButtonEnabled() {
        return isEnabled(activeButton);
    }
    
    public boolean isFormsScreenDisplayed() {
        return isVisible(textInput);
    }
}
