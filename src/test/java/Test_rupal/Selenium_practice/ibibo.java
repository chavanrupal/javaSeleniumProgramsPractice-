package Test_rupal.Selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class ibibo {
    public static void main(String[] args) throws InterruptedException {

// TODO Auto-generated method stub

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.goibibo.com/");
        driver.manage().window().maximize();
//        ((ChromeDriver) driver).findElementById("departureCalendar").click();
//        while(!driver.findElement(By.cssSelector("[class='DayPicker-Month'] [role='heading']")).getText().contains("August"))
//        {
//            ((ChromeDriver) driver).findElementByXPath("//span[@class='DayPicker-NavButton DayPicker-NavButton--next']").click();
//            Thread.sleep(2000);
//        }
//        while(!driver.findElement(By.cssSelector("[class='DayPicker-Month'] [role='heading']")).getText().contains("July"))
//        {
//            ((ChromeDriver) driver).findElementByXPath("//span[@class='DayPicker-NavButton DayPicker-NavButton--prev']").click();
//        }

        List<WebElement> days = driver.findElements(By.cssSelector(".DayPicker-Day"));
        int count=driver.findElements(By.cssSelector(".DayPicker-Day")).size();
        System.out.println(count);

        for(int i=0;i<count;i++)
        {
            String text=driver.findElements(By.cssSelector(".DayPicker-Day")).get(i).getText();
            if(text.equalsIgnoreCase("29"))
            {
                driver.findElements(By.cssSelector(".DayPicker-Day")).get(i).click();
                break;
            }

        }

//        WebDriverWait wait = new WebDriverWait(driver,4);
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[@class='DayPicker-NavButton DayPicker-NavButton--next']"))).click();
//        //((ChromeDriver) driver).findElementByXPath("//span[@class='DayPicker-NavButton DayPicker-NavButton--next']").click();
//        ((ChromeDriver) driver).findElementByXPath("//span[@class='DayPicker-NavButton DayPicker-NavButton--prev']").click();
//        ((ChromeDriver) driver).findElementById("fare_20200731");

    }
}
