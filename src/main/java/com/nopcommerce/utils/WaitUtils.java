package com.nopcommerce.utils;

import com.nopcommerce.drivers.DriverFactory;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Reusable explicit and fluent wait utilities.
 */
public final class WaitUtils {

  private WaitUtils() {
  }

  /**
   * Creates a {@link WebDriverWait} using configured explicit wait timeout.
   *
   * @return configured wait instance
   */
  public static WebDriverWait getWait() {
    return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(ConfigReader.getInt("explicitWait")));
  }

  /**
   * Creates a fluent wait with polling and ignored exceptions.
   *
   * @return configured fluent wait
   */
  public static Wait<WebDriver> getFluentWait() {
    return new FluentWait<>(DriverFactory.getDriver())
        .withTimeout(Duration.ofSeconds(ConfigReader.getInt("explicitWait")))
        .pollingEvery(Duration.ofMillis(500))
        .ignoring(Exception.class);
  }

  /**
   * Waits until an element is visible.
   *
   * @param locator element locator
   * @return visible element
   */
  public static WebElement waitForVisibility(By locator) {
    return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  /**
   * Waits until an element is clickable.
   *
   * @param locator element locator
   * @return clickable element
   */
  public static WebElement waitForClickability(By locator) {
    return getWait().until(ExpectedConditions.elementToBeClickable(locator));
  }

  /**
   * Waits until page title contains expected text.
   *
   * @param titlePart expected title fragment
   * @return true when condition is met
   */
  public static boolean waitForTitleContains(String titlePart) {
    return getWait().until(ExpectedConditions.titleContains(titlePart));
  }

  /**
   * Waits until URL contains expected fragment.
   *
   * @param urlPart expected URL fragment
   * @return true when condition is met
   */
  public static boolean waitForUrlContains(String urlPart) {
    return getWait().until(ExpectedConditions.urlContains(urlPart));
  }

  /**
   * Waits for a custom expected condition.
   *
   * @param condition custom condition
   * @param <T>       return type
   * @return condition result
   */
  public static <T> T waitFor(ExpectedCondition<T> condition) {
    return getWait().until(condition);
  }
}
