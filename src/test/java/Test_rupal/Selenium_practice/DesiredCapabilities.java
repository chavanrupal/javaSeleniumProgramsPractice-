package Test_rupal.Selenium_practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class
DesiredCapabilities{



    public static void main(String[] args) {
// TODO Auto-generated method stub

//SSl certificates

//Desired capabilities=
//general chrome profile
            DesiredCapabilities ch = new DesiredCapabilities();

//            ch.setCapability(CapabilityType.ACCEPT_INSECURE_CERTS, true); - cant use this now as
//            ChromeDriver(Capabilities capabilities) is deprecated now and thus you cannot directly pass capabilities to ChromeDriver constructor
//            ch.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);

//Belows to your local browser
            ChromeOptions c= new ChromeOptions();
            c.setAcceptInsecureCerts(true);
//            c.setCapability(ACCEPT_SSL_CERTS, true);
            System.setProperty("webdriver.chrome.driver", "C:\\selenium\\chromedriver2.41.exe");
            WebDriver driver=new ChromeDriver(c);




        }

    }

