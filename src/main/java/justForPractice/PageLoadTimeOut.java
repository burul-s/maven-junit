package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.concurrent.TimeUnit;

public class PageLoadTimeOut {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        WebDriver driver = new FirefoxDriver(options);

        //this works like a configuration. hello
        //configuration -  is like setting different behaviour
        driver.manage().timeouts().pageLoadTimeout(10, TimeUnit.SECONDS);

        System.out.println("Trying to open the page...");

        driver.get("https://dbank-qa.wedevx.co/bank/");

        System.out.println("END");
        driver.quit();


    }
}
