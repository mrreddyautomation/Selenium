package selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Z_PropertiesFileReader {

    @Test

        public void readProperties() throws IOException {
        WebDriver driver;
       // FileReader fileReader=new FileReader("D:/TestingTry/Selenium/config.properties");
       FileInputStream fileInputStream=new FileInputStream("D:/Selenium/Selenium/config.properties");
            Properties properteis=new Properties();
            properteis.load(fileInputStream);
            String strURL=properteis.getProperty("url");
        System.out.println(strURL);
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.navigate().to(strURL);
        driver.manage().window().maximize();

        }
    }

