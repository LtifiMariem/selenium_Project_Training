package testCase;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickDemo {

	public static void main(String[] args) {
		
		       //open chrome browser
				WebDriver driver = new ChromeDriver();

				// open Url orange HRM
				driver.get("https://qatraining.fr/pages/features/double-click.html");
				
				// maximize window
				driver.manage().window().maximize();
				
				// Instantiate Actions Class
				 Actions action  = new Actions(driver);
				 WebElement btnDoubleClick = driver.findElement(By.id("double-click-btn"));
				 action.doubleClick(btnDoubleClick).build().perform(); // executer]perform} renforcer l objet action]build}
				 
				 // Validation Succes Method
				 String successMessage = driver.findElement(By.id("success-message")).getText();
				 Assertions.assertEquals(successMessage, "Double clic détecté avec succès !");
				 
				 // Kill session
				 driver.quit();
				 


 

	}

}
