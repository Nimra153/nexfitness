package nexfitness;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogPR {

    WebDriver driver;

    public LogPR(WebDriver driver) {
        this.driver = driver;
    }

    public void LogPR() throws InterruptedException {
    	
//    	Click LogPR
    	driver.findElement(
    			By.xpath("//span[text()='Log PR']")).click();
    	Thread.sleep(3000);
    	
    	
    	// Enter Exercise Name
    	driver.findElement(By.xpath("//input[@placeholder='e.g. Squat']"))
        .sendKeys("Shoulder");

        Thread.sleep(3000);
    	
     // Enter Weight
        driver.findElement(By.xpath("//input[@placeholder='e.g. 315']"))
              .sendKeys("5");

        Thread.sleep(3000);
        
        
     // Enter REPS
        driver.findElement(By.xpath("//input[@placeholder='e.g. 5']"))
              .sendKeys("2");

        Thread.sleep(3000);   
        
        
    //	Click Save button
    	driver.findElement(
    			By.xpath("//button[text()='Save Record']")).click();
    	Thread.sleep(3000); 
        
    }
}
