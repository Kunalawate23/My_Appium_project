package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.Home_Page;
import io.appium.java_client.flutter.android.FlutterAndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.appium.java_client.android.AndroidDriver;

public class HomeTest extends TestBase1 {

    Home_Page homePage;

    @BeforeMethod
    public void setUpPage() {
        homePage = new Home_Page((AndroidDriver) driver1);

    }

    @Test//(dependsOnMethods = {"com.TestLayer.ProfileTest.testProfilePage"})
    public void testHomePage() throws InterruptedException {

        test.info("Setting Test Started");
        homePage.homepage();
//        Thread.sleep(1000);
//        homePage.scroll();
//        Thread.sleep(1000);
        homePage.Fellow_Readers();



    }


}