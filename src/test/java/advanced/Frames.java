package advanced;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://leafground.com/frame.xhtml");
		
		driver.switchTo().frame(0);
		
		WebElement Button1 = driver.findElement(By.id("Click"));
		Button1.click();
		
		String Text = driver.findElement(By.id("Click")).getText();
		System.out.println(Text);
		
		
		driver.switchTo().defaultContent();
		
		//driver.switchTo().frame(1);
		
		driver.switchTo().frame(2);
		
		WebElement Button2 = driver.findElement(By.id("Click"));
		Button2.click();
		
		
		

	}

}
