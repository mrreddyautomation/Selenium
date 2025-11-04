package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class AlertsClass {
    WebDriver driver = null;


    @Test
    public void   validateAlert() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@value='alert']")).click();
        Thread.sleep(5000);
        Alert alert = driver.switchTo().alert();//focus to popup
        String s=alert.getText();  // get text of alert
        System.out.println(s);
        alert.accept(); // click on ok buton

    }

    @Test
    public void   validateConfirm() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@value='confirm']")).click();
        Thread.sleep(5000);
        Alert alert = driver.switchTo().alert();
        String s=alert.getText();
        System.out.println(s);
       alert.accept(); // click on ok button
        //alert.dismiss(); // click on cancel

    }


    @Test
    public void   validatePrompt() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@value='prompt']")).click();
        Thread.sleep(5000);
        Alert alert = driver.switchTo().alert();
        String s=alert.getText();
        System.out.println(s);
        alert.sendKeys("rrr");
    // alert.accept();
       alert.dismiss();


    }



}