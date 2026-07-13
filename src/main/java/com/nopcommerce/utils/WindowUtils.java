package com.nopcommerce.utils;

import com.nopcommerce.drivers.DriverFactory;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * Browser window and tab handling utilities.
 */
public final class WindowUtils {

  private static final Logger LOGGER = LogManager.getLogger(WindowUtils.class);

  private WindowUtils() {
  }

  /**
   * Switches to a window by its title.
   *
   * @param title expected window title
   */
  public static void switchToWindowByTitle(String title) {
    WebDriver driver = DriverFactory.getDriver();
    for (String windowHandle : driver.getWindowHandles()) {
      driver.switchTo().window(windowHandle);
      if (driver.getTitle().equals(title)) {
        LOGGER.info("Switched to window with title: {}", title);
        return;
      }
    }
    throw new IllegalStateException("No window found with title: " + title);
  }

  /**
   * Switches to the newest browser window.
   */
  public static void switchToLatestWindow() {
    WebDriver driver = DriverFactory.getDriver();
    Set<String> handles = driver.getWindowHandles();
    String latestHandle = handles.stream().reduce((first, second) -> second).orElseThrow();
    driver.switchTo().window(latestHandle);
    LOGGER.info("Switched to latest window");
  }

  /**
   * Closes the current window and switches back to the parent window.
   *
   * @param parentWindow parent window handle
   */
  public static void closeCurrentAndSwitchTo(String parentWindow) {
    WebDriver driver = DriverFactory.getDriver();
    driver.close();
    driver.switchTo().window(parentWindow);
    LOGGER.info("Closed current window and switched back to parent");
  }
}
