package com.creatio.crm.application.stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

import com.creatio.crm.application.steps.CookiesPageSteps;
import com.creatio.crm.application.steps.HomePageSteps;
import com.creatio.crm.application.steps.LoginPageSteps;
import com.creatio.crm.application.steps.SignUpPageSteps;
import com.creatio.crm.framework.base.BasePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDefinitions {

	public CookiesPageSteps cookiesPage;
	public LoginPageSteps loginPage;
	public HomePageSteps homePage;
	public SignUpPageSteps signUpPage;

	@Given("Initialize all page classes")
	public void initializePages() {
		WebDriver driver = BasePage.getDriver();
		cookiesPage = new CookiesPageSteps(driver);
		loginPage = new LoginPageSteps(driver);
		homePage = new HomePageSteps(driver);
		signUpPage = new SignUpPageSteps(driver);
	}

	@Then("Login page should be displayed")
	public void verifyLoginPage() {
		loginPage.verifyLoginPageIsDisplayed();
	}

	@When("^User enters valid (.*) and (.*)$") // Treats as testdata
	public void userEnterCredentials(String username, String password) {
		loginPage.enterCredentials(username, password);
	}

	@When("Click on Login button")
	public void clickOnLoginButton() {
		loginPage.clickOnLoginButton();
	}

	@Then("Application landing page should be displayed")
	public void verifyApplicationLandingPage() {
		homePage.verifyApplicationLandingPageIsDisplayed();
	}

	@When("User clicks on user profile icon")
	public void clickOnProfileIcon() {
		homePage.clickOnUserProfileIcon();
	}

	@When("User clicks on Logout button")
	public void clickOnLogoutButton() {
		homePage.clickOnLogoutButton();
	}

	@Then("User should be logged out successfully and Login page should be displayed")
	public void verifyLogoutSuccessful() {
		loginPage.verifyLoginPageIsDisplayed();
	}

	@When("User clicks on Sign Up link")
	public void clickOnSignUpLink() {
		loginPage.clickOnSignUpLink();
	}

	@Then("Verify Sign Up page is displayed")
	public void verifySignUpPage() {
		signUpPage.verifyApplicationSignUpPageIsDisplayed();
	}

	@Then("Social media links should be displayed")
	public void verifySocialMediaLinks() {
		loginPage.verifySocialMediaLinksAreDisplayed();
	}

	@When("User enters {string} in the email field")
	public void userEnterEmail(String email) {
		loginPage.enterCredentials(email, "");
	}
	
	@When("User clicks on Forgot your password link")
	public void clickOnResetPassword() {
		loginPage.clickOnForgotPasswordLink();
	}

	@Then("Verify Reset Password page is displayed")
	public void verifyPasswordResetPage() {
		loginPage.verifyResetPasswordConfirmationIsDisplayed();
	}
	
}
