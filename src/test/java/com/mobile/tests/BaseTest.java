package com.mobile.tests;

import com.mobile.config.ConfigManager;
import com.mobile.config.DriverManager;
import com.mobile.pages.BasePage;
import com.mobile.utils.LoggerUtil;
import io.appium.java_client.AppiumDriver;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.FileInputStream;
import java.io.IOException;

public class BaseTest {
    protected AppiumDriver driver;
    protected ConfigManager config;
    
    @BeforeSuite
    public void beforeSuite() {
        config = ConfigManager.getInstance();
        LoggerUtil.info("═══════════════════════════════════════════════════════════");
        LoggerUtil.info("📱 Starting Mobile Test Suite: TestNG + Appium Framework");
        LoggerUtil.info("═══════════════════════════════════════════════════════════");
        LoggerUtil.info("📅 Platform: " + config.getPlatform().toUpperCase());
        LoggerUtil.info("🔗 Appium Server: " + config.getAppiumUrl());
        if (config.getPlatform().equals("android")) {
            LoggerUtil.info("📱 Device: " + config.getAndroidDeviceName());
            LoggerUtil.info("🤖 Platform Version: " + config.getAndroidPlatformVersion());
            LoggerUtil.info("📦 App: " + config.getAndroidAppPath());
        } else {
            LoggerUtil.info("📱 Device: " + config.getIosDeviceName());
            LoggerUtil.info("🍎 Platform Version: " + config.getIosPlatformVersion());
            LoggerUtil.info("📦 App: " + config.getIosAppPath());
        }
        LoggerUtil.info("═══════════════════════════════════════════════════════════");
    }
    
    @BeforeMethod
    public void beforeMethod() {
        driver = DriverManager.getDriver();
        LoggerUtil.info("AppiumDriver initialized");
    }
    
    @AfterMethod
    public void afterMethod(ITestResult result) {
        // Use ConfigManager.getInstance() directly to avoid null pointer
        ConfigManager configManager = ConfigManager.getInstance();
        
        if (result.getStatus() == ITestResult.FAILURE && configManager.isScreenshotOnFailure()) {
            try {
                BasePage basePage = new BasePage();
                String screenshot = basePage.takeScreenshot(result.getName());
                if (screenshot != null) {
                    Allure.addAttachment("Screenshot", new FileInputStream(screenshot));
                }
            } catch (IOException e) {
                LoggerUtil.error("Failed to attach screenshot: " + e.getMessage());
            } catch (Exception e) {
                LoggerUtil.error("Error in afterMethod: " + e.getMessage());
            }
        }
        
        DriverManager.quitDriver();
    }
    
    @AfterSuite
    public void afterSuite() {
        LoggerUtil.info("═══════════════════════════════════════════════════════════");
        LoggerUtil.info("🏁 Mobile Test Suite Completed");
        LoggerUtil.info("═══════════════════════════════════════════════════════════");
    }
}