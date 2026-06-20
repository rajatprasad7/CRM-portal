package Utilis;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import Testcase.Baseclass;

public class Extent extends Baseclass implements ITestListener{
	 ExtentSparkReporter create;      // class field
	    ExtentReports test;
	    ExtentTest Log;
	    private static boolean isSetupDone = false; // ✅ Bug 3 fix

	    public void steup() {
	        create = new ExtentSparkReporter("Action.html"); // ✅ Bug 4 fix - no type keyword
	        test = new ExtentReports();
	        test.attachReporter(create);

	        test.setSystemInfo("Browser", "Edge");
	        test.setSystemInfo("Company name", "Google");
	        test.setSystemInfo("Test Name", "Rajat");

	        create.config().setDocumentTitle("Report");
	        create.config().setReportName("testReport");
	        create.config().setTheme(Theme.DARK);
	    }

	    public void onStart(ITestContext context) {
	        if (!isSetupDone) {          // ✅ Bug 3 fix
	            steup();
	            isSetupDone = true;
	        }
	    }

	    public void onTestSuccess(ITestResult result) {
	        Log = test.createTest(result.getName());
	        Log.log(Status.PASS, MarkupHelper.createLabel("Pass", ExtentColor.GREEN));
	    }

	    public void onTestFailure(ITestResult result) {
	        System.out.println("fail");
	        try {
	        	Screenshot();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        // ✅ Bug 2 fix - dynamic path, correct filename
	        String path = System.getProperty("user.dir") + "/Screenshot/pok.png";

	        Log = test.createTest(result.getName());
	        Log.log(Status.FAIL, MarkupHelper.createLabel("Fail", ExtentColor.RED));

	        // ✅ Bug 1 fix - separate lines, not string concatenation
	        Log.fail(MarkupHelper.createLabel("Screenshot of failed test", ExtentColor.RED));
	        Log.addScreenCaptureFromPath(path, "Failure Screenshot");
	    }

	    public void onTestSkipped(ITestResult result) {
	        Log = test.createTest(result.getName());
	        Log.log(Status.SKIP, MarkupHelper.createLabel("Skipped", ExtentColor.ORANGE));
	    }

	    public void onFinish(ITestContext context) {
	        if (test != null) {
	            test.flush(); // saves the final report
	        }


	    }

}
