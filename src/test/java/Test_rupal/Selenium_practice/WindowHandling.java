package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class WindowHandling {
    public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/");
        Thread.sleep(2000);
//        ((ChromeDriver) driver).findElementByXPath("//a[@href='/windows']").click();
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> id = windows.iterator();
        String firstwindow = id.next();
        driver.switchTo().window(firstwindow).getTitle();
//        ((ChromeDriver) driver).findElementByXPath("//a[@href='/windows/new']").click();
        String nextwindow = id.next();
        
        String thirdwindow = id.next();
        driver.switchTo().window(nextwindow).getTitle();
        driver.switchTo().window(thirdwindow).getTitle();
        driver.switchTo().window(firstwindow).getTitle();





    }
}
