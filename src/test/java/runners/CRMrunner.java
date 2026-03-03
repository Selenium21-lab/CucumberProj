package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		features = "src\\test\\resources\\taggedFeatures\\",
		glue = {"stepDefs"},
		dryRun = false,
		monochrome=true,
		plugin = {"pretty",
				"html:test-output/report/HTMLreport.html",
//				"json:test-output/report/Jsonreport.json",
//				"rerun:test-output/report/failedscenarios.txt",
//				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
		},
		//tags = "@SmokeTest"
		//tags = "@SmokeTest or @RegressionTest"
		//tags = "@SmokeTest and @RegressionTest"
		//tags = "not @SmokeTest"
//		tags = "@PhaseOne"
//		tags ="@PhaseOne and @SmokeTest or @PhaseTwo and @SmokeTest"
//		tags ="@PhaseOne and @SmokeTest or @PhaseTwo and @SmokeTest"
		tags="@PhaseOne"
		
		
		)
public class CRMrunner extends AbstractTestNGCucumberTests {

}
