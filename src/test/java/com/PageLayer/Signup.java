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

import javax.mail.*;
import javax.mail.search.SubjectTerm;
import java.time.Duration;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Signup {

    static AndroidDriver driver1;

    // Constructor to initialize PageFactory
    public Signup(AndroidDriver driver1) {
        Signup.driver1 = driver1;
        PageFactory.initElements(new AppiumFieldDecorator(driver1, Duration.ofSeconds(20)), this);
        System.out.println("Sign Up page initialized.");
    }

    public void setSignUp_page() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By signup = By.xpath("//android.widget.Button[@content-desc=\"Sign Up\"]");
        WebElement signup_page = wait.until(ExpectedConditions.visibilityOfElementLocated(signup));
        signup_page.click();
    }

    public void setEnter_mail(String email) {
        try {
            WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
            By mail_id = By.xpath("//android.widget.EditText");
            WebElement Enter_mail = wait.until(ExpectedConditions.visibilityOfElementLocated(mail_id));
            Enter_mail.click();
            System.out.println("Clicked on email field.");
            Enter_mail.clear(); // Clear the field before typing
            Enter_mail.sendKeys(email);
            driver1.hideKeyboard();
            System.out.println("Username entered: " + email);
        } catch (Exception e) {
            System.err.println("Error entering username: " + e.getMessage());
            throw e;
        }
    }

    public void setCheckbox() {

        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By check1 = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[3]");
        WebElement checkbox1 = wait.until(ExpectedConditions.visibilityOfElementLocated(check1));
        checkbox1.click();

        By check2 = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.view.View[5]");
        WebElement checkbox2 = wait.until(ExpectedConditions.visibilityOfElementLocated(check2));
        checkbox2.click();

    }

    public void set_Signup_btn() {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By check2 = By.xpath("//android.widget.Button[@content-desc=\"Sign Up\"]");
        WebElement checkbox2 = wait.until(ExpectedConditions.visibilityOfElementLocated(check2));
        checkbox2.click();
    }


    // Fetch latest OTP (6 digits from Gmail, subject containing "verification")
    private static String extractTextFromMultipart(Multipart multipart) throws Exception {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < multipart.getCount(); i++) {
            BodyPart bodyPart = multipart.getBodyPart(i);
            if (bodyPart.getContent() instanceof String) {
                result.append(bodyPart.getContent());
            } else if (bodyPart.getContent() instanceof Multipart) {
                result.append(extractTextFromMultipart((Multipart) bodyPart.getContent()));
            }
        }
        return result.toString();
    }

    public static String getLatestOtp(String email,String appPassword ) throws Exception {
        Properties props = new Properties();
        props.put("mail.store.protocol", "imaps");
        Session session = Session.getInstance(props, null);

        Store store = session.getStore("imaps");
        store.connect("imap.gmail.com", email, appPassword);

        Folder inbox = store.getFolder("INBOX");
        inbox.open(Folder.READ_ONLY);

        Message[] messages = inbox.search(new SubjectTerm("Passcode"));

        for (int i = messages.length - 1; i >= 0; i--) {
            Object contentObj = messages[i].getContent();
            String content = null;

            if (contentObj instanceof String) {
                content = (String) contentObj;
            } else if (contentObj instanceof Multipart) {
                content = extractTextFromMultipart((Multipart) contentObj);
            }

            System.out.println("Email body: " + content);

            Pattern p = Pattern.compile("Your verification code is:\\s*<strong>(\\d{6})</strong>", Pattern.CASE_INSENSITIVE);
            Matcher m = p.matcher(content);
            if (m.find()) {
                inbox.close(false);
                store.close();
                return m.group(1);
            }

            Pattern fallback = Pattern.compile("\\b\\d{6}\\b");
            Matcher mfallback = fallback.matcher(content);
            if (mfallback.find()) {
                inbox.close(false);
                store.close();
                return mfallback.group();
            }
        }
        inbox.close(false);
        store.close();
        return null;
    }


    // Enter OTP to input box

    public static void enterOtpInBox(String email,String appPassword) throws Exception {
        String otp = getLatestOtp(email, appPassword); // Should be 6 digits
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        WebElement otp_box = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("android.widget.EditText"))); // or By.xpath("//android.widget.EditText")

        if (otp != null) {
            otp_box.click();
            otp_box.clear(); // Usually safe to clear first if allowed
            otp_box.sendKeys(otp); // Send full string (e.g., "785543")
            System.out.println("OTP entered: " + otp);
        } else {
            System.out.println("OTP not found!");
        }

    }

    public void click_next_after_otp()
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By next = By.xpath("//android.widget.Button[@content-desc=\"Next\"]");
        WebElement next_otp = wait.until(ExpectedConditions.visibilityOfElementLocated(next));
        next_otp.click();
    }

    public void password_setup(String Pass1,String Pass2)
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By pass = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.EditText[1]");
        WebElement pass_word = wait.until(ExpectedConditions.visibilityOfElementLocated(pass));
        pass_word.clear();
        pass_word.click();
        pass_word.sendKeys(Pass1);
        driver1.hideKeyboard();
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));

        By pass2 = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.EditText[2]");
        WebElement confirm_password = wait.until(ExpectedConditions.visibilityOfElementLocated(pass2));
        confirm_password.clear();
        confirm_password.click();
        confirm_password.sendKeys(Pass2);
        driver1.hideKeyboard();

        By set_pass = By.xpath("//android.widget.Button[@content-desc=\"Set Password\"]");
        WebElement set_pass_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(set_pass));
        set_pass_btn.click();


    }

    public void User_details(String username,String user_location,String user_bio) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));
        By name = By.xpath("//android.widget.ScrollView/android.widget.EditText[1]");
        WebElement Name_ = wait.until(ExpectedConditions.visibilityOfElementLocated(name));
        Name_.click();
        Name_.sendKeys(username);
        driver1.hideKeyboard();
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));

        By loc = By.xpath("//android.widget.ScrollView/android.widget.EditText[2]");
        WebElement location = wait.until(ExpectedConditions.visibilityOfElementLocated(loc));
        location.click();
        location.sendKeys(user_location);
        driver1.hideKeyboard();
        driver1.pressKey(new KeyEvent(AndroidKey.TAB));

        By bio = By.xpath("//android.widget.ScrollView/android.widget.EditText[3]");
        WebElement bio_ = wait.until(ExpectedConditions.visibilityOfElementLocated(bio));
        bio_.click();
        bio_.sendKeys(user_bio);
        Thread.sleep(1000);
        driver1.hideKeyboard();

        By next = By.xpath("//android.widget.Button[@content-desc=\"Next\"]");
        WebElement nextPage = wait.until(ExpectedConditions.visibilityOfElementLocated(next));
        nextPage.click();


    }

    public void User_handle(String Handle)
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By user_handle = By.xpath("//android.widget.EditText");
        WebElement handle = wait.until(ExpectedConditions.visibilityOfElementLocated(user_handle));
        handle.click();
        handle.sendKeys(Handle);
        driver1.hideKeyboard();

        By btn_next = By.xpath("//android.widget.Button[@content-desc=\"Next\"]");
        WebElement next = wait.until(ExpectedConditions.visibilityOfElementLocated(btn_next));
        next.click();


    }

    public void subscribe_trial()
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By trial = By.xpath("//android.widget.Button[@content-desc=\"Start Your 30-day Free Trial\"]");
        WebElement Trail = wait.until(ExpectedConditions.visibilityOfElementLocated(trial));
        Trail.click();

        By subscribe = By.xpath("//android.widget.Button[@resource-id=\"com.android.vending:id/0_resource_name_obfuscated\"]");
        WebElement subscribe_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(subscribe));
        subscribe_btn.click();

    }

    public void deleteAccount()
    {
        WebDriverWait wait = new WebDriverWait(driver1, Duration.ofSeconds(20));

        By del = By.xpath("//android.widget.Button[@content-desc=\"Delete Account\"]");
        WebElement delete_btn = wait.until(ExpectedConditions.visibilityOfElementLocated(del));
        delete_btn.click();

        By del1 = By.xpath("//android.widget.Button[@content-desc=\"Delete Account\"]");
        WebElement delete_btn1 = wait.until(ExpectedConditions.visibilityOfElementLocated(del1));
        delete_btn1.click();

        By del2 = By.xpath("//android.widget.Button[@content-desc=\"Delete\"]");
        WebElement delete_btn2 = wait.until(ExpectedConditions.visibilityOfElementLocated(del2));
        delete_btn2.click();





    }






}
