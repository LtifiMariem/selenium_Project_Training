package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ToolTipDemo {

	public static void main(String[] args) {
		
		//open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url orange HRM
		driver.get("https://qatraining.fr/pages/features/tooltip.html");
		
		// maximize window
		driver.manage().window().maximize();
		
		WebElement toolTip = driver.findElement(By.xpath("//div[@class='tooltip-classic']"));
        String textToolTip = toolTip.getDomAttribute("data-tooltip");
        
        // assert est bonne pratique que if , else pour la verif
        if (textToolTip.equals("Ceci est un tooltip classique")) {
        System.out.println("Pass: Tooltip matching expected value");}
        else {
        	System.out.println("Failed: Tooltip is not matching expected value");
        }
        
        driver.quit();

		//div[@class='tooltip-classic']

	}

}
          //cssselector:  value de l attribue  et on remplace espace par point
		 // tooltip est attribut , text chaine de caractere
		// Xpath´: // premier nom [@class='------'
