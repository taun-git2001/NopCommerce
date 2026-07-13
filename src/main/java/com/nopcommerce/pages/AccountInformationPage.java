package com.nopcommerce.pages;

import com.nopcommerce.base.BasePage;
import com.nopcommerce.utils.ConfigReader;
import org.openqa.selenium.By;

/**
 * Page object for the Automation Exercise account information and confirmation pages.
 */
public class AccountInformationPage extends BasePage {

  private static final By GENDER_MR = By.cssSelector("input[value='Mr']");
  private static final By PASSWORD = By.cssSelector("input[data-qa='password']");
  private static final By DAYS = By.cssSelector("select[data-qa='days']");
  private static final By MONTHS = By.cssSelector("select[data-qa='months']");
  private static final By YEARS = By.cssSelector("select[data-qa='years']");
  private static final By FIRST_NAME = By.cssSelector("input[data-qa='first_name']");
  private static final By LAST_NAME = By.cssSelector("input[data-qa='last_name']");
  private static final By ADDRESS = By.cssSelector("input[data-qa='address']");
  private static final By COUNTRY = By.cssSelector("select[data-qa='country']");
  private static final By STATE = By.cssSelector("input[data-qa='state']");
  private static final By CITY = By.cssSelector("input[data-qa='city']");
  private static final By ZIPCODE = By.cssSelector("input[data-qa='zipcode']");
  private static final By MOBILE_NUMBER = By.cssSelector("input[data-qa='mobile_number']");
  private static final By CREATE_ACCOUNT_BUTTON = By.cssSelector("button[data-qa='create-account']");
  private static final By ACCOUNT_CREATED_HEADING = By.cssSelector("h2[data-qa='account-created']");
  private static final By CONTINUE_BUTTON = By.cssSelector("a[data-qa='continue-button']");
  private static final By ACCOUNT_DELETED_HEADING = By.cssSelector("h2[data-qa='account-deleted']");

  /**
   * Verifies that the account information page is displayed.
   */
  public void verifyAccountInformationPageLoaded() {
    verifyPageTitleContains(ConfigReader.get("accountInformationPageTitle"));
    verifyElementDisplayed(PASSWORD, "Password field should be displayed");
    verifyElementDisplayed(CREATE_ACCOUNT_BUTTON, "Create Account button should be displayed");
  }

  /**
   * Fills mandatory account information fields.
   *
   * @param password     account password
   * @param firstName    first name
   * @param lastName     last name
   * @param address      address
   * @param state        state
   * @param city         city
   * @param zipCode      zip code
   * @param mobileNumber mobile number
   * @return current {@link AccountInformationPage}
   */
  public AccountInformationPage fillMandatoryAccountDetails(String password, String firstName, String lastName,
      String address, String state, String city, String zipCode, String mobileNumber) {
    click(GENDER_MR);
    type(PASSWORD, password);
    selectByVisibleText(DAYS, "1");
    selectByVisibleText(MONTHS, "January");
    selectByVisibleText(YEARS, "2000");
    type(FIRST_NAME, firstName);
    type(LAST_NAME, lastName);
    type(ADDRESS, address);
    selectByVisibleText(COUNTRY, "India");
    type(STATE, state);
    type(CITY, city);
    type(ZIPCODE, zipCode);
    type(MOBILE_NUMBER, mobileNumber);
    return this;
  }

  /**
   * Submits the account information form.
   *
   * @return current {@link AccountInformationPage}
   */
  public AccountInformationPage submitAccountInformation() {
    scrollIntoView(CREATE_ACCOUNT_BUTTON);
    click(CREATE_ACCOUNT_BUTTON);
    return this;
  }

  /**
   * Verifies successful account creation message.
   */
  public void verifyAccountCreated() {
    verifyTextContains(ACCOUNT_CREATED_HEADING, ConfigReader.get("accountCreatedMessage"));
  }

  /**
   * Continues to the home page after account creation.
   *
   * @return current {@link AccountInformationPage}
   */
  public AccountInformationPage continueToHomePage() {
    click(CONTINUE_BUTTON);
    return this;
  }

  /**
   * Verifies successful account deletion message.
   */
  public void verifyAccountDeleted() {
    verifyTextContains(ACCOUNT_DELETED_HEADING, ConfigReader.get("accountDeletedMessage"));
  }
}
