package Test_rupal.Selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Section13_Assi7 {
    public static void main(String a[])
    {
        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://qaclickacademy.com/practice.php");
        driver.manage().window().maximize();
        WebElement table = driver.findElement(By.xpath("//table[@id='product']"));
        int rowcount = table.findElements(By.cssSelector("[id='product'] tbody tr")).size();
        System.out.println(rowcount);
        int colcount = table.findElements(By.xpath("//table[@id='product'] /tbody/tr //following-sibling::th")).size();
        System.out.println(colcount);
        int rowcontent = table.findElements(By.xpath("//table[@id='product']/tbody/tr[3]")).size();
        for(int i=0;i<rowcontent;i++)
        {
            String row=table.findElements(By.xpath("//table[@id='product']/tbody/tr[3]")).get(i).getText();
            System.out.println(row);
        }


    }
}
