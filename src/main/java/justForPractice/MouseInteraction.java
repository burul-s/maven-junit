package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class MouseInteraction {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

        WebElement buttonsPage = driver.findElement(By.id("buttons_page"));
        buttonsPage.click();

        WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));

        //How do you perform advanced mouse interaction -> double click or right click ?
        //use Actions class from Selenium - that has methods like doubleClick, rightClick etc...
        Actions actions = new Actions(driver);

        actions.doubleClick(doubleClickBtn).perform();

        WebElement rightClickBtn = driver.findElement(By.id("rightClickBtn"));
        actions.contextClick(rightClickBtn).perform();

        WebElement clickMeBtn = driver.findElement(By.id("TiIX0"));
        actions.click(clickMeBtn).perform();





    }
}
