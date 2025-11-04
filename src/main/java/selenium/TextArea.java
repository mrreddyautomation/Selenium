package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class TextArea {
    WebDriver driver = null;


    @Test
    public void   doClear() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("Canada");
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("Canada");

        driver.findElement(By.xpath("//textarea[@name='textarea']")).clear();
    }

    @Test
    public void   enterText() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
//        driver.findElement(By.xpath("//input[@id='country']")).clear();
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("this is text area field");
    }

  
    @Test
    public void   getTextAreaValue() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
//        driver.findElement(By.xpath("//textarea[@id='country']")).clear();
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("Canada");

        String s=driver.findElement(By.xpath("//textarea[@name='textarea']")).getAttribute("value");
        System.out.println("Current vlaue in text area is :"+s);
    }


    @Test
    public void   verifySizeofTextArea() {
       // System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
//        driver.findElement(By.xpath("//textarea[@id='country']")).clear();
        driver.findElement(By.xpath("//textarea[@name='textarea']")).sendKeys("This is data in text area");

        String s=driver.findElement(By.xpath("//textarea[@name='textarea']")).getAttribute("value");
        System.out.println("length of text is : "+s.length());
        if(s.length()>100)
            System.out.println("test failed");
        else
            System.out.println("test passed");
    }



}