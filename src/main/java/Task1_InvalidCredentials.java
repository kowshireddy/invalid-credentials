import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class Task1_InvalidCredentials {

    private static final String LOGIN_URL = "https://github.com/login";

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
            driver.get(LOGIN_URL);

            // 1. Enter invalid credentials
            WebElement userField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login_field")));
            WebElement passField = driver.findElement(By.id("password"));
            WebElement signInBtn = driver.findElement(By.name("commit"));

            userField.clear();
            userField.sendKeys("invalid_user_test_123");
            passField.clear();
            passField.sendKeys("wrong_password_123");
            signInBtn.click();

            // 2. Wait for error alert or session URL
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".js-flash-alert, #js-flash-container, [role='alert']")),
                    ExpectedConditions.urlContains("/session")
            ));

            System.out.println("PASS [Task 1]: Invalid credentials handled - Git did NOT open.");

        } catch (Exception e) {
            System.out.println("Handled exception in Task 1: " + e.getMessage());
        } finally {
            // 3. Always capture screenshot before closing browser
            try {
                File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dest = new File("screenshots/task1_invalid_credentials.png");
                FileUtils.copyFile(src, dest);
                System.out.println("Screenshot saved: " + dest.getAbsolutePath());
            } catch (IOException io) {
                System.out.println("Screenshot failed: " + io.getMessage());
            }
            driver.quit();
        }
    }
}