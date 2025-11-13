package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Section12_Assign6 {
    public static void main(String[] args) throws InterruptedException {

        System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://qaclickacademy.com/practice.php");
        driver.manage().window().maximize();
//        String check_label = ((ChromeDriver) driver).findElementByXPath("//*[@id='checkbox-example']/fieldset/label[2]").getText();
//        ((ChromeDriver) driver).findElementById("checkBoxOption2").click();
//        System.out.println("checklabel ="+check_label);
//        ((ChromeDriver) driver).findElementById("dropdown-class-example").click();
//        Select obj = new Select(((ChromeDriver) driver).findElementById("dropdown-class-example"));
//        obj.selectByVisibleText(check_label);
//        ((ChromeDriver) driver).findElementByXPath("//input[@name = 'enter-name']").sendKeys(check_label);
//        ((ChromeDriver) driver).findElementByXPath("//input[@id = 'alertbtn']").click();
        String s2 = driver.switchTo().alert().getText();
//        Assert.assertTrue(s2.contains(check_label));




    }
}