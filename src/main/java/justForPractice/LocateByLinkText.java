package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByLinkText {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://magento.softwaretestingboard.com/");
        Thread.sleep(5000);

       // WebElement singInLink = driver.findElement(By.linkText("j"));
    }
}
//
//        WebElement linkBtn = driver.findElement(By.id("links_page"));
//        linkBtn.click();
//        Thread.sleep(2000);
//
//
//
//        WebElement createdLink = driver.findElement(By.linkText("Created"));
//        createdLink.click();
//        Thread.sleep(3000);
//
//        WebElement moved = driver.findElement(By.linkText("Moved"));
//        moved.click();
//        Thread.sleep(2000);
//
//
//        WebElement notFoundLink = driver.findElement(By.partialLinkText("Not"));
//        notFoundLink.click();
//        Thread.sleep(2000);
//
//        WebElement badRequest = driver.findElement(By.partialLinkText("Request"));
//        badRequest.click();
//        Thread.sleep(2000);
//        driver.quit();
//
//    }
//}
