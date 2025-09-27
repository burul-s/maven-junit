package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathIntro {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager");

        Thread.sleep(3000);
       WebElement xyzBank = driver.findElement(By.xpath("//strong[@class='mainHeading']"));

       String bankMessage = xyzBank.getText();
        System.out.println("Bank Title: " + bankMessage);

        Thread.sleep(3000);
        driver.quit();



    }
}


//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://demo-project.wedevx.co");
//
//        Thread.sleep(2000);
//        driver.findElement(By.id("panel2bh-header"));
//
//        WebElement formsSelectionBtn = driver.findElement(By.id("panel2bh-header"));
//        formsSelectionBtn.click();
//        Thread.sleep(2000);
//
//        WebElement practiceFormBtn = driver.findElement(By.id("practiceForm_page"));
//        practiceFormBtn.click();
//        Thread.sleep(2000);
//
//        WebElement studentRegistrationFormBtn = driver.findElement(By.xpath("//h3"));
//        System.out.println(studentRegistrationFormBtn.getText());

