package com.PageLayer;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.TouchAction;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import java.time.Duration;
import java.util.Arrays;


import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

public class Clubs_Page {

// Constructor to initialize PageFactory
       AndroidDriver driver1;
public Clubs_Page(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Message initialized.");
        }

public void setClubs_page(){
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By club_page12 = By.xpath("//android.widget.ImageView[@content-desc=\"Clubs\n" +
                "Tab 4 of 5\"]");
        By club_page = By.xpath("//android.widget.Button[@content-desc=\"Clubs\n" +
                "Tab 4 of 5\"]/android.widget.ImageView[2]");
        try {
                WebElement msgElement1 = wait.until(ExpectedConditions.visibilityOfElementLocated(club_page12));
                msgElement1.click();
        } catch (TimeoutException e) {
                WebElement msgElement2 = wait.until(ExpectedConditions.visibilityOfElementLocated(club_page));
                msgElement2.click();
        }
        }

        public void create_club_standing(String club_name)
        {
                WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

                By new_club = By.xpath("(//android.widget.Button[@content-desc=\"New\"])[1]");
                WebElement clubElement = wait.until(ExpectedConditions.visibilityOfElementLocated(new_club));
                clubElement.click();


                By enter_name = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.EditText[1]");
                WebElement club2Element = wait.until(ExpectedConditions.visibilityOfElementLocated(enter_name));
                club2Element.click();
                club2Element.clear();
                club2Element.sendKeys(club_name);
                driver1.hideKeyboard();

                By create_club_btn = By.xpath("//android.widget.Button[@content-desc=\"Create Club\"]");
                WebElement club3Element = wait.until(ExpectedConditions.visibilityOfElementLocated(create_club_btn));
                club3Element.click();

                By error_msg = By.xpath("//android.view.View[@content-desc=\"Test_Club Book Club Created\"]");
                WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
                String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
                System.out.println("Popup Occured* :" + contentDesc);
                System.out.println("----------------------------------------------------");

                By ok_btn =By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
                WebElement club4Element = wait.until(ExpectedConditions.visibilityOfElementLocated(ok_btn));
                club4Element.click();




        }

