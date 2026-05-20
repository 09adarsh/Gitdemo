package CucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/test/java/Features", 
glue="StepDefination", monochrome=true, 
tags="@SmokeTest or @Regression",
plugin= {"pretty","html:target/cucumber-report.html"})

public class FirstCucumber extends AbstractTestNGCucumberTests{
	

}
