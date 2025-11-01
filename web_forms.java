package selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class web_forms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chrlauncher-win64-stable-codecs-sync (3)");
		driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		//upload file
		driver.findElement(By.xpath("//input[@name='my-file']")).sendKeys("C:\\Users\\HP\\Downloads\\download-estimate-2025-09-30 (1).pdf");
		//color picker
		driver.findElement(By.xpath("//input[@name='my-colors']")).sendKeys("#ffe800");
		//slider bar
		WebElement slider = driver.findElement(By.xpath(""));
		Actions action =new Actions(driver);
		action.clickAndHold(slider).moveByOffset(90, 0).release().perform();
	}

	}


