package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.LoginPage;
import com.util.ExcelReader;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class LoginTest extends TestBase1 {

    LoginPage loginPage;


    @BeforeMethod
    public void setUpPage() {
        loginPage = new LoginPage((AndroidDriver) driver1);

    }

    @Test
    public void testLoginPage() throws Exception {
        try {

            String filePath = "testData/TestData.xlsx";
            String sheetName = "LoginData";

            // Read Excel Data
            List<Map<String, String>> testData = ExcelReader.readExcel(filePath, sheetName);

            // Example: Use the first row of test data
            String username = testData.get(0).get("Email");
            String password = testData.get(0).get("Password");

            test.info("Test login started");
            //loginPage.setCancel_update();
            loginPage.enterUsername(username);
            loginPage.pressTabKey(); // Use TAB key to navigate
            loginPage.enterPassword(password);
            driver1.hideKeyboard();
            loginPage.clickLoginButton();
            Thread.sleep(7000);
            loginPage.takeScreenshot("Success");

        } catch (Exception e) {
            loginPage.takeScreenshot("Failure");
            test.fail("Login test failed: " + e.getMessage());
            throw e;
        }
    }
}
