package com.nopcommerce.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.nopcommerce.reports.ExtentReportManager;
import com.nopcommerce.utils.ConfigReader;
import com.nopcommerce.utils.ScreenshotUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * TestNG listener for logging, reporting, and screenshot capture.
 */
public class TestListener implements ITestListener {

  private static final Logger LOGGER = LogManager.getLogger(TestListener.class);
  private static final ThreadLocal<ExtentTest> EXTENT_TEST = new ThreadLocal<>();
  private static final ConcurrentHashMap<String, ExtentTest> TEST_MAP = new ConcurrentHashMap<>();

  /**
   * Returns the Extent test associated with the current thread.
   *
   * @return current extent test
   */
  public static ExtentTest getExtentTest() {
    return EXTENT_TEST.get();
  }

  @Override
  public void onStart(ITestContext context) {
    LOGGER.info("Test suite started: {}", context.getName());
  }

  @Override
  public void onFinish(ITestContext context) {
    ExtentReportManager.flush();
    LOGGER.info("Test suite finished: {}", context.getName());
  }

  @Override
  public void onTestStart(ITestResult result) {
    ExtentReports extent = ExtentReportManager.getInstance();
    String testName = result.getMethod().getMethodName();
    ExtentTest extentTest = extent.createTest(testName);
    EXTENT_TEST.set(extentTest);
    TEST_MAP.put(getTestKey(result), extentTest);
    LOGGER.info("Test started: {}", testName);
    extentTest.info("Browser: " + ConfigReader.get("browser"));
  }

  @Override
  public void onTestSuccess(ITestResult result) {
    String testName = result.getMethod().getMethodName();
    getExtentTestForResult(result).log(Status.PASS, "Test passed");
    LOGGER.info("Test passed: {} | Duration: {} ms", testName, getDuration(result));

    if (ConfigReader.getBoolean("takeScreenshotOnPass")) {
      attachScreenshot(result, "Pass");
    }
  }

  @Override
  public void onTestFailure(ITestResult result) {
    String testName = result.getMethod().getMethodName();
    Throwable throwable = result.getThrowable();
    getExtentTestForResult(result).log(Status.FAIL, throwable);
    LOGGER.error("Test failed: {} | Duration: {} ms", testName, getDuration(result), throwable);

    if (ConfigReader.getBoolean("takeScreenshotOnFail")) {
      attachScreenshot(result, "Failure");
    }
  }

  @Override
  public void onTestSkipped(ITestResult result) {
    String testName = result.getMethod().getMethodName();
    getExtentTestForResult(result).log(Status.SKIP, "Test skipped");
    LOGGER.warn("Test skipped: {} | Duration: {} ms", testName, getDuration(result));
  }

  private void attachScreenshot(ITestResult result, String statusLabel) {
    String screenshotPath = ScreenshotUtils.captureScreenshot(result.getMethod().getMethodName());
    if (screenshotPath != null) {
      getExtentTestForResult(result).addScreenCaptureFromPath(screenshotPath, statusLabel + " screenshot");
    }
  }

  private ExtentTest getExtentTestForResult(ITestResult result) {
    ExtentTest extentTest = TEST_MAP.get(getTestKey(result));
    return extentTest != null ? extentTest : getExtentTest();
  }

  private String getTestKey(ITestResult result) {
    return result.getTestClass().getName() + "." + result.getMethod().getMethodName() + "#" + result.getMethod().getCurrentInvocationCount();
  }

  private long getDuration(ITestResult result) {
    return result.getEndMillis() - result.getStartMillis();
  }
}
