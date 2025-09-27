package justForPractice;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.concurrent.TimeUnit;

public class UploadFile {
    public static void main(String[] args) {
        WebDriverManager.firefoxdriver().setup();
        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox");
        WebDriver driver = new FirefoxDriver(options);

        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
        driver.get("https://demo-project.wedevx.co");
        //driver.manage().window().maximize();
        //driver.manage().window().fullscreen();

        driver.get("https://formstone.it/components/upload/demo/");

        WebElement uploadFileBtn = driver.findElement(By.xpath("//input[contains(@class,'fs-upload-input') and @type='file']"));
        uploadFileBtn.sendKeys("/Users/burulkansovetbekkyzy/Downloads/download-wedevx.png");

        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement uploadFileName =
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h5[text() = 'Complete']")));

        String uploadedText = uploadFileName.getText();

        System.out.println("Uploaded file: " + uploadedText);

    }
}

//        WebElement uploadDownloadPage = driver.findElement(By.id("uploadDownload_page"));
//        uploadDownloadPage.click();
//
//        WebElement chooseFile = driver.findElement(By.id("uploadFile"));
//        //when you need to upload a file
//        //you do not need to click on the upload button,
//        //just sendKeys right away
//
//        chooseFile.sendKeys("/Users/burulkansovetbekkyzy/Downloads/download-wedevx.png");
//
//
//        WebElement downloadBtn = driver.findElement(By.id("downloadButton"));
//        downloadBtn.click();
//
//    }
//}
