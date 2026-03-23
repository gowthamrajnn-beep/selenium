package advanced;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Links {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


		WebDriver driver = new ChromeDriver();

		driver.get("https://leafground.com/link.xhtml;jsessionid=node019zzhrt3eorhzmj4wtmuduny68617393.node0");

		WebElement DashBoard = driver.findElement(By.linkText("Go to Dashboard"));
		DashBoard.click();

		driver.navigate().back();

		WebElement WhereToGo = driver.findElement(By.partialLinkText("Find the URL without"));

		String where = WhereToGo.getAttribute("href");

		System.out.println("Find the URL without Click :"+where);

		WebElement BrokenLink = driver.findElement(By.linkText("Broken?"));

		BrokenLink.click();

		
		String title = driver.getTitle();

		if(title.contains("404")) {

			System.out.println("Broken?");


		}else System.out.println("Not Broken");

		driver.navigate().back();

		WebElement DashBoard1 = driver.findElement(By.linkText("Go to Dashboard"));
		DashBoard1.click();


		driver.navigate().back();
		
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		int linkCount = links.size();
		
		System.out.println("TotalLink :"+linkCount);
		
		
		





	}

}
