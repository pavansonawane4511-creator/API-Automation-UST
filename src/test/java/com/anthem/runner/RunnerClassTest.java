package com.anthem.runner;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.TestNGCucumberRunner;



@CucumberOptions(

		features = { "src\\test\\resources\\com.anthem.fep-api-automation\\features\\"}, 
		glue = {"stepdefs", "com.anthem.hooks"},
//		tags = {"@DiagnosisCode or @HCPC"}, 
		plugin = { "pretty", "json:target/cucumber-reports/report.json","html:target/cucumber-reports",
				 "junit:target/cucumber-reports/report.xml"
		}
		//,dryRun = true
		, monochrome=true
		
)

public class RunnerClassTest extends AbstractTestNGCucumberTests {
	
//	 private  TestNGCucumberRunnertestNGCucumberRunner;
//	 @AfterSuite(alwaysRun = true) public void setUpClass()  {
//		 System.out.println("Before");}
	/*
	 * @BeforeClass(alwaysRun = true) public void setUpClass() {
	 * System.out.println("Before"); testNGCucumberRunner = new
	 * TestNGCucumberRunner(this.getClass());
	 * 
	 * 
	 * }
	 */

	/*
	 * @DataProvider public Object[][] features(){ return
	 * testNGCucumberRunner.provideFeatures(); }
	 */
	/*
	 * @Test(groups= "cucumber" , dataProvider="features") public void
	 * feature(CucumberFeatureWrapper cucumberFeature) {
	 * testNGCucumberRunner.runCucumber(cucumberFeature.getCucumberFeature()); }
	 */

	/*
	 * @AfterClass(alwaysRun = true) public void tearDownClass() {
	 * 
	 * 
	 * 
	 * testNGCucumberRunner.finish(); }//
	 */
	
}