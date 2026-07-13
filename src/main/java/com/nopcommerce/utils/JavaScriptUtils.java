package com.nopcommerce.utils;

import com.nopcommerce.drivers.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * JavaScript execution helpers.
 */
public final class JavaScriptUtils {

  private static final Logger LOGGER = LogManager.getLogger(JavaScriptUtils.class);

  private JavaScriptUtils() {
  }

  /**
   * Executes JavaScript on the current page.
   *
   * @param script JavaScript source
   * @param args   script arguments
   * @return script result
   */
  public static Object executeScript(String script, Object... args) {
    WebDriver driver = DriverFactory.getDriver();
    Object result = ((JavascriptExecutor) driver).executeScript(script, args);
    LOGGER.info("Executed JavaScript: {}", script);
    return result;
  }

  /**
   * Clicks an element using JavaScript.
   *
   * @param element target element
   */
  public static void click(WebElement element) {
    executeScript("arguments[0].click();", element);
    LOGGER.info("Performed JavaScript click");
  }

  /**
   * Scrolls to the bottom of the page.
   */
  public static void scrollToBottom() {
    executeScript("window.scrollTo(0, document.body.scrollHeight);");
  }

  /**
   * Scrolls to the top of the page.
   */
  public static void scrollToTop() {
    executeScript("window.scrollTo(0, 0);");
  }
}
