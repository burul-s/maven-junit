package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeys {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://demo-project.wedevx.co");

        Thread.sleep(5000);
        WebElement fullNameTxtBox = driver.findElement(By.id("name"));

        //sendKeys()--> method takes a String that will be populated to the located txt box in HTML
        fullNameTxtBox.sendKeys("Elon Musk");

        //
        WebElement emailTXTbox = driver.findElement(By.id("email"));
        emailTXTbox.sendKeys("wedevx.co@space.com");


        WebElement addressTxtBox = driver.findElement(By.id("currentAddress"));
        addressTxtBox.sendKeys("123 Main St");

        WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));
        permanentAddress.sendKeys("123 Space X");

        WebElement submitButton = driver.findElement(By.className("MuiButton-containedPrimary"));
        submitButton.click();
        Thread.sleep(3000);
        driver.quit();

    }
}

//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://letcode.in/edit");
//        Thread.sleep(5000);
//
//        WebElement e1 = driver.findElement(By.id("fullName"));
//        e1.sendKeys("Elon Musk");
//        Thread.sleep(5000);
//        WebElement e2 = driver.findElement(By.id("join"));
//        e2.sendKeys(" - X");
//        Thread.sleep(5000);
//        driver.quit();
//    }
//}



// ************ Exc 1 ******************
//        Thread.sleep(5000);
//        WebElement fullNameTxtBox = driver.findElement(By.id("name"));
//
//        //sendKeys()--> method takes a String that will be populated to the located txt box in HTML
//        fullNameTxtBox.sendKeys("Elon Musk");
//
//        //
//        WebElement emailTXTbox  = driver.findElement(By.id("email"));
//        emailTXTbox.sendKeys("wedevx.co@space.com");
//
//
//        WebElement addressTxtBox = driver.findElement(By.id("currentAddress"));
//        addressTxtBox.sendKeys("123 Main St");
//
//        WebElement permanentAddress = driver.findElement(By.id("permanentAddress"));
//        permanentAddress.sendKeys("123 Space X");
//
//


//************ Exercise 2 *******************************
//WebDriverManager.chromedriver().setup();
//WebDriver driver = new ChromeDriver();
//       driver.get("https://demo-project.wedevx.co/");
//
//       Thread.sleep(5000);
//
//WebElement formButton  = driver.findElement(By.id("panel2bh-header"));
//        formButton.click();
//
//
//WebElement practicePageButton  = driver.findElement(By.id("practiceForm_page"));
//        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", practicePageButton);
//        Thread.sleep(5000);
//
//WebElement firstNameTxt = driver.findElement(By.id("firstName"));
//        firstNameTxt.sendKeys("Askar");
//
//WebElement lastNameTxt = driver.findElement(By.id("lastName"));
//        lastNameTxt.sendKeys("Musk");
//
//WebElement emailTxt = driver.findElement(By.id("userEmail"));
//        emailTxt.sendKeys("musk.x@gmail.com");
//        driver.findElement(By.id("userMobile")).sendKeys("23749058");
//
//        driver.findElement(By.id("subjectsContainer")).sendKeys("history");
//
//
//        driver.findElement(By.id("currentAddress")).sendKeys("123 main st");
//        Thread.sleep(5000);
//        driver.quit();


//**************** Exercise 3****************
//WebDriverManager.chromedriver().setup();
//       WebDriver driver = new ChromeDriver();
//       driver.get("https://automationbookstore.dev/");
//
//       Thread.sleep(5000);
//
//       WebElement searchBar = driver.findElement(By.id("searchBar"));
//       String[] arrOfBooks = {"Test Automation", "Cucumber", "Java", "Test"};
//       for(String str : arrOfBooks){
//           searchBar.clear();
//           searchBar.sendKeys(arrOfBooks);
//           Thread.sleep(5000);
//       }
//       driver.quit();

