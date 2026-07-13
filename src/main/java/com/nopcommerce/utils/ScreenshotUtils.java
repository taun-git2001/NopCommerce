package com.nopcommerce.utils;

import com.nopcommerce.drivers.DriverFactory;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Captures screenshots and stores them on disk.
 */
public final class ScreenshotUtils {

  private static final Logger LOGGER = LogManager.getLogger(ScreenshotUtils.class);
  private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

  private ScreenshotUtils() {
  }

  /**
   * Captures a screenshot for the current WebDriver session.
   *
   * @param testName test name used in file naming
   * @return absolute screenshot path
   */
  public static String captureScreenshot(String testName) {
    WebDriver driver = DriverFactory.getDriver();
    String screenshotDirectory = ConfigReader.get("screenshotPath", "test-output/screenshots");
    Path directoryPath = Path.of(screenshotDirectory);
    String fileName = sanitize(testName) + "_" + LocalDateTime.now().format(FORMATTER) + ".png";
    Path destination = directoryPath.resolve(fileName);

    try {
      Files.createDirectories(directoryPath);
      File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
      FileUtils.copyFile(screenshotFile, destination.toFile());
      LOGGER.info("Screenshot saved: {}", destination.toAbsolutePath());
      return destination.toAbsolutePath().toString();
    } catch (IOException exception) {
      LOGGER.error("Failed to capture screenshot for test: {}", testName, exception);
      return null;
    }
  }

  private static String sanitize(String testName) {
    return testName.replaceAll("[^a-zA-Z0-9-_]", "_");
  }
}
