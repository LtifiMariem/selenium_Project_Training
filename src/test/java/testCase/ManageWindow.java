package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageWindow {



		public static void main(String[] args) throws InterruptedException {

			

			WebDriver driver = new ChromeDriver();

			driver.get("https://qatraining.fr/index.html#features");

			

			driver.manage().window().maximize();

			

			WebElement menu =driver.findElement(By.xpath("//a[normalize-space()='Quiz']"));

			menu.click();

			Thread.sleep(3000);

			

			//back

			driver.navigate().back();

			Thread.sleep(3000);

			

			//Forward

			driver.navigate().forward();

			Thread.sleep(3000);

			

			//Refresh

			driver.navigate().refresh();

			Thread.sleep(3000);

			

			driver.quit();	

		}}





