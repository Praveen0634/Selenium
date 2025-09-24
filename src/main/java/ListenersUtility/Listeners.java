package ListenersUtility;

import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ISuiteListener,ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		 System.out.println("Test execution stared");

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		 System.out.println("test sucess");

	}

	@Override
	public void onTestFailure(ITestResult result) {
		 System.out.println("Screenshot-test fail");

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		 System.out.println("test execution skipped");

	}

	@Override
	public void onStart(ISuite suite) {
		 System.out.println("Report confriguration -suit execution started");
	}

	@Override
	public void onFinish(ISuite suite) {
		 System.out.println("Backup report-suit execution finish");

	}
   
}
