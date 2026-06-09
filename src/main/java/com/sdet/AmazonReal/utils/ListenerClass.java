package com.sdet.AmazonReal.utils;

import org.openqa.selenium.WebDriver;
import org.testng.*;
import com.aventstack.extentreports.*;

public class ListenerClass implements ITestListener {

	ExtentReports extent = ExtentManager.getInstance();

	// ✅ FIX: ThreadLocal
	ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Override
	public void onTestStart(ITestResult result) {
		test.set(extent.createTest(result.getName()));
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.get().pass("Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {

		try {
			WebDriver driver = (WebDriver) result.getTestClass().getRealClass().getDeclaredField("driver")
					.get(result.getInstance());

			String path = ScreenshotUtils.capture(driver, result.getName());

			test.get().fail(result.getThrowable());
//			test.get().addScreenCaptureFromPath(path);
			test.get().fail("Test Failed", MediaEntityBuilder.createScreenCaptureFromPath(path).build());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush(); // ✅ MUST

		// Auto open report
		try {
			String path = System.getProperty("user.dir") + "/reports/extent-report.html";
			java.awt.Desktop.getDesktop().browse(new java.io.File(path).toURI());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}