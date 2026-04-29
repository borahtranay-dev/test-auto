import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationTest {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://automationexercise.com");
        Thread.sleep(3000);

        driver.findElement(By.linkText("Signup / Login")).click();
        Thread.sleep(2000);

        driver.findElement(By.name("name")).sendKeys("Tranay Borah");
        driver.findElement(By.xpath("//input[@data-qa='signup-email']"))
              .sendKeys("tranay" + System.currentTimeMillis() + "@test.com");

        driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
        Thread.sleep(3000);

        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("first_name")).sendKeys("Tranay");
        driver.findElement(By.id("last_name")).sendKeys("Borah");

        driver.findElement(By.id("address1")).sendKeys("Sonipat");
        driver.findElement(By.id("state")).sendKeys("Haryana");
        driver.findElement(By.id("city")).sendKeys("Sonipat");
        driver.findElement(By.id("zipcode")).sendKeys("131029");
        driver.findElement(By.id("mobile_number")).sendKeys("8000000085");

        driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
        Thread.sleep(5000);

        if (driver.getPageSource().contains("Account Created")) {
            System.out.println("Registration Successful");
        } else {
            System.out.println("Registration Failed");
        }

        driver.quit();
    }
}