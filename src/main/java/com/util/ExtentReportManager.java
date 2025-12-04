package com.util;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import java.io.File;

public class ExtentReportManager {


    private static ExtentReports extent;

    public static ExtentReports getReportInstance() {
        if (extent == null) {
            try {
                String reportDirPath = System.getProperty("user.dir") + "/reports";
                File reportDir = new File(reportDirPath);
                if (!reportDir.exists()) {
                    reportDir.mkdirs();
                    System.out.println("Created reports directory: " + reportDirPath);
                }

                String reportPath = reportDirPath + "/ExtentReport.html";
                ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
                reporter.config().setReportName("Automation Test Report");
                reporter.config().setDocumentTitle("Test Execution Report");

                extent = new ExtentReports();
                extent.attachReporter(reporter);
                extent.setSystemInfo("Tester", "Kunal");
                extent.setSystemInfo("Environment", "QA");
                System.out.println("ExtentReports instance created successfully.");
            } catch (Exception e) {
                System.err.println("Error initializing ExtentReports: " + e.getMessage());
                e.printStackTrace();
            }
        }
        return extent;
    }


}
