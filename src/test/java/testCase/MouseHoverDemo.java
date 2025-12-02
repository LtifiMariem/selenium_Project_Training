package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverDemo {

	public static void main(String[] args) {
		 //open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url orange HRM
		driver.get("https://qatraining.fr/pages/features/mouse-hover.html");
		
		// maximize window
		driver.manage().window().maximize();
		
		// Instantiate Actions Class
		 Actions action  = new Actions(driver);
		 WebElement mouseHouver = driver.findElement(By.xpath("//button[normalize-space()='Hover me']"));
		 action.moveToElement(mouseHouver).perform();
		 
		 //kill session
		 driver.quit();
	}

}
