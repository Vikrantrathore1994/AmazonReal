package com.sdet.AmazonReal.base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.sdet.AmazonReal.utils.ConfigReader;
import com.sdet.AmazonReal.utils.DriverFactory;
import com.sdet.AmazonReal.utils.ScreenshotUtils;

public class BaseTest {

	protected WebDriver driver;

	@BeforeMethod
	public void steup() {
		// this method link with driverfactory class
		driver = DriverFactory.initDriver();
//		driver.get("https://www.amazon.com/");
		String url=ConfigReader.getProperty("baseUrl");
		driver.get(url);
	}

	@AfterMethod
	public void teardown(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			// capture screenshot and store path
			String screenshotPath = ScreenshotUtils.capture(driver, result.getName());

			System.out.println("Screenshot saved at." + screenshotPath);
			// call screenshot class here for capture method
			ScreenshotUtils.capture(driver, result.getName());
		}
		driver.quit();
	}
}
