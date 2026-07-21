package nexfitness;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class mainFile {

    public static ExtentReports extent;
    public static ExtentTest test;

    @BeforeSuite
    public void startReport() {

        ExtentSparkReporter spark =
                new ExtentSparkReporter("Reports/NexFitnessReport.html");

        extent = new ExtentReports();
        extent.attachReporter(spark);

        System.out.println("Report Started Successfully");
    }

    @Test(priority = 1)
    public void openWebsiteTest() {

        test = extent.createTest("Open Website Test");

        webOpen.launchWebsite();

        test.pass("Chrome Browser Opened Successfully");
        test.pass("Website Opened Successfully");
    }

    @Test(priority = 2)
    public void signInTest() throws InterruptedException {

        test = extent.createTest("Sign In Test");

        // Driver pass karo constructor me
        SignIn signin = new SignIn(webOpen.driver);

        signin.signIn();

        test.pass("Clicked on Start Training");
        test.pass("Email Entered Successfully");
        test.pass("Password Entered Successfully");
        test.pass("Clicked on Sign In Button");
        test.pass("User Signed In Successfully");
    }
    
    @Test(priority = 3)
    public void workoutPlanTest() throws InterruptedException {

        test = extent.createTest("Workout Plan Test");

        workoutPlan plan = new workoutPlan(webOpen.driver);
        plan.workoutPlan();

        test.pass("Plan Name Entered Successfully");
        test.pass("Chest Selected Successfully");
        test.pass("Workout Plan Saved Successfully");
    }

    
    @Test(priority =4 )
    public void LogMealTest() throws InterruptedException {

        test = extent.createTest("Log Meal Test");

        LogMeal meal = new LogMeal(webOpen.driver);
       meal.LogMeal();

       
    }
    
    
    
    
    @Test(priority =5 )
    public void deleteMealTest() throws InterruptedException {

        test = extent.createTest("Delete Test");

        deleteMeal meal = new deleteMeal(webOpen.driver);
       meal.deleteMeal();

       
    }
    
    
    @Test(priority =6 )
    public void LogPRTest() throws InterruptedException {

        test = extent.createTest("Save Record");

        LogPR pr = new LogPR(webOpen.driver);
       pr.LogPR();

       
    }
    
    @Test(priority = 7)
    public void logOutTest() throws InterruptedException {

        test = extent.createTest("Logout Test");

        logOut logout = new logOut(webOpen.driver);
        logout.logOut();
    }
    
    
    @AfterSuite
    public void closeReport() {

        extent.flush();

        if (webOpen.driver != null) {
            webOpen.driver.quit();
        }

        System.out.println("Report Generated Successfully");
    }
}