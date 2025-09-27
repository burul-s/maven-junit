package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.List;

public class FindElementNotFound {
    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");

        WebDriver driver = new FirefoxDriver(options);
//        driver.get("https://demo-project.wedevx.co/");
//        WebElement webTablesButton = driver.findElement(By.id("webTables_page"));
//        webTablesButton.click();
//        Thread.sleep(2000);
//
//        //findElements() --> works with table and links and it returns a list of webElements
//        //tables
//        //links
//        //returns list of webElements
//       List<WebElement> allThElements =  driver.findElements(By.xpath("//table//th"));
//        System.out.println(allThElements.size());
//       for(WebElement th : allThElements){
//           System.out.println(th.getText());
//       }
//       Thread.sleep(2000);
//
//       List<WebElement> allTdElements = driver.findElements(By.xpath("//table//td"));
//
//        System.out.println();
//        System.out.println("Td size " + allTdElements.size());
//       for(WebElement td : allTdElements){
//           System.out.println(td.getText());
//       }
//       Thread.sleep(2000);
//
//        List<WebElement> list1 = driver.findElements(By.xpath("//table//ts"));
//        System.out.println(list1.size()); //if invalid xPath --> it returns null or 0
//
//        driver.quit();
//    }
//}


//        driver.get("https://www.wikipedia.org/");
//        List<WebElement> language = driver.findElements(By.className("central-featured-lang"));
//        for(int i = 5; i < language.size(); i++){
//            WebElement languages = language.get(i);
//            String count = languages.findElement(By.tagName("small")).getText();
//            System.out.println(count);
//        }
//       driver.quit();
//    }
//}


        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager/list");
        List<WebElement> rows = driver.findElements(By.xpath("//a[@href='#']"));
        for (WebElement row : rows) {
            String psotCode = row.findElement(By.xpath("td[3]")).getText();
            if (psotCode.contains("8")) {
                String name = row.findElement(By.xpath("td[1]")).getText();
                System.out.println(psotCode + name);
            }
        }
        Thread.sleep(2000);
        driver.quit();
    }
}
