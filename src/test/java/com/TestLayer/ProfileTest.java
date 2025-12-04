package com.TestLayer;
import com.BaseLayer.TestBase1;
import com.PageLayer.Profile_Page;
import com.util.ExcelReader;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;
import java.util.Map;

public class ProfileTest extends TestBase1 {

    Profile_Page profilePage;

    @BeforeMethod
    public void setUpPage() {
        profilePage = new Profile_Page((AndroidDriver) driver1);
    }

    @Test(dependsOnMethods = {"com.TestLayer.LoginTest.testLoginPage"})
    public void testProfilePage() throws Exception {

        String filePath = "testData/TestData.xlsx";
        String sheetName = "ProfileData";

        // Read Excel Data
        List<Map<String, String>> testData = ExcelReader.readExcel(filePath, sheetName);

        // Example: Use the first row of test data
        String username = testData.get(0).get("Username");
        String location = testData.get(0).get("Location");
        String userbio = testData.get(0).get("Bio");

        // Read data from another sheet "Books"
        String sheetName2 = "Books";
        List<Map<String, String>> booksData = ExcelReader.readExcel(filePath, sheetName2);

        // Example: Use the first row of Books data
        String tbrbook = booksData.get(0).get("TBR");
        String ecrbook = booksData.get(0).get("ECR");
        String abrbook=  booksData.get(0).get("ABR");


        test.info("Profile test started").toString();
        Thread.sleep(1000);
        profilePage.setProceed_to_UserProfile();
        Thread.sleep(2000);
        profilePage.Edit_user_profile(username,location,userbio);
        Thread.sleep(1000);
        profilePage.Edit_to_be_read(tbrbook);
        Thread.sleep(1000);
        profilePage.Edit_curretly_reading_(ecrbook);
        Thread.sleep(1000);
        profilePage.All_books_reading(abrbook);

    }
}
