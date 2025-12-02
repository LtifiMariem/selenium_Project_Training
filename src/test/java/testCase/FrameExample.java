package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameExample {

	public static void main(String[] args) {
		//open chrome browser
		WebDriver driver = new ChromeDriver();

		// open Url orange HRM
		driver.get("https://www.rediff.com");
		
		// maximize window
		driver.manage().window().maximize();
		
		driver.switchTo().frame("moneyiframe");
		WebElement nse = driver.findElement(By.id("nseindex"));
		String valueNSE = nse.getText();
		System.out.println(valueNSE);
		driver.quit();
		
		
		
		
		
		//

	}

}
