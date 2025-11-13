package Test_rupal.Selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dropdown {
    public static void main(String a[])
    {
        System.setProperty("webdriver.chrome.driver","C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        driver.navigate().to("https://www.spicejet.com");
        driver.manage().window().maximize();
//        WebDriverWait wait= new WebDriverWait(driver,20);
//        driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
//        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='ctl00_mainContent_ddl_originStation1_CTXT']"))) ;
//        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("Select#ctl00_mainContent_ddl_originStation1"))) ;
        driver.findElement(By.xpath("//input[@id='ctl00_mainContent_ddl_originStation1_CTXT']")).click();
//        Select s = new Select(driver.findElement(By.xpath("//select[@id='ctl00_mainContent_ddl_originStation1']")));
        (driver.findElement(By.xpath("//div[@id='dropdownGroup1']/div/ul[1]/li[1]/a"))).click();
//        Select s = new Select(driver.findElement(By.xpath("//div[@id='dropdownGroup1']/div/ul[1]/li[1]/a")));
//        s.selectByValue("AMD");
//        Select s1 = new Select(((ChromeDriver) driver).findElementByXPath("//input[@id='ctl00_mainContent_ddl_destinationStation1']"));
//        s1.selectByValue("ATQ");

        driver.findElement(By.xpath("//input[@id='ctl00_mainContent_ddl_destinationStation1_CTXT']")).click();
        (driver.findElement(By.xpath("//div[@id='dropdownGroup1']/div/ul[1]/li[1]/a"))).click();
//        driver.close();


    }
}
