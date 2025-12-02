package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PlaceHolderDemo {  // holder is a text in the 

	public static void main(String[] args) {
		        //open chrome browser
				WebDriver driver = new ChromeDriver();

				// open Url orange HRM
				driver.get("https://qatraining.fr/pages/features/placeholder.html");
				
				// maximize window
				driver.manage().window().maximize();
				
				WebElement placeHolder = driver.findElement(By.id("modern-input"));
                String textPlaceHolder = placeHolder.getDomAttribute("placeholder");
                System.out.println("The place holder is:"+textPlaceHolder);
                // placeholder est attribut , text chaine de caractere
                driver.quit();
	
	}

}
