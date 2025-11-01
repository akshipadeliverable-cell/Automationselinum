package selinium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chrlauncher-win64-stable-codecs-sync (3)");
		driver.get("https://www.saucedemo.com");
		//to navigate to second url
		driver.navigate().to("https://google,com");
		Thread.sleep(5000);
		//to get back
		driver.navigate().back();
		driver.navigate().forward();
		}

}
