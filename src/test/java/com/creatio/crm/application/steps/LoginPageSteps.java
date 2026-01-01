package com.creatio.crm.application.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory; 
import org.testng.Assert;

import com.creatio.crm.application.elements.LoginPageElements;

public class LoginPageSteps extends LoginPageElements {
	
//	public void verifyLoginPageIsDisplayed() {
//		Assert.assertTrue(isElementDisplayed(loginPageHeader));
//	}
//	
//	public void enterCredentials(String username, String password) {
//		enterText(usernameInputField, username);
//		enterText(passwordInputField, password);
//	}
//	
//	public void clickSignInButton() {
//		click(signInBtn);
//	}
	
	public LoginPageSteps(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	//Verify whether the login page is displayed.
	public void verifyLoginPageIsDisplayed() {
		waitForElement(loginPageHeader);
	}
	
	//Enter business email and password.
	public void enterCredentials(String businessEmail, String password) {
		waitForElement(bussinessEmailTextBox);
		enterText(bussinessEmailTextBox, businessEmail);
		enterText(passwordTextBox, password);
	}
	
	//Click on the login button.
	public void clickOnLoginButton() {
		waitForElement(loginButton);
		click(loginButton);
	}
	
	// Verify whether the forgot password link is displayed.
	public void verifyForgotPasswordLinkIsDisplayed() {
		waitForElement(forgotPasswordLink);
	}
	
	//Verify sign-up link is displayed.
	public void verifySignUpLinkIsDisplayed() {
		waitForElement(signUpLink);
	}
	
	//Verify social media links displayed within the login page.
	public void verifySocialMediaLinksAreDisplayed() {
		waitForElement(linkedInIcon);
		waitForElement(googleIcon);
	}
	
	//Click on sign-up link.
	public void clickOnSignUpLink() {
		waitForElement(signUpLink);
		click(signUpLink);
	}
	
	//Click on forgot password link.
	public void clickOnForgotPasswordLink() {
		waitForElement(forgotPasswordLink);
		click(forgotPasswordLink);
	}
	
	//Verify whether reset password confirmation is displayed
	public void verifyResetPasswordConfirmationIsDisplayed() {
		waitForElement(resetPasswordConfirmation);
	}
}
