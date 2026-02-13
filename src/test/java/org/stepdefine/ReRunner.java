package org.stepdefine;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features="@AllReports\\Rerunfile\\failed.txt",glue="org.stepdefine",monochrome=true)
public class ReRunner {

}
