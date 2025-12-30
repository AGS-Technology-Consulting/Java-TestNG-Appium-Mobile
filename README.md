# 📱 TestNG + Appium Mobile Automation Framework

Professional Mobile Test Automation Framework for Android and iOS using TestNG, Appium, and Java.

## ✨ Features

- 🎯 **Page Object Model** - Clean, maintainable architecture
- 📱 **Cross-Platform** - Android & iOS support
- 🧪 **TestNG** - Powerful testing framework
- 🤖 **Appium** - Industry-standard mobile automation
- 📊 **Allure Reports** - Beautiful test reports
- 📝 **Log4j2** - Professional logging
- 🔄 **CI/CD Ready** - Jenkins & GitHub Actions
- ✅ **10 Test Cases** - Comprehensive coverage

## 📦 Prerequisites

### 1. Java Development Kit (JDK)
```bash
# macOS
brew install openjdk@11

# Verify
java -version
```

### 2. Maven
```bash
# macOS
brew install maven

# Verify
mvn -version
```

### 3. Node.js & NPM
```bash
# macOS
brew install node

# Verify
node --version
npm --version
```

### 4. Appium Server
```bash
# Install Appium globally
npm install -g appium

# Install UiAutomator2 driver (Android)
appium driver install uiautomator2

# Install XCUITest driver (iOS - macOS only)
appium driver install xcuitest

# Verify installation
appium --version
appium driver list
```

### 5. Android SDK (for Android testing)
```bash
# macOS - Install Android Studio
brew install --cask android-studio

# After installation, open Android Studio and:
# 1. Go to Preferences > Appearance & Behavior > System Settings > Android SDK
# 2. Install Android SDK Platform (API 33 or higher)
# 3. Install Android SDK Build-Tools
# 4. Install Android Emulator

# Set environment variables in ~/.zshrc or ~/.bash_profile
export ANDROID_HOME=$HOME/Library/Android/sdk
export PATH=$PATH:$ANDROID_HOME/platform-tools
export PATH=$PATH:$ANDROID_HOME/tools
export PATH=$PATH:$ANDROID_HOME/tools/bin
export PATH=$PATH:$ANDROID_HOME/emulator

# Reload shell
source ~/.zshrc
```

### 6. Xcode (for iOS testing - macOS only)
```bash
# Install from App Store
# Then install command line tools
xcode-select --install

# Install Carthage (dependency manager)
brew install carthage
```

## 📥 Download Test App

### WebdriverIO Demo App

Download the official WebdriverIO demo app:

**Android APK:**
```bash
cd apps
curl -L -o Android-NativeDemoApp-0.4.0.apk \
https://github.com/webdriverio/native-demo-app/releases/download/v0.4.0/Android-NativeDemoApp-0.4.0.apk
```

**iOS App (macOS only):**
```bash
cd apps
curl -L -o iOS-NativeDemoApp-0.4.0.app.zip \
https://github.com/webdriverio/native-demo-app/releases/download/v0.4.0/iOS-RealDevice-NativeDemoApp-0.4.0.ipa

# Or download simulator version
curl -L -o iOS-Simulator-NativeDemoApp-0.4.0.app.zip \
https://github.com/webdriverio/native-demo-app/releases/download/v0.4.0/iOS-Simulator-NativeDemoApp-0.4.0.app.zip

# Extract
unzip iOS-Simulator-NativeDemoApp-0.4.0.app.zip
```

**Or download manually:**
Visit: https://github.com/webdriverio/native-demo-app/releases
- Download `Android-NativeDemoApp-0.4.0.apk`
- Download `iOS-Simulator-NativeDemoApp-0.4.0.app.zip` (for iOS)
- Place in `apps/` folder

## 🚀 Quick Start

### Step 1: Create Android Emulator

