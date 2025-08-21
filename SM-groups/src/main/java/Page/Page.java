package Page;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Page {

    // ===== CONFIG: UPDATE THESE =====
    static final String FORM_URL = "https://docs.google.com/forms/d/e/YOUR_FORM_ID/viewform"; 
    static final String EMAIL = "pgopinath1702@gmail.com";
    static final String NAME = "Your Full Name";
    static final String COLLEGE = "GOVERNMENT COLLEGE OF ENGINEERING - SALEM";
    static final String DATE_ISO = "2025-08-21"; // yyyy-MM-dd
    static final String DAY = "DAY 1";

    // File paths (absolute)
    static final String ATTENDANCE_FILE = "C:/test/attendance.pdf";
    static final String GEOTAG_IMAGE   = "C:/test/geotag.jpg";
    static final String VIDEO_FILE     = "C:/test/video.mp4";

    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            driver.get(FORM_URL);

            // 1. Email (if visible)
            try {
                WebElement emailBox = wait.until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@type='email']")));
                emailBox.sendKeys(EMAIL);
            } catch (Exception ignored) {}

            // 2. NAME
            WebElement nameBox = wait.until(ExpectedConditions.presenceOfElementLocated(
            		By.xpath("//input[@type='text' and @aria-label='NAME:']")));
            nameBox.sendKeys(NAME);

            // 3. COLLEGE NAME (dropdown)
            WebElement collegeDropdown = wait.until(ExpectedConditions.elementToBeClickable(
            	    By.xpath("//div[contains(text(),'COLLEGE NAME')]/ancestor::div[@role='listitem']//div[@role='listbox']")));
            	collegeDropdown.click();

            WebElement collegeOption = wait.until(ExpectedConditions.elementToBeClickable(
            	    By.xpath("//span[text()='" + COLLEGE + "']")));
            	collegeOption.click();
            	
            Thread.sleep(2000); // temporary pause


            // 4. ATTENDANCE upload
            WebElement attendanceUpload = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[type='file']")));
            attendanceUpload.sendKeys(ATTENDANCE_FILE);

            // 5. GEOTAG IMAGE upload
            WebElement geotagUpload = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[type='file']")));
            geotagUpload.sendKeys(GEOTAG_IMAGE);

            // 6. VIDEO upload (optional)
            WebElement videoUpload = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.cssSelector("input[type='file']")));
            videoUpload.sendKeys(VIDEO_FILE);

            // 7. DATE
            WebElement dateBox = wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[@type='date']")));
            dateBox.sendKeys(DATE_ISO);

            // 8. DAY (dropdown)
            WebElement dayDropdown = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@role='listbox']")));
            dayDropdown.click();
            WebElement dayOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='" + DAY + "']")));
            dayOption.click();

            // 9. Submit
            WebElement submitBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//span[text()='Submit']/ancestor::div[@role='button']")));
            submitBtn.click();

            System.out.println("✅ Form submitted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}



