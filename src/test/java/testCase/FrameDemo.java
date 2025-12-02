package testCase;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        //open chrome browser
		  		WebDriver driver = new ChromeDriver();

				// open Url orange HRM
				driver.get("https://qatraining.fr/pages/features/frame-button.html");
				
				// maximize window
				driver.manage().window().maximize();
				
				//switch to frame 
				driver.switchTo().frame("button-frame");
				
				WebElement btnFrame = driver.findElement(By.id("frame-button"));
				btnFrame.click();
				
				//accept Frame
				driver.switchTo().defaultContent();
				
				// get title
				String title = driver.getTitle();
				System.out.println("title of the page is:"+title);
				 //driver.quit();
	}

}
