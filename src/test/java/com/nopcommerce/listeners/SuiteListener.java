package com.nopcommerce.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ISuite;
import org.testng.ISuiteListener;

/**
 * Suite-level listener for lifecycle logging.
 */
public class SuiteListener implements ISuiteListener {

  private static final Logger LOGGER = LogManager.getLogger(SuiteListener.class);

  @Override
  public void onStart(ISuite suite) {
    LOGGER.info("Suite execution started: {}", suite.getName());
  }

  @Override
  public void onFinish(ISuite suite) {
    LOGGER.info("Suite execution finished: {} | Passed: {} | Failed: {} | Skipped: {}",
        suite.getName(),
        suite.getResults().values().stream().mapToLong(result -> result.getTestContext().getPassedTests().size()).sum(),
        suite.getResults().values().stream().mapToLong(result -> result.getTestContext().getFailedTests().size()).sum(),
        suite.getResults().values().stream().mapToLong(result -> result.getTestContext().getSkippedTests().size()).sum());
  }
}
