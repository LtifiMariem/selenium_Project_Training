package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysJSExecutor {
	



		public static void main(String[] args) {

			

			WebDriver driver = new ChromeDriver();

			driver.get("https://qatraining.fr/pages/features/login.html");

			

			JavascriptExecutor js = (JavascriptExecutor) driver;

			

			WebElement username =driver.findElement(By.id("username"));



			js.executeScript("arguments[0].value='Rahma';", username);

			

			WebElement password =driver.findElement(By.id("password"));

			js.executeScript("arguments[0].value='Rahma@123';", password);



			

			//Click on  login button with javascript exuctor

			

			WebElement btnLogin =driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));

			js.executeScript("arguments[0].click();", btnLogin);

			

			driver.quit();

		}
}
