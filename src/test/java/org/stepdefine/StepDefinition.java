package org.stepdefine;

import java.io.IOException;

import org.reuse.BaseClass;
import org.test.POJOLogin;

import cucumber.api.java.en.When;

public class StepDefinition extends BaseClass{

	@When("user have to enter the valid username and valid password")
	public void userHaveToEnterTheValidUsernameAndValidPassword() throws IOException {
		POJOLogin p = new POJOLogin();
		p.getMailtxt().sendKeys(readFromExcel("Sheet2", 1, 3));
		p.getPasswordTxt().sendKeys(readFromExcel("Sheet2", 1, 4));
	}

	@When("User have to click the signin button")
	public void userHaveToClickTheSigninButton() {

	}

	@When("user have to enter the valid username and invalid password")
	public void userHaveToEnterTheValidUsernameAndInvalidPassword() throws IOException {
		POJOLogin p = new POJOLogin();
		p.getMailtxt().sendKeys(readFromExcel("Sheet2", 1, 3));
		p.getPasswordTxt().sendKeys(readFromExcel("Sheet2", 2, 4));
	}

	@When("user have to enter the invalid username and valid password")
	public void userHaveToEnterTheInvalidUsernameAndValidPassword() throws IOException {
		POJOLogin p = new POJOLogin();
		p.getMailtxt().sendKeys(readFromExcel("Sheet2", 2, 3));
		p.getPasswordTxt().sendKeys(readFromExcel("Sheet2", 1, 4));
	}

	@When("user have to enter the both username and password invalid")
	public void userHaveToEnterTheBothUsernameAndPasswordInvalid() throws IOException {
		POJOLogin p = new POJOLogin();
		p.getMailtxt().sendKeys(readFromExcel("Sheet2", 2, 3));
		p.getPasswordTxt().sendKeys(readFromExcel("Sheet2", 2, 4));
	}

}
