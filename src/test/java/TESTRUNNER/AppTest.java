package TESTRUNNER;


import io.cucumber.testng.AbstractTestNGCucumberTests;

import io.cucumber.testng.CucumberOptions;

@CucumberOptions (dryRun = false, features = {"./src/test/resources/FeatureFile"},
glue = {"STEP_DEFINITIONS"},
//tags = "@Supplier_Page" "@Stock_Item_Page",
plugin = {"pretty","html:target/report/cucumber.html"}
)

public class AppTest extends AbstractTestNGCucumberTests{
	
}
