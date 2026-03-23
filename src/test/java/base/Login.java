package base;

import java.net.MalformedURLException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Login {

	public static void main(String[] args) throws MalformedURLException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new  ChromeDriver();

		driver.get(" https://jssc.onlinereg.in/shivadcpet23/ApplicantLogin.aspx#no-back-button");
		
		driver.findElement(By.id("ctl00_ContentPlaceHolder1_txtDOB")).click();
		
		Select year=new Select(driver.findElement(By.xpath("//*[@class=\"ui-datepicker-year\"]")));
		
		year.selectByVisibleText("1996");
		
Select month=new Select(driver.findElement(By.xpath("//*[@class=\"ui-datepicker-month\"]")));
		
month.selectByVisibleText("Oct");

driver.findElement(By.xpath("//*[@data-date=\"31\"]")).click();
		

	}

}
