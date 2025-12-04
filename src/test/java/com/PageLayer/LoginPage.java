package com.PageLayer;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

public class LoginPage {

    AndroidDriver driver1;

    // Constructor to initialize PageFactory
    public LoginPage(AndroidDriver driver1) {
        this.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("LoginPage initialized.");
    }
    // Define web elements using @FindBy
    //cancel button
    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Cancel\"]")
    private WebElement cancel_update;

    @FindBy(xpath = "//android.widget.EditText[1]")
    private WebElement usernameField;

    @FindBy(xpath = "//android.widget.EditText[2]")
    private WebElement passwordField;

    @FindBy(xpath = "//android.widget.Button[@content-desc='Login']")
    private WebElement loginButton;

    @FindBy(xpath = "//android.view.View[@content-desc=\"Proceed To Home Screen\"]")
    private WebElement proceed_to_Homescreen;

    @FindBy(xpath = "//android.widget.ImageView[@content-desc=\"Profile\n" +
            "Tab 2 of 6\"]")
    private WebElement proceed_to_Profile;
    // Actions

    @FindBy(xpath = "//android.widget.Button[@content-desc=\"Ok\"]")
    private WebElement welcome_message;

    public void setCancel_update() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(cancel_update)).click();
    }

    public void enterUsername(String username) {
        try {
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(usernameField)).click();
            System.out.println("Clicked on username field.");
            usernameField.clear(); // Clear the field before typing
            usernameField.sendKeys(username);
            System.out.println("Username entered: " + username);
        } catch (Exception e) {
            System.err.println("Error entering username: " + e.getMessage());
            throw e;
        }
    }

    public void enterPassword(String password) {
        try {
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(passwordField)).click();
            System.out.println("Clicked on password field.");
            passwordField.clear(); // Clear the field before typing
            passwordField.sendKeys(password);
            System.out.println("Password entered.");
        } catch (Exception e) {
            System.err.println("Error entering password: " + e.getMessage());
            throw e;
        }
    }

    public void clickLoginButton() {
        try {
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
            System.out.println("Login button clicked.");
        } catch (Exception e) {
            System.err.println("Error clicking login button: " + e.getMessage());
            throw e;
        }
    }

    public void setWelcome_message()
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(welcome_message)).click();
    }

    public void takeScreenshot(String status) {
        try {

            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
            By homePageElement = By.xpath("//android.widget.ImageView[@content-desc='Home\nTab 1 of 5']");

            // Wait for the homepage element to be visible before taking screenshot
            wait.until(ExpectedConditions.visibilityOfElementLocated(homePageElement));

            String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            String filePath = System.getProperty("user.dir") + "\\Screenshots\\login_" + status + "_" + timestamp + ".png";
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

    public void pressTabKey() {
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));
        System.out.println("Pressed TAB key.");
    }
}
