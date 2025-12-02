package testCase;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;



import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration; 


public class FileUploadDemo2 {
	public WebDriver driver ;
	public WebDriverWait wait ;
	
	public static String filePath ="C:\\Users\\Administrator\\Desktop\\auto\\Nature.jpg";
	
	@BeforeClass		
	public void Setup(){
		
			driver = new ChromeDriver();
			driver .navigate().to("https://blueimp.github.io/jQuery-File-Upload/");
			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(15));
			wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			driver.manage().window().maximize();
		}
		@Test
		public void uploadFileTest() { 
		WebElement btnUploadfile = driver.findElement(By.cssSelector(".btn.btn-success.fileinput-button"));
		btnUploadfile.click();
		uploadFileWithRobot(filePath);
		
		
		
}
	public void tearDown() {
		driver.quit();
		
	}
	//fileUpload by robot class
	public void uploadFileWithRobot(String pathToFile) {
		

			StringSelection stringSelection  = new StringSelection(pathToFile);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(stringSelection, null);

			Robot robot = null;
			try {
			robot =  new Robot();
			}
			catch (AWTException e) {
			e.fillInStackTrace();
			}
    
	    robot.delay(250);
	    robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.delay(150);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

}	
