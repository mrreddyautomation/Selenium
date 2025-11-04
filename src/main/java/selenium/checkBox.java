package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class checkBox {
    WebDriver driver = null;



    @Test
    public void   doclick() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        boolean b1=  driver.findElement(By.xpath("//input[@name='cuit']")).isSelected();
        System.out.println(b1+" not selected");
        Thread.sleep(5000);
         driver.findElement(By.xpath("//input[@name='cuit']")).click();
        Thread.sleep(5000);
         boolean b2=  driver.findElement(By.xpath("//input[@name='cuit']")).isSelected();
        System.out.println(b2+"  selected");
    }

    @Test
    public void  verifySelectedByDefault()
    {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        boolean b2=  driver.findElement(By.xpath("//input[@id='selenium']")).isSelected();
        System.out.println(b2+  ": selected");

    }




}