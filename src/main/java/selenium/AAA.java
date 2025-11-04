package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class AAA {
    WebDriver driver;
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

}
