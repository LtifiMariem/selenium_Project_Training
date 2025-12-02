package testCase;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDemo {

	public static void main(String[] args) {
		        //open chrome browser
				WebDriver driver = new ChromeDriver();

				// open Url orange HRM
				driver.get("https://qatraining.fr/pages/features/scroll.html");
				
				// maximize window
				driver.manage().window().maximize();
				
				JavascriptExecutor js = (JavascriptExecutor) driver;

				js.executeScript("window.scrollBy(0,600);", "");

				

				driver.quit();

			

	}

}
