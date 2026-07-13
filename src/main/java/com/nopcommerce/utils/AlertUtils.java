package com.nopcommerce.utils;

import com.nopcommerce.drivers.DriverFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Alert;

/**
 * Browser alert handling utilities.
 */
public final class AlertUtils {

  private static final Logger LOGGER = LogManager.getLogger(AlertUtils.class);

  private AlertUtils() {
  }

  /**
   * Accepts the currently displayed alert.
   */
  public static void acceptAlert() {
    Alert alert = DriverFactory.getDriver().switchTo().alert();
    LOGGER.info("Accepting alert with text: {}", alert.getText());
    alert.accept();
  }

  /**
   * Dismisses the currently displayed alert.
   */
  public static void dismissAlert() {
    Alert alert = DriverFactory.getDriver().switchTo().alert();
    LOGGER.info("Dismissing alert with text: {}", alert.getText());
    alert.dismiss();
  }

  /**
   * Returns alert text when present.
   *
   * @return alert text
   */
  public static String getAlertText() {
    Alert alert = DriverFactory.getDriver().switchTo().alert();
    return alert.getText();
  }
}
