package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class AdactinPojo extends BaseClass{

public AdactinPojo () {
		
		PageFactory.initElements(driver, this);
		
	}
	
	@CacheLookup
	@FindBy(xpath = "//input[@name='username']")
	private WebElement userName;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='password']")
	private WebElement passWord;
	
	@CacheLookup
	@FindBys({
		@FindBy(xpath = "//input[@name='login']"),
		@FindBy(xpath = "//input[@id='login']")
	})
	private WebElement sendButton;

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getPassWord() {
		return passWord;
	}

	public WebElement getSendButton() {
		return sendButton;
	}
}
