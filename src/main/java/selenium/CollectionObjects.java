package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.util.List;

public class CollectionObjects {
    WebDriver driver = null;



    @Test
    public void   countCheckboxesInPage() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        //checkbox count
        List<WebElement> checkboxes =driver.findElements(By.xpath("//input[@type='checkbox']"));
        System.out.println("checkbox count: "+checkboxes.size());


    }

    @Test
    public void   selectAllCheckboxes() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        //checkbox count
        List<WebElement> checkboxes =driver.findElements(By.xpath("//input[@type='checkbox']"));
        System.out.println("checkbox count: "+checkboxes.size());
//        for(int i=0; i<=checkboxes.size()-1; i++) {
//            checkboxes.get(i).click();
//        }
        for (WebElement checkBox : checkboxes)
        {
           // Selenium.checkBox.click();
            boolean isChecked=checkBox.isSelected();//true if selected
            if(!isChecked) {
                Thread.sleep(5000);
                checkBox.click();
            }
        }

    }

    @Test
    public void   countLinksInPage() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        //checkbox count
        List<WebElement> links =driver.findElements(By.tagName("a"));
        System.out.println("link count: "+links.size());


    }

    @Test
    public void   getLinkNamesInPage() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        //checkbox count
        List<WebElement> links =driver.findElements(By.tagName("a"));
        System.out.println("link count: "+links.size());

        for (WebElement link : links)
        {
            String linkName = link.getText();
            System.out.println(linkName);

        }




    }
    @Test
    public void   getLinkFromCollectionAndClick() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        //checkbox count
        List<WebElement> links =driver.findElements(By.tagName("a"));
        System.out.println("link count: "+links.size());

        for (WebElement link : links)
        {
            String s=driver.getTitle();
            String linkName = link.getText();
            System.out.println(linkName);
            if(linkName.equalsIgnoreCase("Snapdeal"))
           {
                link.click();
            driver.navigate().back();
               driver.navigate().refresh();
             //  break;
            }
        }




    }


}