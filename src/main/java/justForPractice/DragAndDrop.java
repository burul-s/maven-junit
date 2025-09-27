package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import javax.swing.*;
import java.util.concurrent.TimeUnit;

public class DragAndDrop {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        WebDriverWait wait = new WebDriverWait(driver, 5);

        driver.get("https://demo-project.wedevx.co");

        WebElement widgetsBtn = driver.findElement(By.id("panel4bh-header"));
        widgetsBtn.click();

        WebElement sliderBtn = driver.findElement(By.id("slider_page"));
        sliderBtn.click();

        WebElement slider = driver.findElement(By.xpath("//input"));

        Actions actions = new Actions(driver);
        actions.clickAndHold(slider).moveByOffset(250, 30).perform();
Thread.sleep(2000);
        actions.dragAndDropBy(slider, 110, 30).perform();

        actions.dragAndDropBy(slider, -50, 30).perform();
    }
}
