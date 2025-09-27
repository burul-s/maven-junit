package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class week18_1_1LoginPositiveCaseTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, 10);
        // driver.manage().window().maximize();
        driver.get("https://dbank-qa.wedevx.co/bank/login");
    }

    @Test
    public void negativeTestMultipleCredentials() {
        String[][] invalidCredentials = {
                {"bkkas@gamil.com", "123456"},
                {"ghfytsd@gamil.com", "67879"},
                {"ghytkas@gamil.com", "8900000"}};

        for (String[] creds : invalidCredentials) {
            driver.get("https://dbank-qa.wedevx.co/bank/login");  // load fresh page each time

            enterCredentials(creds[0], creds[1]);

            WebElement rememberMe = driver.findElement(By.id("remember-me"));
            if (!rememberMe.isSelected()) {
                rememberMe.click();
            }

            driver.findElement(By.id("submit")).click();

            WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'alert-danger')]")
            ));
            assertTrue(alert.isDisplayed(), "Error message was not displayed for credentials: " + creds[0] + " / " + creds[1]);
        }
    }


    public void enterCredentials(String username, String password) {
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        WebElement passwordInput = driver.findElement(By.id("password"));
        emailInput.sendKeys(username);
        passwordInput.sendKeys(password);
    }
}

//    }
//
//    @Test
//    public void negativeTest() {
//        //driver.get("https://dbank-qa.wedevx.co/bank/login");
//        enterCredentials("bkkas@gamil.com", "123456");
//
//        WebElement rememberMe = driver.findElement(By.id("remember-me"));
//        if (!rememberMe.isSelected()) {
//            rememberMe.click();
//        }
//        WebElement singInBtn = driver.findElement(By.id("submit"));
//        singInBtn.click();
//
//        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//div[@class='sufee-alert alert with-close alert-danger alert-dismissible fade show']")
//        ));
//        assertTrue(alert.isDisplayed(), "Error message was not displayed.");
//    }
//
//    @Test
//    public void correctUserName() {
//        enterCredentials("bkapar@gmail.com", "123579");
//        driver.findElement(By.id("submit")).click();
//
//        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//div[contains(@class,'alert-danger')]")
//        ));
//        assertTrue(alert.isDisplayed(), "Error message should be displayed for wrong password.");
//    }
//
//
//    @Test
//    public void correctPassword() {
//        enterCredentials("bhfyg@outlook.com", "B1234567890b");
//        driver.findElement(By.id("submit")).click();
//
//        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.xpath("//div[contains(@class,'alert-danger')]")
//        ));
//        assertTrue(alert.isDisplayed(), "Error message should be displayed for wrong username.");
//    }
//
//
//    @AfterEach
//    public void cleanUp() {
//        driver.quit();
//    }



//    private WebDriver driver;
//    private WebDriverWait wait;
//    @BeforeEach
//    public void setUp() {
//        WebDriverManager.chromedriver().setup();
//        driver = new ChromeDriver();
//        //driver.manage().window().maximize();
//        wait = new WebDriverWait(driver, 10);
//
//    }
//    @Test
//    public void testValidLogin(){
//        driver.get("https://dbank-qa.wedevx.co/bank/login");
//       WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
//       WebElement passwordInput = driver.findElement(By.id("password"));
//       emailInput.sendKeys("bkapar@gmail.com");
//       passwordInput.sendKeys("B1234567890b");
//
//       WebElement rememberMe = driver.findElement(By.id("remember-me"));
//       if(!rememberMe.isSelected()){
//           rememberMe.click();
//       }
//
//        WebElement singInBtn = driver.findElement(By.id("submit"));
//        singInBtn.click();
//
//       WebElement dashboard = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("breadcrumbs")));
//       assertTrue(dashboard.isDisplayed(), "Login was not successfull");
//
//
//
//    }
//    @AfterEach
//    public void tearDown(){
//        driver.quit();
//    }
//}

