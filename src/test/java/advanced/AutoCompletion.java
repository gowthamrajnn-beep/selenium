package advanced;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoCompletion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		WebElement name = driver.findElement(By.name("q"));
		
		name.sendKeys("selenium");
		
		
		Thread.sleep(4000);
		   List<WebElement> OptionList = driver.findElements(
	                By.xpath("//ul[@role='listbox']//li//div[@role='option']")
	        );
		System.out.println(OptionList.size());
	
		
		for (WebElement Option : OptionList) {
			
			if(Option.getText().equalsIgnoreCase("selenium testing")) {
				
				Option.click();
				System.out.println(Option.getText());
				
				break;
				
			}
			
		}

	}

}
