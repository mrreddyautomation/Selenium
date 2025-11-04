package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationBeforeMethod1 {
WebDriver driver;

    @BeforeMethod
    public  void lauchApplication()
    {
        System.out.println("Application opened=======");
        driver =new ChromeDriver();
        // driver.navigate().to("https://en-gb.facebook.com/");
        driver.get("https://en-gb.facebook.com/");
    }

    @Test
    public  void method1()

    {


        driver.findElement(By.id("email")).sendKeys("testuser1");
        driver.findElement(By.id("pass")).sendKeys("password");



    }
    @Test
    public  void method2()

    {



        driver.findElement(By.id("email")).sendKeys("testuser2");
        driver.findElement(By.id("pass")).sendKeys("password");;


    }



    @AfterMethod
    public  void quitBrowser()
    {

       driver.quit();
    }



}
