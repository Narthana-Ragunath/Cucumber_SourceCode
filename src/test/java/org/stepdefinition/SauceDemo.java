package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.SauceDemoPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class SauceDemo extends BaseClass{

	@Given("To launch edge browser configuration")
	public void to_launch_edge_browser_configuration() {
	    
		edgeConfiguration();
		maximizeWindow();
		
	}

	@When("To enter the url")
	public void to_enter_the_url() {
	    
		launchUrl("https://www.saucedemo.com/");
		getcurrentUrl();
	}

	@When("To enter name in the username textbox")
	public void to_enter_name_in_the_username_textbox() {
	    
		SauceDemoPojo s = new SauceDemoPojo();
		WebElement userName = s.getUserName();
		TextBox(userName, "standard_user");
	}

	@When("To enter password in the password textbox")
	public void to_enter_password_in_the_password_textbox() {
	    
		SauceDemoPojo s = new SauceDemoPojo();
		WebElement password = s.getPassword();
		TextBox(password, "secret_sauce");
		
	}

	@When("To enter the login button")
	public void to_enter_the_login_button() {
	    
		SauceDemoPojo s = new SauceDemoPojo();
		WebElement loginButton = s.getLoginButton();
		clickButton(loginButton);
		
	}

	@Then("To close the browser")
	public void to_close_the_browser() {
	    
//		closeBrowser();
		
	}
	
	
}
