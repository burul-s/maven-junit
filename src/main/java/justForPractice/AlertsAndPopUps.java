package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class AlertsAndPopUps {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

        WebElement windowOption = driver.findElement(By.id("panel3bh-header"));
        windowOption.click();

        WebElement alertsPage = driver.findElement(By.id("alerts_page"));
        alertsPage.click();

        WebElement alertBtn = driver.findElement(By.id("alertButton"));
        alertBtn.click();

        Thread.sleep(3000);
        //switches to the currently active alert
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();

        WebElement confirmationAlert = driver.findElement(By.id("confirmButton"));
        confirmationAlert.click();
        Thread.sleep(3000);

        //cancel
        alert = driver.switchTo().alert();
        alert.dismiss();


        //accept
        confirmationAlert.click();
        Thread.sleep(3000);
        alert.accept();

        WebElement promtBtn = driver.findElement(By.id("promptButton"));
        promtBtn.click();
        Thread.sleep(3000);

        alert=driver.switchTo().alert();
        alert.sendKeys("I am proud of my self for studying hard and consistently, and I know that all of my efforts will pay off big time. When that happens I will thank my self dor doing this");
        alert.accept();



    }
}
