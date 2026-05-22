package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.AdactinPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AdactinOutline extends BaseClass {

	@Given("To use firefox browser")
	public void toUseFirefoxBrowser() {
	    
		firefoxBrowserConfiguration();
		maximizeWindow();
	}

	@When("To launch the Adactin app url")
	public void toLaunchTheAdactinAppUrl() {
	    
		launchUrl("https://adactinhotelapp.com/");
		getcurrentUrl();
		
	}

	@When("To fill values {string} in desired name textbox")
	public void toFillValuesInDesiredNameTextbox(String uName) {
	    
		AdactinPojo a = new AdactinPojo();
		WebElement userName = a.getUserName();
		TextBox(userName, uName);
		
	}

	@When("To fill values {string} in desired password textbox")
	public void toFillValuesInDesiredPasswordTextbox(String pWord) {
	    
		AdactinPojo a = new AdactinPojo();
		WebElement passWord = a.getPassWord();
		TextBox(passWord, pWord);
	}

	@When("To click the button to enter")
	public void toClickTheButtonToEnter() {
	    
		AdactinPojo a = new AdactinPojo();
		WebElement sendButton = a.getSendButton();
		clickButton(sendButton);
		
	}

	@Then("To close the Adactin browser")
	public void toCloseTheAdactinBrowser() {
	 
//		closeBrowser();
		
	}
	
}
