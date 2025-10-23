package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.DriverManager;

public class Login {
	
	public Login() {
		
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	@FindBy(xpath = "//input[@data-qa='signup-name']")
	WebElement signUpName;
	
	@FindBy(xpath = "//input[@data-qa='signup-email']")
	WebElement signUpEmail;
	
	@FindBy(xpath = "//button[text()='Signup']")
	WebElement signUpButton;
	
	public Login enterNameOnSignUpField(String name) {
		signUpName.sendKeys(name);
		return this;
	}
	
	public Login enterEmailOnSignEmailField(String email) {
		signUpEmail.sendKeys(email);
		return this;
	}
	
	public SignUp clickOnSignUpButton() {
		signUpButton.click();
		return new SignUp();
	}

}
