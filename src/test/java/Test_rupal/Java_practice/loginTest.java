package Test_rupal.Java_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class loginTest {
    public static void main(String a[])
    {
       // System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        WebDriver db = new ChromeDriver();

        db.get("https://www.gmail.com");

        WebElement email = db.findElement(By.xpath("//input[@type='email']"));
        email.sendKeys("crups123@gmail.com");
        WebElement next = db.findElement(By.xpath("(//span[@class='VfPpkd-vQzf8d'])[2]"));
        next.click();
            WebElement pw = db.findElement(By.xpath("//input[@type='password']"));

      pw.sendKeys("pw");
    WebElement next2 = db.findElement(By.cssSelector(".VfPpkd-vQzf8d"));
            next2.click();
}}
