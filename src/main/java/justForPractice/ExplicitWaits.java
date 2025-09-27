package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class ExplicitWaits {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        WebDriver driver = new FirefoxDriver(options);

        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

        WebElement dynamicPropertiesPage = driver.findElement(By.id("dynamicProperties_page"));
        dynamicPropertiesPage.click();

        //WebDriver wait is an explicit wait
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement enableAfterFiveBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("enableAfter")));
        enableAfterFiveBtn.click();
        WebElement enableAfterBtn = driver.findElement(By.id("enableAfter"));
        enableAfterBtn.click();

        WebElement visibleAfterBtn = driver.findElement(By.id("visibleAfter"));
        visibleAfterBtn.click();

    }
}
