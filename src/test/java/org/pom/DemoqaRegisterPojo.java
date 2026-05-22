package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoqaRegisterPojo extends BaseClass {

public DemoqaRegisterPojo() {
		
		PageFactory.initElements(driver, this);
		
	}
	@CacheLookup
	@FindBy(xpath = "//input[@id='first-name']")
	private WebElement firstName;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='last-name']")
	private WebElement lastName;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='email']")
	private WebElement email;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='mobile']")
	private WebElement mobile;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='city']")
	private WebElement city;
	
	@CacheLookup
	@FindBy(xpath = "//textarea[@name='message']")
	private WebElement message;
	
	@CacheLookup
	@FindBy(xpath = "//button[text()='Send']")
	private WebElement sendButton;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getCity() {
		return city;
	}

	public WebElement getMessage() {
		return message;
	}

	public WebElement getSendButton() {
		return sendButton;
	}
	
	
}
