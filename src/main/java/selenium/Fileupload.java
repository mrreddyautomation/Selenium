package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class Fileupload {
    WebDriver driver = null;



@Test
    public void fileUpload() throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
    options.setAcceptInsecureCerts(true);


    driver = new ChromeDriver(options);
    driver.get("https://the-internet.herokuapp.com/upload");
    //we want to import selenium-snapshot file.
    driver.findElement(By.id("file-upload")).sendKeys("E:\\rr.txt");
    driver.findElement(By.id("file-submit")).submit();
    if(driver.getPageSource().contains("File Uploaded!")) {
        System.out.println("file uploaded");
    }
    else{
        System.out.println("file not uploaded");
    }

    }


}
