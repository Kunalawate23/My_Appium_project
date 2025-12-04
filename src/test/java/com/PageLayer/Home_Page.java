package com.PageLayer;

import io.appium.java_client.AppiumBy.ByAndroidUIAutomator;
import io.appium.java_client.TouchAction;
//import io.appium.java_client.flutter.android.FlutterAndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.NoSuchElementException;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebElement;
import java.util.HashMap;


import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Map;
import java.util.HashMap;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import java.util.*;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.Point;
import org.openqa.selenium.Point;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.*;
import org.testng.thread.IThreadWorkerFactory;

public class Home_Page {


    AndroidDriver driver1;

    // Constructor to initialize PageFactory{
    public Home_Page(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Home page initialized.");
    }


    public void homepage()
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        // Click on 'Edit Profile'
        By home_page= By.xpath("//android.widget.ImageView[@content-desc=\"Home\n" +
                "Tab 1 of 5\"]");
        WebElement home_ = wait.until(ExpectedConditions.visibilityOfElementLocated(home_page));
        home_.click();

    }

    public void scroll()
    {
        Map<String, Object> params = new HashMap<>();
        params.put("left", 100);    // or 0 for full width swipe
        params.put("top", 300);
        params.put("width", 600);   // tune as per your need
        params.put("height", 1200); // tune as per your need
        params.put("direction", "down");
        params.put("percent", 0.8); // how much to swipe (0.0 to 1.0)

        ((JavascriptExecutor) driver1).executeScript("mobile: swipeGesture", params);


    }

    public void Fellow_Readers() throws InterruptedException {
        // Scroll to a specific element using strategy and selector

        HashMap<String, Object> scrollParams = new HashMap<>();
        scrollParams.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
        scrollParams.put("selector", "Pune\\nCurrently Reading:"); // The ID or locator of the element
        scrollParams.put("direction", "down"); // Direction: "up", "down", "left", or "right"
        ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

        try {

            WebElement element = driver1.findElement(AppiumBy.xpath("//android.widget.Button[contains(@content-desc, 'Matches')]\n"));
            /* Perform click operation */
            element.click();
            System.out.println("Scroll upto Fellow readers list");
        } catch (Exception e) {
            System.err.println("Failed to scroll or click the element: " + e.getMessage());
        }
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By invite = By.xpath("//android.widget.ImageView[@content-desc=\"Invite\"]");
        WebElement invite_ = wait.until(ExpectedConditions.visibilityOfElementLocated(invite));
        invite_.click();

        By select_club = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]");
        WebElement club_ = wait.until(ExpectedConditions.visibilityOfElementLocated(select_club));
        club_.click();

        By club_name = By.xpath("(//android.view.View[@content-desc])[2]");
        WebElement club_invite = wait.until(ExpectedConditions.visibilityOfElementLocated(club_name));
        club_invite.click();


        By msg = By.xpath("//android.widget.EditText");
        WebElement entr_msg = wait.until(ExpectedConditions.visibilityOfElementLocated(msg));
        entr_msg.click();
        entr_msg.sendKeys("Hello");


        By club_invite_ = By.xpath("//android.widget.Button[@content-desc=\"Invite\"]");
        WebElement club_inv = wait.until(ExpectedConditions.visibilityOfElementLocated(club_invite_));
        club_inv.click();

        Thread.sleep(3000);

        By error_msg = By.xpath("//android.view.View[@content-desc=\"An invite to join your club has already been sent to this user\"]");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
        String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
        System.out.println("Error Occured :" + contentDesc);


        By check_popup = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(check_popup));
        popup.click();


        By close_popup_ = By.xpath("//android.view.View[@content-desc=\"Scrim\"]");
        WebElement close_ = wait.until(ExpectedConditions.visibilityOfElementLocated(close_popup_));
        close_.click();

    }

    public void setProceed_to_club_left_until_found_and_click(String targetDescription, int maxScrolls) {
        boolean elementFound = false;
        int scrollsPerformed = 0;

        // Locator for the element we want to find
        By elementLocator = By.xpath("//android.widget.ImageView[contains(@content-desc, 'Geraldine Brooks') and contains(@content-desc, 'Impromptu #1')]");

        // Parameters for horizontal scroll
        HashMap<String, Object> horizontalScrollParams = new HashMap<>();
        horizontalScrollParams.put("strategy", "-android uiautomator");
        horizontalScrollParams.put("selector",
                "new UiScrollable(new UiSelector().scrollable(true)).setAsHorizontalList()" +
                        ".scrollForward();"); // Using scrollForward for continuous scrolling
        horizontalScrollParams.put("direction", "left"); // Explicitly set direction (though scrollForward implies it)

        while (!elementFound && scrollsPerformed < maxScrolls) {
            try {
                WebElement element = driver1.findElement(elementLocator);
                element.click();
                System.out.println("Found and clicked the element with description containing: " + targetDescription + " after " + (scrollsPerformed + 1) + " scrolls.");
                elementFound = true;
            } catch (NoSuchElementException e) {
                System.out.println("Element not found after scroll " + (scrollsPerformed + 1) + ". Scrolling further...");
                ((JavascriptExecutor) driver1).executeScript("mobile: scroll", horizontalScrollParams);
                scrollsPerformed++;
                // Optional: Add a small delay to allow UI to update after scroll
                try {
                    TimeUnit.SECONDS.sleep(2); // Adjust as needed
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    System.err.println("Interrupted during scroll delay.");
                    return;
                }
            } catch (Exception e) {
                System.err.println("An error occurred while trying to find or click: " + e.getMessage());
                return; // Exit on other errors to prevent infinite loops
            }
        }

        if (!elementFound) {
            System.err.println("Element with description containing '" + targetDescription + "' not found after " + maxScrolls + " horizontal scrolls.");
        }
    }

    // Example of how to call this enhanced method:
    public void takeScreenshot(String status) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filePath = System.getProperty("user.dir") + "\\Screenshots\\Club_info" + status + "_" + timestamp + ".png";
            TakesScreenshot screenshot = (TakesScreenshot) driver1;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            if (destFile.getParentFile().mkdirs()) {
                System.out.println("Created screenshot directory.");
            }
            FileHandler.copy(srcFile, destFile);
            System.out.println("Screenshot saved at: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }


    public void setProceed_to_fellow_reader_left_until_found_and_click(String targetDescription, int maxScrolls) {
        boolean elementFound = false;
        int scrollsPerformed = 0;

        // Locator for the element we want to find
        By elementLocator = By.xpath("(//android.widget.ImageView[contains(@content-desc, 'Maroti') and contains(@content-desc, 'Pune:')])[1]");

        String uiSelector =
                "new UiScrollable(" +
                        "   new UiSelector()" +
                        "     .className(\"android.widget.HorizontalScrollView\")" +  // only HorizontalScrollViews
                        "     .instance(1)" +                                        // the SECOND one, zero-based
                        "     .scrollable(true)" +                                  // ensure it’s scrollable
                        ")" +
                        ".setAsHorizontalList()" +                                    // treat it as a horizontal list
                        ".scrollForward();";

        // Parameters for horizontal scroll
        HashMap<String, Object> horizontalScrollParams = new HashMap<>();
        horizontalScrollParams.put("strategy", "-android uiautomator");
        horizontalScrollParams.put("selector", uiSelector);
        // Using scrollForward for continuous scrolling
        horizontalScrollParams.put("direction", "left"); // Explicitly set direction (though scrollForward implies it)

        while (!elementFound && scrollsPerformed < maxScrolls) {
            try {
                WebElement element = driver1.findElement(elementLocator);
                element.click();
                System.out.println("Found and clicked the element with description containing: " + targetDescription + " after " + (scrollsPerformed + 1) + " scrolls.");
                elementFound = true;
            } catch (NoSuchElementException e) {
                System.out.println("Element not found after scroll " + (scrollsPerformed + 1) + ". Scrolling further...");
                ((JavascriptExecutor) driver1).executeScript("mobile: scroll", horizontalScrollParams);
                scrollsPerformed++;
                // Optional: Add a small delay to allow UI to update after scroll
                try {
                    TimeUnit.SECONDS.sleep(2); // Adjust as needed
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                    System.err.println("Interrupted during scroll delay.");
                    return;
                }
            } catch (Exception e) {
                System.err.println("An error occurred while trying to find or click: " + e.getMessage());
                return; // Exit on other errors to prevent infinite loops
            }
        }

        if (!elementFound) {
            System.err.println("Element with description containing '" + targetDescription + "' not found after " + maxScrolls + " horizontal scrolls.");
        }
    }

    public void mutual_bookcase() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By bookcase = By.xpath("//android.widget.ScrollView/android.view.View[7]/android.view.View");

        WebElement mutual_bookcase = wait.until(ExpectedConditions.visibilityOfElementLocated(bookcase));
        String text = mutual_bookcase.getText();
        System.out.println("Text from mutual bookcase: " + text);  // Now it prints the fetched text
    }


    public void takeScreenshot1(String status) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filePath = System.getProperty("user.dir") + "\\Screenshots\\Reader_info" + status + "_" + timestamp + ".png";
            TakesScreenshot screenshot = (TakesScreenshot) driver1;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            File destFile = new File(filePath);
            if (destFile.getParentFile().mkdirs()) {
                System.out.println("Created screenshot directory.");
            }
            FileHandler.copy(srcFile, destFile);
            System.out.println("Screenshot saved at: " + filePath);
        } catch (IOException e) {
            System.err.println("Failed to take screenshot: " + e.getMessage());
        }
    }



}

















