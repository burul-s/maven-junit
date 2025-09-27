package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class Iframes {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

        WebElement iframesOption = driver.findElement(By.id("panel3bh-header"));
        iframesOption.click();

        WebElement iframesPage = driver.findElement(By.id("iframes_page"));
        iframesPage.click();

        WebElement iframe1 = driver.findElement(By.id("frame1"));
        //switches your driver to different iframe
        //after this point all driver.findElement calls will be
        //looking for the element in the iframe
        driver.switchTo().frame(iframe1);

        //driver.switchTo().frame(0);

        //driver.switchTo().frame("frame1");

        WebElement header1 = driver.findElement(By.xpath("//h1"));
        System.out.println(header1.getText());

        driver.switchTo().parentFrame();
        driver.quit();



    }
}
