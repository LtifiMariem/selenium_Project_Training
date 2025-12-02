package testCase;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;



public class MultiSelectDropDownList {

	public static void main(String[] args) {
		 //open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url orange HRM
		driver.get("https://demoqa.com/menu");
		
		// maximize window
		driver.manage().window().maximize();
		
		//
		driver.get("https://demoqa.com/select-menu");

						WebElement standardMultiSelect = driver.findElement(
				By.id
				("cars"));
						Select multiSelectList = new Select(standardMultiSelect);

						if (multiSelectList.isMultiple()) {
							// Select multiple options
							multiSelectList.selectByIndex(2);
							multiSelectList.selectByIndex(1);
							multiSelectList.selectByIndex(3);
						}
						/**.isMultiple():
						 *Returns a boolean value, returns a true value if the dropdown allows selection of multiple items.
						 */


						List<WebElement> selectedOptions = multiSelectList.getAllSelectedOptions();
						System.out.println("Selected cars are");
						for (WebElement opt : selectedOptions){
							System.out.println(opt.getText());
						}

						/** .getAllSelectedOptions:
						 * Returns all the selected options in the dropdown
						 */


						multiSelectList.deselectByIndex(2);

						List<WebElement> updatedSelectedOptions = multiSelectList.getAllSelectedOptions();
						System.out.println("Selected cars are");
						for (WebElement opt : updatedSelectedOptions){
							System.out.println(opt.getText());
						}

						multiSelectList.deselectAll();
						
						List<WebElement> options = multiSelectList.getAllSelectedOptions();
						
						if (options.isEmpty()) {
							 System.out.println("No car is selected.");
						} else {
						    System.out.println("Selected Cars are");
						    for (WebElement option : options) {
						        System.out.println(option.getText());
						    }
						}
						driver.quit();

					}

				

		
		

	}


