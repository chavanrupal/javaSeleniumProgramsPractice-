package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Google_Img {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.google.co.in");
//        //this is the example of parent-child relationship of xpath
//        ((ChromeDriver) driver).findElementByXPath("//div[@id='gbw']/div[1]/div[1]/div[1]/div[2]/a").click();
        driver.get("http://www.qaclickacademy.com/interview.php");


    }

}
