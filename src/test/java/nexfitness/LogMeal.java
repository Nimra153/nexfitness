package nexfitness;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LogMeal {

    WebDriver driver;

    public LogMeal(WebDriver driver) {
        this.driver = driver;
    }

    public void LogMeal() throws InterruptedException {

        // Click Log Meal
        driver.findElement(
                By.xpath("//span[normalize-space()='Log Meal']"))
                .click();
        Thread.sleep(3000);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Scroll down
        js.executeScript("window.scrollBy(0,300)");
        Thread.sleep(1000);

        // Click Plus Button
        driver.findElement(
                By.xpath("//button[.//*[name()='svg' and contains(@class,'lucide-plus')]]"))
                .click();
        Thread.sleep(2000);

        // Enter Meal
        driver.findElement(
                By.xpath("//input[@placeholder='e.g. Biryani']"))
                .sendKeys("Biryani");

        Thread.sleep(3000);

        // Click Biryani (600 kcal)
        WebElement meal = driver.findElement(
                By.xpath("//*[contains(text(),'Biryani')]"));

        js.executeScript("arguments[0].click();", meal);

        Thread.sleep(3000);

        // Click Save Meal
        WebElement save = driver.findElement(
                By.xpath("//button[normalize-space()='Save Meal']"));

        js.executeScript("arguments[0].click();", save);

        Thread.sleep(3000);
    }
}