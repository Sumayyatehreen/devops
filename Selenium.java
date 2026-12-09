package Selenium.lab6;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Selenium {

    public static void main(String[] args) throws Exception {
    	System.setProperty("webdriver.chrome.silentOutput", "true");
    	 Logger.getLogger("org.openqa.selenium").setLevel(Level.OFF);
        String username = "vvce24cse0508@vvce.ac.in";
        String password = "Summu@786";
        String expectedTitle = "IONERP";

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();
            driver.get("https://vvce.ion-education.in/login");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")))
                .sendKeys(username);

            driver.findElement(By.id("password")).sendKeys(password);
            driver.findElement(By.xpath("//button[@type='submit' and normalize-space()='Sign In']")).click();

            Thread.sleep(10000);

            String actualTitle = driver.getTitle();
            boolean isPass = expectedTitle.equals(actualTitle);

            System.out.println("RESULT: " + (isPass ? "PASS" : "FAIL") + " (Actual Title: " + actualTitle + ")");

            if (!isPass) {
                throw new AssertionError("Expected: " + expectedTitle + ", Actual: " + actualTitle);
            }
        } finally {
            driver.quit();
        }
    }
}
