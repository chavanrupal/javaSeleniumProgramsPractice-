package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.IOException;


public class SampleTest {
    public static void main(String a[])throws IOException{
        System.setProperty("webdriver.chrome.driver","C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.abbeytravel.ie/");
        String title = driver.getTitle();
//        ((ChromeDriver) driver).findElementById("RptNav_Hyperlink1_6").click();
//        ((ChromeDriver) driver).findElementById("RptNav_Hyperlink1_9").click();
//        ((ChromeDriver) driver).findElementByName("nw-form-name.firstName").sendKeys("rupal");
//        ((ChromeDriver) driver).findElementByName("nw-form-emailAddress.email").sendKeys("crups123@gmail.com");
//        ((ChromeDriver) driver).findElementByXPath("//input[@value='Subscribe']").click();
////        ((ChromeDriver) driver).findElementById()
        driver.close();






        


    }
}
