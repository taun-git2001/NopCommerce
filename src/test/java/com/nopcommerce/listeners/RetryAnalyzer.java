package com.nopcommerce.listeners;

import com.nopcommerce.utils.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retries failed tests based on configured retry count.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

  private int retryCount = 0;

  @Override
  public boolean retry(ITestResult result) {
    int maxRetryCount = ConfigReader.getInt("retryCount");
    if (retryCount < maxRetryCount) {
      retryCount++;
      return true;
    }
    return false;
  }
}
