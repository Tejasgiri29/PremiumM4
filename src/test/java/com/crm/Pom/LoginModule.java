package com.crm.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginModule {
	@FindBy(className = "ico-login")
	private WebElement login_link;
	
	@FindBy(id = "Email")
	private WebElement username;
	
	@FindBy(xpath = "//input[@id='Password']")
	private WebElement password;
	
	@FindBy(name = "RememberMe")
	private WebElement rememberMe;
	
	@FindBy(css = ".button-1.login-button")
	private WebElement login_button;
	
	public LoginModule(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement loginLink() {
		return login_link;
	}
	
	public WebElement usernameTestfield() {
		return username;
	}
	
	public WebElement passwordTextfield() {
		return password;
	}
	
	public WebElement 
}
