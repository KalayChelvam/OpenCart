package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.DriverManager;

public class Home {
	
	public Home() {
		
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	@FindBy(xpath = "//a[text()=' Signup / Login']")
	WebElement signUpLink;
	
	public Login clickOnSignUpLink() {
		signUpLink.click();
		return new Login();
	}
}
