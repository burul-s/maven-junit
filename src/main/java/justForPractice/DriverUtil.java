package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverUtil {
    public static void main(String[] args) {
        WebDriver driver = multiBrowserSetup("safari");
        driver.get("https://www.wedevx.co/");
        driver.quit();

    }

    public static WebDriver multiBrowserSetup(String browserName){
        if (browserName.equalsIgnoreCase("chrome")) {
            WebDriverManager.chromedriver().setup();
            return new ChromeDriver();

        } else if (browserName.equalsIgnoreCase("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            return new FirefoxDriver();

        } else if (browserName.equalsIgnoreCase("safari")) {
            return new SafariDriver();

        } else if (browserName.equalsIgnoreCase("ie")) {
            WebDriverManager.iedriver().setup();
            return new InternetExplorerDriver();

        } else {
            System.out.println("Browser not supported: " + browserName);
            return null;
        }
    }
}
