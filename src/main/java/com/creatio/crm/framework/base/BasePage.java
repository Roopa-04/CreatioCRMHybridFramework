package com.creatio.crm.framework.base;

import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

import com.creatio.crm.framework.utilities.PropUtil;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class BasePage {
	
	private static WebDriver driver;
	Properties prop = PropUtil.readData("Config.properties");
	
	//Common method to launch the browser sessions
	@Before(order=1)
	public void setupBrowser() {
		String browserName = prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if(browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if(browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			Assert.fail("Invalid browser name provided: " + browserName);
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	//Common method to close the browser sessions
	@After(order=0)
	public void tearDownBrowser() {
		if(driver != null) {
			driver.quit();
		}
	}
	
	//Common method to report the failure details
	@After(order=1) //Executes first
	public void reportFailure(Scenario scenario) {
		if(scenario.isFailed()) {
			byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			scenario.attach(screenshot, "image/png", scenario.getName());
		}

	}
	
	//Common method to share the driver details with all other classes
	public static WebDriver getDriver() {
		return driver;
	}
	
	//Common method to update the driver details
	public static void setDriver(WebDriver driverRef) {
		driver = driverRef;
	}

}
