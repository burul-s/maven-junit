package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateByID {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://demo-project.wedevx.co/");

        //findElement() --> is a method that locates ONE specific web element in an HTML
        //by one of the locators

        //returns a WebElement object
        WebElement elementsButton = driver.findElement(By.id("panel1bh-header"));
        WebElement elementButton2 = driver.findElement(By.id("panel4bh-header"));


        Thread.sleep(10000);
        //click() --> is a method that clicks on the identified web element
        elementsButton.click();

        elementButton2.click();
    }
}
