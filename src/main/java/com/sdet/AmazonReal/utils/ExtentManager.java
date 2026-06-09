package com.sdet.AmazonReal.utils;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String dirPath = System.getProperty("user.dir") + "/reports/";
            File dir = new File(dirPath);

            if (!dir.exists()) {
                dir.mkdirs(); // ✅ create folder
            }

            String path = dirPath + "extent-report.html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
            //set the theme of extent report
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setReportName("Amazon Automation Report");
            reporter.config().setDocumentTitle("Test Results");
            reporter.config().setTimeStampFormat("EEEE,MMMM dd,yyyy, hh:mm a'('zzz')");
            reporter.config().setEncoding("utf-8");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Project", "Amazon Automation");
            extent.setSystemInfo("Tester", "Vikrant");
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Browser", "Chrome");
        }

        return extent;
    }
}