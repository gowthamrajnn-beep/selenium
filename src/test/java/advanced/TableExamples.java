package advanced;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableExamples {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();

		driver.get("https://leafground.com/grid.xhtml");
		List<WebElement> columns = driver.findElements(By.tagName("th"));

		int columncount = columns.size();

		System.out.println("Number of columns :"+columncount);

		List<WebElement> rows = driver.findElements(By.tagName("tr"));

		int rowcount = columns.size();

		System.out.println("Number of rows :"+rowcount);

		WebElement price = driver.findElement(By.xpath("//td[.//text()[normalize-space()='Blue T-Shirt']]/following-sibling::td[2]"));
		String percentage = price.getText();

		System.out.println("value"+percentage);
		
		List<Integer>numberlist=new ArrayList<Integer>();
		
		List<WebElement> allprogress = driver.findElements(By.xpath("//td[5]"));
		for (WebElement webElement : allprogress) {
			
			String individualValue = webElement.getText().replace("$", "").replace(".00", "");
			
			numberlist.add(Integer.parseInt(individualValue));			
			
			
		}
		
		System.out.println("finallist :"+numberlist);
		
		Integer smallvalue = Collections.min(numberlist);
		
		String smallstringvalue = Integer.toString(smallvalue)+"$";
		String finalXpath =
			    "//table//tr[normalize-space(td[5])='" + smallstringvalue + "']//input[contains(@id,'_checkbox')]";
		System.out.println(finalXpath);
		
		//*[@id="form:dt-products_1004_checkbox"]

	
		/*
		 * String finalxpath =
		 * "//td[.//text()[normalize-space()="+""\""+'smallstringvalue]
		 * "+""/following-sibling::td[2]\"";
		 * 
		 * System.out.println(finalxpath);
		 */
		
		WebElement check = driver.findElement(By.xpath(finalXpath));
		
		check.click();
		
	

	}

}
