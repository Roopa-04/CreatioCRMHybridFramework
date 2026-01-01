package com.creatio.crm.application.steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.creatio.crm.application.elements.SignUpPageElements;

public class SignUpPageSteps extends SignUpPageElements {
	
	public SignUpPageSteps(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Verify whether the landing page is displayed.
	public void verifyApplicationSignUpPageIsDisplayed() {
		waitForElement(createFreeAccountHeader);
	}
	

}
