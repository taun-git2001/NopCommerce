# Automation Exercise Selenium Framework

Production-ready UI automation framework for [Automation Exercise](https://automationexercise.com/) using Java 21, Selenium, TestNG, and Maven.

## Tech Stack

- Java 21
- Selenium WebDriver 4.45.0
- TestNG 7.10.2
- WebDriverManager
- Extent Reports
- Log4j2

## Project Structure

```
src/main/java/com/nopcommerce
 ├── base/              BasePage
 ├── drivers/           DriverFactory
 ├── pages/             HomePage, SignupLoginPage, AccountInformationPage
 ├── reports/           ExtentReportManager
 └── utils/             Config, waits, screenshots, helpers

src/test/java/com/nopcommerce
 ├── base/              BaseTest
 ├── listeners/         TestNG listeners and retry
 └── tests/             HomePageTest, SignupTest
```

## Configuration

Edit `src/main/resources/config.properties`:

```properties
browser=chrome
url=https://automationexercise.com/
headless=false
maximize=true
implicitWait=5
explicitWait=20
retryCount=0
```

Login credentials in `config.properties`:

```properties
loginEmail=unnati@gmail.com
loginPassword=Test@123
loggedInUserName=Unnu
```

## Run Tests

```bash
mvn clean test
```

## Test Cases

1. **HomePageTest** – validates home page load, title, and logo
2. **SignupTest** – signs up with dynamic data and deletes the account
3. **LoginLogoutTest** – logs in with configured credentials, verifies `Logged in as Unnu`, and logs out

## Reports and Logs

- Extent HTML report: `test-output/extent-reports/`
- Screenshots: `test-output/screenshots/`
- Logs: `test-output/logs/automation.log`

## Locator Strategy

See [docs/DOM_ANALYSIS.md](docs/DOM_ANALYSIS.md).
