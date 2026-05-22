package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.FaceBookPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class LoginFaceBook extends BaseClass{

	@Given("To configure Chrome browser")
	public void to_configure_Chrome_browser() {
	   
		chromeBrowserConfiguration();
		maximizeWindow();
		
	}

	@When("To launch the desired url")
	public void to_launch_the_desired_url() {
	    
		launchUrl("https://www.facebook.com/");
		
	}

	@When("To fill valid username in the textbox")
	public void to_fill_valid_username_in_the_textbox() {
	    
		FaceBookPojo f = new FaceBookPojo();
		WebElement email = f.getEmail();
		TextBox(email, "rn1502@gmail.com");
		
	}

	@When("To fill valid password in the textbox")
	public void to_fill_valid_password_in_the_textbox() {
		
	    FaceBookPojo f = new FaceBookPojo();
	    WebElement passWord = f.getPassWord();
	    TextBox(passWord, "Lisa@1295");
	    
	}

	@When("To click the button")
	public void to_click_the_button() {
		
		FaceBookPojo f = new FaceBookPojo();
		WebElement loginButton = f.getLoginButton();
		clickButton(loginButton);
	    
	}

	@Then("To close the facebook application")
	public void to_close_the_facebook_application() {
	    
//		closeBrowser();
		
	}
	
}
