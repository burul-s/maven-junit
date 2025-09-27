package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocateAndClickExerciseWeek16 {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo-project.wedevx.co/");

        driver.findElement(By.id("webTables_page")).click();
        sleep(5000);

        driver.findElement(By.id("enhanced-table-checkbox-3")).click();
        sleep(5000);

        WebElement checkEclairButton = driver.findElement(By.id("enhanced-table-checkbox-2"));
        checkEclairButton.click();
        sleep(5000);

        WebElement checkMarshmallowButton = driver.findElement(By.id("enhanced-table-checkbox-4"));
        checkMarshmallowButton.click();
        sleep(5000);

        //open the next page
        WebElement keyBoardRight = driver.findElement(By.xpath("//button[@title='Go to next page']"));
        keyBoardRight.click();
        sleep(1000);

        WebElement checkLollipop = driver.findElement(By.id("enhanced-table-checkbox-3"));
        checkLollipop.click();
        sleep(5000);

        WebElement checkNougat = driver.findElement(By.id("enhanced-table-checkbox-1"));
        checkNougat.click();
        sleep(5000);
        driver.quit();

    }

    public static void sleep(int sleepTime) throws InterruptedException {
        Thread.sleep(sleepTime);
    }
}
//        **********************this is the second exercise from week 16, 16.14.2*********************************
//
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://demo-project.wedevx.co/");
//
//        WebElement checkBoxButton = driver.findElement(By.id("checkBox_page"));
//        checkBoxButton.click();
//        Thread.sleep(10000);
//
//        WebElement uncheckChild1Button = driver.findElement(By.id("child1"));
//        uncheckChild1Button.click();
//        Thread.sleep(10000);
//
//        WebElement checkChild2Button = driver.findElement(By.id("child2"));
//        checkChild2Button.click();
//        Thread.sleep(10000);
//
//        WebElement checkChild1Button = driver.findElement(By.id("child1"));
//        checkChild1Button.click();
//        Thread.sleep(10000);
//        driver.quit();


//        ******************* first exercise *********************************
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//
//        driver.get("https://demo-project.wedevx.co/");
//
//        WebElement radioButton = driver.findElement(By.id("radioButton_page"));
//        radioButton.click();
//        Thread.sleep(10000);
//
//        WebElement yesButton = driver.findElement(By.id("yesRadio"));
//        yesButton.click();
//        Thread.sleep(10000);
//
//        WebElement impressiveButton = driver.findElement(By.id("impressiveRadio"));
//        impressiveButton.click();
//        Thread.sleep(10000);
//        driver.quit();
//id="name"