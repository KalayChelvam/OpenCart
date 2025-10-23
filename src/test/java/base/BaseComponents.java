package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.DriverManager;

public class BaseComponents {
	
	public WebDriver driver;
	
	@BeforeMethod
	public void initializeBrowser() {
		DriverManager.setDriver("chrome");
		driver = DriverManager.getDriver();
		driver.get("https://automationexercise.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}
	
	@AfterMethod
	public void quitBrowser() {
		DriverManager.quitDriver();
	}


}
