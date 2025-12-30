package com.mobile.config;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Driver Manager for Appium
 * Manages AppiumDriver lifecycle for Android and iOS
 */
public class DriverManager {
    private static final Logger logger = LogManager.getLogger(DriverManager.class);
    private static ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    private static ConfigManager config = ConfigManager.getInstance();
    
    /**
     * Get AppiumDriver instance
     */
    public static AppiumDriver getDriver() {
        if (driver.get() == null) {
            driver.set(createDriver());
        }
        return driver.get();
    }
    
    /**
     * Create AppiumDriver based on platform
     */
    private static AppiumDriver createDriver() {
        String platform = config.getPlatform();
        logger.info("Creating AppiumDriver for platform: {}", platform);
        
        AppiumDriver appiumDriver;
        
        try {
            URL appiumUrl = new URL(config.getAppiumUrl());
            
            if (platform.equals("ios")) {
                appiumDriver = createIOSDriver(appiumUrl);
            } else {
                appiumDriver = createAndroidDriver(appiumUrl);
            }
            
            // Set timeouts
            appiumDriver.manage().timeouts()
                    .implicitlyWait(Duration.ofSeconds(config.getImplicitWait()));
            
            logger.info("AppiumDriver created successfully");
            return appiumDriver;
            
        } catch (MalformedURLException e) {
            logger.error("Invalid Appium URL: {}", config.getAppiumUrl(), e);
            throw new RuntimeException("Failed to create AppiumDriver", e);
        }
    }
    
    /**
     * Create Android Driver
     */
    private static AndroidDriver createAndroidDriver(URL appiumUrl) {
        logger.info("Creating Android Driver");
        
        UiAutomator2Options options = new UiAutomator2Options();
        
        // Device Configuration
        options.setDeviceName(config.getAndroidDeviceName());
        options.setPlatformVersion(config.getAndroidPlatformVersion());
        
        // App Configuration
        File app = new File(config.getAndroidAppPath());
        if (app.exists()) {
            options.setApp(app.getAbsolutePath());
            logger.info("App path: {}", app.getAbsolutePath());
        } else {
            logger.warn("App file not found: {}", app.getAbsolutePath());
            logger.info("Using installed app with package: {}", config.getAndroidAppPackage());
            options.setAppPackage(config.getAndroidAppPackage());
            options.setAppActivity(config.getAndroidAppActivity());
        }
        
        // Additional Capabilities
        options.setAutomationName("UiAutomator2");
        options.setNoReset(false);
        options.setFullReset(false);
        options.setAutoGrantPermissions(true);
        
        logger.info("Android Options: {}", options.asMap());
        
        return new AndroidDriver(appiumUrl, options);
    }
    
    /**
     * Create iOS Driver
     */
    private static IOSDriver createIOSDriver(URL appiumUrl) {
        logger.info("Creating iOS Driver");
        
        XCUITestOptions options = new XCUITestOptions();
        
        // Device Configuration
        options.setDeviceName(config.getIosDeviceName());
        options.setPlatformVersion(config.getIosPlatformVersion());
        
        // App Configuration
        File app = new File(config.getIosAppPath());
        if (app.exists()) {
            options.setApp(app.getAbsolutePath());
            logger.info("App path: {}", app.getAbsolutePath());
        } else {
            logger.warn("App file not found: {}", app.getAbsolutePath());
            logger.info("Using bundle ID: {}", config.getIosBundleId());
            options.setBundleId(config.getIosBundleId());
        }
        
        // Additional Capabilities
        options.setAutomationName("XCUITest");
        options.setNoReset(false);
        options.setFullReset(false);
        options.setAutoAcceptAlerts(true);
        
        logger.info("iOS Options: {}", options.asMap());
        
        return new IOSDriver(appiumUrl, options);
    }
    
    /**
     * Quit AppiumDriver
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            logger.info("Quitting AppiumDriver");
            driver.get().quit();
            driver.remove();
        }
    }
}
