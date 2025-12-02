package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CloseDemo {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url 
		driver.get("hhttps://qatraining.fr/#features");
		
		// maximize window
		driver.manage().window().maximize();
		
		 WebElement iconSquash  = driver.findElement(By.xpath("//a[@aria-label='Redirection vers Squash Test']//div[@class='icon-container']"));
		 iconSquash.click();
		 driver.close();
		 /**
			 * driver.close(): Closes the current active browser tab or window that the
			 * WebDriver is controlling. If multiple windows are open, only the focused one
			 * will be closed.
			 * 
			 * driver.quit(): Closes all browser windows opened by WebDriver and ends the
			 * entire WebDriver session. It is used to clean up after the test is finished.
			 */ 

	}

}