```bash
# List available system images
sdkmanager --list | grep system-images

# Download system image
sdkmanager "system-images;android-33;google_apis;x86_64"

# Create AVD
avdmanager create avd -n Pixel_7 -k "system-images;android-33;google_apis;x86_64" -d pixel_7

# List AVDs
emulator -list-avds

# Start emulator
emulator -avd Pixel_7
```

### Step 2: Start Appium Server

```bash
# Terminal 1: Start Appium Server
appium

# You should see:
# [Appium] Welcome to Appium v2.x.x
# [Appium] Appium REST http interface listener started on http://0.0.0.0:4723
```

### Step 3: Run Tests

```bash
# Open new terminal
cd testng-appium-framework

# Build project
mvn clean compile

# Run all tests
mvn clean test

# Run specific test
mvn test -Dtest=LoginTests

# Run on different platform
mvn test -Dplatform=ios
```

## 📊 View Reports

```bash
# Generate and view Allure report
mvn allure:serve

# Or generate static report
mvn allure:report
open target/allure-report/index.html

# TestNG report
open test-output/index.html
```

## 📁 Project Structure

```
testng-appium-framework/
├── apps/                              # Mobile apps (APK/IPA)
│   └── Android-NativeDemoApp-0.4.0.apk
├── src/
│   ├── main/java/com/mobile/
│   │   ├── config/
│   │   │   ├── ConfigManager.java     # Configuration management
│   │   │   └── DriverManager.java     # Appium driver management
│   │   ├── pages/
│   │   │   ├── BasePage.java          # Base page object
│   │   │   ├── LoginPage.java         # Login screen
│   │   │   ├── FormsPage.java         # Forms screen
│   │   │   └── SwipePage.java         # Swipe screen
│   │   └── utils/
│   │       └── LoggerUtil.java        # Logging utility
│   └── test/
│       ├── java/com/mobile/tests/
│       │   ├── BaseTest.java          # Base test class
│       │   ├── LoginTests.java        # Login test cases
│       │   └── FormsTests.java        # Forms test cases
│       └── resources/
│           ├── config.properties      # Test configuration
│           ├── testng.xml            # TestNG suite
│           └── log4j2.xml            # Logging configuration
├── screenshots/                       # Test screenshots
├── logs/                             # Execution logs
├── pom.xml                           # Maven dependencies
└── README.md                         # This file
```

## 🧪 Test Cases

### Login Tests (8 test cases)
1. ✅ Successful login with valid credentials
2. ✅ Login fails with invalid email
3. ✅ Login fails with empty email
4. ✅ Login fails with empty password
5. ✅ Login fails with empty credentials
6. ✅ Login form elements validation
7. ✅ Clear login form functionality
8. ✅ Login with special characters in password

### Forms Tests (2 test cases)
9. ✅ Text input functionality
10. ✅ Switch toggle functionality

## 🎯 Locator Strategies

The framework uses multiple locator strategies:

```java
// Accessibility ID (preferred)
By element = AppiumBy.accessibilityId("button-LOGIN");

// Android UIAutomator
By element = AppiumBy.androidUIAutomator(
    "new UiSelector().text(\"Login\")"
);

// iOS Predicate String
By element = AppiumBy.iOSNsPredicateString(
    "label == 'Login'"
);

// XPath (use sparingly)
By element = By.xpath("//android.widget.Button[@text='Login']");
```

## 🔧 Configuration

### config.properties

```properties
# Platform (android or ios)
platform=android

# Appium Server
appium.url=http://localhost:4723

# Android Configuration
android.deviceName=Android Emulator
android.platformVersion=13.0
android.app=apps/Android-NativeDemoApp-0.4.0.apk

# iOS Configuration  
ios.deviceName=iPhone 14
ios.platformVersion=16.0
ios.app=apps/iOS-Simulator-NativeDemoApp-0.4.0.app

# Timeouts
implicit.wait=10
explicit.wait=30
```

### Environment Variables

Override config via environment variables:

