package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class JavaScriptExecutor {
    WebDriver driver = null;


    @Test
    public void   scrollTopToBotton() throws InterruptedException {
        //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;// type casting of driver
       //js.executeScript("window.scrollBy(0,350)", "");//half  x-pixel indicates horizontal,  Y-pixel indicates vertical.here no action on horizantal..so its 0
        Thread.sleep(5000);
      // js.executeScript("window.scrollBy(0,1000)", "");
           js.executeScript("window.scrollTo(0, document.body.scrollHeight)");//full bottom  x-pixel.here no action on horizontal
        Thread.sleep(5000);

    }
    @Test
    public void   scrollBottomToTop() throws InterruptedException {
      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,350)", "");//half  x-pixel indicates horizontal,  Y-pixel indicates vertical.here no action on horizantal..so its 0
        Thread.sleep(5000);
        js.executeScript("window.scrollBy(0,-350)", "");//bottom to top -ve num
        // js.executeScript("window.scrollBy(0,1000)", "");//full bottom
        //    js.executeScript("window.scrollTo(0, document.body.scrollHeight)");//full bottom  x-pixel.here no action on horizontal
        Thread.sleep(5000);

    }


    @Test
    public void   scrollLeftToRight() throws InterruptedException {
       // restore window ..then horizontal scrollbar will shows
      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("window-size=500,500");
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
       // driver.manage().window().maximize();
        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(2000,0)");//x-pixel,y-pixel

        //  js.executeScript("window.scrollBy(350,350)");//x-pixel,y-pixel  for both
        //  or use two statements for left to right and top to bottom
       // js.executeScript("window.scrollBy(0,350)");//x-pixel,y-pixel

    }

    @Test
    public void   scrollRighToLeft() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("window-size=500,500");
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");

        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
    
        js.executeScript("window.scrollBy(350,0)");

        Thread.sleep(5000);

        js.executeScript("window.scrollBy(-350,0)");

    }


    @Test
    public void   scrollToElement() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        Thread.sleep(5000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('Login').scrollIntoView();");
    }


    @Test
    public void   jsClick() throws InterruptedException {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        String textToEnter="Hyderabad";
        //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");

        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
       WebElement btnButon=driver.findElement(By.xpath("//input[@id='Login']"));
       //IE browser/firefox and cloud env
      //  JavascriptExecutor js = (JavascriptExecutor) driver;
       // js.executeScript("arguments[0].click();", btnButon); //args[0] means first arg ie btnButton

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('OK').click();");
        Thread.sleep(5000);

    }
    @Test
    public void   jsCheckByName() throws InterruptedException {
       // System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        WebElement chkCheckBox= driver.findElement(By.xpath("//input[@name='cuit']"));
        //IE browser/firefox and cloud env
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementsByName('cuit')[0].click();");
        Thread.sleep(5000);
    }
    @Test
    public void   jsEnerText() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        String textToEnter="Hyderabad";

        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('loc').value='chennai';");
        Thread.sleep(5000);
    }

    @Test
    public void   HightlightObject() throws InterruptedException {
   
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        String textToEnter="Hyderabad";

        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        WebElement btnButon=driver.findElement(By.xpath("//input[@id='Login']"));
    
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("document.getElementById('loc').style.background='yellow';");
        Thread.sleep(5000);
        js.executeScript("document.getElementById('loc').value='chennai';");
    }
}