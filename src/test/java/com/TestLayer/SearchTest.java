package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.Search_Page;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchTest extends TestBase1 {

    Search_Page sPage;


    @BeforeMethod
    public void setUpPage() {
        sPage = new Search_Page((AndroidDriver) driver1);

    }

    @Test (dependsOnMethods = {"com.TestLayer.ClubsTest.testClubsPage"})
    public void testSearchPage() throws InterruptedException {

        test.info("Search Test Started");
        sPage.setSearch_page();
        Thread.sleep(2000);
        sPage.Search_section();
        Thread.sleep(3000);
        sPage.select_dropdown();
        Thread.sleep(1000);
        sPage.select_user_profile();
        Thread.sleep(1000);
        sPage.into_book();


    }
}
