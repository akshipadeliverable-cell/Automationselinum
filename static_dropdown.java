package selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class static_dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chrlauncher-win64-stable-codecs-sync (3)");
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		

		
		driver.findElement(By.id("divpaxinfo")).click();
//		driver.findElement(By.xpath("//span[@id='hrefIncInf']")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("hrefIncInf")).click();
//		driver.findElement(By.xpath("//span[@id='hrefIncAdt']")).click();
		
		WebElement dd =driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		//web element= class, object=dd
		//whose tag name is select
		Select dropdown= new Select(dd);
		//1 method
		//dropdown.selectByIndex(2);
		//2 method
		//dropdown.selectByValue("AED");
		//3 method
		dropdown.selectByVisibleText("USD");
	}

}
//span[@id='hrefIncInf']