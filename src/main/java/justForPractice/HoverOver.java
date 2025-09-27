package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class HoverOver {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        WebDriverWait wait = new WebDriverWait(driver, 5);

        driver.get("https://demo-project.wedevx.co");

        WebElement widgetsBtn = driver.findElement(By.id("panel4bh-header"));
        widgetsBtn.click();

        WebElement toolTipPage = driver.findElement(By.id("toolTips_page"));
        toolTipPage.click();

        WebElement textBox = driver.findElement(By.xpath("//label[contains(text(), 'Hover')]/.."));

        Actions actions = new Actions(driver);
        actions.moveToElement(textBox).perform();

        String hoveOverMsg = textBox.getAttribute("aria-label");
        System.out.println(hoveOverMsg);
        Thread.sleep(2000);
        driver.quit();


    }
}
