package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Child_Parent_Connection {
    public static void main(String[] args) throws InterruptedException {
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//
//        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager/list");
//
//        Thread.sleep(2000);
//        WebElement table = driver.findElement(By.xpath("(//div)[2]/div/div[3]/div/table"));
//
//        // Print the text content of the table
//        System.out.println(table.getText());
//        Thread.sleep(2000);
//        driver.quit();
//    }
//}


WebDriverManager.chromedriver().setup();
WebDriver driver = new ChromeDriver();

        driver.get("https://www.wikipedia.org/");

// Locate search input using child-parent relation and class names only
WebElement searchBox = driver.findElement(
        By.xpath("//form[@class='search-form']/div[@class='search-input']/input")
);

// Test it by sending a search query
        searchBox.sendKeys("Selenium WebDriver");

// Optional: keep browser open briefly
        try { Thread.sleep(3000); } catch (InterruptedException e) {}

        driver.quit();
    }
            }
