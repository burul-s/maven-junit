package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.concurrent.TimeUnit;

public class RadioButton {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        WebDriver driver = new FirefoxDriver(options);

        //this works like a configuration. hello
        //configuration -  is like setting different behaviour
        driver.manage().timeouts().pageLoadTimeout(10, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

        WebElement radioBtnPage = driver.findElement(By.id("radioButton_page"));

        radioBtnPage.click();
        WebElement impressiveRadioBtn = driver.findElement(By.xpath("//input[@value='Impressive']"));
        impressiveRadioBtn.click();

        //AssertTrue(impressiveRadioBtn.isSelected());
        System.out.println(impressiveRadioBtn.isSelected());
        System.out.println(impressiveRadioBtn.isEnabled());

        WebElement yesRadioBtn = driver.findElement(By.xpath("//input[@value='Yes']"));
        System.out.println(yesRadioBtn.isDisplayed());

        WebElement noRadiBtn = driver.findElement(By.xpath("//input[@value='No']"));
        System.out.println("No radio Button: " + noRadiBtn.isEnabled());
        noRadiBtn.click();

    }
}
