package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class ActionsClass {
    WebDriver driver = null;

    @Test
    public void   doCopyAndPaste() throws InterruptedException {

        //System.setProperty("webdriver.chrome.driver", "E:/E/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();

        WebElement userName=driver.findElement(By.xpath("//input[@id='user']"));
        WebElement mail=driver.findElement(By.xpath("//input[@id='mail']"));
        //WebElement password=driver.findElement(By.xpath("//input[@name='pwd']"));

        userName.sendKeys("testUser");


        Actions actions = new Actions(driver);
        actions.keyDown(Keys.CONTROL).sendKeys("a").build().perform();
        actions.keyDown(Keys.CONTROL).sendKeys("c").build().perform();

        mail.click();

        actions.keyDown(Keys.CONTROL).sendKeys("v").build().perform();
        mail.click();
    }
    @Test
    public void   doClick() throws InterruptedException {
     //  System.setProperty("webdriver.chrome.driver", "E:/E/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        WebElement webElement=driver.findElement(By.xpath("//input[@id='Login']"));//nothing happend due to single click

        Actions actions = new Actions(driver);
        actions.click(webElement).build().perform();
        Thread.sleep(5000);
    }

    @Test
    public void   enterText() throws InterruptedException {
      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        Actions actions = new Actions(driver);
        WebElement webElement=driver.findElement(By.xpath("//input[@id='txt_Nation_Country']"));
        Thread.sleep(5000);
        actions.sendKeys(webElement,"canada").build().perform();
        Thread.sleep(5000);
    }
    @Test
    public void   doDoubleClick() throws InterruptedException {
       // System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(5000);
        Actions actions = new Actions (driver);
        WebElement webElement= driver.findElement(By.xpath("//input[@id='Submit']"));//nothing happend due to single click
        actions.doubleClick(webElement).build().perform();
        Thread.sleep(5000);
    }

    @Test
    public void   dragAndDrop() throws InterruptedException {
     //   System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("https://jqueryui.com/droppable/");
        driver.manage().window().maximize();
        //  driver.findElement(By.linkText("felix")).sendKeys(Keys.chord(Keys.SHIFT,Keys.F10));//shift+f10
        Thread.sleep(5000);


        Actions action = new Actions(driver);
        driver.switchTo().frame(0);
        WebElement Sourcelocator = driver.findElement(By.xpath("//div[@id='draggable']"));
        WebElement Destinationlocator = driver.findElement(By.xpath("//div[@id='droppable']"));
        action.dragAndDrop(Sourcelocator,Destinationlocator).build().perform();

        Thread.sleep(5000);
    }

    @Test
    public void   doContextClickAndSelectItem() throws InterruptedException {
     //   System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("http://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().window().maximize();
       Thread.sleep(5000);

       Actions actions = new Actions(driver);

       WebElement webElement=driver.findElement(By.xpath("//span[contains(@class,'context')]"));
       actions.contextClick(webElement).build().perform();  //to select required option use down option
        Thread.sleep(5000);

        driver.findElement(By.xpath("//ul[contains(@class,'context')]/child::li[contains(@class,'edit')]")).click();//instead
        Thread.sleep(5000);

        Alert alert = driver.switchTo().alert();//focus to popup
        String s=alert.getText();  // get text of alert
        System.out.println(s);
        alert.accept();


    }

    @Test
    public void  egForKeyBoardkeysCopyAndPaste() throws InterruptedException {
      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
      //  driver.get("https://www.google.com/account/about/");
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");

        driver.manage().window().maximize();

      //  WebElement element = driver.findElement(By.xpath("//*[text() = 'Create an account']"));

       // element.click();
       // driver.manage().timeouts().pageLoadTimeout(15, TimeUnit.SECONDS);

        WebElement user = driver.findElement(By.id("user"));//to copy
        WebElement loc = driver.findElement(By.id("loc"));// to paste

        Thread.sleep(5000);
        user.sendKeys("hello");

        Actions action = new Actions(driver);
        Thread.sleep(5000);
        action.keyDown( Keys.CONTROL ).sendKeys( "a" ).keyUp( Keys.CONTROL ).build().perform();//select entire text

        action.keyDown( Keys.CONTROL ).sendKeys( "c" ).keyUp( Keys.CONTROL ).build().perform();//copy text
        Thread.sleep(5000);
        loc.click();//reuired object

        action.keyDown( Keys.CONTROL ).sendKeys( "v" ).keyUp( Keys.CONTROL ).build().perform();//pasete



    }

}