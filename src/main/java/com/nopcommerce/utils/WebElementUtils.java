package com.nopcommerce.utils;

import com.nopcommerce.drivers.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * Common WebElement interaction helpers.
 */
public final class WebElementUtils {

  private static final Logger LOGGER = LogManager.getLogger(WebElementUtils.class);

  private WebElementUtils() {
  }

  /**
   * Clicks an element after waiting for clickability.
   *
   * @param locator element locator
   */
  public static void click(By locator) {
    WaitUtils.waitForClickability(locator).click();
    LOGGER.info("Clicked element: {}", locator);
  }

  /**
   * Enters text into an element after waiting for visibility.
   *
   * @param locator element locator
   * @param text    text to enter
   */
  public static void type(By locator, String text) {
    WebElement element = WaitUtils.waitForVisibility(locator);
    element.clear();
    element.sendKeys(text);
    LOGGER.info("Entered text into {}: {}", locator, text);
  }

  /**
   * Returns visible text from an element.
   *
   * @param locator element locator
   * @return element text
   */
  public static String getText(By locator) {
    return WaitUtils.waitForVisibility(locator).getText().trim();
  }

  /**
   * Returns whether an element is displayed.
   *
   * @param locator element locator
   * @return true when displayed
   */
  public static boolean isDisplayed(By locator) {
    try {
      return WaitUtils.waitForVisibility(locator).isDisplayed();
    } catch (Exception exception) {
      LOGGER.debug("Element not displayed: {}", locator);
      return false;
    }
  }

  /**
   * Selects a dropdown option by visible text.
   *
   * @param locator     select element locator
   * @param visibleText option text
   */
  public static void selectByVisibleText(By locator, String visibleText) {
    WebElement element = WaitUtils.waitForVisibility(locator);
    new Select(element).selectByVisibleText(visibleText);
    LOGGER.info("Selected '{}' from dropdown {}", visibleText, locator);
  }

  /**
   * Scrolls an element into view.
   *
   * @param locator element locator
   */
  public static void scrollIntoView(By locator) {
    WebElement element = WaitUtils.waitForVisibility(locator);
    ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("arguments[0].scrollIntoView(true);", element);
    LOGGER.info("Scrolled into view: {}", locator);
  }
}
