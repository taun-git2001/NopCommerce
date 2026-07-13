package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.listeners.RetryAnalyzer;
import com.nopcommerce.pages.HomePage;
import com.nopcommerce.pages.LoginPage;
import org.testng.annotations.Test;

/**
 * Test cases for user login and logout on Automation Exercise.
 */
public class LoginLogoutTest extends BaseTest {

  @Test(retryAnalyzer = RetryAnalyzer.class,
      description = "Login with configured credentials, verify logged-in user, and logout")
  public void verifyLoginAndLogoutFlow() {
    HomePage homePage = new HomePage();

    logStep("Open Automation Exercise home page");
    homePage.openHomePage();
    homePage.verifyHomePageLoaded();

    logStep("Navigate to login page");
    LoginPage loginPage = homePage.clickSignupLoginLink();
    loginPage.verifyLoginPageLoaded();

    logStep("Login with configured credentials");
    homePage = loginPage.loginWithConfiguredCredentials();

    logStep("Verify user is logged in");
    homePage.verifyLoggedInAsConfiguredUser();

    logStep("Logout from application");
    homePage.logout();

    logStep("Verify user is logged out");
    homePage.verifyUserLoggedOut();
  }
}
