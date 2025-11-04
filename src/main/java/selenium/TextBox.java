package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class TextBox {
    WebDriver driver = null;


    @Test
    public void doClear() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//input[@id='country']")).clear();
    }

    @Test
    public void enterText() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
WebElement elment=driver.findElement(By.xpath("//input[@id='country']"));
elment.sendKeys("rr");
        driver.findElement(By.xpath("//input[@id='txt_Nation_Country']")).sendKeys("Canada");
    }

    @Test
    public void getTextFieldValue() {
      //  System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
//        driver.findElement(By.xpath("//input[@id='country']")).clear();
        String s = driver.findElement(By.xpath("//input[@id='country']")).getAttribute("value");
        System.out.println(s.length());


            }


    @Test
    public void verifyReadonly() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();

        boolean b = Boolean.parseBoolean(driver.findElement(By.xpath("//input[@id='country']")).getAttribute("readonly"));
        if (b) {//means b==true
            System.out.println("text field in read-only mode");
        } else {
            System.out.println("text field in edit mode");
        }

    }
}
