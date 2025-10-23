package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utils.DriverManager;

public class SignUp {
	
	public SignUp() {
		
		PageFactory.initElements(DriverManager.getDriver(), this);
	}
	
	@FindBy(id = "id_gender1")
	WebElement genderRadioButton;
	
	@FindBy(id = "password")
	WebElement passwordField;
	
	@FindBy(id = "days")
	WebElement daysDropdown;
	
	@FindBy(id = "months")
	WebElement monthsDropdown;
	
	@FindBy(id = "years")
	WebElement yearsDropdown;
	
	@FindBy(id = "first_name")
	WebElement firstNameField;
	
	@FindBy(id = "last_name")
	WebElement lastNameField;
	
	@FindBy(id = "address1")
	WebElement addressOneField;
	
	@FindBy(id = "country")
	WebElement countryField;
	
	@FindBy(id = "state")
	WebElement stateField;
	
	@FindBy(id = "city")
	WebElement cityField;
	
	@FindBy(id = "zipcode")
	WebElement zipcodeField;
	
	@FindBy(id = "mobile_number")
	WebElement mobileNumberField;
	
	@FindBy(xpath = "//button[text()='Create Account']")
	WebElement createAccountButton;
	
	@FindBy(linkText = "Continue")
	WebElement continueButton;
	
	@FindBy(id = "days")
	WebElement day;
	
	@FindBy(id = "months")
	WebElement month;
	
	@FindBy(id = "years")
	WebElement year;
	
	@FindBy(id = "country")
	WebElement cont;
	
	public SignUp clickOnGenderRadioButton() {
		genderRadioButton.click();
		return this;
	}
	
	public SignUp enterPassword(String password) {
		passwordField.clear();
		passwordField.sendKeys(password);
		return this;
	}
	
	public SignUp selectDayFromCalendarDropdown() {
		WebElement calendarDays = day;
		Select dayDropdown = new Select(calendarDays);
		dayDropdown.selectByValue("23");
		return this;
	}
	
	public SignUp selectMonthFromCalendarDropdown() {
		WebElement calendarMonth = month;
		Select monthDropdown = new Select(calendarMonth);
		monthDropdown.selectByContainsVisibleText("January");
		return this;
	}

	public SignUp selectYearFromCalendarDropdown() {
		WebElement calendarYear = year;
		Select YearDropdown = new Select(calendarYear);
		YearDropdown.selectByContainsVisibleText("1990");
		return this;
	}
	
	public SignUp enterFirstName(String firstName) {
		firstNameField.sendKeys(firstName);
		return this;
	}
	
	public SignUp enterLastName(String lastName) {
		lastNameField.sendKeys(lastName);
		return this;
	}
	
	public SignUp enterAddress1(String address) {
		addressOneField.sendKeys(address);
		return this;
	}
	
	public SignUp selectContryFromDropdown() {
		WebElement country = cont;
		Select countryDropdown = new Select(country);
		countryDropdown.selectByContainsVisibleText("India");
		return this;
	}
	
	public SignUp enterState(String state) {
		stateField.sendKeys(state);
		return this;
	}
	
	public SignUp enterCity(String city) {
		cityField.sendKeys(city);
		return this;
	}
	
	public SignUp enterZipCode(String zipCode) {
		zipcodeField.sendKeys(zipCode);
		return this;
	}
	
	public SignUp enterMobileNumber(String phoneNumber) {
		mobileNumberField.sendKeys(phoneNumber);
		return this;
	}
	
	public SignUp clickOnCreateAccountButton() {
		createAccountButton.click();
		return this;
	}
	
	public Home clickOnContinueBrowseProductButton() {
		continueButton.click();
		return new Home();
	}

}
