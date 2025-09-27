package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumIntro1 {

    public static void main(String[] args) {
        //WebDriverManager --> is a class that has
        //different browser drivers.

        //For every Selenium project that executes tests on chrome
        // browser should set up chromedriver at least one time

        WebDriverManager.chromedriver().setup();

       //WebDriver is a Selenium interface - that represents all browser drivers
        //               Implementations are -->

                        //*ChromeDriver();
                        //*SafariDriver();
                        //*IEDriver();
                        //*FireFoxDriver();

        //new ChromeDriver() will open a browser
        WebDriver driver = new ChromeDriver();

        //get method - is a method that directs your browser
        //to a specific web page
        driver.get("https://www.wedevx.co/");
        driver.quit();

        //

    }
}
