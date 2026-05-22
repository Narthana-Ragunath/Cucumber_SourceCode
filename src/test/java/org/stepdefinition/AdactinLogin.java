package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.AdactinPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AdactinLogin extends BaseClass {

	@Given("To use edge configuration")
	public void to_use_edge_configuration() {
	    
		edgeConfiguration();
		maximizeWindow();
		
	}

	@When("To launch the Adactin Hotel url")
	public void to_launch_the_Adactin_Hotel_url() {
	    
		launchUrl("https://adactinhotelapp.com/");
		
	}

	@When("To fill the value for username in the textbox")
	public void to_fill_the_value_for_username_in_the_textbox() {
	    
		AdactinPojo a = new AdactinPojo();
		WebElement userName = a.getUserName();
		TextBox(userName, "rn15021992");
		
	}

	@When("To fill the value for password in the textbox")
	public void to_fill_the_value_for_password_in_the_textbox() {
	    
		AdactinPojo a = new AdactinPojo();
		WebElement passWord = a.getPassWord();
		TextBox(passWord, "RaguNarthu1502");
		
	}

	@When("To enter the button")
	public void to_enter_the_button() {
	   
		AdactinPojo a = new AdactinPojo();
		WebElement sendButton = a.getSendButton();
		clickButton(sendButton);
		
	}

	@Then("To close the Adactin hotel page")
	public void to_close_the_Adactin_hotel_page() {
	   
//		closeBrowser();
		
	}
	
}
