package com.nopcommerce.base;

import com.nopcommerce.drivers.DriverFactory;
import com.nopcommerce.listeners.TestListener;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * Base test class providing WebDriver lifecycle management and reporting hooks.
 */
public abstract class BaseTest {

  protected final Logger logger = LogManager.getLogger(getClass());
  protected WebDriver driver;

  /**
   * Initializes WebDriver before each test method.
   */
  @BeforeMethod(alwaysRun = true)
  public void setUp() {
    driver = DriverFactory.initDriver();
    logger.info("Test setup completed for {}", getClass().getSimpleName());
  }

  /**
   * Quits WebDriver after each test method.
   */
  @AfterMethod(alwaysRun = true)
  public void tearDown() {
    DriverFactory.quitDriver();
    logger.info("Test teardown completed for {}", getClass().getSimpleName());
  }

  /**
   * Logs a step message to Log4j2 and Extent Reports.
   *
   * @param message step description
   */
  protected void logStep(String message) {
    logger.info(message);
    ExtentTest extentTest = TestListener.getExtentTest();
    if (extentTest != null) {
      extentTest.log(Status.INFO, message);
    }
  }
}
