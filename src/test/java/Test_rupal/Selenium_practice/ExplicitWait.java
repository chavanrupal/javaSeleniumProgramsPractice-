package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExplicitWait {
    public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");


        WebDriver driver = new ChromeDriver();
        driver.get("http://www.itgeared.com/demo/1506-ajax-loading.html");
//        ((ChromeDriver) driver).findElementByXPath("//a[@href = 'javascript: void(0);loadAjax();']").click();
//        WebDriverWait wait = new WebDriverWait(driver, 1000);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id= 'results']")));//Process completed! This response has been loaded via the Ajax request directly from the web server, without reoading this page.

    }
}