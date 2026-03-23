package advanced;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileDownload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

		WebDriver driver = new ChromeDriver();
		driver.get("https://leafground.com/file.xhtml");
		
		WebElement downloadLink = driver.findElement(By.xpath("//*[@id=\"j_idt93:j_idt95\"]/span[2]"));
		
		downloadLink.click();
		
		Thread.sleep(3000);
		
		//C:\Users\gowth\Downloads
		
		File fileLocation = new File("C:\\Users\\gowth\\Downloads");
		
		File[] TotalFiles = fileLocation.listFiles();
		
		for (File file : TotalFiles) {
			if(file.getName().equalsIgnoreCase("TestLeaf Logo.png")) {
				System.out.println("present");
				break;
			}else System.out.println("Absent");
		}

	}

}
