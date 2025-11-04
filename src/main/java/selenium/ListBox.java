package selenium;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class ListBox {
    WebDriver driver = null;


    @Test
    public void selectItem() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        Thread.sleep(3000);
        driver.findElement(By.xpath("//select[@name='select']")).sendKeys("Development");
        Thread.sleep(3000);
    }

    @Test
    public void verifyDefaultvalue() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//select[@name='select']")).sendKeys("Cloud");

        String s = driver.findElement(By.xpath("//select[@name='select']")).getAttribute("value");
        System.out.println(s);
    }


    @Test
    public void getSizeOfListBox() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();

        List<WebElement> listItem = driver.findElements(By.xpath("//select[@name='select']/child::option"));
        System.out.println(listItem.size());
    }

    @Test
    public void getAllListItems() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        int listSize = driver.findElements(By.xpath("//select[@name='select']/child::option")).size();//no of items in list
        List<WebElement> listItem = driver.findElements(By.xpath("//select[@name='select']/child::option"));
              for(WebElement item:listItem)
              {
                  System.out.println(item.getText());
                 // System.out.println(item.getAttribute("value"));
              }

    }

    @Test
    public void verifyListItemExist() {
        // String expItem="Hadoop";
        String expItem = "NetWorking";
        int count = 0;
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        int listSize = driver.findElements(By.xpath("//select[@name='select']/child::option")).size();//get count
        for (int i = 1; i <= listSize; i++) {
            String actItem = driver.findElement(By.xpath("//select[@name='select']/child::option[" + i + "]")).getText();//get each item
            System.out.println(actItem);
            if (expItem.equalsIgnoreCase(actItem)) {
                //System.out.println("exp Item " + expItem + "exists in listbox");
                count = 1; //when item exist then coutnt variale contains 1  or count++
                break;
            }


        }
        if (count == 1)  //count>0
            System.out.println("expected item :" + expItem + " exists in listbox");
        else
            System.out.println("expected item :" + expItem + " not exists in listbox");
    }
}





