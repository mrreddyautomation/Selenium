package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Frames {
    WebDriver driver = null;

    @Test
    public void   switchToFrameByIndex() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();
       driver.switchTo().frame(0);
        Thread.sleep(5000);
        driver.findElement(By.xpath(" //input[@id='user']")).sendKeys("mahi");
        Thread.sleep(5000);
    }
    @Test
    public void   switchToFrameByID() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();
         driver.switchTo().frame("rightMenu");
         Thread.sleep(5000);
        driver.findElement(By.xpath(" //input[@id='user']")).sendKeys("mahi");

    }

    @Test
    public void   switchToFrameAndReturn() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.switchTo().frame("rightMenu");//enter into frame
        driver.findElement(By.xpath("//input[@id='user']")).sendKeys("mahi");// do actions in frame

       driver.switchTo().defaultContent();//exit from frame
        Thread.sleep(5000);
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("mahi");


    }

}