package nexfitness;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class logOut {
	
	WebDriver driver;
	
	public logOut(WebDriver driver) {
		this.driver = driver;
	}
	
	public void logOut() throws InterruptedException {
		
		
		// Click Start Training
		driver.findElement(By.xpath("//a[text()='Home']")).click();
		Thread.sleep(2000);
		
		
		
		// Click Logout
		driver.findElement(By.xpath("//button[.//span[text()='Logout']]")).click();
        Thread.sleep(3000);

        System.out.println("Logout Successfully");
		
		
		
		
		
		
		
		
		
		
	}
}