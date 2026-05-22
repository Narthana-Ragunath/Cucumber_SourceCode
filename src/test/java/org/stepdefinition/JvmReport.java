package org.stepdefinition;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;

public class JvmReport {

public static void report(String json) {
		
		File f = new File("C:\\Users\\Ragunath\\eclipse-workspace\\Cucumber_MPro\\Jvm_Report");
		
		Configuration c = new Configuration(f, "Adactin");
		
		c.addClassifications("Windows", "Version11");
		c.addClassifications("Language", "Java");
		c.addClassifications("Tool", "Selenium");
		c.addClassifications("Framework", "Cucumber");
		
		List<String> l = new ArrayList<>();
		
		l.add(json);
		
		ReportBuilder r = new ReportBuilder(l, c);
		
		r.generateReports();

	}
}
