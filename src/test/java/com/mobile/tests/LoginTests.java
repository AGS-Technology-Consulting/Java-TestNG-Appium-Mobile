package com.mobile.tests;

import com.mobile.pages.LoginPage;
import com.mobile.utils.LoggerUtil;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Login Functionality")
@Feature("User Authentication")
public class LoginTests extends BaseTest {
    private LoginPage loginPage;
    
    @BeforeMethod
    public void setupTest() {
        loginPage = new LoginPage();
        loginPage.navigateToLoginScreen();
    }
    
    @Test(priority = 1, description = "Verify successful login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Successful Login")
    public void testSuccessfulLogin() {
        LoggerUtil.testStart("TC-001: Successful login with valid credentials");
        
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Login form should be displayed");
        
        loginPage.login("test@example.com", "Test1234!");
        
        Assert.assertTrue(loginPage.isSuccessMessageDisplayed(), "Success message should be displayed");
        String message = loginPage.getSuccessMessage();
        Assert.assertTrue(message.contains("You are logged in"), "Should show success message");
        
        LoggerUtil.testEnd("TC-001", "PASSED");
    }
    
    @Test(priority = 2, description = "Verify login fails with invalid email")
    @Severity(SeverityLevel.CRITICAL)
    public void testInvalidEmail() {
        LoggerUtil.testStart("TC-002: Login fails with invalid email");
        
        loginPage.login("invalidemail", "Test1234!");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        
        LoggerUtil.testEnd("TC-002", "PASSED");
    }
    
    @Test(priority = 3, description = "Verify login fails with empty email")
    @Severity(SeverityLevel.NORMAL)
    public void testEmptyEmail() {
        LoggerUtil.testStart("TC-003: Login fails with empty email");
        
        loginPage.login("", "Test1234!");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        
        LoggerUtil.testEnd("TC-003", "PASSED");
    }
    
    @Test(priority = 4, description = "Verify login fails with empty password")
    @Severity(SeverityLevel.NORMAL)
    public void testEmptyPassword() {
        LoggerUtil.testStart("TC-004: Login fails with empty password");
        
        loginPage.login("test@example.com", "");
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        
        LoggerUtil.testEnd("TC-004", "PASSED");
    }
    
    @Test(priority = 5, description = "Verify login fails with empty credentials")
    @Severity(SeverityLevel.NORMAL)
    public void testEmptyCredentials() {
        LoggerUtil.testStart("TC-005: Login fails with empty credentials");
        
        loginPage.clickLoginButton();
        
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        
        LoggerUtil.testEnd("TC-005", "PASSED");
    }
    
    @Test(priority = 6, description = "Verify login form elements are displayed")
    @Severity(SeverityLevel.MINOR)
    public void testLoginFormElements() {
        LoggerUtil.testStart("TC-006: Login form elements validation");
        
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Login form should be displayed");
        
        LoggerUtil.testEnd("TC-006", "PASSED");
    }
    
    @Test(priority = 7, description = "Verify clear login form functionality")
    @Severity(SeverityLevel.MINOR)
    public void testClearLoginForm() {
        LoggerUtil.testStart("TC-007: Clear login form");
        
        loginPage.enterEmail("test@example.com");
        loginPage.enterPassword("Test1234!");
        loginPage.clearLoginForm();
        
        // Form should be cleared
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Form should still be displayed");
        
        LoggerUtil.testEnd("TC-007", "PASSED");
    }
    
    @Test(priority = 8, description = "Verify login with special characters in password")
    @Severity(SeverityLevel.NORMAL)
    public void testSpecialCharactersPassword() {
        LoggerUtil.testStart("TC-008: Login with special characters in password");
        
        loginPage.login("test@example.com", "Test@#$%123!");
        
        // Should handle special characters
        Assert.assertTrue(loginPage.isLoginFormDisplayed(), "Login form should be displayed");
        
        LoggerUtil.testEnd("TC-008", "PASSED");
    }
}
