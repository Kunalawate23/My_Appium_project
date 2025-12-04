package com.BaseLayer;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.util.ExtentReportManager;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;

public class TestBase1 {

    protected static AndroidDriver driver1;//// Make static to share across tests

    WebDriver wait;

    static ExtentReports report;
    protected ExtentTest test;

    @BeforeSuite
    public void setUpSuite() throws MalformedURLException {
        // Initialize ExtentReports only once
        if (report == null) {
            report = ExtentReportManager.getReportInstance();
        }

        // Initialize Appium driver only once
        if (driver1 == null) {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("appium:platformName", "Android");
            caps.setCapability("appium:deviceName", "NFTSAEN7GYXCFIZP");
            caps.setCapability("appium:appPackage", "com.eljunto.dev");
            caps.setCapability("appium:appActivity", "com.eljunto.MainActivity");
            caps.setCapability("appium:automationName", "UiAutomator2");
            caps.setCapability("appium:noReset", true);
            caps.setCapability("appium:newCommandTimeout", 600);
            caps.setCapability("appium:skipHiddenApiChecks", true);
            caps.setCapability("appium:ignoreHiddenApiPolicyError", true);
            //caps.setCapability("appium:connectHardwareKeyboard", true);
            caps.setCapability("appium:skipServerInstallation", true);
            caps.setCapability("appium:unicodeKeyboard", false);
            caps.setCapability("appium:resetKeyboard", false);


            driver1 = new AndroidDriver(new URL("http://192.168.12.2:4723/"), caps);
            System.out.println("Driver initialized successfully.");

        }
    }

    @BeforeMethod
    public void logDriverState(Method method) {
        test = report.createTest(method.getName());
        System.out.println("Current Driver State: " + (driver1 != null ? "Active" : "Inactive"));
    }

    @AfterMethod
    public void logTestResult(ITestResult result) {
        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail("Test failed: " + result.getThrowable());
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test passed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            test.skip("Test skipped: " + result.getThrowable());
        }
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        if (driver1 != null) {
            driver1.quit();
            driver1 = null;
        }
        if (report != null) {
            report.flush();
        }
    }
}
