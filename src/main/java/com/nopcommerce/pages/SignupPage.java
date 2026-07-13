package com.nopcommerce.pages;

import com.nopcommerce.base.BasePage;
import com.nopcommerce.utils.ConfigReader;
import org.openqa.selenium.By;

/**
 * Page object for the Automation Exercise signup section on the login page.
 */
public class SignupPage extends BasePage {

  private static final By SIGNUP_NAME = By.cssSelector("input[data-qa='signup-name']");
  private static final By SIGNUP_EMAIL = By.cssSelector("input[data-qa='signup-email']");
  private static final By SIGNUP_BUTTON = By.cssSelector("button[data-qa='signup-button']");

  /**
   * Verifies that the signup section is displayed.
   */
  public void verifySignupPageLoaded() {
    verifyPageTitleContains(ConfigReader.get("signupLoginPageTitle"));
    verifyElementDisplayed(SIGNUP_NAME, "Signup name field should be displayed");
    verifyElementDisplayed(SIGNUP_EMAIL, "Signup email field should be displayed");
  }

  /**
   * Starts signup with name and email.
   *
   * @param name  full name
   * @param email email address
   * @return {@link AccountInformationPage}
   */
  public AccountInformationPage startSignup(String name, String email) {
    type(SIGNUP_NAME, name);
    type(SIGNUP_EMAIL, email);
    click(SIGNUP_BUTTON);
    logger.info("Started signup for email: {}", email);
    return new AccountInformationPage();
  }
}
