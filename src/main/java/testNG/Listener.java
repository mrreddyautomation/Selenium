package testNG;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class Listener implements ITestListener{
	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		System.out.println(" Onstart executed before  : "+context.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		System.out.println("OnFinish executed after : "+context.getName());
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("onTestStart executed before  :"+result.getName());
		Reporter.log("onTestStart executed before  :"+result.getName());

	}

	@Override
	public void onTestSuccess(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("onTestSuccess executed for passed test case : "+result.getName());
        Reporter.log("onTestSuccess executed for passed test case :  : "+result.getName());;
	}

	@Override
	public void onTestFailure(ITestResult result) {
		// TODO Auto-generated method stub
		System.out.println("onTestFailure executed for failed test case : "+result.getName());
		Reporter.log("onTestFailure executed for failed test case :  : "+result.getName());;
		//we can implement logic to take screenshots for failed tests
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("onTestSkipped executed for skipped test case : "+result.getName());
		Reporter.log("onTestSkipped executed for skipped test case :  : "+result.getName());;

	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		//

	}





}
