package org.stepdefine;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JVMReport {
	public static void reportByJson(String jsonPath) {
		
	File f = new File("S:\\Esk_Workspace\\MavenFeb\\AllReports\\JVMReport");

	Configuration c = new Configuration(f, "lightInTheBox");

	List<String> li = new ArrayList<String>();
	li.add(jsonPath);

	ReportBuilder r = new ReportBuilder(li, c);
	r.generateReports();
}
}