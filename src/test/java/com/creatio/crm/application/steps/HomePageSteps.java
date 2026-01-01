package com.creatio.crm.application.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import com.creatio.crm.application.elements.HomePageElements;

public class HomePageSteps extends HomePageElements {

//	public void verifyHomePageHeaderIsDisplayed() {
//		Assert.assertTrue(isElementDisplayed(homePageHeader));
//
//	}
	
	public HomePageSteps(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Verify whether the landing page is displayed.
	public void verifyApplicationLandingPageIsDisplayed() {
		waitForElement(applicationHubLink);
	}
	
	// Verify user profile icon is getting displayed
	public void verifyUserProfileIconIsDisplayed() {
		waitForElement(userProfileIcon);
	}

	// Click on user profile icon
	public void clickOnUserProfileIcon() {
		click(userProfileIcon);
	}
	
	// Click on logout button
	public void clickOnLogoutButton() {
		click(logoutButton);
	}
	
}
