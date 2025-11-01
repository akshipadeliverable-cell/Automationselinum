package selinium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class Scrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chrlauncher-win64-stable-codecs-sync (3)");
		driver.get("https://www.thehorizontalway.com");
		Actions action= new Actions(driver);
		action.scrollByAmount(0, 5000).perform();
		Thread.sleep(5000);
		action.scrollByAmount(0, -2000).perform();
		action.scrollByAmount(2000, 0).perform();
		action.scrollByAmount(0, -200).perform();
	}

}
