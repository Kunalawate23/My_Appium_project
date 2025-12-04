package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.Signup;
import com.util.ExcelReader;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class signupFlowTest extends TestBase1 {

    //SignUp_Page signup;
    Signup sign_up;
    @BeforeMethod
    public void setUpPage() {
        sign_up = new Signup(driver1);
    }

    @Test
    public void testSignUp_Page() throws Exception {

        String filePath = "testData/TestData.xlsx";
        String sheetName = "SignupData";

        // Read Excel Data
        List<Map<String, String>> test_Data = ExcelReader.readExcel(filePath, sheetName);

        // Example: Use the first row of test data
        String Pass1 = test_Data.get(0).get("SetPassword");
        String Pass2 = test_Data.get(0).get("ConfirmPassword");
        String username=test_Data.get(0).get("UserName");
        String user_location=test_Data.get(0).get("Location");
        String user_bio=test_Data.get(0).get("Bio");
        String Handle=test_Data.get(0).get("UserHandle");
        String email=test_Data.get(0).get("Email");


        test.info("SignUp Test Started");
        sign_up.setSignUp_page();
        Thread.sleep(2000);
        sign_up.setEnter_mail(email);
        Thread.sleep(2000);
        sign_up.setCheckbox();
        Thread.sleep(2000);
        sign_up.set_Signup_btn();
        Thread.sleep(2000); // Wait for OTP email to arrive
        Signup.getLatestOtp("awatekunal1@gmail.com","tekm qazj lbfi nfmw");
        Thread.sleep(2000);
        Signup.enterOtpInBox( "awatekunal1@gmail.com","tekm qazj lbfi nfmw"); // Fetch and enter OTP
        Thread.sleep(2000);
        sign_up.click_next_after_otp();
        Thread.sleep(2000);
        sign_up.password_setup(Pass1,Pass2);
        Thread.sleep(2000);
        sign_up.User_details(username,user_location,user_bio);
        Thread.sleep(2000);
        sign_up.User_handle(Handle);
//        Thread.sleep(2000);
//        sign_up.subscribe_trial();
//        Thread.sleep(2000);
//        sign_up.deleteAccount();


        test.pass("SignUp Test passed");
    }
}
