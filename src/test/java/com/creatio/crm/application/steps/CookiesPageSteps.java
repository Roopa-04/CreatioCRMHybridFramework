package com.creatio.crm.application.steps;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.creatio.crm.application.elements.CookiesPageElements;

public class CookiesPageSteps extends CookiesPageElements {

	public CookiesPageSteps(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Method to verify cookies popup is getting displayed.
	public void verifyCookiesPopupIsDisplayed() {
		waitForElement(cookiesHeader);
	}

	// Verify Cookies Pop-up Content message.
	public void CookiesPopupContentMessage(String expectedMessage) {
		waitForElement(cookiesContent);
		String actualMessage = getElementText(cookiesContent);
		Assert.assertEquals(actualMessage, expectedMessage, "Cookies popup content message does not match the expected message.");
	}

	// Verify cookie pop-up logos.
	public void verifyCookiesPopupLogos() {
		waitForElement(creatioLogo);
		Assert.assertTrue(isElementDisplayed(creatioLogo), "Creatio logo is not displayed on cookies popup.");
		waitForElement(cookieBotLogo);
		Assert.assertTrue(isElementDisplayed(cookieBotLogo), "Cookiebot logo is not displayed on cookies popup.");
	}

	// Verify Cookie Selection buttons displayed on the Cookies popup.
	public void verifyCookieSelectionButtons() {
		waitForElement(allowAllButton);
		Assert.assertTrue(isElementDisplayed(allowAllButton), "Allow All button is not displayed on cookies popup.");
		waitForElement(allowSelectionButtonn);
		Assert.assertTrue(isElementDisplayed(allowSelectionButtonn), "Allow Selection button is not displayed on cookies popup.");
		waitForElement(denyButton);
		Assert.assertTrue(isElementDisplayed(denyButton), "Deny button is not displayed on cookies popup.");
	}

	//Verify Cookie Preference Switch buttons displayed on the Cookies popup.
	public void verifyCookiePreferenceSwitchButtons() {
		waitForElement(necessarySwitchButtonBy);
		waitForElement(preferencesSwitchButtonBy);
		waitForElement(statisticsSwitchButtonBy);
		waitForElement(marketingSwitchButtonBy);
	}

	//Verify Show Details link on the Cookies popup.
	public void verifyShowDetailsLink() {
		waitForElement(showDetailsLink);
		Assert.assertTrue(isElementDisplayed(showDetailsLink), "Show Details link is not displayed on cookies popup.");
	}

	//Click on Show Details link to expand the Cookies popup.
	public void clickOnShowDetailsLink() {
		waitForElement(showDetailsLink);
		click(showDetailsLink);
	}

	//Verify Cookies Pop-up expanded view is displayed.
	public void verifyCookiesPopupExpandedViewIsDisplayed() {
		waitForElement(cookiesPopupExpandedView);
		Assert.assertTrue(isElementDisplayed(cookiesPopupExpandedView), "Cookies popup expanded view is not displayed after clicking on Show Details link.");
	}

	//Click on cookies selection buttons
	public void clickOnCookiesSelectionButton(String buttonName) {
		switch (buttonName.toLowerCase()) {
			case "allow all":
				waitForElement(allowAllButton);
				click(allowAllButton);
				break;
			case "allow selection":
				waitForElement(allowSelectionButtonn);
				click(allowSelectionButtonn);
				break;
			case "deny":
				waitForElement(denyButton);
				click(denyButton);
				break;
			default:
				throw new IllegalArgumentException("Invalid button name provided: " + buttonName);
		}
	}

	// Verify the cookies pop-up is disappeared from the page.
	public void verifyCookiesPopupIsDisappeared() {
		waitForElementToDisappear(cookiesHeader);
	}

}