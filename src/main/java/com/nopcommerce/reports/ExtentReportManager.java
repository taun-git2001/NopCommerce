package com.nopcommerce.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.nopcommerce.constants.FrameworkConstants;
import com.nopcommerce.utils.ConfigReader;
import com.nopcommerce.utils.DateTimeUtils;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Singleton Extent Reports manager.
 */
public final class ExtentReportManager {

  private static ExtentReports extentReports;

  private ExtentReportManager() {
  }

  /**
   * Returns the shared {@link ExtentReports} instance.
   *
   * @return extent reports instance
   */
  public static synchronized ExtentReports getInstance() {
    if (extentReports == null) {
      extentReports = createInstance();
    }
    return extentReports;
  }

  /**
   * Flushes report output to disk.
   */
  public static synchronized void flush() {
    if (extentReports != null) {
      extentReports.flush();
    }
  }

  private static ExtentReports createInstance() {
    String reportDirectory = ConfigReader.get("reportPath", "test-output/extent-reports");
    Path directoryPath = Path.of(reportDirectory);
    try {
      Files.createDirectories(directoryPath);
    } catch (Exception exception) {
      throw new IllegalStateException("Unable to create report directory: " + reportDirectory, exception);
    }

    String reportPath = directoryPath.resolve("ExtentReport_" + DateTimeUtils.getCurrentDateTime()
        .replace(":", "-").replace(" ", "_") + ".html").toString();

    ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
    sparkReporter.config().setTheme(Theme.STANDARD);
    sparkReporter.config().setDocumentTitle(FrameworkConstants.DEFAULT_REPORT_TITLE);
    sparkReporter.config().setReportName(FrameworkConstants.DEFAULT_REPORT_NAME);

    ExtentReports reports = new ExtentReports();
    reports.attachReporter(sparkReporter);
    reports.setSystemInfo("Environment", "Demo");
    reports.setSystemInfo("Application URL", ConfigReader.get("url"));
    reports.setSystemInfo("Site Name", ConfigReader.get("siteName"));
    reports.setSystemInfo("Browser", ConfigReader.get("browser"));
    reports.setSystemInfo("Headless", String.valueOf(ConfigReader.getBoolean("headless")));
    return reports;
  }
}
