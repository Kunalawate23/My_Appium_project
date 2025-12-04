package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.Clubs_Page;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ClubsTest extends TestBase1 {

   Clubs_Page clubsPage;

    @BeforeMethod
    public void setUpPage() {
        clubsPage = new Clubs_Page(driver1);

    }

    @Test (dependsOnMethods = {"com.TestLayer.MessageTest.testMessagePage"})
    public void testClubsPage() throws InterruptedException {

        test.info("Clubs Test Started");

        clubsPage.setClubs_page();
        Thread.sleep(2000);
        clubsPage.create_club_standing("Test_Club");
        Thread.sleep(2000);
        clubsPage.close_club();
        Thread.sleep(2000);
        clubsPage.create_impromptu_club("Hello");
 //        Thread.sleep(2000);
//        clubsPage.scroll_to_imp();
        Thread.sleep(2000);
        clubsPage.close_imprompu_tclub();


    }

}
