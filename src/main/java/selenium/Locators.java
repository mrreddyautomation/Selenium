package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Locators {

    WebDriver driver = null;

    @Test
    public void verifyAllLocators() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        driver.findElement(By.id("user")).sendKeys("testUser");
        driver.findElement(By.name("pwd")).sendKeys("testUser");
        driver.findElement(By.cssSelector("#mail")).sendKeys("testUser@gmail.com");
        driver.findElement(By.tagName("select")).sendKeys("Development");
        driver.findElement(By.className("tarea")).sendKeys("testUser");
        driver.findElement(By.linkText("Flipkart")).click();
        //back method to redirect to back
        driver.findElement(By.partialLinkText("Flip")).click();
        //back method to redirect to back
        driver.findElement(By.partialLinkText("kart")).click();
    }


    @Test
    public void xpathMethods() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.name("RadioGroup1")).click();//duplicate name...more than on obj is having same name
       driver.findElement(By.xpath("//input[@id='txt_Nation_Country']")).sendKeys("india");//relative

      driver.findElement(By.xpath("//input[contains(@id,'Nation')]")).sendKeys("india");

        driver.findElement(By.xpath("//input[starts-with(@id,'txt')]")).sendKeys("india");

       driver.findElement(By.xpath("//textarea[@class='tarea' and  @name='textarea']")).sendKeys("this is xpath and testing");
       driver.findElement(By.xpath("//textarea[@class='tare' or  @name='textarea']")).sendKeys("this is xpath or testing");
    }

    @Test
    public void xpathAxesMethods() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONEXP.htm");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        //child
        driver.findElement(By.xpath("//div[@class='Tools']/child::select[1]")).sendKeys("UFT");
        driver.findElement(By.xpath("//div[@class='nationality']//input[@name='RadioGroup1']")).click();
       // descendant
        driver.findElement(By.xpath("//div[@class='ToolType']/descendant::select[2]")).sendKeys("JMeter");
        driver.findElement(By.xpath("//div[@class='nationality']/descendant::input[3]")).click();


        //following-sibling
        driver.findElement(By.xpath("//input[@name='loc']/following-sibling::input")).sendKeys("2222");
    }

}
