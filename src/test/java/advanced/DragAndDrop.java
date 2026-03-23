package advanced;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		
		driver.get("https://leafground.com/drag.xhtml;jsessionid=node0fpfxqxb4kijverpv8er7u1fb8573038.node0");
		
		WebElement From = driver.findElement(By.id("form:drag"));
		WebElement TO = driver.findElement(By.id("form:drop"));
		
		Actions action = new Actions(driver);
		
		//action.clickAndHold(From).moveToElement(TO).release(TO).build().perform();
		
		action.dragAndDrop(From, TO).build().perform();
		
		
	}

}
