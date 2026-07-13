package com.nopcommerce.base;

import com.nopcommerce.drivers.DriverFactory;
import com.nopcommerce.utils.AssertUtils;
import com.nopcommerce.utils.ConfigReader;
import com.nopcommerce.utils.WaitUtils;
import com.nopcommerce.utils.WebElementUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Base class for all page objects providing shared interaction and verification methods.
 */
public abstract class BasePage {

  protected final Logger logger = LogManager.getLogger(getClass());

  /**
   * Returns the WebDriver instance for the current thread.
   *
   * @return current {@link WebDriver}
   */
  protected WebDriver driver() {
    return DriverFactory.getDriver();
  }

  /**
   * Navigates to the configured application URL.
   */
  public void openApplication() {
    String url = ConfigReader.get("url");
    driver().get(url);
    logger.info("Navigated to URL: {}", url);
  }

  /**
   * Returns the current page title.
   *
   * @return page title
   */
  public String getPageTitle() {
    WaitUtils.getWait().until(driver -> driver.getTitle() != null && !driver.getTitle().isBlank());
    return driver().getTitle();
  }

  /**
   * Verifies that the page title contains expected text.
   *
   * @param expectedTitlePart expected title fragment
   */
  public void verifyPageTitleContains(String expectedTitlePart) {
    boolean titleMatches = WaitUtils.waitForTitleContains(expectedTitlePart);
    AssertUtils.assertTrue(titleMatches, "Page title does not contain: " + expectedTitlePart);
    logger.info("Verified page title contains: {}", expectedTitlePart);
  }

  /**
   * Verifies that an element is displayed.
   *
   * @param locator element locator
   * @param message assertion message
   */
  protected void verifyElementDisplayed(By locator, String message) {
    AssertUtils.assertTrue(WebElementUtils.isDisplayed(locator), message);
    logger.info("Verified element is displayed: {}", locator);
  }

  /**
   * Clicks an element using shared wait strategy.
   *
   * @param locator element locator
   */
  protected void click(By locator) {
    WebElementUtils.click(locator);
  }

  /**
   * Types text into an element using shared wait strategy.
   *
   * @param locator element locator
   * @param value   text value
   */
  protected void type(By locator, String value) {
    WebElementUtils.type(locator, value);
  }

  /**
   * Returns visible text from an element.
   *
   * @param locator element locator
   * @return element text
   */
  protected String getText(By locator) {
    return WebElementUtils.getText(locator);
  }

  /**
   * Returns whether an element is displayed.
   *
   * @param locator element locator
   * @return true when displayed
   */
  protected boolean isDisplayed(By locator) {
    return WebElementUtils.isDisplayed(locator);
  }

  /**
   * Selects a dropdown option by visible text.
   *
   * @param locator     select locator
   * @param visibleText option text
   */
  protected void selectByVisibleText(By locator, String visibleText) {
    WebElementUtils.selectByVisibleText(locator, visibleText);
  }

  /**
   * Scrolls an element into view.
   *
   * @param locator element locator
   */
  protected void scrollIntoView(By locator) {
    WebElementUtils.scrollIntoView(locator);
  }

  /**
   * Verifies that element text contains expected value.
   *
   * @param locator      element locator
   * @param expectedText expected text
   */
  protected void verifyTextContains(By locator, String expectedText) {
    String actualText = getText(locator);
    AssertUtils.assertTrue(actualText.toLowerCase().contains(expectedText.toLowerCase()),
        "Expected text to contain '" + expectedText + "' but was '" + actualText + "'");
    logger.info("Verified text contains '{}' for locator {}", expectedText, locator);
  }
}
