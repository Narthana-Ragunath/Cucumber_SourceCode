package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DemoQaPojo extends BaseClass {

public DemoQaPojo() {
		
		PageFactory.initElements(driver, this);
		
	}
	@CacheLookup
	@FindBy(xpath = "//input[@id='firstName']")
	private WebElement firstName;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='lastName']")
	private WebElement lastName;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='userEmail']")
	private WebElement email;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='gender-radio-2']")
	private WebElement selectGender;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='userNumber']")
	private WebElement phoneNumber;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='subjectsInput']")
	private WebElement writesubject;

	@CacheLookup
	@FindBy(xpath = "//input[@id='hobbies-checkbox-2']")
	private WebElement selectHobby;
	
	@CacheLookup
	@FindBy(xpath = "//textarea[@id='currentAddress']")
	private WebElement currentAddress;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='react-select-3-input']")
	private WebElement selectState;
	
	@CacheLookup
	@FindBy(xpath = "//div[@id='city']")
	private WebElement selectCity;
	
	@CacheLookup
	@FindBy(xpath = "//button[@id='submit']")
	private WebElement clickButton2;

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getSelectGender() {
		return selectGender;
	}

	public WebElement getPhoneNumber() {
		return phoneNumber;
	}

	public WebElement getWritesubject() {
		return writesubject;
	}

	public WebElement getSelectHobby() {
		return selectHobby;
	}

	public WebElement getCurrentAddress() {
		return currentAddress;
	}

	public WebElement getSelectState() {
		return selectState;
	}

	public WebElement getSelectCity() {
		return selectCity;
	}

	public WebElement getClickButton2() {
		return clickButton2;
	}
	
	
}
