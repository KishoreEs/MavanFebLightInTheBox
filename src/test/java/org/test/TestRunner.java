package org.test;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.stepdefine.JVMReport;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "S:\\Esk_Workspace\\MavenFeb\\src\\test\\resources\\Feature",
			glue = "org.stepdefine", dryRun = false, monochrome = true, plugin = {
		"pretty", "html:S:\\Esk_Workspace\\MavenFeb\\AllReports\\htmlReport",
		"junit:S:\\Esk_Workspace\\MavenFeb\\AllReports\\junitReport\\lightInTheBox.xml",
		"json:S:\\Esk_Workspace\\MavenFeb\\AllReports\\jsonReport\\lightInTheBox.json",
		"rerun:AllReports/Rerunfile/failed.txt" }, strict = true, snippets = SnippetType.CAMELCASE)
public class TestRunner extends JVMReport {

	@AfterClass
	public static void reports() {
		reportByJson("AllReports/jsonReport/lightInTheBox.json");

	}
}
