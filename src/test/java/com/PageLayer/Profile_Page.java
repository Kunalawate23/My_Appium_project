package com.PageLayer;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.*;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;

public class Profile_Page {

    AndroidDriver driver1;

    // Constructor to initialize PageFactory
    public Profile_Page(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Profile Page initialized.");

     }


    public void Edit_user_profile(String username,String location,String userbio) {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20)); // Declare outside so it's accessible in both try and finally

        // Click on 'Edit Profile'
        By eprLocator = By.xpath("//android.widget.Button[@content-desc=\"Edit Profile\"]");
        WebElement eprElement = wait.until(ExpectedConditions.visibilityOfElementLocated(eprLocator));
        eprElement.click();

        //Edit profile picture
        By pro_pict = By.xpath("//android.widget.Button[@content-desc=\"Edit\"]");
        WebElement pict_edit = wait.until(ExpectedConditions.visibilityOfElementLocated(pro_pict));
        pict_edit.click();

        By choose_photo = By.xpath("//android.widget.Button[@content-desc=\"Choose Photo\"]");
        WebElement pict_choose = wait.until(ExpectedConditions.visibilityOfElementLocated(choose_photo));
        pict_choose.click();

        By select_photo = By.xpath("(//android.widget.ImageView[@resource-id=\"com.google.android.documentsui:id/icon_thumb\"])[4]");
        WebElement pict_pick = wait.until(ExpectedConditions.visibilityOfElementLocated(select_photo));
        pict_pick.click();

        By crop_photo = By.xpath("//android.widget.Button[@content-desc=\"Crop\"]");
        WebElement crop = wait.until(ExpectedConditions.visibilityOfElementLocated(crop_photo));
        crop.click();

        By update_msg = By.xpath("//android.view.View[@content-desc=\"Profile picture updated successfully\"]");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(update_msg));
        String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
        System.out.println("Edit Profile Picture :" + contentDesc);


        By final_ok = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        WebElement close_msg = wait.until(ExpectedConditions.visibilityOfElementLocated(final_ok));
        close_msg.click();
        System.out.println("----------------------------------------------------------------");



        By user_name = By.xpath("//android.widget.EditText[contains(@text, 'Kunal')]\n");
        WebElement name = wait.until(ExpectedConditions.visibilityOfElementLocated(user_name));
        name.click();
        name.clear();
        name.sendKeys(username);
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));

        By user_loc = By.xpath("//android.widget.EditText[contains(@text, 'Pune')]\n");
        WebElement loc = wait.until(ExpectedConditions.visibilityOfElementLocated(user_loc));
        loc.click();
        loc.clear();
        loc.sendKeys(location);
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));;

        By user_bio = By.xpath("//android.widget.EditText[contains(@text, 'Hello')]\n");
        WebElement bio = wait.until(ExpectedConditions.visibilityOfElementLocated(user_bio));
        bio.click();
        bio.clear();
        bio.sendKeys(userbio);
        driver1.hideKeyboard();

        HashMap<String, Object> scrollParams = new HashMap<>();
        scrollParams.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
        scrollParams.put("selector", "Save"); // The ID or locator of the element
        scrollParams.put("direction", "up"); // Direction: "up", "down", "left", or "right"
        ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

        By save_profile_ = By.xpath("//android.widget.Button[@content-desc=\"Save\"]");
        WebElement profile_save = wait.until(ExpectedConditions.visibilityOfElementLocated(save_profile_));
        profile_save.click();

    }


    public void Edit_to_be_read(String tbrbook) throws InterruptedException
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20)); // Declare outside so it's accessible in both try and finally

        // Click on 'Edit Profile'
        By tobe_read = By.xpath("//android.widget.Button[@content-desc=\"Edit To-Be-Read\"]");
        WebElement eprElement = wait.until(ExpectedConditions.visibilityOfElementLocated(tobe_read));
        eprElement.click();

        By add_book = By.xpath("//android.widget.Button[@content-desc=\"Add New\"]");
        WebElement book_add = wait.until(ExpectedConditions.visibilityOfElementLocated(add_book));
        book_add.click();

        By enter_book_name = By.xpath("//android.widget.EditText");
        WebElement name_of_book = wait.until(ExpectedConditions.visibilityOfElementLocated(enter_book_name));
        name_of_book.click();
        name_of_book.sendKeys(tbrbook);

        By select_book = By.xpath("//android.view.View[@content-desc=\"Roar\n" +
                "Cora Carmack\"]");
        WebElement book_select = wait.until(ExpectedConditions.visibilityOfElementLocated(select_book));
        book_select.click();

        By add = By.xpath("//android.widget.Button[@content-desc=\"Add\"]");
        WebElement book_add_ = wait.until(ExpectedConditions.visibilityOfElementLocated(add));
        book_add_.click();

        Thread.sleep(2000);
        By error_msg = By.xpath("//android.view.View[@content-desc=\"This book is in your to-be-read list\"]");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
        String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
        System.out.println("Error Occured ❌ :" + contentDesc);
        System.out.println("----------------------------------------------------------------");

        By close_popup_ = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        WebElement close_ = wait.until(ExpectedConditions.visibilityOfElementLocated(close_popup_));
        close_.click();

        By back_btn = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View[1]/android.widget.ImageView[1]");
        WebElement back = wait.until(ExpectedConditions.visibilityOfElementLocated(back_btn));
        back.click();

    }


    public void takeScreenshot1(String status) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filePath = System.getProperty("user.dir") + "\\Screenshots\\negative_test_" + status + "_" + timestamp + ".png";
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

    public void setProceed_to_Scroll() {
        // Scroll to a specific element using strategy and selector
        HashMap<String, Object> scrollParams = new HashMap<>();
        scrollParams.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
        scrollParams.put("selector", "Edit To-Be-Read"); // The ID or locator of the element
        scrollParams.put("direction", "down"); // Direction: "up", "down", "left", or "right"
        ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

        try {
            // Perform the scroll until the element is found

            ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

            // Locate the element (assuming the strategy and selector work)

            WebElement element = driver1.findElement(AppiumBy.accessibilityId("Edit To-Be-Read"));
            /* Perform click operation */
            element.click();
            System.out.println("Edit To-Be-Read");
        } catch (Exception e) {
            System.err.println("Failed to scroll or click the element: " + e.getMessage());
        }

    }


    public void takeScreenshot(String status) {
        try {
            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filePath = System.getProperty("user.dir") + "\\Screenshots\\book_" + status + "_" + timestamp + ".png";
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

    public void Edit_curretly_reading_(String ecrbook) {
        // Scroll to a specific element using strategy and selector
        HashMap<String, Object> scrollParams = new HashMap<>();
        scrollParams.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
        scrollParams.put("selector", "Edit Currently Reading"); // The ID or locator of the element
        scrollParams.put("direction", "down"); // Direction: "up", "down", "left", or "right"
        ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

        try {
            // Perform the scroll until the element is found

            ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

            // Locate the element (assuming the strategy and selector work)

            WebElement element = driver1.findElement(AppiumBy.accessibilityId("Edit Currently Reading"));
            /* Perform click operation */
            element.click();
            System.out.println("Edit Currently Reading");
        } catch (Exception e) {
            System.err.println("Failed to scroll or click the element: " + e.getMessage());
        }
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        // Mark as complete
        By markcomplete = By.xpath("(//android.widget.Button[@content-desc=\"Mark as Complete\"])[2]");
        WebElement mkcomplete = wait.until(ExpectedConditions.visibilityOfElementLocated(markcomplete));
        mkcomplete.click();

        By date_selector = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[6]");
        WebElement pickdate = wait.until(ExpectedConditions.visibilityOfElementLocated(date_selector));
        pickdate.click();

        By mark_month = By.xpath("//android.widget.Button[@content-desc=\"Jun\"]");
        WebElement month = wait.until(ExpectedConditions.visibilityOfElementLocated(mark_month));
        month.click();

        By mark_ok = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        WebElement ok_ = wait.until(ExpectedConditions.visibilityOfElementLocated(mark_ok));
        ok_.click();

        By mark_ratings = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[9]");
        WebElement rate = wait.until(ExpectedConditions.visibilityOfElementLocated(mark_ratings));
        rate.click();

        By mark_final_complete = By.xpath("//android.widget.Button[@content-desc=\"Complete\"]");
        WebElement complete_ok = wait.until(ExpectedConditions.visibilityOfElementLocated(mark_final_complete));
        complete_ok.click();

        // Click on 'Edit Profile'
        By add = By.xpath("//android.widget.Button[@content-desc=\"Add New\"]");
        WebElement add_ecr = wait.until(ExpectedConditions.visibilityOfElementLocated(add));
        add_ecr.click();

        By send_text = By.xpath("//android.widget.EditText");
        WebElement book_name = wait.until(ExpectedConditions.visibilityOfElementLocated(send_text));
        book_name.click();
        book_name.sendKeys(ecrbook);

        By select_book = By.xpath("//android.view.View[@content-desc=\"Boing!\n" +
                "Sean  Taylor\"]");
        WebElement book_select = wait.until(ExpectedConditions.visibilityOfElementLocated(select_book));
        book_select.click();

        By final_add = By.xpath("//android.widget.Button[@content-desc=\"Add\"]");
        WebElement add_book = wait.until(ExpectedConditions.visibilityOfElementLocated(final_add));
        add_book.click();

        By error_msg = By.xpath("//android.view.View[@content-desc=\"This book is currently in your all-books-read section. Would you like to re-read it and move it to your currently reading list?\"]");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
        String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
        System.out.println("Error Occured ❌:" + contentDesc);
        System.out.println("Book moved from All books read to currently reading");
        System.out.println("----------------------------------------------------");

        By move_book = By.xpath("//android.widget.Button[@content-desc=\"Move\"]");
        WebElement movebk = wait.until(ExpectedConditions.visibilityOfElementLocated(move_book));
        movebk.click();

        By back_btn = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View[1]/android.widget.ImageView[1]");
        WebElement back_btn_ = wait.until(ExpectedConditions.visibilityOfElementLocated(back_btn));
        back_btn_.click();

    }

    public void All_books_reading(String abrbook) {
        // Scroll to a specific element using strategy and selector
        HashMap<String, Object> scrollParams = new HashMap<>();
        scrollParams.put("strategy", "accessibility id"); // Strategy (e.g., "accessibility id", "xpath")
        scrollParams.put("selector", "View/Edit All Books Read"); // The ID or locator of the element
        scrollParams.put("direction", "down"); // Direction: "up", "down", "left", or "right"
        ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

        try {
            // Perform the scroll until the element is found

            ((JavascriptExecutor) driver1).executeScript("mobile: scroll", scrollParams);

            // Locate the element (assuming the strategy and selector work)

            WebElement element = driver1.findElement(AppiumBy.accessibilityId("View/Edit All Books Read"));
            /* Perform click operation */
            element.click();
            System.out.println("View/Edit All Books Read");
        } catch (Exception e) {
            System.err.println("Failed to scroll or click the element: " + e.getMessage());
        }
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        // Click on 'Edit Profile'
        By add = By.xpath("//android.widget.Button[@content-desc=\"Add New\"]");
        WebElement add_ecr = wait.until(ExpectedConditions.visibilityOfElementLocated(add));
        add_ecr.click();

        By send_text = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]");
        WebElement book_name = wait.until(ExpectedConditions.visibilityOfElementLocated(send_text));
        book_name.click();
        book_name.sendKeys(abrbook);

        By select_book = By.xpath("//android.view.View[@content-desc=\"Cat\n" +
                "B. Kliban\"]");
        WebElement book_select = wait.until(ExpectedConditions.visibilityOfElementLocated(select_book));
        book_select.click();

        By checkbox_ = By.xpath("//android.widget.CheckBox");
        WebElement unknown = wait.until(ExpectedConditions.visibilityOfElementLocated(checkbox_));
        unknown.click();

        By ratings = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[7]");
        WebElement rtngs = wait.until(ExpectedConditions.visibilityOfElementLocated(ratings));
        rtngs.click();

        By final_add = By.xpath("//android.widget.Button[@content-desc=\"Add\"]");
        WebElement add_book = wait.until(ExpectedConditions.visibilityOfElementLocated(final_add));
        add_book.click();

        By error_msg = By.xpath("//android.view.View[@content-desc=\"This book is currently in your to-be-read list. Would you like to move it to your all-books-read section?\"]");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
        String contentDesc = err.getDomAttribute("content-desc"); // or "contentDescription"
        System.out.println("Error Occured ❌:" + contentDesc);
        System.out.println("Book moved from To be read section to all books reading section");

        By move_book = By.xpath("//android.widget.Button[@content-desc=\"Move\"]");
        WebElement movebk = wait.until(ExpectedConditions.visibilityOfElementLocated(move_book));
        movebk.click();

        By back_btn = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View[1]/android.widget.ImageView[1]");
        WebElement back_btn_ = wait.until(ExpectedConditions.visibilityOfElementLocated(back_btn));
        back_btn_.click();

    }


    public void select_book_date() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By add_new_book = By.xpath("//android.view.View[@content-desc=\"Add new book +\"]");
        By select_date = By.xpath("//android.widget.ScrollView/android.view.View/android.view.View/android.view.View[4]");
        By set_date = By.xpath("//android.widget.Button[@content-desc=\"May\"]");
        By ok = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        By cancel_addbook = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        By unknown_box = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[6]");

        WebElement addnewbook = wait.until(ExpectedConditions.visibilityOfElementLocated(add_new_book));
        addnewbook.click();

        WebElement date = wait.until(ExpectedConditions.visibilityOfElementLocated(select_date));
        date.click();

        WebElement date_set = wait.until(ExpectedConditions.visibilityOfElementLocated(set_date));
        date_set.click();

        WebElement ok_ = wait.until(ExpectedConditions.visibilityOfElementLocated(ok));
        ok_.click();

        WebElement unk = wait.until(ExpectedConditions.visibilityOfElementLocated(unknown_box));
        unk.click();

        WebElement cancel = wait.until(ExpectedConditions.visibilityOfElementLocated(cancel_addbook));
        cancel.click();

    }

    public void setProceed_to_UserProfile() {
        try {
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
            By profile_btn = By.xpath("//android.widget.ImageView[@content-desc=\"Profile\n" +
                    "Tab 2 of 5\"]");
            WebElement profile_page = wait.until(ExpectedConditions.visibilityOfElementLocated(profile_btn));
            profile_page.click();
            System.out.println("Profile tab clicked.");
        } catch (Exception e) {
            System.err.println("Error clicking Profile Tab: " + e.getMessage());
            throw e;
        }
    }

}






