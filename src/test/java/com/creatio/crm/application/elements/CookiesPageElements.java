package com.creatio.crm.application.elements;

import org.openqa.selenium.By; 
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class CookiesPageElements extends WebCommons {
	
	//public WebElement cookiesPopupHeader = driver.findElement(By.xpath("//div[@class='cookie-popup__header']"));
	//public WebElement acceptAllCookiesBtn = driver.findElement(By.xpath("//button[@class='cookie-popup__accept-all-button']"));
	//public WebElement denyCookiesBtn = driver.findElement(By.xpath("//button[@class='cookie-popup__deny-button']"));
	
	@FindBy(xpath = "//div[@id='CybotCookiebotDialogBodyContentTitle']")
	public WebElement cookiesHeader;
	
	@FindBy(xpath = "//div[@id='CybotCookiebotDialogBodyContentText']")
	public WebElement cookiesContent;
	
	@FindBy(xpath = "//button[@id='CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll']")
	public WebElement allowAllButton;
	
	@FindBy(xpath = "//button[@id='CybotCookiebotDialogBodyLevelButtonLevelOptinAllowallSelection']")
	public WebElement allowSelectionButtonn;
	
	@FindBy(xpath = "//button[@id='CybotCookiebotDialogBodyButtonDecline']")
	public WebElement denyButton;
	
	@FindBy(xpath = "//input[@id='CybotCookiebotDialogBodyLevelButtonNecessary']")
	public WebElement necessarySwitchButton;
	
	public By necessarySwitchButtonBy = By.xpath("//input[@id='CybotCookiebotDialogBodyLevelButtonNecessary']");

	@FindBy(xpath = "//input[@id='CybotCookiebotDialogBodyLevelButtonPreferences']")
	public WebElement preferencesSwitchButton;
	
	public By preferencesSwitchButtonBy = By.xpath("//input[@id='CybotCookiebotDialogBodyLevelButtonPreferences']");
		
	@FindBy(xpath = "//input[@id='CybotCookiebotDialogBodyLevelButtonStatistics']")
	public WebElement statisticsSwitchButton;
	
	public By statisticsSwitchButtonBy = By.xpath("//input[@id='CybotCookiebotDialogBodyLevelButtonStatistics']");
	
	@FindBy(xpath = "//input[@id='CybotCookiebotDialogBodyLevelButtonMarketing']")
	public WebElement marketingSwitchButton;
	
	public By marketingSwitchButtonBy = By.xpath("//input[@id='CybotCookiebotDialogBodyLevelButtonMarketing']");

	@FindBy(xpath = "//a[@id='CybotCookiebotDialogBodyEdgeMoreDetailsLink']")
	public WebElement showDetailsLink;
	
	@FindBy(xpath = "//img[@id='CybotCookiebotDialogPoweredbyImage']")
	public WebElement creatioLogo;
	
	@FindBy(xpath = "//a[@id='CybotCookiebotDialogPoweredbyCybot']")
	public WebElement cookieBotLogo;
	
	@FindBy(xpath = "//a[@id='CybotCookiebotDialogNavDetails']")
	public WebElement cookiesPopupExpandedView;
	
}
