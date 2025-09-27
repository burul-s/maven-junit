package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPathWithText {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo-project.wedevx.co/");
        Thread.sleep(2000);

        WebElement buttonsPage = driver.findElement(By.xpath("//button[@id='buttons_page']"));
        buttonsPage.click();
        Thread.sleep(2000);

        WebElement doubleClick = driver.findElement(By.xpath("//button[text()='Double Click Me']"));
        doubleClick.click();
        doubleClick.click();
        Thread.sleep(2000);
        driver.quit();




    }
}
