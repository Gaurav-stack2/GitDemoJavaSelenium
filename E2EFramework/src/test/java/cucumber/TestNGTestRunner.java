package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//Cucumber can provide everything tagging, reports what testng provides but to run it needs testng or junit. Runner will be these both(depending upon your company code) only but everything else is cucumber
@CucumberOptions(features="src/test/java/cucumber",glue="StepDefinitionsCucumber",
        monochrome = true, tags = "@ErrorValidation", plugin={"html:targer/cucumber.html"})//this line means to run the feature file for which stepdefinitions are present and print them in a readble format(monochrome) and generate html report
public class TestNGTestRunner extends AbstractTestNGCucumberTests
{

}
