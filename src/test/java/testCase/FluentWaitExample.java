package testCase;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait; // ✅ IMPORT CORRECT
import org.openqa.selenium.support.ui.Wait;

public class FluentWaitExample { // ✅ Change le nom pour éviter le conflit
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://qatraining.fr/pages/features/selenium-wait.html");

        WebElement btnWait = driver.findElement(By.id("selenium-wait-btn"));
        btnWait.click();

        // ✅ Création correcte du FluentWait
        Wait<WebDriver> fWait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(20))
                .pollingEvery(Duration.ofSeconds(4))
                .ignoring(NoSuchElementException.class);

        // ✅ Attente jusqu’à ce que le message apparaisse
        WebElement statusMessage = fWait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("status-message"))
        );

        System.out.println("Message appeared: " + statusMessage.isDisplayed());

        driver.quit();
    }
}