package org.test;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.stepdefinition.JvmReport;

import cucumber.api.CucumberOptions;
import cucumber.api.SnippetType;
import cucumber.api.junit.Cucumber;
import net.masterthought.cucumber.ReportBuilder;

@RunWith(Cucumber.class)
@CucumberOptions(features = "C:\\Users\\Ragunath\\eclipse-workspace\\Cucumber_MPro\\src\\test\\resources",
glue = "org.stepdefinition",
monochrome = true,
dryRun = false,
strict = true,
snippets = SnippetType.CAMELCASE,
tags = "@AdactinOutline",
plugin = {"html:Html_Report","junit:Junit_Report//junitReport.junit","json:Json_Report//jsonReport.json"})

public class TestRunner {

	@AfterClass
	public static void jvmrepo() {
		
		JvmReport.report("C:\\Users\\Ragunath\\eclipse-workspace\\Cucumber_MPro\\Json_Report\\jsonReport.json");

	}
}
