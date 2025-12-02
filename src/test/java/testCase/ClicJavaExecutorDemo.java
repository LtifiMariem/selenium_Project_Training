package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClicJavaExecutorDemo {




	public static void main(String[] args) {

	

		WebDriver driver = new ChromeDriver();

		driver.get("https://qatraining.fr/pages/features/login.html");

		

		

		WebElement username =driver.findElement(By.id("username"));

		username.clear();

		username.sendKeys("Mariem");

		

		WebElement password =driver.findElement(By.id("password"));

		password.clear();

		password.sendKeys("Mariem@123");

		

		//Click on  login button with javascript exuctor

		

		WebElement btnLogin =driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));

		

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click();", btnLogin);

		

		driver.quit();



	}

}

