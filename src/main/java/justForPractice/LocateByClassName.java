package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByClassName {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://practice-automation.com/modals/");

        WebElement formModal = driver.findElement(By.className("popmake-674"));
        formModal.click();

        WebElement name = driver.findElement(By.name("g1051-name"));
        name.sendKeys("Elon");

        WebElement email = driver.findElement(By.name("g1051-email"));
        email.sendKeys("Elon@spacex.com");


        WebElement message = driver.findElement(By.name("g1051-message"));
        message.sendKeys("some silly message");

        WebElement submit = driver.findElement(By.className("pushbutton-wide"));
        submit.click();
        Thread.sleep(5000);driver.quit();





    }
    }

//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//
//        try {
//            driver.get("https://practice-automation.com/modals/");
//            driver.manage().window().maximize();
//
//            // Click the Simple Modal button
//            WebElement simpleModalBtn = driver.findElement(By.className("pum-trigger"));
//            simpleModalBtn.click();
//
//            // Wait for modal to appear (static wait, not recommended for production)
//            Thread.sleep(3000);
//
//            // Locate title and content inside the modal by class name scoped to modal container
//            WebElement modal = driver.findElement(By.id("popmake-1318"));
//
//            WebElement title = modal.findElement(By.className("pum-title"));
//            WebElement content = modal.findElement(By.className("pum-content"));
//
//            // Print modal texts
//            System.out.println("Modal Title: " + title.getText());
//            System.out.println("Modal Text: " + content.getText());
//
//            // Optional: wait to see results before closing
//            Thread.sleep(3000);
//
//        } finally {
//            driver.quit();
//        }
//    }
//}
