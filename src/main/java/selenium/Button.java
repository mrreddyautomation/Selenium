package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Button {
    WebDriver driver = null;

    @Test
    public void   verifyExist() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(10000);

        boolean b;
        try {
             b = driver.findElement(By.xpath("//input[@id='Login']")).isDisplayed(); //isDispyaed returns true/fale
            // b=true;
        } catch(Exception e)
        {
            b=false;
        }

           if(b==true)
           {
               System.out.println("pass");
           }
           else
           {
               System.out.println("failed");
           }
        System.out.println(b);

        driver.quit();
    }
    @Test
    public void   doClick() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
       Thread.sleep(5000);
        driver.findElement(By.xpath("//input[@id='Login']")).click();

    }

    @Test
    public void   verifyEnabled() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        boolean b=driver.findElement(By.xpath("//input[@id='Login']")).isEnabled();
        System.out.println(b);

    }

    @Test
    public void   verifyDisabled() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        boolean b=driver.findElement(By.xpath("//input[@id='Logout']")).isEnabled();
      if (!b)
         System.out.println("button disabled");//if false
        else
          System.out.println("button enabled");//if true
    }

    @Test  //other way
    public void   isEnabled() {

        boolean b;
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        b = driver.findElement(By.xpath("//input[@id='Login']")).isEnabled();
      try {
          b = driver.findElement(By.xpath("//input[@id='Login']")).isEnabled();
          b=false;//enabled
      }
      catch(Exception e)
      {
          b=true; //disabled
      }
        if (b)
            System.out.println("button disabled");
        else
            System.out.println("button enabled");
    }


    @Test
    public void   getButonName() {
       // System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        String name=driver.findElement(By.xpath("//input[@id='Login']")).getAttribute("value");
        System.out.println(name);

    }
}