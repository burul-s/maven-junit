package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageNavigationClass {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");

        WebDriver driver = new FirefoxDriver(options);
//        driver.get("https://dbank-qa.wedevx.co/bank/");
//        Thread.sleep(2000);
//
//        WebElement signUpLink = driver.findElement(By.xpath("//a[contains(text(),' Sign Up Here')]"));
//        signUpLink.click();
//        Thread.sleep(2000);
//        driver.navigate().back();
//        Thread.sleep(2000);
//        driver.navigate().forward();
//
//        WebElement firstNameTxtBox = driver.findElement(By.id("firstName"));
//        firstNameTxtBox.sendKeys("Elon");
//        Thread.sleep(2000);
//        driver.navigate().refresh();
//
//        Thread.sleep(2000);
//        driver.navigate().to("https://dbank-qa.wedevx.co/bank/");
//
//
//
//
//        Thread.sleep(2000);
//        driver.quit();
//    }
//}

        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement customerLoginBtn = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[ng-click='customer()']")));
        customerLoginBtn.click();
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(2000);

        WebElement bankManagerBtn = driver.findElement(By.cssSelector("[ng-click='manager()']"));
        bankManagerBtn.click();
        Thread.sleep(2000);

        WebElement addCustomerBtn = driver.findElement(By.cssSelector("[ng-click='addCust()']"));
        addCustomerBtn.click();
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(2000);

        WebElement openAccountBtn = driver.findElement(By.cssSelector("[ng-click='openAccount()']"));
        openAccountBtn.click();
        Thread.sleep(2000);

        WebElement customerBtn = driver.findElement(By.cssSelector("[ng-click='showCust()']"));
        customerBtn.click();
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(2000);

        WebElement homePage = driver.findElement(By.xpath("//button[text()='Home']"));
        homePage.click();
        Thread.sleep(2000);


        driver.navigate().to("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager/list");

        Thread.sleep(2000);
        driver.quit();
    }
}