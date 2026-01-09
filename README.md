# Assigment_day_36B - Mobile Automation Testing

## 📱 Project Overview

This is a mobile automation testing project using Appium and TestNG for testing the Sauce Labs Demo App on Android. The project implements Page Object Model (POM) design pattern to create maintainable and scalable automated tests for mobile applications.

## 🎯 Target Application

- **App Name**: Sauce Labs Demo App (Android)
- **Package**: `com.saucelabs.mydemoapp.android`
- **Testing Focus**: Login functionality and Add to Cart workflow

## 🛠️ Technology Stack

- **Java** - Programming language
- **Appium** - Mobile automation framework (v10.0.0)
- **Selenium** - Web automation support (v4.38.0)
- **TestNG** - Testing framework (v7.11.0)
- **Gradle** - Build automation tool

## 📁 Project Structure

```
Assigment_day_36B/
├── src/
│   ├── main/java/pages/           # Page Object Models
│   │   ├── BasePage.java          # Base page with common utilities
│   │   ├── LoginPage.java         # Login page elements and actions
│   │   ├── ProductPage.java       # Product listing page
│   │   ├── AddToCartPage.java     # Product detail and add to cart
│   │   ├── MyCartPage.java        # Shopping cart page
│   │   └── GlobalPage.java        # Global navigation elements
│   └── test/
│       ├── java/assigment/
│       │   ├── core/              # Test infrastructure
│       │   │   ├── BaseTest.java  # Test setup/teardown
│       │   │   ├── DriverManager.java # Appium driver management
│       │   │   └── ConfigReader.java # Configuration properties reader
│       │   └── tests/             # Test classes
│       │       ├── LoginTest.java # Login functionality tests
│       │       └── AddToCartTest.java # Add to cart workflow tests
│       └── resources/
│           ├── testng.xml         # TestNG configuration
│           └── config.properties  # Configuration file (git-ignored)
├── apk/                           # Mobile application files
├── build.gradle                   # Gradle build configuration
├── settings.gradle                # Gradle project settings
└── .gitignore                     # Git ignore rules
```

## 🚀 Prerequisites

1. **Java Development Kit (JDK)** - Version 8 or higher
2. **Android SDK** - For Android development and testing
3. **Appium Server** - Running on http://127.0.0.1:4723
4. **Android Emulator/Device** - With emulator-5554 configuration
5. **Gradle** - Build tool (included with project wrapper)

## 📋 Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd Assigment_day_36B
```

### 2. Install Dependencies
```bash
./gradlew build
```

### 3. Start Appium Server
```bash
appium --port 4723
```

### 4. Setup Android Emulator
- Create/Start Android emulator with name `emulator-5554`
- Ensure the demo APK file is placed in the `apk/` directory as `demo.apk`

### 5. Configure Test Settings
- Create `src/test/resources/config.properties` file
- Add your configuration settings:
```properties
# Login Credentials
test.username=your_username@example.com
test.password=your_password

# Appium Configuration
appium.server.url=http://127.0.0.1:4723
device.name=emulator-5554
app.path=apk/demo.apk
app.activity=com.saucelabs.mydemoapp.android.view.activities.SplashActivity
```

### 6. Run Tests
```bash
# Run all tests using TestNG
./gradlew test

# Or run specific test classes
./gradlew test --tests "assigment.tests.LoginTest"
./gradlew test --tests "assigment.tests.AddToCartTest"
```

## 🧪 Test Cases

### Login Test (`LoginTest.java`)
- **Test Name**: `successLogin()`
- **Description**: Verifies successful user login flow
- **Steps**:
  1. Navigate to login menu
  2. Enter valid credentials (bod@example.com / 10203040)
  3. Verify successful login by checking product page title

### Add to Cart Test (`AddToCartTest.java`)
- **Test Name**: `addToCartTest()`
- **Description**: Tests the complete add to cart workflow
- **Steps**:
  1. Click on first product image
  2. Swipe to find and click "Add to Cart" button
  3. Navigate to cart sidebar
  4. Verify product appears in cart with correct title

## 🏗️ Architecture

### Page Object Model (POM)
The project implements the POM design pattern:
- **BasePage**: Contains common utilities like swipe functionality
- **Page Classes**: Each represents a specific screen/page in the app
- **Element Locators**: Using Appium's `@AndroidFindBy` annotations
- **Action Methods**: Encapsulating user interactions

### Driver Management
- **ThreadLocal Driver**: Ensures thread safety for parallel test execution
- **Centralized Configuration**: All Appium settings in `DriverManager.java`
- **Automatic Cleanup**: Driver quit after test completion

## ⚙️ Configuration

### Appium Settings
- **Device**: emulator-5554
- **App**: demo.apk (located in apk/ directory)
- **App Activity**: `com.saucelabs.mydemoapp.android.view.activities.SplashActivity`
- **Timeouts**: 10 seconds for various operations

### TestNG Configuration
- **Suite Name**: Mobile Automation Suite
- **Test Classes**: LoginTest, AddToCartTest
- **Parallel Execution**: Not configured (sequential execution)

## 🔧 Key Features

- **Swipe Functionality**: Custom swipe method to find elements by resource ID
- **Configuration Management**: Externalized config using properties file
- **Security**: Credentials separated from code with .gitignore protection
- **Implicit Waits**: 5-second implicit wait for element presence
- **Error Handling**: Proper exception handling for driver initialization
- **Modular Design**: Separation of page objects and test logic
- **Reusable Components**: Common actions centralized in base classes

## 🐛 Troubleshooting

### Common Issues
1. **Appium Server Connection**
   - Ensure Appium server is running on port 4723
   - Check firewall settings

2. **Emulator Connection**
   - Verify emulator is running with name `emulator-5554`
   - Check ADB connection: `adb devices`

3. **App Not Found**
   - Ensure `demo.apk` exists in the `apk/` directory
   - Verify app package and activity names

4. **Element Not Found**
   - Check if app UI has changed
   - Verify element locators in page classes

## 📊 Test Reports

TestNG automatically generates HTML reports in the `build/reports/tests/test/index.html` file after test execution.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Add new tests or page objects
4. Update documentation
5. Submit a pull request

## 📝 License

This project is part of a QA engineering assignment for educational purposes.

## 📞 Support

For any questions or issues related to this automation project, please refer to the project documentation or contact the development team.
