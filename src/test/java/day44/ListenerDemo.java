package day44;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerDemo implements ITestListener {

	public void onStart(ITestContext context) {
		System.out.println("Test Execution is started");
	}

	public void onTestStart(ITestResult result) {

		System.out.println("Test case execution is started");
	}

	public void onTestSuccess(ITestResult result) {
		System.out.println("Test execution is successful");
	}

	public void onTestFailure(ITestResult result) {
		System.out.println("Test execution is not success");
	}

	public void onTestSkipped(ITestResult result) {
		System.out.println("Test is skipped");
	}

	public void onFinish(ITestContext context) {
		System.out.println("Test execution is completed");
	}

}
