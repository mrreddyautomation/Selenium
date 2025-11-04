package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.util.List;

public class Table {
    WebDriver driver = null;


    @Test
    public void   getTableRowCount() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        List<WebElement> rows=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::tr"));
        System.out.println(rows.size());

        //or
//        int rowCount=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::tr")).size();
//         System.out.println(rowCount);
    }

    @Test
    public void   getTableColCount() {
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        int colCount=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::th")).size();
        System.out.println(colCount);
    }

    @Test
    public void   getCellData() {
       int row=3;
       int col=4;

        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
      //  String  cellData=driver.findElement(By.xpath("//table[@name='empInfo']/descendant::tr[2]/td[4]")).getText();
        String  cellData=driver.findElement(By.xpath("//table[@name='empInfo']/descendant::tr["+row+"]/td["+col+"]")).getText();

        System.out.println(cellData);
    }

    @Test
    public void   getRowData() {
  //  row is fixed. iterate col
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        int colCount=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::th")).size();
       int row=3;
        for(int col=1;col<=colCount;col++)
        {
            String  cellData=driver.findElement(By.xpath("//table[@name='empInfo']/descendant::tr["+row+"]/td["+col+"]")).getText();
            System.out.println(cellData);
        }
    }

    @Test
    public void   getColData() {
        //  col is fixed. iterate row

       // System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        int rowCount=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::tr")).size();
        int col=4;
        for(int row=2;row<=rowCount;row++)
        {
            String  cellData=driver.findElement(By.xpath("//table[@name='empInfo']/descendant::tr["+row+"]/td["+col+"]")).getText();
            System.out.println(cellData);
        }
    }


    @Test
    public void   getTableData() {

       // System.setProperty("webdriver.chrome.driver", "D:/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to("file:///D:/AUT/AUT/AUTONE.htm");
        driver.manage().window().maximize();
        int rowCount=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::tr")).size();
        int colCount=driver.findElements(By.xpath("//table[@name='empInfo']/descendant::th")).size();


        for(int row=2;row<=rowCount;row++)

        {
            for(int col=1;col<=colCount;col++) {
                String cellData = driver.findElement(By.xpath("//table[@name='empInfo']/descendant::tr[" + row + "]/td[" + col + "]")).getText();
                System.out.println(cellData);
            }
            System.out.println("=============");
        }
    }
}