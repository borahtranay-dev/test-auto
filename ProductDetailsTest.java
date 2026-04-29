import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;

import java.util.List;
import java.util.Set;

public class ProductDetailsTest {
    public static void main(String[] args) throws InterruptedException {

        // Set ChromeDriver path
        System.setProperty("webdriver.chrome.driver", "chromedriver.exe");

        // Step 1: Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Step 2: Open eCommerce website
        driver.get("https://www.amazon.in");
        Thread.sleep(3000);

        // Step 3: Search product
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Laptop");
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys(Keys.RETURN);
        Thread.sleep(5000);

        // Step 4: Click first product
        List<WebElement> products = driver.findElements(By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']"));
        
        if (products.size() > 0) {
            products.get(0).click();
        } else {
            System.out.println("No products found");
            driver.quit();
            return;
        }

        // Step 5: Switch to new tab
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
        }

        Thread.sleep(5000);

        // Step 6: Validate product title
        try {
            WebElement title = driver.findElement(By.id("productTitle"));
            if (title.isDisplayed()) {
                System.out.println("Product Details Page Loaded Successfully");
            } else {
                System.out.println("Product Title Not Visible");
            }
        } catch (Exception e) {
            System.out.println("Error in loading product page");
        }

        // Step 7: Close browser
        driver.quit();  
    }
}
    