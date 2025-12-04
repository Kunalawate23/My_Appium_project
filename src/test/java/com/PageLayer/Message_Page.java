package com.PageLayer;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.HashMap;

public class Message_Page {

    AndroidDriver driver1;

    // Constructor to initialize PageFactory
    public Message_Page(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Message initialized.");
    }

    // Actions
    public void Msg_page(){
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By mes_page12 = By.xpath("//android.widget.Button[@content-desc=\"Messages\n" +
                "Tab 3 of 5\"]/android.widget.ImageView[2]");
        By message_page = By.xpath("//android.widget.ImageView[@content-desc=\"Messages\n" +
                "Tab 3 of 5\"]");
        try {
            WebElement msgElement1 = wait.until(ExpectedConditions.visibilityOfElementLocated(message_page));
            msgElement1.click();
        } catch (TimeoutException e) {
            WebElement msgElement2 = wait.until(ExpectedConditions.visibilityOfElementLocated(mes_page12));
            msgElement2.click();
        }

    }


    public void setMessage_thread() throws InterruptedException {
        // Scroll to a specific element using strategy and selector

        HashMap<String, Object> scrollParams = new HashMap<>();
        scrollParams.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
        scrollParams.put("selector", "Fearless"); // The ID or locator of the element
        scrollParams.put("direction", "down"); // Direction: "up", "down", "left", or "right"
        ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

        try {

            WebElement element = driver1.findElement(AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Fearless\"]"));
            /* Perform click operation */
            element.click();
            System.out.println("Scroll upto particular club message thread");
        } catch (Exception e) {
            System.err.println("Failed to scroll or click the element: " + e.getMessage());
        }
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By enter_msg = By.xpath("//android.widget.EditText");
        WebElement msg_ = wait.until(ExpectedConditions.visibilityOfElementLocated(enter_msg));
        msg_.click();
        msg_.clear();
        msg_.sendKeys("Hello Everyone");
        driver1.hideKeyboard();

        By send_msg = By.xpath("//android.widget.Button");
        WebElement msg_send_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(send_msg));
        msg_send_btn.click();

        Thread.sleep(2000);


        By close_message_ = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]");
        WebElement close_ = wait.until(ExpectedConditions.visibilityOfElementLocated(close_message_));
        close_.click();

    }



}

