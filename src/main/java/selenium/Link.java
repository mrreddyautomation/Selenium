package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Link {
    WebDriver driver = null;

    @Test
    public void   doClick1() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("https://magento.softwaretestingboard.com/");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//header[@class='page-header']/descendant::li[2]")).click();
    }


    @Test
    public void   doClick() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//a[text()='Flipkart']")).click();
    }

    @Test
    public void   verifytitle() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        String b=driver.findElement(By.xpath("//a[text()='Flipkart']")).getAttribute("title");
        System.out.println(b);

    }

    @Test
    public void   verifyName() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        String b=driver.findElement(By.xpath("//a[text()='Flipkart']")).getText();
        System.out.println(b);

    }


}