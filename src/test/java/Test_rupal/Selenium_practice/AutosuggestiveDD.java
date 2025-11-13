package Test_rupal.Selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutosuggestiveDD {
    public static void main(String[] args) throws InterruptedException {
// TODO Auto-generated method stub
        System.setProperty("webdriver.chrome.driver","C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver =new ChromeDriver();
        driver.get("http://www.qaclickacademy.com/practice.php");
//        ((ChromeDriver) driver).findElementByXPath("//input[@id='autocomplete']").sendKeys("Unit");
        Thread.sleep(2000);
        JavascriptExecutor js = (JavascriptExecutor)driver;
        String script = "return document.getElementById(\"autocomplete\").value;";
        String text=(String) js.executeScript(script);
        System.out.println(text);
        int i = 0;
        while(!text.equals("United States (USA)"))

        {
            i++;
            driver.findElement(By.xpath("//input[@id='autocomplete']")).sendKeys(Keys.DOWN);

            text=(String) js.executeScript(script);
            System.out.println(text);
            if(i>10)
            {
                break;
            }

        }

    }
}
