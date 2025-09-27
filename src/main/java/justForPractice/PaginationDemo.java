package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class PaginationDemo {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 5);

        try {
            driver.manage().window().maximize();
            driver.get("https://magento.softwaretestingboard.com/");

            // (Optionally) register or log in user if needed here

            // Navigate to Men → Tops (or use direct URL)
            WebElement menMenu = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Men")));
            menMenu.click();
            WebElement topsLink = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Tops")));
            topsLink.click();
            // Now on category page

            // 1) Default display count = 12
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector("li.product-item"))); // adjust selector
            List<WebElement> products12 = driver.findElements(By.cssSelector("li.product-item"));
            System.out.println("Default product count on page: " + products12.size());
            if (products12.size() != 12) {
                System.out.println("❌ Expected 12 products, but found: " + products12.size());
            } else {
                System.out.println("✅ Default count is 12");
            }

            // Also count pages (pagination controls)
            List<WebElement> pages = driver.findElements(By.cssSelector("ul.pagination li.page-item")); // adjust
            System.out.println("Number of pages for default (12 per page): " + pages.size());

            // 2) Change display count to 24
            WebElement perPageDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("select[title='Products per Page']")));
            perPageDropdown.click();
            WebElement option24 = perPageDropdown.findElement(By.xpath("//option[contains(text(),'24')]"));
            option24.click();

            // Wait until the product listing updates (for example, wait until first page product count becomes >12)
            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("li.product-item"), 12));

            List<WebElement> products24 = driver.findElements(By.cssSelector("li.product-item"));
            System.out.println("After selecting 24 per page: product count on page: " + products24.size());
            // Validate pages count again
            List<WebElement> pages24 = driver.findElements(By.cssSelector("ul.pagination li.page-item"));
            System.out.println("Number of pages for 24 per page: " + pages24.size());

            // 3) Change display count to 36
            perPageDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("select[title='Products per Page']")));
            perPageDropdown.click();
            WebElement option36 = perPageDropdown.findElement(By.xpath("//option[contains(text(),'36')]"));
            option36.click();

            wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(By.cssSelector("li.product-item"), products24.size())); // maybe more than 24

            List<WebElement> products36 = driver.findElements(By.cssSelector("li.product-item"));
            System.out.println("After selecting 36 per page: product count on page: " + products36.size());
            List<WebElement> pages36 = driver.findElements(By.cssSelector("ul.pagination li.page-item"));
            System.out.println("Number of pages for 36 per page: " + pages36.size());

            // 4) (Optional) Assert or print success

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

