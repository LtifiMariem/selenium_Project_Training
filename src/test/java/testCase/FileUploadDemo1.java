package testCase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadDemo1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://qatraining.fr/pages/features/file-upload.html");
		
		WebElement fileUploadfield = driver.findElement(By.id("file-upload"));
		fileUploadfield.sendKeys("");
		
		

	}

} 




	


