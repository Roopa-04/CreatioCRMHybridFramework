package com.creatio.crm.application.elements;

import org.openqa.selenium.By; 
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class HomePageElements extends WebCommons  {

//	public WebElement homePageHeader = driver.findElement(By.xpath("//div[@class='home-page__header']"));
	
	@FindBy(xpath = "//span[text()='Application Hub']")
	public WebElement applicationHubLink;
	
	@FindBy(xpath = "//span[text()='Users']")
	public WebElement usersLink;
	
	@FindBy(xpath = "//ts-contact-photo")
	public WebElement userProfileIcon;
	
	@FindBy(xpath = "//span[text()='Log out']")
	public WebElement logoutButton;
}
