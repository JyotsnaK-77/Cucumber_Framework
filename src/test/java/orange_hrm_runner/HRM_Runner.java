package orange_hrm_runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(dryRun = false,features = {"./FeatureFiles/HRM.feature"},
glue={"orange_hrm_stepdefinition"},
plugin= {"pretty","html:target/Cucumber_Reports/Report.html",
		"json:target/Cucumber_Reports/Report.json"}
)
public class HRM_Runner extends AbstractTestNGCucumberTests {
}
