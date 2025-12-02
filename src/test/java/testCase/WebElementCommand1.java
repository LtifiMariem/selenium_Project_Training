package testCase;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommand1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);

		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));

		username.clear();
		username.sendKeys("Mariem");
		password.clear();
		password.sendKeys("Mariem123");

		// btnLogin.click();

		// Size of element
		Dimension dimension = username.getSize();
		System.out.println("Height: " + dimension.height);
		System.out.println("Width: " + dimension.width);

		// Localization of element
		Point point = password.getLocation();
		System.out.println(" X Coordinate: " + point.x);
		System.out.println(" Y Coordinate: " + point.y);

		// Vérifier si un élément est affiché
		boolean result1 = btnLogin.isDisplayed();
		System.out.println(result1);

		// Vérifier si un élément est activé
		boolean result2 = btnLogin.isEnabled();
		System.out.println(result2);

		// Vérifier si un élément existe
		List<WebElement> loginBtn = driver.findElements(By.xpath("//button[normalize-space()='Se connecter']"));
		if (loginBtn.size() != 0) {
			System.out.println("the button exist");
		} else {
			System.out.println("the button does not exist");
		}

		driver.quit();

	}

}
