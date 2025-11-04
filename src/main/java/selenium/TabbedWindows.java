package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class TabbedWindows {
    WebDriver driver = null;

    @Test
    public void   validateSwitchToWindow() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();

        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[normalize-space(text())='Login']")).click();
        Thread.sleep(5000);

        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@id='editone']")).sendKeys("hello");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("welcome");

        // Helpers.SwithToChildWindow();


    }

    @Test
    public void   validateSwitchToWindow1() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();
        String parentWindow = driver.getWindowHandle();//Holdin pareing ref
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[normalize-space(text())='Login']")).click();
        Set<String> childWindows = driver.getWindowHandles();//getting child windows
        for(String childWindow: childWindows) {
            driver.switchTo().window(childWindow); //swicthing into child window

//            if (driver.getTitle().contains("Selenium-WebApplication"))//if other windows are there
//            {



                  //performing actions in child window
                System.out.println("----------"+driver.getTitle());
                Thread.sleep(5000);
                driver.findElement(By.xpath("//input[@id='editone']")).clear();
                driver.findElement(By.xpath("//input[@id='editone']")).sendKeys("hello");
                Thread.sleep(5000);
                driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("welcome");
                Thread.sleep(5000);
                // set focus on parent window
               driver.switchTo().window(parentWindow);
                Thread.sleep(5000);
                driver.findElement(By.xpath("//a[normalize-space(text())='Logout']")).click();
           // }

        }
    }
    @Test
    public void   validateSwitchToWindow2() throws InterruptedException {

        //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();
      //  String parentWindow = driver.getWindowHandle();//Holdin pareing ref
        Thread.sleep(5000);

        driver.switchTo().newWindow(WindowType.TAB);
        //driver.switchTo().newWindow(WindowType.WINDOW);
        Set<String> windows = driver.getWindowHandles();//getting window collections
        Iterator<String> interator=windows.iterator();
        String parentWindow= interator.next();
        String childWindow= interator.next();
        driver.switchTo().window(childWindow);
        driver.navigate().to("file:///D:/AUT/AUT_New/Login.htm");

                //performing actions in child window
                System.out.println("----------"+driver.getTitle());
                Thread.sleep(5000);
                driver.findElement(By.xpath("//input[@id='editone']")).clear();
                driver.findElement(By.xpath("//input[@id='editone']")).sendKeys("hello");
                Thread.sleep(5000);
                driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("welcome");
                Thread.sleep(5000);
                driver.close();
                // set focus on parent window
        driver.switchTo().window(parentWindow);
                Thread.sleep(5000);
                driver.findElement(By.xpath("//a[normalize-space(text())='Logout']")).click();
            }




    @Test
    public void   closeWindow() throws InterruptedException {
// eg for close window
      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();


        String parentWindow = driver.getWindowHandle();




        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[normalize-space(text())='Login']")).click();

        Set<String> childWindows = driver.getWindowHandles();
        for(String childWindow: childWindows)
        {
            driver.switchTo().window(childWindow);
        }

        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@id='editone']")).clear();
        driver.findElement(By.xpath("//input[@id='editone']")).sendKeys("hello");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("welcome");
        Thread.sleep(5000);
        driver.close();
        driver.switchTo().window(parentWindow);
        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[normalize-space(text())='Logout']")).click();

    }
    @Test
    public void   quitWindow() throws InterruptedException {

      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.manage().window().maximize();


        String parentWindow = driver.getWindowHandle();




        Thread.sleep(5000);
        driver.findElement(By.xpath("//a[normalize-space(text())='Login']")).click();

        Set<String> childWindows = driver.getWindowHandles();
        System.out.println(childWindows.size());
        for(String childWindow: childWindows)
        {


            driver.switchTo().window(childWindow);
        }

        Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@id='editone']")).clear();
        driver.findElement(By.xpath("//input[@id='editone']")).sendKeys("hello");
        Thread.sleep(5000);
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("welcome");
        Thread.sleep(5000);
        driver.quit();


    }
}