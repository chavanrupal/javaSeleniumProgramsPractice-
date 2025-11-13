package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
    public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
//        ((ChromeDriver) driver).findElementByXPath("//a[@href='/frames']").click();
//        ((ChromeDriver) driver).findElementByXPath("//a[@href='/nested_frames']").click();
//         System.out.println(driver.switchTo().frame("frame-top").switchTo().frame("frame-middle").findElement(By.id("content")).getText());


    }

}