        public void close_club() throws InterruptedException {

                By scrollAreaLocator = By.xpath("//android.widget.ScrollView/android.view.View[2]/android.view.View");
                WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

                int maxScrolls = 20;
                boolean found = false;
                WebElement scrollArea = null;

                try {
                        scrollArea = driver1.findElement(scrollAreaLocator);
                } catch (NoSuchElementException e) {
                        throw new RuntimeException("Scrollable container not found!");
                }

                for (int i = 0; i < maxScrolls; i++) {
                        try {
                                String clubName = "Test_Club";
                                By clubSelector = By.xpath("//android.view.View[@content-desc=\"" + clubName + "\"]");
                                WebElement selectClub = wait.until(ExpectedConditions.visibilityOfElementLocated(clubSelector));
                                selectClub.click();
                                Thread.sleep(500); //


                                By leader_admin = By.xpath("//android.widget.Button[@content-desc=\"Leader Admin\"]");
                                WebElement leaderaction = wait.until(ExpectedConditions.visibilityOfElementLocated(leader_admin));
                                leaderaction.click();

                                // Close Club
                                By close_club = By.xpath("//android.view.View[@content-desc=\"Close Club\"]");
                                WebElement closeclb = wait.until(ExpectedConditions.visibilityOfElementLocated(close_club));
                                closeclb.click();

                                // Confirm Close
                                By confirm_close = By.xpath("//android.widget.Button[@content-desc=\"Close\"]");
                                WebElement close_clb_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(confirm_close));
                                close_clb_btn.click();

                                By error_msg = By.xpath("//android.view.View[@content-desc=\"This club has been closed.\"]");
                                WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
                                String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
                                System.out.println("Popup Occured*:" + contentDesc);
                                System.out.println("----------------------------------------------------");

                                // OK Popup
                                By close_popup = By.xpath("//android.widget.Button[@content-desc=\"OK\"]");
                                WebElement close_msg = wait.until(ExpectedConditions.visibilityOfElementLocated(close_popup));
                                close_msg.click();

                                found = true;
                                break;
                        } catch (NoSuchElementException | TimeoutException e) {
                                performHorizontalScrollW3C(driver1, scrollArea); // Horizontal scroll!
                                Thread.sleep(500);
                        }
                }
                if (!found) {
                        throw new RuntimeException("Club not found after scrolling!");
                }
        }

        // --- W3C Actions horizontal scroll helper ---
        public void performHorizontalScrollW3C(WebDriver driver1, WebElement scrollArea) {
                int areaX = scrollArea.getLocation().getX();
                int areaY = scrollArea.getLocation().getY();
                int areaWidth = scrollArea.getSize().getWidth();
                int areaHeight = scrollArea.getSize().getHeight();

                // Middle of container vertically
                int startY = areaY + areaHeight / 2;
                // Swipe from right (90%) to left (10%)
                int startX = areaX + (int)(areaWidth * 0.9);
                int endX = areaX + (int)(areaWidth * 0.1);

                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
                Sequence swipe = new Sequence(finger, 1);

                swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
                swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
                swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, startY));
                swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

                // Correct in your scroll helper
                ((AndroidDriver) driver1).perform(Arrays.asList(swipe));



        }

        public void create_impromptu_club(String club_name)
        {

                WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

                By new_club1 = By.xpath("(//android.widget.Button[@content-desc=\"New\"])[2]");
                WebElement clubElement1 = wait.until(ExpectedConditions.visibilityOfElementLocated(new_club1));
                clubElement1.click();

                By enter_name = By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
                WebElement club2Element = wait.until(ExpectedConditions.visibilityOfElementLocated(enter_name));
                club2Element.click();
                club2Element.clear();
                club2Element.sendKeys(club_name);
                driver1.hideKeyboard();

                By imp_club=By.xpath("//android.widget.ScrollView/android.view.View[2]/android.view.View/android.view.View/android.view.View[2]");
                WebElement imp=wait.until(ExpectedConditions.visibilityOfElementLocated(imp_club));
                imp.click();

                HashMap<String, Object> scrollParams1 = new HashMap<>();
                scrollParams1.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
                scrollParams1.put("selector", "Create Club"); // The ID or locator of the element
                scrollParams1.put("direction", "down"); // Direction: "up", "down", "left", or "right"
                ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams1);

                By create_club_btn = By.xpath("//android.widget.Button[@content-desc=\"Create Club\"]");
                WebElement club3Element = wait.until(ExpectedConditions.visibilityOfElementLocated(create_club_btn));
                club3Element.click();

                By error_msg = By.xpath("//android.view.View[@content-desc=\"Hello Impromptu Club Created\"]");
                WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
                String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
                System.out.println("Popup Occured* :" + contentDesc);
                System.out.println("----------------------------------------------------");

                By ok_btn =By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
                WebElement club4Element = wait.until(ExpectedConditions.visibilityOfElementLocated(ok_btn));
                club4Element.click();

        }

        public void scroll_to_imp()
        {

                HashMap<String, Object> scrollParams1 = new HashMap<>();
                scrollParams1.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
                scrollParams1.put("selector", "Madera de Boj"); // The ID or locator of the element
                scrollParams1.put("direction", "down"); // Direction: "up", "down", "left", or "right"
                ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams1);

        }

        public void close_imprompu_tclub() throws InterruptedException {
                String clubName = "Hello";
                By clubSelector = By.xpath("//android.view.View[@content-desc=\"" + clubName + "\"]");
                By scrollAreaLocator = By.xpath("//android.widget.ScrollView/android.view.View[4]/android.view.View");
                WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(10));

                int maxScrolls = 20;
                boolean found = false;
                WebElement scrollArea = null;

                try {
                        scrollArea = driver1.findElement(scrollAreaLocator);
                } catch (NoSuchElementException e) {
                        throw new RuntimeException("Scrollable container not found!");
                }

                for (int i = 0; i < maxScrolls; i++) {
                        try {
                                WebElement selectClub = wait.until(ExpectedConditions.visibilityOfElementLocated(clubSelector));
                                selectClub.click();

                                // Leader Admin
                                By leader_admin = By.xpath("//android.widget.Button[@content-desc=\"Leader Admin\"]");
                                WebElement leaderaction = wait.until(ExpectedConditions.visibilityOfElementLocated(leader_admin));
                                leaderaction.click();

                                // Close Club
                                By close_club = By.xpath("//android.view.View[@content-desc=\"Close Club\"]");
                                WebElement closeclb = wait.until(ExpectedConditions.visibilityOfElementLocated(close_club));
                                closeclb.click();

                                // Confirm Close
                                By confirm_close = By.xpath("//android.widget.Button[@content-desc=\"Close\"]");
                                WebElement close_clb_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(confirm_close));
                                close_clb_btn.click();

                                By error_msg = By.xpath("//android.view.View[@content-desc=\"This club has been closed.\"]");
                                WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
                                String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
                                System.out.println("Popup Occured*:" + contentDesc);
                                System.out.println("----------------------------------------------------");

                                // OK Popup
                                By close_popup = By.xpath("//android.widget.Button[@content-desc=\"OK\"]");
                                WebElement close_msg = wait.until(ExpectedConditions.visibilityOfElementLocated(close_popup));
                                close_msg.click();

                                found = true;
                                break;
                        } catch (NoSuchElementException | TimeoutException e) {
                                performHorizontalScrollW3C(driver1, scrollArea); // Horizontal scroll!
                                Thread.sleep(500);
                        }
                }
                if (!found) {
                        throw new RuntimeException("Club not found after scrolling!");
                }
        }


}





