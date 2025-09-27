package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class ImplicitWait {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        WebDriver driver1 = new FirefoxDriver(options);

        runWithImplicitWait(driver1);

        WebDriver driver2 = new FirefoxDriver(options);

        runWithoutWait(driver2);
    }

    public static void runWithoutWait(WebDriver driver){
        driver.get("https://www.x-rates.com/table/?from=USD&amount=1");

        Map<String, String> currencyMap = extractCurrencyData(driver);
        printMap(currencyMap);
//        driver.quit();
    }

    public static void runWithImplicitWait (WebDriver driver){
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.get("https://www.x-rates.com/table/?from=USD&amount=1");


        Map<String, String> currencyMap = extractCurrencyData(driver);
        printMap(currencyMap);
//        driver.quit();
    }

    public static Map<String, String> extractCurrencyData(WebDriver driver){
        Map<String, String> currencyMap = new HashMap<>();
        WebElement table = driver.findElement(By.className("ratesTable"));
        List<WebElement> rows = table.findElements(By.tagName("tr"));

        for(int i= 1; i <=5; i++){
            List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));
            String currency = columns.get(0).getText().trim();
            String rate = columns.get(1).getText().trim();
            currencyMap.put(currency, rate);
        }
        return currencyMap;
    }

    public static void printMap(Map<String, String> map){
        System.out.println("Currency Exchange rates (Top 5): ");
        for(Map.Entry<String, String> entry : map.entrySet()){
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }

}























        //implicit wait
//        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
//
//        driver.get("https://demo-project.wedevx.co/");
//
//        WebElement currentAddressTxtBtn = driver.findElement(By.name("currentAddress"));
//        currentAddressTxtBtn.sendKeys("123 main st");
//
//        WebElement pAddressTxtBtn = driver.findElement(By.name("permanentAddress"));
//        pAddressTxtBtn.sendKeys("123 space x");
//       // driver.quit();
//    }
//}
