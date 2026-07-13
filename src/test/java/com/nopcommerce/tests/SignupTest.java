package com.nopcommerce.tests;

import com.nopcommerce.base.BaseTest;
import com.nopcommerce.listeners.RetryAnalyzer;
import com.nopcommerce.pages.AccountInformationPage;
import com.nopcommerce.pages.HomePage;
import com.nopcommerce.pages.LoginPage;
import com.nopcommerce.pages.SignupPage;
import com.nopcommerce.utils.RandomDataUtils;
import org.testng.annotations.Test;

/**
 * Test cases for user signup on Automation Exercise.
 */
public class SignupTest extends BaseTest {

  @Test(retryAnalyzer = RetryAnalyzer.class,
      description = "Signup a new user with dynamically generated data and delete account")
  public void verifyUserSignupFlow() {
    String firstName = RandomDataUtils.generateFirstName();
    String lastName = RandomDataUtils.generateLastName();
    String fullName = firstName + " " + lastName;
    String email = RandomDataUtils.generateUniqueEmail();
    String password = "Pass@" + RandomDataUtils.generateRandomString(8);

    HomePage homePage = new HomePage();
    logStep("Open Automation Exercise home page");
    homePage.openHomePage();
    homePage.verifyHomePageLoaded();

    logStep("Navigate to signup page");
    LoginPage loginPage = homePage.clickSignupLoginLink();
    loginPage.verifyLoginPageLoaded();
    SignupPage signupPage = new SignupPage();
    signupPage.verifySignupPageLoaded();

    logStep("Start signup with unique email: " + email);
    AccountInformationPage accountInformationPage = signupPage.startSignup(fullName, email);
    accountInformationPage.verifyAccountInformationPageLoaded();

    logStep("Fill mandatory account information");
    accountInformationPage.fillMandatoryAccountDetails(
        password,
        firstName,
        lastName,
        "123 Automation Street",
        "Karnataka",
        "Bengaluru",
        "560001",
        "9876543210");

    logStep("Submit account information");
    accountInformationPage.submitAccountInformation();

    logStep("Validate account created message");
    accountInformationPage.verifyAccountCreated();

    logStep("Continue to home page and delete account");
    accountInformationPage.continueToHomePage();
    homePage.verifyDeleteAccountLinkDisplayed();
    homePage.deleteAccount();
    accountInformationPage.verifyAccountDeleted();
  }
}
