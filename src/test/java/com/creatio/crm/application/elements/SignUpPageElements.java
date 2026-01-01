package com.creatio.crm.application.elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class SignUpPageElements extends WebCommons  {
	
	@FindBy(xpath = "//mat-horizontal-stepper//div[@role='tabpanel'][1]//div[text()='Create a free account']")
	public WebElement createFreeAccountHeader;

}
