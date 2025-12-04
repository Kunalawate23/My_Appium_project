package com.TestLayer;

import com.BaseLayer.TestBase1;
import com.PageLayer.Message_Page;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MessageTest extends TestBase1 {
    Message_Page message;

    @BeforeMethod
    public void setUpPage() {
        message = new Message_Page(driver1);

    }

    @Test(dependsOnMethods = {"com.TestLayer.ProfileTest.testProfilePage"})
    public void testMessagePage() throws InterruptedException {

        test.info("Message test started");
        message.Msg_page();
        Thread.sleep(2000);
        message.setMessage_thread();





    }
}


