package advanced;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		WebElement name = driver.findElement(By.name("q"));
		
	
		String ToolTipName = name.getAttribute("title");
		
		System.out.println(ToolTipName);

	}

}
