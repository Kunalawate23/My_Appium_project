package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.Logout_Page;
import com.util.ExcelReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class LogoutTest extends TestBase1 {

    Logout_Page settingPage;


    @BeforeMethod
    public void setUpPage() {
        settingPage = new Logout_Page(driver1);

    }

    @Test //(dependsOnMethods = {"com.TestLayer.SearchTest.testSearchPage"})
    public void testSettingPage() throws Exception {

        String filePath = "testData/TestData.xlsx";
        String sheetName = "SignupData";

        // Read Excel Data
        List<Map<String, String>> testData = ExcelReader.readExcel(filePath, sheetName);

        // Example: Use the first row of test data
        String currentpass = testData.get(0).get("Current_password");
        String newpass = testData.get(0).get("New_password");
        String confirmpass = testData.get(0).get("Confirm_password");

        test.info("Setting Test Started");
        settingPage.setSetting_page();
        Thread.sleep(2000);
        settingPage.change_pass(currentpass,newpass,confirmpass);
//        Thread.sleep(2000);
//        settingPage.setSetting();


    }
}
