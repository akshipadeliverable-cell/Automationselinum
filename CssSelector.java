package selinium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chrlauncher-win64-stable-codecs-sync (3)");
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		//implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.findElement(By.id("inputUsername")).sendKeys("srk@yopmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("Srk@1235");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());


}
}
