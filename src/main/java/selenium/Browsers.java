package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.Test;


public class Browsers {



    WebDriver driver;
    @Test
    public void chromeBrowser()  {
        System.out.println("hi");
  
         driver =new ChromeDriver();
        driver.get("https://en-gb.facebook.com/");

        driver.close();
   }

    @Test
    public void firefoxBrowser()
    {

        FirefoxOptions options = new FirefoxOptions();
            driver=new FirefoxDriver(options);
        driver.get("https://en-gb.facebook.com/");;

    }

    @Test
    public void edgeBrowser()
    {
 
       EdgeOptions edgeOptions=new EdgeOptions();
           driver=new EdgeDriver(edgeOptions);
        driver.get("https://en-gb.facebook.com/");



    }

    @Test
    public void closeBrowser() throws InterruptedException {
     

        ChromeOptions options = new ChromeOptions();
          driver=new ChromeDriver(options);
      //  driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.get("https://en-gb.facebook.com/");;
        driver.manage().window().maximize();
        Thread.sleep(10000);
        driver.findElement(By.linkText("Portal")).click();
        Thread.sleep(10000);
       // driver.findElement(By.id("email")).sendKeys("testUser");
        driver.close();//It closes only focused window

           }


    @Test
    public void quitBrowser() throws InterruptedException {
        WebDriver  driver = null;
        System.out.println("hi");

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        //  driver.navigate().to("file:///D:/AUT/AUT_New/Module-5.html");
        driver.get("https://en-gb.facebook.com/");
        ;
        driver.manage().window().maximize();
        Thread.sleep(10000);
        driver.findElement(By.linkText("Portal")).click();
        Thread.sleep(10000);
        // driver.findElement(By.id("email")).sendKeys("testUser");
        driver.quit();//it closes all windows assicated with driver
    }

           @Test
    public void maximizeBrowser() throws InterruptedException {
               WebDriver  driver = null;
        System.out.println("hi");
        System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
            driver=new ChromeDriver(options);
        driver.navigate().to("https://en-gb.facebook.com/");
        Thread.sleep(5000);
        driver.manage().window().maximize();
        Thread.sleep(5000);
      //  driver.findElement(By.id("email")).sendKeys("testUser");
        driver.quit();

        ;    }
    @Test
    public void minimizeBrowser() throws InterruptedException {
// no direct method to minimize...we dont use in real time...
        WebDriver  driver = null;
        System.out.println("hi");
        ChromeOptions options = new ChromeOptions();
           driver=new ChromeDriver(options);
        driver.navigate().to("https://en-gb.facebook.com/");

        Point p = new Point(0,3000);
       Thread.sleep(5000);
        driver.manage().window().setPosition(p);


        Thread.sleep(5000);
        driver.manage().window().maximize();
      //  driver.quit();

        ;    }


    @Test
    public void BackAndForward() throws InterruptedException {
        WebDriver  driver = null;
        System.out.println("hi");
        ChromeOptions options = new ChromeOptions();
        driver=new ChromeDriver(options);
        //driver.navigate().to("https://en-gb.facebook.com/");
        driver.get("https://en-gb.facebook.com/");
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        driver.navigate().forward();
        Thread.sleep(3000);

        ;    }
}
