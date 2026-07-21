package nexfitness;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class deleteMeal {

    WebDriver driver;

    public deleteMeal(WebDriver driver) {
        this.driver = driver;
    }

    public void deleteMeal() throws InterruptedException {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	
	// Scroll down
    js.executeScript("window.scrollBy(0,300)");
    Thread.sleep(1000);
    
    
    // Click delete   
    
    driver.findElement(
			By.xpath("//button[text()='Delete']")).click();
	Thread.sleep(3000);
 
    
}
    
    
	
}
