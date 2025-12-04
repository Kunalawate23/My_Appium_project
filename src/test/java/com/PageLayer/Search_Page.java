package com.PageLayer;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Search_Page {
    AndroidDriver driver1;

    // Constructor to initialize PageFactory
    public Search_Page(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Search initialized.");
    }

    public void setSearch_page(){
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By search_page = By.xpath("//android.widget.ImageView[@content-desc=\"Search\n" +
                "Tab 5 of 5\"]");
        WebElement search_ = wait.until(ExpectedConditions.visibilityOfElementLocated(search_page));
        search_.click();

    }

    public void Search_section()
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By send_text = By.xpath("//android.widget.EditText");
        WebElement user_prompt_ = wait.until(ExpectedConditions.visibilityOfElementLocated(send_text));
        user_prompt_.click();
        user_prompt_.clear();
        user_prompt_.sendKeys("Kanad");

        By click_on_user_pro = By.xpath("//android.view.View[@content-desc=\"@K216\"]");
        WebElement profile_of_user = wait.until(ExpectedConditions.visibilityOfElementLocated(click_on_user_pro));
        profile_of_user.click();

    }

    public void select_dropdown() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By _invite = By.xpath("//android.widget.Button[@content-desc=\"Invite\"]");
        WebElement invite_to_user = wait.until(ExpectedConditions.visibilityOfElementLocated(_invite));
        invite_to_user.click();

        Thread.sleep(2000);

        By invite_dropdown_ = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]");
        WebElement invite_drop = wait.until(ExpectedConditions.visibilityOfElementLocated(invite_dropdown_));
        invite_drop.click();

    }

    public void select_user_profile() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By invite_club = By.xpath("//android.view.View[@content-desc=\"Helll\"]");
        WebElement invite_drop_club = wait.until(ExpectedConditions.visibilityOfElementLocated(invite_club));
        invite_drop_club.click();

        By enter_msg = By.xpath("//android.widget.EditText");
        WebElement msg_ = wait.until(ExpectedConditions.visibilityOfElementLocated(enter_msg));
        msg_.click();
        msg_.clear();
        msg_.sendKeys("Hello");
        driver1.hideKeyboard();

        By invite_final = By.xpath("//android.widget.Button[@content-desc=\"Invite\"]");
        WebElement final_inv = wait.until(ExpectedConditions.visibilityOfElementLocated(invite_final));
        final_inv.click();

        By error_msg = By.xpath("//android.view.View[@content-desc=\"Your invitation has been sent!\"]");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
        String contentDesc = err.getDomAttribute("content-desc");
        System.out.println("Popup Message* :" + contentDesc);
        System.out.println("----------------------------------------------------");

        By close_popup = By.xpath("//android.widget.Button[@content-desc=\"Ok\"]");
        WebElement popup_msg = wait.until(ExpectedConditions.visibilityOfElementLocated(close_popup));
        popup_msg.click();

        By close_profile = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]");
        WebElement popup_close = wait.until(ExpectedConditions.visibilityOfElementLocated(close_profile));
        popup_close.click();

        By send_text = By.xpath("//android.widget.EditText[@text=\"Kanad\"]");
        WebElement user_prompt_ = wait.until(ExpectedConditions.visibilityOfElementLocated(send_text));
        user_prompt_.clear();
    }

    public void into_book() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By click_on_who_in_book = By.xpath("//android.widget.Button[@content-desc=\"Who’s Into This Book?\"]");
        WebElement in_book = wait.until(ExpectedConditions.visibilityOfElementLocated(click_on_who_in_book));
        in_book.click();

        By book_name = By.xpath("//android.widget.EditText");
        WebElement book = wait.until(ExpectedConditions.visibilityOfElementLocated(book_name));
        book.click();
        book.sendKeys("Quicksilver");

        By click_on_book = By.xpath("//android.view.View[@content-desc=\"Quicksilver\"]");
        WebElement Select_book = wait.until(ExpectedConditions.visibilityOfElementLocated(click_on_book));
        Select_book.click();

        By error_msg = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[6]/android.view.View");
        WebElement err = wait.until(ExpectedConditions.visibilityOfElementLocated(error_msg));
        String contentDesc = err.getDomAttribute("content-desc");
        System.out.println("Popup Message* :" + contentDesc);
        System.out.println("--------------------------------------------------------------------------");

        By click_on_backbtn = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[1]");
        WebElement click_back = wait.until(ExpectedConditions.visibilityOfElementLocated(click_on_backbtn));
        click_back.click();
        Thread.sleep(1000);
        driver1.hideKeyboard();

        By clear_search = By.xpath("//android.widget.EditText[@text=\"Quicksilver\"]/android.view.View");
        WebElement cls_book = wait.until(ExpectedConditions.visibilityOfElementLocated(clear_search));
        cls_book.click();



    }



}





