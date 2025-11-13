package Test_rupal.Selenium_practice;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class CalendarUI {

    public static void main(String[] args) {
// TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.path2usa.com/travel-companions");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,150)");
//        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);


//April 23
//        driver.findElementByXPath(".//*[@id='travel_date']").click();


        while(!driver.findElement(By.cssSelector("[class='datepicker-days'] [class='datepicker-switch']")).getText().contains("May"))
        {
            driver.findElement(By.cssSelector("[class='datepicker-days'] th[class='next']")).click();
        }


        List<WebElement> dates= driver.findElements(By.className("day"));
//Grab common attribute//Put into list and iterate
        int count=driver.findElements(By.className("day")).size();
        System.out.println(count);

        for(int i=0;i<count;i++)
        {
            String text=driver.findElements(By.className("day")).get(i).getText();
            if(text.equalsIgnoreCase("21"))
            {
                driver.findElements(By.className("day")).get(i).click();
                break;
            }

        }
    }

}