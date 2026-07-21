package nexfitness;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class webOpen {

    public static WebDriver driver;

    public static void launchWebsite() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://nexfitness.vercel.app");

        System.out.println("Website Opened Successfully");
    }
}