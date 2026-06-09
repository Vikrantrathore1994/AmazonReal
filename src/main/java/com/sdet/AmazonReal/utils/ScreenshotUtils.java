//package com.sdet.AmazonReal.utils;
//
//import java.io.File;
//import java.io.IOException;
//import java.text.SimpleDateFormat;
//import java.util.Date;
//
//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
//import org.openqa.selenium.WebDriver;
//
//public class ScreenshotUtils {
//
//	public static void capture(WebDriver driver, String testName) {
//		
//		//create timestamp to avoid overwrite
//		String timestamp=new SimpleDateFormat("YYYMMdd_HHmmss").format(new Date());
//
//		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
//		File dest = new File("reports/" + testName + ".png");
//
//		try {
//			FileUtils.copyFile(src, dest);
//		} catch (IOException e) {
//			e.printStackTrace();
//		}
//
//	}
//
//}

package com.sdet.AmazonReal.utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils; // ✅ Correct import
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

	public static String capture(WebDriver driver, String testName) {

		// ✅ Create timestamp to avoid overwrite
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

		// ✅ Ensure reports folder exists
		String dirPath = System.getProperty("user.dir") + "/reports/screenshots/";
		File directory = new File(dirPath);
		if (!directory.exists()) {
			directory.mkdirs();
		}

		// ✅ File path with timestamp
//		String filePath = dirPath + testName + "_" + timestamp + ".png";

		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest = new File(dirPath + testName + "_" + timestamp + ".png");

		try {
			FileUtils.copyFile(src, dest);
		} catch (IOException e) {
			e.printStackTrace();
		}

		// ✅ Return path (useful for Extent Report)
		return dest.getAbsolutePath();
	}
}
