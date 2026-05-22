package org.stepdefinition;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.pom.DemoQaPojo;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class DemoqaRegister extends BaseClass{

	@Given("To launch chrome configuration")
	public void to_launch_chrome_configuration() {
	    
		chromeBrowserConfiguration();
		maximizeWindow();
		
	}

	@When("To launch the demoqa website")
	public void to_launch_the_demoqa_website() {
	    
		launchUrl("https://demoqa.com/automation-practice-form");
		getcurrentUrl();
		
	}

	@When("To enter firstname in the textbox")
	public void to_enter_firstname_in_the_textbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement firstName = d.getFirstName();
		TextBox(firstName, "Narthana");
		
	}

	@When("To enter lastname in the textbox")
	public void to_enter_lastname_in_the_textbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement lastName = d.getLastName();
		TextBox(lastName, "Ragunath");
	}

	@When("To enter email id in the textbox")
	public void to_enter_email_id_in_the_textbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement email = d.getEmail();
		TextBox(email, "rn1502@gmail.com");
		
	}

	@When("To click the gender checkbox")
	public void to_click_the_gender_checkbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement selectGender = d.getSelectGender();
		clickButton(selectGender);
		
	}

	@When("To enter mobile number in the textbox")
	public void to_enter_mobile_number_in_the_textbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement phoneNumber = d.getPhoneNumber();
		TextBox(phoneNumber, "7904310824l");
		
	}

	@When("To click the hobby checkbox")
	public void to_click_the_hobby_checkbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement selectHobby = d.getSelectHobby();
		clickButton(selectHobby);
		
	}

	@When("To enter address in the textbox")
	public void to_enter_address_in_the_textbox() {
	    
		DemoQaPojo d = new DemoQaPojo();
		WebElement currentAddress = d.getCurrentAddress();
		TextBox(currentAddress, "C-1010,SIS ACROPOLE,TRICHY");
		
	}

	@When("To click submit button")
	public void to_click_submit_button() {
	    
//		DemoQaPojo d = new DemoQaPojo();
//		WebElement clickButton2 = d.getClickButton2();
//		clickButton(clickButton2);
		
	}

	@Then("To stop the demoqa application")
	public void to_stop_the_demoqa_application() {
	 
//		closeBrowser();
		
	}
}
