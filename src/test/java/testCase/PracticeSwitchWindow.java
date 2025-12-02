package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class PracticeSwitchWindow {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url orange HRM
		driver.get("https://qatraining.fr/pages/features/window-focus.html");
		
		// maximize window
		driver.manage().window().maximize();
		
		//Store and print the name of the first window
		
		 WebElement btnOpenWindow = driver.findElement(By.id("open-window-btn")); // variable first lettre minus
		 btnOpenWindow.click();
		 
         //store and print the name of all window 
		 
	}

}
