package nexfitness;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class workoutPlan {
	
	WebDriver driver;
	
	public workoutPlan(WebDriver driver) {
		this.driver = driver;
	}
	
	public void workoutPlan() throws InterruptedException {
		
//		click workoutPlan tag
		
		driver.findElement(
				By.xpath("//span[text()='Create New Plan']")).click();
		Thread.sleep(3000);
				
		
		// Target Muscle (Chest)
		WebElement chest = driver.findElement(
		        By.xpath("//button[.//span[normalize-space()='Chest']]"));

		JavascriptExecutor js = (JavascriptExecutor) driver;

		// Scroll to Chest
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", chest);
		Thread.sleep(1000);

		// Click Chest
		chest.click();
		Thread.sleep(2000);

		// Scroll Down
		js.executeScript("window.scrollBy(0,500);");
		Thread.sleep(1500);

		// Save Plan Button
		WebElement savePlan = driver.findElement(
		        By.xpath("//button[.//span[text()='Save Workout Plan']]"));

		// Scroll to Save Button
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", savePlan);
		Thread.sleep(1000);

		// Click Save
		savePlan.click();
		Thread.sleep(3000);
		
		
		
		
	}
	
}