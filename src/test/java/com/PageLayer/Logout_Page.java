package com.PageLayer;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Logout_Page {

     AndroidDriver driver1;

    // Constructor to initialize PageFactory
    public Logout_Page(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Setting page initialized.");
    }



    // Actions

    public void setSetting_page() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By profile = By.xpath("//android.widget.ImageView[@content-desc=\"Profile\n" +
                "Tab 2 of 5\"]");
        WebElement profile_user = wait.until(ExpectedConditions.visibilityOfElementLocated(profile));
        profile_user.click();

    }

    public void change_pass(String currentpass,String newpass,String confirmpass) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By setting = By.xpath("//android.widget.Button[@content-desc=\"Settings\"]");
        WebElement stngs = wait.until(ExpectedConditions.visibilityOfElementLocated(setting));
        stngs.click();

        By setting_ = By.xpath("//android.view.View[@content-desc=\"Change Password\"]");
        WebElement change_pass = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_));
        change_pass.click();

        By setting_1 = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View/android.widget.EditText[1]");
        WebElement current_pass = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_1));
        current_pass.click();
        current_pass.sendKeys(currentpass);
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));

        By setting_2 = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View/android.widget.EditText[2]");
        WebElement new_pass = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_2));
        new_pass.click();
        new_pass.sendKeys(newpass);
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));

        By setting_3 = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View/android.widget.EditText[3]");
        WebElement confirm_pass = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_3));
        confirm_pass.click();
        confirm_pass.sendKeys(confirmpass);
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));
        driver1.hideKeyboard();

        By setting_4 = By.xpath("//android.widget.Button[@content-desc=\"Done\"]");
        WebElement done_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_4));
        done_btn.click();

        Thread.sleep(2000);

        By setting_5 = By.xpath("//android.widget.Button[@content-desc=\"OK\"]");
        WebElement ok_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_5));
        ok_btn.click();







    }

    public void setSetting() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By setting_ = By.xpath("//android.widget.Button[@content-desc=\"Settings\"]");
        WebElement stng = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_));
        stng.click();

        By setting_logout = By.xpath("//android.view.View[@content-desc=\"Logout\"]");
        WebElement stng_log = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_logout));
        stng_log.click();

        By setting_logout_pop = By.xpath("//android.widget.Button[@content-desc=\"Logout\"]");
        WebElement stng_log_pop = wait.until(ExpectedConditions.visibilityOfElementLocated(setting_logout_pop));
        stng_log_pop.click();






    }



}






