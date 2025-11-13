package Test_rupal.Selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.util.List;

public class Assignment {

    public static void main(String[] args) throws InterruptedException{
        System.setProperty("webdriver.chrome.driver","C:\\selenium\\chromedriver2.41.exe");

        WebDriver driver = new ChromeDriver();

//        driver.get("https://www.cleartrip.com/");
//        driver.manage().window().maximize();
//        WebDriverWait wait= new WebDriverWait(driver,20);
//        driver.switchTo().alert().accept();
//
//        driver.findElement(By.xpath("//input[@id = 'DepartDate']")).click();
//
//        driver.findElement(By.xpath("//a[@class = 'ui-state-default ui-state-highlight ui-state-active ']")).click();
//
//        Select obj = new Select(driver.findElement(By.xpath("//select[@id = 'Adults']")));
//
//        obj.selectByValue("2");
//
//        Select obj1 = new Select(driver.findElement(By.xpath("//select[@id = 'Childrens']")));
//
//        obj1.selectByValue("2");
//
//        driver.findElement(By.xpath("//a[@id = 'MoreOptionsLink']")).click();
//
//        WebElement obj2 = driver.findElement(By.xpath("//input[@id = 'AirlineAutocomplete']"));
//
//        obj2.sendKeys("Indigo");
//        driver.findElement(By.xpath("//input[@id = 'SearchBtn']")).click();
//        Assert.assertTrue(driver.findElement(By.xpath("//div[@id = 'homeErrorMessage']")).getAttribute("class").contains("Sorry, but we can't continue until you fix everything that's marked in "));
        driver.get("https://rahulshettyacademy.com/loginpagePractice/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.id("checkBoxOption1")).isSelected();
        driver.findElement(By.id("checkBoxOption1")).click();
        Assert.assertTrue(driver.findElement(By.id("checkBoxOption1")).isSelected());
        driver.findElement(By.id("checkBoxOption1")).click();
        Assert.assertFalse(driver.findElement(By.id("checkBoxOption1")).isSelected());
        List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
        for (WebElement el:checkbox) {
           System.out.println(checkbox.size());

        }



    }
}