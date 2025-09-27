package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverSetUp {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();

        //polymorphism->   new InternetExplorer() --> for windows
        //                 new SafariDriver()--> for safari we do not need a setup (like this WebDriverManager.chromedriver().setup());
        //                 new FireFoxDriver();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.wedevx.co/");
        driver.manage().window().maximize();

        //Close the browser
        driver.quit();

    }
}
