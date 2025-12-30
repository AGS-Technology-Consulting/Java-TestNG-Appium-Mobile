package com.mobile.tests;

import com.mobile.pages.FormsPage;
import com.mobile.utils.LoggerUtil;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("Forms Functionality")
@Feature("Form Interactions")
public class FormsTests extends BaseTest {
    private FormsPage formsPage;
    
    @BeforeMethod
    public void setupTest() {
        formsPage = new FormsPage();
        formsPage.navigateToFormsScreen();
    }
    
    @Test(priority = 1, description = "Verify text input functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testTextInput() {
        LoggerUtil.testStart("TC-009: Text input functionality");
        
        Assert.assertTrue(formsPage.isFormsScreenDisplayed(), "Forms screen should be displayed");
        
        String inputText = "Hello Appium!";
        formsPage.enterTextInput(inputText);
        
        String result = formsPage.getTextInputResult();
        Assert.assertEquals(result, inputText, "Input text should match result");
        
        LoggerUtil.testEnd("TC-009", "PASSED");
    }
    
    @Test(priority = 2, description = "Verify switch toggle functionality")
    @Severity(SeverityLevel.NORMAL)
    public void testSwitchToggle() {
        LoggerUtil.testStart("TC-010: Switch toggle functionality");
        
        String initialText = formsPage.getSwitchText();
        LoggerUtil.info("Initial switch text: " + initialText);
        
        formsPage.toggleSwitch();
        
        String afterToggleText = formsPage.getSwitchText();
        LoggerUtil.info("After toggle text: " + afterToggleText);
        
        Assert.assertNotEquals(afterToggleText, initialText, "Switch text should change after toggle");
        
        LoggerUtil.testEnd("TC-010", "PASSED");
    }
}
