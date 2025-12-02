package testCase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebdriverCommands {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		String url = "https://qatraining.fr/pages/features/login.html";
		driver.get(url);
		
        String titlePage = driver.getTitle();
        int lengthTitlePage = titlePage.length();
        System.out.println("The title page is : " +titlePage);
        System.out.println("The title page is : " +lengthTitlePage);
        
        String actualUrl = driver.getCurrentUrl();
        if(actualUrl.equals(url)) {
        	System.out.println("Verification is successfull - The correct url is opened");
        }else {
        	System.out.println("Verification is failed - an incorrect url is opened");
        }
        
        String sourcePage = driver.getPageSource();
        int lengthPageSouce = sourcePage.length();
        System.out.println("The length Page Souce is : " +lengthPageSouce);
        
        driver.quit();
        
	}

}
