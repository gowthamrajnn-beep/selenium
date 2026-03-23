package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHRMDatePicker {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Login
        Thread.sleep(3000);
        driver.findElement(By.name("username")).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(4000);

        // Navigate to Leave Page
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/leave/viewLeaveList");

        Thread.sleep(3000);

        // Click FROM date field
        driver.findElement(By.xpath("(//input[@placeholder='yyyy-mm-dd'])[1]")).click();

        Thread.sleep(2000);

        // Select Month
        driver.findElement(By.xpath("//div[contains(@class,'oxd-calendar-selector-month')]")).click();
        driver.findElement(By.xpath("//div[text()='October']")).click();

        // Select Year
        driver.findElement(By.xpath("//div[contains(@class,'oxd-calendar-selector-year')]")).click();
        driver.findElement(By.xpath("//div[text()='1996']")).click();

        // Select Day
        driver.findElement(By.xpath("//div[@class='oxd-calendar-date' and text()='31']")).click();

        Thread.sleep(3000);

        driver.quit();
    }
}
