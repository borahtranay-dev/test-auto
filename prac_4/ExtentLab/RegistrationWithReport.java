import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class RegistrationWithReport {

    public static void main(String[] args) throws Exception {

        ExtentSparkReporter spark = new ExtentSparkReporter("ExtentReport.html");
        ExtentReports extent = new ExtentReports();
        extent.attachReporter(spark);

        ExtentTest test = extent.createTest("User Registration Test");

        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        test.pass("Browser launched");

        driver.get("https://automationexercise.com");
        Thread.sleep(3000);
        test.pass("Website opened");

        driver.findElement(By.linkText("Signup / Login")).click();
        Thread.sleep(2000);
        test.pass("Clicked Signup/Login");

        driver.findElement(By.name("name")).sendKeys("TestUser");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']"))
              .sendKeys("test" + System.currentTimeMillis() + "@mail.com");

        test.pass("Entered details");

        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
        Thread.sleep(3000);

        test.pass("Signup submitted");

        driver.quit();
        test.pass("Browser closed");

        extent.flush();
    }
}