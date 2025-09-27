package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.concurrent.TimeUnit;

public class SelectClass_Drop_Downs {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, 10);
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://magento.softwaretestingboard.com/");

        WebElement createAccountBtn = driver.findElement(By.cssSelector("a[href='https://magento.softwaretestingboard.com/customer/account/create/']"));
        createAccountBtn.click();

        WebElement firstName = wait.until(ExpectedConditions.elementToBeClickable(By.id("firstname")));
        firstName.sendKeys("test");

        WebElement lastName = driver.findElement(By.id("lastname"));
        lastName.sendKeys("test");

        WebElement email = driver.findElement(By.id("email_address"));
        email.sendKeys("elonmusk@gmail.com");

        WebElement password = driver.findElement(By.id("password"));
        password.sendKeys("12345678.#B");


        WebElement passwordConfirm = driver.findElement(By.id("password-confirmation"));
        passwordConfirm.sendKeys("12345678.#B");
        Thread.sleep(2000);
        WebElement createAccountButton = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        createAccountButton.click();







    }
}

//        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/login");
//
//        WebElement customerLoginBtn = driver.findElement(By.cssSelector("[ng-click='customer()']"));
//        customerLoginBtn.click();
//
//        WebElement selectDropDown = driver.findElement(By.id("userSelect"));
//        Select selectName = new Select(selectDropDown);
//        Thread.sleep(2000);
//        selectName.selectByIndex(1);
//
//        WebElement loginBtn = driver.findElement(By.cssSelector("[type='submit']"));
//        loginBtn.click();
//        Thread.sleep(2000);
//
//        WebElement accountNum = driver.findElement(By.id("accountSelect"));
//        Select selectAccount = new Select(accountNum);
//        selectAccount.selectByValue("number:1003");
//        Thread.sleep(2000);
//
//
//        WebElement depositBtn = driver.findElement(By.cssSelector("[ng-click='deposit()']"));
//        depositBtn.click();
//        Thread.sleep(2000);
//
//        WebElement amountBtn = driver.findElement(By.cssSelector("[ng-model='amount']"));
//        amountBtn.sendKeys("100");
//        Thread.sleep(2000);
//
//        WebElement depositButton = driver.findElement(By.cssSelector("button[type='submit']"));
//        depositButton.click();
//
//
//
//        WebElement confirmationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".error.ng-binding")));
//        String confirmationText = confirmationMessage.getText();
//        System.out.println("Confirmation message: " + confirmationText);
//
//        WebElement transactionTab = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[ng-click='transactions()']")));
//        transactionTab.click();

//        // Wait for transaction table to load
//        WebElement transactionTable = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".table.table-bordered.table-striped")));
//
//        // Get the first row (latest transaction)
//        WebElement latestTransactionRow = transactionTable.findElement(By.cssSelector("tbody tr:first-child"));
//
//        List<WebElement> cells = latestTransactionRow.findElements(By.tagName("td"));
//        String date = cells.get(0).getText();
//        String amount = cells.get(1).getText();
//        String transactionType = cells.get(2).getText();
//
//        System.out.println("Latest Transaction:");
//        System.out.println("Date: " + date);
//        System.out.println("Amount: " + amount);
//        System.out.println("Transaction Type: " + transactionType);
//
//        // Validate deposit amount and type
//        if (amount.equals("100") && transactionType.equalsIgnoreCase("Credit")) {
//            System.out.println("✅ Deposit transaction is correct.");
//        } else {
//            System.out.println("❌ Deposit transaction is incorrect.");
//        }
//
//        // Close the browser
//        driver.quit();
//




//        driver.get("https://demo-project.wedevx.co/");
//        //driver.manage().window().maximize();
//
//        WebElement formsPageBtn = driver.findElement(By.id("panel2bh-header"));
//        formsPageBtn.click();
//
//        WebElement practiceFormPageBtn = driver.findElement(By.id("practiceForm_page"));
//        practiceFormPageBtn.click();
//
//        WebElement selectPageBtn = driver.findElement(By.id("react-select-6-input"));
//
//        Select stateDopDownSelect = new Select(selectPageBtn);
//        List<WebElement> allStateOptions = stateDopDownSelect.getOptions();
//        for(WebElement state : allStateOptions){
//            System.out.println(state.getText());
//        }
//
//        stateDopDownSelect.selectByIndex(4);
//        Thread.sleep(3000);
//
//        stateDopDownSelect.selectByValue("New York");
//        Thread.sleep(3000);
//        stateDopDownSelect.selectByVisibleText("Texas");
//
//    }
//}
