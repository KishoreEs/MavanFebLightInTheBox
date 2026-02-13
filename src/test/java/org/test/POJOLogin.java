package org.test;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.reuse.BaseClass;

public class POJOLogin  extends BaseClass{
	public POJOLogin() {
		PageFactory.initElements(driver, this);
	}
	
	@CacheLookup
	@FindBy(xpath = "//span[text()='SIGN IN']")
	private WebElement signin;
	
	@CacheLookup
	@FindBy(xpath = "//span[text()='Register / Sign In']")
	private WebElement signinBtn;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='loginEmail']")
	private WebElement mailtxt;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='loginPassword']")
	private WebElement passwordTxt;
	
	@CacheLookup
	@FindBy(xpath = "//input[@id='J_LoginSumbit']")
	private WebElement submit;

	public WebElement getSignin() {
		return signin;
	}

	public WebElement getSigninBtn() {
		return signinBtn;
	}

	public WebElement getMailtxt() {
		return mailtxt;
	}

	public WebElement getPasswordTxt() {
		return passwordTxt;
	}

	public WebElement getSubmit() {
		return submit;
	}
	
	
}
