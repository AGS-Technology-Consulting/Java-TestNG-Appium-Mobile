package com.mobile.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration Manager for Mobile Testing
 * Manages all configuration properties
 */
public class ConfigManager {
    private static ConfigManager instance;
    private Properties properties;
    
    private ConfigManager() {
        properties = new Properties();
        loadProperties();
        loadEnvironmentVariables();
    }
    
    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }
    
    private void loadProperties() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            setDefaults();
        }
    }
    
    private void loadEnvironmentVariables() {
        String platform = System.getenv("PLATFORM");
        if (platform != null) {
            properties.setProperty("platform", platform);
        }
        
        String appiumUrl = System.getenv("APPIUM_URL");
        if (appiumUrl != null) {
            properties.setProperty("appium.url", appiumUrl);
        }
    }
    
    private void setDefaults() {
        properties.setProperty("platform", "android");
        properties.setProperty("appium.url", "http://localhost:4723");
        properties.setProperty("implicit.wait", "10");
        properties.setProperty("explicit.wait", "30");
    }
    
    // Platform
    public String getPlatform() {
        return properties.getProperty("platform", "android").toLowerCase();
    }
    
    // Appium Server
    public String getAppiumUrl() {
        return properties.getProperty("appium.url", "http://localhost:4723");
    }
    
    // Android Configuration
    public String getAndroidDeviceName() {
        return properties.getProperty("android.deviceName", "Android Emulator");
    }
    
    public String getAndroidPlatformVersion() {
        return properties.getProperty("android.platformVersion", "13.0");
    }
    
    public String getAndroidAppPath() {
        return properties.getProperty("android.app", "apps/Android-NativeDemoApp-0.4.0.apk");
    }
    
    public String getAndroidAppPackage() {
        return properties.getProperty("android.appPackage", "com.wdiodemoapp");
    }
    
    public String getAndroidAppActivity() {
        return properties.getProperty("android.appActivity", "com.wdiodemoapp.MainActivity");
    }
    
    // iOS Configuration
    public String getIosDeviceName() {
        return properties.getProperty("ios.deviceName", "iPhone 14");
    }
    
    public String getIosPlatformVersion() {
        return properties.getProperty("ios.platformVersion", "16.0");
    }
    
    public String getIosAppPath() {
        return properties.getProperty("ios.app", "apps/iOS-NativeDemoApp-0.4.0.app");
    }
    
    public String getIosBundleId() {
        return properties.getProperty("ios.bundleId", "org.reactjs.native.example.wdiodemoapp");
    }
    
    // Timeouts
    public int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicit.wait", "10"));
    }
    
    public int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicit.wait", "30"));
    }
    
    // Screenshots
    public boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(properties.getProperty("screenshot.on.failure", "true"));
    }
    
    // General
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
    
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
