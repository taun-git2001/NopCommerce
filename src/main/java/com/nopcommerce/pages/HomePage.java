package com.nopcommerce.pages;

import com.nopcommerce.base.BasePage;
import com.nopcommerce.utils.ConfigReader;
import org.openqa.selenium.By;

/**
 * Page object for the Automation Exercise home page.
 */
public class HomePage extends BasePage {

  private static final By LOGO = By.cssSelector("img[alt='Website for automation practice']");
  private static final By SIGNUP_LOGIN_LINK = By.cssSelector("a[href='/login']");
  private static final By DELETE_ACCOUNT_LINK = By.cssSelector("a[href='/delete_account']");
  private static final By LOGOUT_LINK = By.cssSelector("a[href='/logout']");
  private static final By LOGGED_IN_USER = By.xpath("//*[contains(text(),'Logged in as')]");

  /**
   * Opens the home page.
   *
   * @return current {@link HomePage}
   */
  public HomePage openHomePage() {
    openApplication();
    return this;
  }

  /**
   * Verifies that the home page loaded successfully.
   */
  public void verifyHomePageLoaded() {
    verifyPageTitleContains(ConfigReader.get("homePageTitle"));
    verifyElementDisplayed(LOGO, "Home page logo should be displayed");
  }

  /**
   * Verifies that the home page title is correct.
   */
  public void verifyHomePageTitle() {
    verifyPageTitleContains(ConfigReader.get("homePageTitle"));
  }

  /**
   * Verifies that the site logo is displayed.
   */
  public void verifyLogoDisplayed() {
    verifyElementDisplayed(LOGO, "Automation Exercise logo should be displayed");
  }

  /**
   * Navigates to the login page.
   *
   * @return {@link LoginPage}
   */
  public LoginPage clickSignupLoginLink() {
    click(SIGNUP_LOGIN_LINK);
    logger.info("Clicked Signup / Login link");
    return new LoginPage();
  }

  /**
   * Verifies that the configured user is logged in.
   */
  public void verifyLoggedInAsConfiguredUser() {
    String expectedUser = ConfigReader.get("loggedInUserName");
    verifyTextContains(LOGGED_IN_USER, "Logged in as " + expectedUser);
  }

  /**
   * Logs out the currently signed-in user.
   *
   * @return current {@link HomePage}
   */
  public HomePage logout() {
    click(LOGOUT_LINK);
    logger.info("Clicked Logout link");
    return this;
  }

  /**
   * Verifies that the user is logged out.
   */
  public void verifyUserLoggedOut() {
    verifyElementDisplayed(SIGNUP_LOGIN_LINK, "Signup / Login link should be displayed after logout");
  }

  /**
   * Deletes the currently logged-in account.
   *
   * @return current {@link HomePage}
   */
  public HomePage deleteAccount() {
    click(DELETE_ACCOUNT_LINK);
    logger.info("Clicked Delete Account link");
    return this;
  }

  /**
   * Verifies that delete account link is visible for signed-in users.
   */
  public void verifyDeleteAccountLinkDisplayed() {
    verifyElementDisplayed(DELETE_ACCOUNT_LINK, "Delete Account link should be displayed after signup");
  }
}
