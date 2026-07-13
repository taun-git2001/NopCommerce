package com.nopcommerce.pages;

import com.nopcommerce.base.BasePage;
import com.nopcommerce.utils.ConfigReader;
import org.openqa.selenium.By;

/**
 * Page object for the Automation Exercise login section.
 */
public class LoginPage extends BasePage {

  private static final By LOGIN_EMAIL = By.cssSelector("input[data-qa='login-email']");
  private static final By LOGIN_PASSWORD = By.cssSelector("input[data-qa='login-password']");
  private static final By LOGIN_BUTTON = By.cssSelector("button[data-qa='login-button']");

  /**
   * Verifies that the login page is displayed.
   */
  public void verifyLoginPageLoaded() {
    verifyPageTitleContains(ConfigReader.get("signupLoginPageTitle"));
    verifyElementDisplayed(LOGIN_EMAIL, "Login email field should be displayed");
    verifyElementDisplayed(LOGIN_PASSWORD, "Login password field should be displayed");
    verifyElementDisplayed(LOGIN_BUTTON, "Login button should be displayed");
  }

  /**
   * Logs in with the provided credentials.
   *
   * @param email    registered email
   * @param password account password
   * @return {@link HomePage}
   */
  public HomePage login(String email, String password) {
    type(LOGIN_EMAIL, email);
    type(LOGIN_PASSWORD, password);
    click(LOGIN_BUTTON);
    logger.info("Logged in with email: {}", email);
    return new HomePage();
  }

  /**
   * Logs in using credentials from configuration.
   *
   * @return {@link HomePage}
   */
  public HomePage loginWithConfiguredCredentials() {
    return login(ConfigReader.get("loginEmail"), ConfigReader.get("loginPassword"));
  }
}
