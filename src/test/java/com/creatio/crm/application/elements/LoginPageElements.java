package com.creatio.crm.application.elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.creatio.crm.framework.web.commons.WebCommons;

public class LoginPageElements extends WebCommons {
	
//	public WebElement loginPageHeader = driver.findElement(By.xpath("//div[@class='login-page__header']"));
//	public WebElement usernameInputField = driver.findElement(By.xpath("//input[@name='username']"));
//	public WebElement passwordInputField = driver.findElement(By.xpath("//input[@name='password']"));
//	public WebElement signInBtn = driver.findElement(By.xpath("//button[@class='login-page__login-button']"));
	
	@FindBy(xpath = "//span[text()='LOG IN TO YOUR ACCOUNT']")
	public WebElement loginPageHeader;
	
	@FindBy(xpath = "//input[@aria-label='Business email']")
	public WebElement bussinessEmailTextBox;
	
	@FindBy(xpath = "//a[@class='forgot-password-link']")
	public WebElement forgotPasswordLink;
	
	@FindBy(xpath = "//input[@aria-label='Password']")
	public WebElement passwordTextBox;
	
	@FindBy(xpath = "//span[text()=' LOG IN ']")
	public WebElement loginButton;
	
	@FindBy(xpath = "//img[@class='icon-LinkedIn']")
	public WebElement linkedInIcon;
	
	@FindBy(xpath = "//img[@class='icon-google']")
	public WebElement googleIcon;
	
	@FindBy(xpath = "//span[@class='login-question']")
	public WebElement signUpHeader;
	
	@FindBy(xpath = "//span[text()=' SIGN UP ']")
	public WebElement signUpLink;
	
	@FindBy(xpath = "//div[@class='reset-password-confirmation-alm']")
	public WebElement resetPasswordConfirmation;
	
}
