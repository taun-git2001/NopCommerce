package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.listeners.RetryAnalyzer;
import com.nopcommerce.pages.HomePage;
import org.testng.annotations.Test;

/**
 * Test cases for the Automation Exercise home page.
 */
public class HomePageTest extends BaseTest {

  @Test(retryAnalyzer = RetryAnalyzer.class,
      description = "Validate home page loads successfully with correct title and logo")
  public void verifyHomePageLoadsSuccessfully() {
    HomePage homePage = new HomePage();

    logStep("Open Automation Exercise home page");
    homePage.openHomePage();

    logStep("Verify home page loaded successfully");
    homePage.verifyHomePageLoaded();

    logStep("Verify home page title is correct");
    homePage.verifyHomePageTitle();

    logStep("Verify logo is displayed");
    homePage.verifyLogoDisplayed();
  }
}
