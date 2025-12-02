package testCase;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropDemo {

	public static void main(String[] args) {
		
		//open chrome browser
				WebDriver driver = new ChromeDriver();
				
				

				// open Url orange HRM
				driver.get("https://qatraining.fr/pages/features/drag-drop.html");
				
				// maximize window
				driver.manage().window().maximize();
				
				// Instantiate Actions Class
				 Actions action  = new Actions(driver);
				 WebElement source = driver.findElement(By.id("drag-item"));
				 WebElement target = driver.findElement(By.id("drop-zone"));
				 action.dragAndDrop(source,target).perform();
				 
				 // Validation Succes Method
				 String successMessage = driver.findElement(By.id("success-popup")).getText();
				 Assertions.assertEquals(successMessage, "Déposé avec succès !");
				 
				 // Kill session
				 driver.quit();
				 

	}

}
