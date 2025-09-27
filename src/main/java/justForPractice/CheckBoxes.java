package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.concurrent.TimeUnit;

public class CheckBoxes {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        WebDriver driver = new FirefoxDriver(options);

        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");

       WebElement checkBoxBtn = driver.findElement(By.id("checkBox_page"));
       checkBoxBtn.click();

       WebElement child1 = driver.findElement(By.xpath("//label[@id='child1']//input"));
        System.out.println(child1.isSelected());
        child1.click();
        System.out.println(child1.isSelected());

    }
}
