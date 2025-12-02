package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url orange HRM
		driver.get("https://qatraining.fr/pages/features/alert-button.html");
		
		// maximize window
		driver.manage().window().maximize();
		
		WebElement btnAlert = driver.findElement(By.id("alert-btn"));
		btnAlert.click();
		
		//accept alert
		driver.switchTo().alert().accept();
		
		String title = driver.getTitle();
		System.out.println("title of the page is:"+title);
		 driver.quit();
	}

}
