package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class RadioButton {
    WebDriver driver = null;



    @Test
    public void   doclick() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        boolean b1=  driver.findElement(By.xpath("//div[@class='rgroup']//descendant::input[2]")).isSelected();
         driver.findElement(By.xpath("//div[@class='rgroup']//descendant::input[2]")).click();
        boolean b2=  driver.findElement(By.xpath("//div[@class='rgroup']//descendant::input[2]")).isSelected();
    }

    @Test
    public void  verifySelected() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        boolean b2=  driver.findElement(By.xpath("//div[@class='rgroup']//descendant::input[1]")).isSelected();
        System.out.println(b2);

    }




}