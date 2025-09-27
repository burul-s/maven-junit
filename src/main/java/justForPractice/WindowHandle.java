package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;
import java.util.concurrent.TimeUnit;

public class WindowHandle {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

        WebElement window = driver.findElement(By.id("panel3bh-header"));
        window.click();

        WebElement browserBtn = driver.findElement(By.id("browserWindows_page"));
        browserBtn.click();

        String uniqueIdOfCurrentTab = driver.getWindowHandle();
        System.out.println(uniqueIdOfCurrentTab);

        WebElement tabBtn = driver.findElement(By.id("tabButton"));
        tabBtn.click();

        //it is important to save the id of your current tab
        uniqueIdOfCurrentTab = driver.getWindowHandle();
        System.out.println(uniqueIdOfCurrentTab);
        tabBtn.click();


        Set<String> allOpenTabIds = driver.getWindowHandles();
        //how to access Sets
        for(String tabId : allOpenTabIds){
            if(!tabId.equals(uniqueIdOfCurrentTab)){
                driver.switchTo().window(tabId);
                break;
            }
        }

        WebElement header1 = driver.findElement(By.xpath("//h1"));
        System.out.println(header1.getText());
    }
}
