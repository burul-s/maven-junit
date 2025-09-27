package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contains_Starts_Ends_With {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo-project.wedevx.co/");

        WebElement widgets = driver.findElement(By.id("panel4bh-header"));
        widgets.click();
        Thread.sleep(2000);

        WebElement tabs = driver.findElement(By.id("tabs_page"));
        tabs.click();
        Thread.sleep(2000);

        WebElement whatBtn = driver.findElement(By.xpath("//button[contains(@aria-controls,'simple-tabpanel-0')]"));
        WebElement originBtn = driver.findElement(By.xpath("//button[contains(@aria-controls,'simple-tabpanel-1')]"));
        WebElement useBtn = driver.findElement(By.xpath("//button[contains(@aria-controls,'simple-tabpanel-2')]"));
        WebElement moreBtn = driver.findElement(By.xpath("//button[contains(@id,'simple-tab-3')]"));

        whatBtn.click();
        Thread.sleep(2000);
        originBtn.click();
        Thread.sleep(2000);
        useBtn.click();
        Thread.sleep(2000);
        
        driver.quit();


    }
}
