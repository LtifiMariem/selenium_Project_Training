package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropAndDownListDemo {

	public static void main(String[] args) {
		        //open chrome browser
				WebDriver driver = new ChromeDriver();

				// open Url orange HRM
				driver.get("https://qatraining.fr/pages/features/dropdown.html");
				
				// maximize window
				driver.manage().window().maximize();
				
				//
				WebElement dropDownMenu = driver.findElement(By.id("dropdown-menu"));
				 
				Select dropDownList = new Select(dropDownMenu);
				
				// select by index 
				//dropDownList.selectByIndex(3);
				
				// select by value
				//dropDownList.selectByValue("1");
                 
				// select by visible text
				dropDownList.selectByVisibleText("Option 2");
				//driver.quit();

	}

}
