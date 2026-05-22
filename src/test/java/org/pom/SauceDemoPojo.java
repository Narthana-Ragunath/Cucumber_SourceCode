package org.pom;

import org.baseclass.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SauceDemoPojo extends BaseClass {
		public SauceDemoPojo() {
			
			PageFactory.initElements(driver, this);			
		}
		
		@CacheLookup
		@FindBy(xpath = "//input[@id='user-name']")
		private WebElement userName;
		
		@CacheLookup
		@FindBy(xpath = "//input[@id='password']")
		private WebElement password;
		
		@CacheLookup
		@FindBy(xpath = "//input[@id='login-button']")
		private WebElement loginButton;

		
		public WebElement getUserName() {
			return userName;
		}

		public WebElement getPassword() {
			return password;
		}

		public WebElement getLoginButton() {
			return loginButton;
		}

		
		
		
}
