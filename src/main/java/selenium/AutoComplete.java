package selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.net.URL;
import java.util.List;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class AutoComplete {
    WebDriver driver = null;


    @Test
    public void testAutoComplete() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "E:/E/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.navigate().to("http://www.google.com");
        driver.manage().window().maximize();
        String partText = "raz";
        String textToEnter = "raz reboot";
        driver.findElement(By.xpath("//input[@id='ff']")).sendKeys(partText);
        Thread.sleep(10000);
        List<WebElement> itemCollection = driver.findElements(By.xpath("//input[@id='abc']"));
        System.out.println(itemCollection.size());
        for (WebElement item : itemCollection) {
            if (item.getText().equalsIgnoreCase(textToEnter)) {
                item.click();
                break;
            }
        }
        Thread.sleep(10000);

    }

    @Test
    public void testBrokenLinks() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "E:/E/Training/Selenium/drivers/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver = new ChromeDriver(options);
        driver.navigate().to("ttps://mrreddyautomation.com");
        driver.manage().window().maximize();
        // Finding all the available links on webpage
        List<WebElement> links = driver.findElements(By.tagName("a"));
// Iterating each link and checking the response status
        for (WebElement link : links) {
            String url = link.getAttribute("href");
            verifyLink(url);
        }
    }
        public static void verifyLink(String strURL)
        {
            try
            {
                URL url = new URL(strURL);
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setConnectTimeout(3000); // Set connection timeout to 3 seconds
                httpURLConnection.connect();


                if (httpURLConnection.getResponseCode() == 200) {
                    System.out.println(strURL + " - " + httpURLConnection.getResponseMessage());
                } else {
                    System.out.println(strURL + " - " + httpURLConnection.getResponseMessage() + " - " + "is a broken link");
                }
            } catch (Exception e) {
                System.out.println(strURL + " - " + "is a broken link");
            }
        }

@Test
    public void fileUpload() throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "E:/E/Training/Selenium/drivers/chromedriver.exe");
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
