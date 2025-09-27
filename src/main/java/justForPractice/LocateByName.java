package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByName {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
       driver.get("https://demo-project.wedevx.co/");
       Thread.sleep(5000);

       WebElement currentAddressTxtBtn = driver.findElement(By.name("currentAddress"));
       currentAddressTxtBtn.sendKeys("123 main st");
        Thread.sleep(5000);


        WebElement pAddressTxtBtn = driver.findElement(By.name("permanentAddress"));
        pAddressTxtBtn.sendKeys("123 space x");
        Thread.sleep(5000);

        driver.quit();

    }
}
