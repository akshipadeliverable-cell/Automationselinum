package selinium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragdrop_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Downloads\\chrlauncher-win64-stable-codecs-sync (3)");
		driver.get("https://jqueryui.com/droppable/");
		//iframe
	WebElement iframe = driver.findElement(By.xpath("//iframe[@class='demo-frame']"));
	//iframe .drag and drop switch
	driver.switchTo().frame(iframe);
	//drag
	WebElement drag=driver.findElement(By.xpath("//div[@id='draggable']"));
	//drop
	WebElement drop=driver.findElement(By.xpath("//div[@id='droppable']"));
	//action
	Actions action= new Actions(driver);
	//perform
	action.dragAndDrop(drag, drop).perform();


	}

}
