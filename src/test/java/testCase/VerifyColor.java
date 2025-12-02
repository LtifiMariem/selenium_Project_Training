package testCase;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;

public class VerifyColor {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String url = "https://qatraining.fr/pages/features/colored-button.html";
		driver.get(url);
		
		String color = driver.findElement(By.id("blue-button")).getCssValue("background-color");
		System.out.println(color);
		
		Color color1 = Color.fromString(color);
		System.out.println(color1);
		
		String actualColor = color1.asHex();
		System.out.println(actualColor);
		Assertions.assertEquals("#007bff", actualColor);
		
		driver.quit();
		

	}

}
