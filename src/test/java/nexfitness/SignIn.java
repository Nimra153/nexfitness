package nexfitness;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignIn {

    WebDriver driver;

    public SignIn(WebDriver driver) {
        this.driver = driver;
    }

    public void signIn() throws InterruptedException {

        // Click Start Training
        driver.findElement(By.xpath("//a[@href='/plans']")).click();
        Thread.sleep(3000);

        // Enter Email
        driver.findElement(By.xpath("//input[@placeholder='Email Address']"))
              .sendKeys("nimraafzal138@gmail.com");

        Thread.sleep(3000);
        // Enter Password
        driver.findElement(By.xpath("//input[@placeholder='Password']"))
              .sendKeys("nimraafzal1995");

        // Click Sign In Button
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        Thread.sleep(5000);

        System.out.println("Sign In Successfully");
    }
}