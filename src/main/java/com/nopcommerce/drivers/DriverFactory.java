package com.nopcommerce.drivers;

import com.nopcommerce.enums.BrowserType;
import com.nopcommerce.utils.ConfigReader;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

/**
 * Thread-safe WebDriver factory supporting multiple browsers and execution modes.
 */
public final class DriverFactory {

  private static final Logger LOGGER = LogManager.getLogger(DriverFactory.class);
  private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

  private DriverFactory() {
  }

  /**
   * Initializes a WebDriver instance for the current thread.
   *
   * @return configured {@link WebDriver}
   */
  public static WebDriver initDriver() {
    if (DRIVER.get() != null) {
      return DRIVER.get();
    }

    BrowserType browserType = BrowserType.fromString(ConfigReader.get("browser"));
    boolean headless = ConfigReader.getBoolean("headless");
    boolean incognito = ConfigReader.getBoolean("incognito");
    boolean maximize = ConfigReader.getBoolean("maximize");

    WebDriver driver = createDriver(browserType, headless, incognito);
    configureTimeouts(driver);

    if (maximize) {
      driver.manage().window().maximize();
    }

    DRIVER.set(driver);
    LOGGER.info("Browser launched: {} | headless={} | incognito={} | maximize={}",
        browserType, headless, incognito, maximize);
    return driver;
  }

  /**
   * Returns the WebDriver bound to the current thread.
   *
   * @return current {@link WebDriver}
   */
  public static WebDriver getDriver() {
    WebDriver driver = DRIVER.get();
    if (driver == null) {
      throw new IllegalStateException("WebDriver is not initialized for the current thread");
    }
    return driver;
  }

  /**
   * Quits and removes the WebDriver for the current thread.
   */
  public static void quitDriver() {
    WebDriver driver = DRIVER.get();
    if (driver != null) {
      LOGGER.info("Closing browser for current thread");
      driver.quit();
      DRIVER.remove();
    }
  }

  private static WebDriver createDriver(BrowserType browserType, boolean headless, boolean incognito) {
    return switch (browserType) {
      case CHROME -> createChromeDriver(headless, incognito);
      case EDGE -> createEdgeDriver(headless, incognito);
      case FIREFOX -> createFirefoxDriver(headless, incognito);
    };
  }

  private static WebDriver createChromeDriver(boolean headless, boolean incognito) {
    WebDriverManager.chromedriver().setup();
    ChromeOptions options = new ChromeOptions();
    if (headless) {
      options.addArguments("--headless=new");
    }
    if (incognito) {
      options.addArguments("--incognito");
    }
    options.addArguments("--disable-notifications", "--disable-popup-blocking");
    return new ChromeDriver(options);
  }

  private static WebDriver createEdgeDriver(boolean headless, boolean incognito) {
    WebDriverManager.edgedriver().setup();
    EdgeOptions options = new EdgeOptions();
    if (headless) {
      options.addArguments("--headless=new");
    }
    if (incognito) {
      options.addArguments("--inprivate");
    }
    options.addArguments("--disable-notifications", "--disable-popup-blocking");
    return new EdgeDriver(options);
  }

  private static WebDriver createFirefoxDriver(boolean headless, boolean incognito) {
    WebDriverManager.firefoxdriver().setup();
    FirefoxOptions options = new FirefoxOptions();
    if (headless) {
      options.addArguments("-headless");
    }
    if (incognito) {
      FirefoxProfile profile = new FirefoxProfile();
      profile.setPreference("browser.privatebrowsing.autostart", true);
      options.setProfile(profile);
    }
    return new FirefoxDriver(options);
  }

  private static void configureTimeouts(WebDriver driver) {
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(ConfigReader.getInt("implicitWait")));
    driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigReader.getInt("pageLoadTimeout")));
  }
}
