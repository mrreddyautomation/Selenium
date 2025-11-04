package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class Image {
    WebDriver driver = null;



    @Test
    public void   doclick() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//img[@name='facebook']")).click();
    }

    @Test
    public void   verifytitle() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        String b=driver.findElement(By.xpath("//img[@name='facebook']")).getAttribute("title");
        System.out.println(b);

    }

    @Test
    public void   verifyName() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        String b=driver.findElement(By.xpath("//img[@name='facebook']")).getAttribute("name");
        System.out.println(b);
    }


}