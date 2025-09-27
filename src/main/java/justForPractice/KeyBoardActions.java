package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.bouncycastle.crypto.digests.Kangaroo;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class KeyBoardActions {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        WebDriverWait wait = new WebDriverWait(driver, 5);

        driver.get("https://demo-project.wedevx.co");

        WebElement forms = driver.findElement(By.id("panel2bh-header"));
        forms.click();

        WebElement practiceFormPage = driver.findElement(By.id("practiceForm_page"));
        practiceFormPage.click();

        WebElement firstName = driver.findElement(By.id("firstName"));


        Actions actions = new Actions(driver);

        actions.sendKeys(firstName, "Elon").keyDown(Keys.COMMAND).sendKeys("a")
                .keyDown(Keys.COMMAND).sendKeys("c").sendKeys(Keys.TAB).keyDown(Keys.COMMAND).sendKeys("v").perform();



    }
}
