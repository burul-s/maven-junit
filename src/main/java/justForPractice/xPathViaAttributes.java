package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class xPathViaAttributes {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Open the login page
        driver.get(" https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager");
        Thread.sleep(2000);

//        // Click on "Bank Manager Login" using class name
//        WebElement bankManagerBtn = driver.findElement(By.className("btn.btn-primary btn-lg"));
//        bankManagerBtn.click();
//        Thread.sleep(2000);

        // Click on "Add Customer" using button text (safe alternative to class)
        WebElement addCustomerTab = driver.findElement(By.className("//button[@ng-click='addCust()']"));
        addCustomerTab.click();
        Thread.sleep(2000);

        // Fill out the fields using ng-model attributes (no XPath, no id or name present)
        WebElement firstName = driver.findElement(By.className("form-control"));
        firstName.sendKeys("TestFirstName");
        Thread.sleep(1000);

        // To get last name and postcode (same class), use index:
        WebElement lastName = driver.findElements(By.className("form-control")).get(1);
        lastName.sendKeys("TestLastName");
        Thread.sleep(1000);

        WebElement postCode = driver.findElements(By.className("form-control")).get(2);
        postCode.sendKeys("12345");
        Thread.sleep(1000);

        // Click the "Add Customer" submit button
        WebElement addBtn = driver.findElement(By.className("btn.btn-default"));
        addBtn.click();
        Thread.sleep(2000);
        driver.quit();

    }
}


// WebDriverManager.chromedriver().setup();
//WebDriver driver = new ChromeDriver();
//
//        driver.get("https://demo-project.wedevx.co");
//
//        Thread.sleep(3000);
//WebElement brokenPage = driver.findElement(By.xpath("//button[@id='broken_page']"));
//        brokenPage.click();
//        Thread.sleep(1000);
//
//WebElement brokenImage = driver.findElement(By.xpath("//img[@src='/image/gg.png']"));
//        System.out.println(brokenImage.getText());
//
//String attributeValue  = brokenImage.getAttribute("src");
//        System.out.println("from line 25 - " +  attributeValue);
//        Thread.sleep(1000);
//
//        System.out.println("line 28 " + brokenImage.getAttribute("alt"));
//
//
//WebElement validImage = driver.findElement(By.xpath("//a[@href='https://www.wedevx.co/']"));
//        System.out.println(validImage.getText());
//        Thread.sleep(1000);


//******************************
/*
 WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager");
        Thread.sleep(2000);

        WebElement btn1 = driver.findElement(By.xpath("//button[@ng-class='btnClass1']"));
        String btn1Value = btn1.getAttribute("ng-click");
        System.out.println(btn1Value);
        Thread.sleep(2000);


        WebElement btn2 = driver.findElement(By.xpath("//button[@ng-class='btnClass2']"));
        String btn2Value = btn2.getAttribute("ng-click");
        System.out.println(btn2Value);
        Thread.sleep(2000);


        WebElement btn3 = driver.findElement(By.xpath("//button[@ng-class='btnClass3']"));
        String btn3Value = btn3.getAttribute("ng-click");
        System.out.println(btn3Value);
        Thread.sleep(2000);

        driver.quit();
 */




/*
 WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://katalon-demo-cura.herokuapp.com/");
        WebElement appointmentBtn = driver.findElement(By.xpath("//a[@id='btn-make-appointment']"));
        appointmentBtn.click();

        Thread.sleep(2000);

        WebElement userNameBtn = driver.findElement(By.xpath("//input[@id='txt-username']"));
        userNameBtn.sendKeys("John Doe");
        Thread.sleep(2000);

        WebElement passwordBtn = driver.findElement(By.xpath("//input[@id='txt-password']"));
        passwordBtn.sendKeys("ThisIsNotAPassword");
        Thread.sleep(2000);

        WebElement loginBtn = driver.findElement(By.xpath("//button[@id='btn-login']"));
        loginBtn.click();
        Thread.sleep(2000);

        WebElement readmissionBtn = driver.findElement(By.xpath("//input[@type='checkbox']"));
        readmissionBtn.click();
        Thread.sleep(2000);


        WebElement medicaidBtn = driver.findElement(By.xpath("//input[@id='radio_program_medicaid']"));
        medicaidBtn.click();
        Thread.sleep(2000);

        WebElement dateMsg = driver.findElement(By.xpath("//input[@placeholder='dd/mm/yyyy']"));
        dateMsg.sendKeys("06/09/2025");
        Thread.sleep(2000);

        WebElement commentPage = driver.findElement(By.xpath("//textarea[@placeholder='Comment']"));
        commentPage.sendKeys("SOME COMMENT");
        Thread.sleep(2000);

        WebElement bookAptBtn = driver.findElement(By.xpath("//button[@id='btn-book-appointment']"));
        bookAptBtn.click();
        Thread.sleep(2000);

        WebElement facility = driver.findElement(By.xpath("//p[@id='facility']"));
        WebElement applyForReadmission = driver.findElement(By.xpath("//p[@id='hospital_readmission']"));
        WebElement healthcareProgram = driver.findElement(By.xpath("//p[@id='program']"));
        WebElement visitDate = driver.findElement(By.xpath("//p[@id='visit_date']"));
        WebElement comment = driver.findElement(By.xpath("//p[@id='comment']"));

        System.out.println("Facility: " + facility.getText());
        System.out.println("Apply for hospital readmission: " + applyForReadmission.getText());
        System.out.println("Healthcare Program: " + healthcareProgram.getText());
        System.out.println("Visit Date: " + visitDate.getText());
        System.out.println("Comment: " + comment.getText());
 */

