package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Page {
    WebDriver driver = null;

    @Test
    public void verifyTitle() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("https://en-gb.facebook.com/");
        String actTitle = driver.getTitle();
        if(actTitle.equalsIgnoreCase("Facebook – log in or sign up"))
            System.out.println("test passed");
        else
            System.out.println("test failed");

    }

    @Test
    public void verifyURL() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("https://en-gb.facebook.com/");
        String actURL = driver.getCurrentUrl();
          System.out.println("page url:"+actURL);

    }

    @Test
    public void verifyPageSource() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("https://en-gb.facebook.com/");
        String pageSource = driver.getPageSource();
        System.out.println("page source:"+pageSource);
        String expText="Forgotten";
      if(pageSource.contains(expText))
           // if(pageSource.contains("Selenium"))
        {
            System.out.println(expText +" is exists in webpage");
           // Assert.assertEquals("Portal","Portal");
        }
        else
        {
            System.out.println(expText +" is not exists in webpage");
            //.assertEquals("Portal",expText);
        }

    }
}