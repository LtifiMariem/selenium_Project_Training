package testCase;



import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class SeleniumJunit {


	public WebDriver driver;
	@BeforeAll
	public void setup() {
		
		 driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://qatraining.fr/pages/features/login.html");
	}
	@Test
	public void validUserCredential() {
		
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
		
		username.clear();
		username.sendKeys("Khaoula");
		password.clear();
		password.sendKeys("Khoula123");
		
btnLogin.click();
	}
	@Test
	public void invalidUserCredential() {
		
		WebElement username = driver.findElement(By.id("username"));
		WebElement password = driver.findElement(By.id("password"));
		WebElement btnLogin = driver.findElement(By.xpath("//button[normalize-space()='Se connecter']"));
		
		username.clear();
		username.sendKeys("Test123");
		password.clear();
		password.sendKeys("Khoula123");
		
btnLogin.click();
	}
	@AfterAll
	public void tearDown() {
		
		driver.quit();
	}
} 
