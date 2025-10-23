package tests;

import java.util.Map;

import org.testng.annotations.Test;

import base.BaseComponents;
import pages.Home;
import utils.DataProviderUtil;

public class Registration extends BaseComponents{
	
	@Test(dataProvider = "fetchData", dataProviderClass = DataProviderUtil.class)
	public void newRegistration(Map<String, String> data) {
		
		Home newAccountSignUp = new Home();
		newAccountSignUp.clickOnSignUpLink()
		.enterNameOnSignUpField(data.get("name"))
		.enterEmailOnSignEmailField(data.get("email"))
		.clickOnSignUpButton()
		.clickOnGenderRadioButton()
		.enterPassword(data.get("password"))
		.selectDayFromCalendarDropdown()
		.selectMonthFromCalendarDropdown()
		.selectYearFromCalendarDropdown()
		.enterFirstName(data.get("firstName"))
		.enterLastName(data.get("lastName"))
		.enterAddress1(data.get("address"))
		.selectContryFromDropdown()
		.enterState(data.get("state"))
		.enterCity(data.get("city"))
		.enterZipCode(data.get("zipCode"))
		.enterMobileNumber(data.get("phoneNumber"))
		.clickOnCreateAccountButton()
		.clickOnContinueBrowseProductButton();
		
	}
	
	
	

}
