package org.stepdefine;

import java.io.Closeable;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.reuse.BaseClass;
import org.test.POJOLogin;

import com.google.common.io.Closer;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;

public class Hooks extends BaseClass {

	@Before(order = 1)
	public void openBrowser() {
		openChrome();
	}

	@Before(order = 2)
	public void website() {
		launchUrl("https://www.lightinthebox.com/");
	}

	@Before
	public void signin() {
		POJOLogin p = new POJOLogin();
		mouseHover(p.getSignin());
		p.getSigninBtn().click();

	}
//-----scenario----------------------
	@After
	public void failedTCScreenshot(Scenario s) {
		if (s.isFailed()) {
			TakesScreenshot ts = (TakesScreenshot) driver;
			byte[] snaps = ts.getScreenshotAs(OutputType.BYTES);
			s.embed(snaps, "image/png");
		}
	}

	@After(order = 2)
	public void closeBrowser() {
		driver.close();
	}

}
