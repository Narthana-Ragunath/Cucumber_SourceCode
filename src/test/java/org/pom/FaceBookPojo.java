package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class FaceBookPojo extends BaseClass{

	public FaceBookPojo() {
		PageFactory.initElements(driver, this);
	}
	@CacheLookup
	@FindBy(xpath = "//input[@name='email']")
	private WebElement email;
	
	@CacheLookup
	@FindBy(xpath = "//input[@name='pass']")
	private WebElement passWord;
	
	@CacheLookup
	@FindBys({
		@FindBy(xpath = "(//div[@role='none'])[2]"),
		@FindBy(xpath = "//span[text()='Log in']")
		
	})
	private WebElement loginButton;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath = "(//div[@role='none'])[3]"),
		@FindBy(xpath = "//span[text()='Create new account']")
	})
	private WebElement createNewAccount;

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassWord() {
		return passWord;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}

	public WebElement getCreateNewAccount() {
		return createNewAccount;
	}
	
	
}
