package Test_rupal.Selenium_practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.Select;

import java.io.IOException;

public class Nether_IE {
    public static void main(String a[]) throws IOException {
        System.setProperty("webdriver.ie.driver", "C:\\selenium\\IEDriverServer.exe");
        WebDriver driver = new InternetExplorerDriver();
        driver.get("https://www.vfsvisaonline.com/Netherlands-Global-Online-Appointment_Zone1/AppScheduling/AppWelcome.aspx?P=cCiy6xeqlBWf0MSvlUERSCDhdFkas%2FmFaceUVLcp3A4%3D");
//        ((InternetExplorerDriver) driver).findElement("plhMain_lnkSchApp").click();
        Select dropdown = new Select(driver.findElement(By.id("plhMain_cboVisaCategory")));
        dropdown.selectByVisibleText("Visa – Schengen area, tourism");
        driver.close();
    }

}

