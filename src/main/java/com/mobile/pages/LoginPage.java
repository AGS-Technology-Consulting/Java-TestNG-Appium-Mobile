package com.mobile.pages;

import com.mobile.utils.LoggerUtil;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/**
 * Login Page for WebdriverIO Demo App
 */
public class LoginPage extends BasePage {
    
    // Locators
    private By loginTab = AppiumBy.accessibilityId("Login");
    private By emailInput = AppiumBy.accessibilityId("input-email");
    private By passwordInput = AppiumBy.accessibilityId("input-password");
    private By loginButton = AppiumBy.accessibilityId("button-LOGIN");
    private By signUpTab = AppiumBy.accessibilityId("button-sign-up-container");
    private By successMessage = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"You are logged in!\")"
    );
    private By errorMessage = AppiumBy.androidUIAutomator(
        "new UiSelector().textContains(\"Please enter a valid\")"
    );
    
    public void navigateToLoginScreen() {
        LoggerUtil.step("Navigating to Login screen");
        click(loginTab);
        waitFor(1);
    }
    
    public void enterEmail(String email) {
        LoggerUtil.step("Entering email: " + email);
        type(emailInput, email);
    }
    
    public void enterPassword(String password) {
        LoggerUtil.step("Entering password");
        type(passwordInput, password);
    }
    
    public void clickLoginButton() {
        LoggerUtil.step("Clicking login button");
        click(loginButton);
        waitFor(2);
    }
    
    public void login(String email, String password) {
        LoggerUtil.step("Performing login with email: " + email);
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }
    
    public boolean isSuccessMessageDisplayed() {
        LoggerUtil.step("Checking for success message");
        return isVisible(successMessage);
    }
    
    public boolean isErrorMessageDisplayed() {
        LoggerUtil.step("Checking for error message");
        return isVisible(errorMessage);
    }
    
    public String getSuccessMessage() {
        if (isVisible(successMessage)) {
            return getText(successMessage);
        }
        return "";
    }
    
    public String getErrorMessage() {
        if (isVisible(errorMessage)) {
            return getText(errorMessage);
        }
        return "";
    }
    
    public void clearLoginForm() {
        LoggerUtil.step("Clearing login form");
        clearField(emailInput);
        clearField(passwordInput);
    }
    
    public boolean isLoginFormDisplayed() {
        return isVisible(emailInput) && isVisible(passwordInput) && isVisible(loginButton);
    }
}
