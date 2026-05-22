package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.DemoqaRegisterPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class DemoQaScenario extends BaseClass {

	
	@Given("To open firefox browser window")
	public void toOpenFirefoxBrowserWindow() {
	    
		firefoxBrowserConfiguration();
		maximizeWindow();
		
	}

	@When("To launch the website url")
	public void toLaunchTheWebsiteUrl() {
	    
		launchUrl("https://www.toolsqa.com/selenium-training/#enroll-form");
		getcurrentUrl();
		
	}

	@When("To enter {string} on firstname textbox")
	public void toEnterOnFirstnameTextbox(String fname) {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement firstName = d.getFirstName();
		TextBox(firstName, fname);
		
	}

	@When("To enter {string} on lastname textbox")
	public void toEnterOnLastnameTextbox(String lname) {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement lastName = d.getLastName();
		TextBox(lastName, lname);
		
	}

	@When("To enter {string} on email textbox")
	public void toEnterOnEmailTextbox(String mail) {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement email = d.getEmail();
		TextBox(email, mail);
		
	}

	@When("To enter {string} on mobile textbox")
	public void toEnterOnMobileTextbox(String mobileNo) {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement mobile = d.getMobile();
		TextBox(mobile, mobileNo);
	}

	@When("To enter {string} on city textbox")
	public void toEnterOnCityTextbox(String cityname) {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement city = d.getCity();
		TextBox(city, cityname);
		
	}

	@When("To enter {string} on message textbox")
	public void toEnterOnMessageTextbox(String msgpass) {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement message = d.getMessage();
		TextBox(message, msgpass);
		
	}

	@When("To click the send button")
	public void toClickTheSendButton() {
	    
		DemoqaRegisterPojo d = new DemoqaRegisterPojo();
		WebElement sendButton = d.getSendButton();
		clickButton(sendButton);
		
	}

	@Then("To close the application")
	public void toCloseTheApplication() {
	    
//		closeBrowser();
		
	}
}