```bash
# Set platform
export PLATFORM=ios

# Set Appium URL
export APPIUM_URL=http://192.168.1.100:4723

# Run tests
mvn test
```

## 📋 Maven Commands

```bash
# Build project
mvn clean compile

# Run all tests
mvn clean test

# Run specific test class
mvn test -Dtest=LoginTests

# Run specific test method
mvn test -Dtest=LoginTests#testSuccessfulLogin

# Run on iOS
mvn test -Dplatform=ios

# Generate Allure report
mvn allure:serve

# Clean project
mvn clean
```

## 🐛 Troubleshooting

### Issue 1: Appium server not running

```bash
# Check if Appium is installed
appium --version

# Start Appium server
appium

# Verify port 4723 is free
lsof -i:4723
```

### Issue 2: Android emulator not starting

```bash
# List available AVDs
emulator -list-avds

# Start emulator with more memory
emulator -avd Pixel_7 -memory 2048

# Check Android SDK
echo $ANDROID_HOME
```

### Issue 3: App not installing

```bash
# Verify app file exists
ls -la apps/

# Check app permissions
chmod +x apps/Android-NativeDemoApp-0.4.0.apk

# Manually install app on emulator
adb install apps/Android-NativeDemoApp-0.4.0.apk

# Check installed packages
adb shell pm list packages | grep wdiodemoapp
```

### Issue 4: Element not found

- Verify Appium Inspector to check correct locators
- Increase implicit/explicit wait times
- Check if element requires scrolling
- Verify app is in correct state

### Issue 5: Session not created

```bash
# Check Appium drivers
appium driver list

# Reinstall UiAutomator2 driver
appium driver uninstall uiautomator2
appium driver install uiautomator2

# Check device is connected
adb devices
```

## 🔍 Appium Inspector

Use Appium Inspector to identify elements:

```bash
# Install Appium Inspector
brew install --cask appium-inspector

# Or download from:
# https://github.com/appium/appium-inspector/releases

# Connect to running Appium server:
# Remote Host: localhost
# Remote Port: 4723
# Remote Path: /
```

## 📱 Real Device Testing

### Android Real Device

1. Enable Developer Options
2. Enable USB Debugging
3. Connect device via USB
4. Verify connection: `adb devices`
5. Run tests: `mvn test`

### iOS Real Device (macOS only)

1. Connect iOS device
2. Trust computer on device
3. Get UDID: `idevice_id -l`
4. Update config with UDID
5. Provision app with development certificate
6. Run tests

## 🎨 Page Object Pattern

Example Page Object:

```java
public class LoginPage extends BasePage {
    // Locators
    private By emailInput = AppiumBy.accessibilityId("input-email");
    private By loginButton = AppiumBy.accessibilityId("button-LOGIN");
    
    // Actions
    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
    }
    
    // Verifications
    public boolean isSuccessMessageDisplayed() {
        return isVisible(successMessage);
    }
}
```

## 🚀 Best Practices

✅ Use Accessibility IDs over XPath  
✅ Implement explicit waits  
✅ Page Object Model for maintainability  
✅ Take screenshots on failure  
✅ Use meaningful test names  
✅ Keep tests independent  
✅ Clean up after tests  
✅ Use TestNG groups/priorities  
✅ Log important actions  
✅ Handle app states properly  

## 📚 Resources

- [Appium Documentation](http://appium.io/docs/en/latest/)
- [TestNG Documentation](https://testng.org/doc/documentation-main.html)
- [WebdriverIO Demo App](https://github.com/webdriverio/native-demo-app)
- [Appium Inspector](https://github.com/appium/appium-inspector)
- [Android SDK](https://developer.android.com/studio)

## 👨‍💻 Author

**Pravin Gamit**
- Senior QA Automation Engineer
- 5+ years mobile automation experience

## 📄 License

ISC License - Free to use and modify

---

⭐ **Happy Mobile Testing!** 🚀📱
