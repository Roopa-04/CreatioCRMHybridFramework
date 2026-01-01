package com.creatio.crm.application.stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

import com.creatio.crm.application.steps.CookiesPageSteps;
import com.creatio.crm.application.steps.HomePageSteps;
import com.creatio.crm.application.steps.LoginPageSteps;
import com.creatio.crm.framework.base.BasePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.Before;

public class CookiesStepDefinitions {

	public CookiesPageSteps cookiesPage;
	public LoginPageSteps loginPage;
	public HomePageSteps homePage;

	@Given("Initialize all page classes")
	public void initializePages() {
		WebDriver driver = BasePage.getDriver();
		cookiesPage = new CookiesPageSteps(driver);
		loginPage = new LoginPageSteps(driver);
		homePage = new HomePageSteps(driver);
	}

	@Given("Launch the application")
	public void launchTheApplication() {
		loginPage.LaunchApplication();
	}

	@Then("Verify the cookies pop-up is displayed")
	public void verifyCookiesPopUpIsDisplayed() {
		cookiesPage.verifyCookiesPopupIsDisplayed();
	}

	@Then("^Verify the cookies pop-up content (.*)$")
	public void verifyCookiesPopupContent(String expContent) {
		cookiesPage.CookiesPopupContentMessage(expContent);
	}

	@Then("Verify cookies pop-up logos")
	public void verifyCookiesPopupLogos() {
		cookiesPage.verifyCookiesPopupLogos();
	}

	@Then("Verify cookies pop-up selection buttons")
	public void verifyCookiesPopupSelectionButtons() {
		cookiesPage.verifyCookieSelectionButtons();
	}

	@Then("Verify cookies pop-up preferences switch buttons")
	public void verifyCookiePreferenceSwitchButtons() {
		cookiesPage.verifyCookiePreferenceSwitchButtons();
	}

	@Then("Verify show details link is available")
	public void verifyShowDetailsLink() {
		cookiesPage.verifyShowDetailsLink();
	}

	@When("User clicks on show details link")
	public void clickOnShowDetails() {
		cookiesPage.clickOnShowDetailsLink();
	}

	@Then("Verify the cookies pop-up expanded view")
	public void verifyCookiesPopupExpandedView() {
		cookiesPage.verifyCookiesPopupExpandedViewIsDisplayed();
	}

	@When("User clicks on {string} button")
	public void userClickOnSelectionButton(String buttonName) {
		cookiesPage.clickOnCookiesSelectionButton(buttonName);
	}

	@Then("Cookies pop-up should be closed")
	public void cookiesPopUpShouldBeClosed() {
		cookiesPage.verifyCookiesPopupIsDisappeared();
	}

}