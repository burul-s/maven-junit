package steps;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckingAccountSteps {
    private WebDriver driver;

    @Before
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver= new ChromeDriver();

    }
    @After
    public void cleanUp(){
        driver.quit();
    }
    @Given("the user is on the dbank home page")
    public void the_user_is_on_the_dbank_home_page() {
        driver.get("https://dbank-qa.wedevx.co/bank/login");
    }
    @Given("the user logged in as {string} {string}")
    public void the_user_logged_in_as(String username, String password) {
        WebElement usernameTxt = driver.findElement(By.id("username"));
        WebElement passwordTxt = driver.findElement(By.id("password"));
        WebElement submitBtn = driver.findElement(By.id("submit"));
        usernameTxt.sendKeys(username);
        passwordTxt.sendKeys(password);
        submitBtn.click();
    }
    @Given("the user clicks on the checking button")
    public void the_user_clicks_on_the_checking_button() {
        WebElement checkingMenu = driver.findElement(By.id("checking-menu"));
       checkingMenu.click();
    }

        @Given("the user clicks on new checking button")
        public void the_user_clicks_on_new_checking_button() {
            WebElement newCheckingMenuItem = driver.findElement(By.id("new-checking-menu-item"));
            newCheckingMenuItem.click();
            String expectedUrl = "https://dbank-qa.wedevx.co/bank/account/checking-add";
            assertEquals(expectedUrl, driver.getCurrentUrl(),"new Checking button did not take to " + expectedUrl);
        }

        @When("the user selects {string} account type")
        public void the_user_selects_account_type(String idOfRadioButton){
            WebElement accountTypeRadioButton = driver.findElement(By.id(idOfRadioButton));
            accountTypeRadioButton.click();
        }

    @When("the user selects {string} Account Ownership")
    public void the_user_selects_account_ownership(String ownershipTypeRadioButtonId) {
        WebElement ownershipTypeRadioButton = driver.findElement(By.id(ownershipTypeRadioButtonId));
        ownershipTypeRadioButton.click();
    }

    @When("the user names the account {string}")
    public void the_user_names_the_account(String accountName) {
        WebElement accountNametxt = driver.findElement(By.id("name"));
        accountNametxt.sendKeys(accountName);

    }
    @When("the user makes an initial deposit of ${double}")
    public void the_user_makes_an_initial_deposit_of_$(Double openingBalance) {
        WebElement openingBalanceTxtBox = driver.findElement(By.id("openingBalance"));
        openingBalanceTxtBox.sendKeys(String.valueOf(openingBalance));
    }

    @When("the user clicks on submit")
    public void the_user_clicks_on_submit(){
        WebElement submmit = driver.findElement(By.id("newCheckingSubmit"));
        submmit.click();
    }
    @Then("the user should see the green {string} message")
    public void the_user_should_see_the_green_message(String string) {
       
    }

    @Then("the user should see newly added account card")
    public void the_user_should_see_newly_added_account_card(){

    }
    @Then("the user should see the following transactions")
    public void the_user_should_see_the_following_transactions(io.cucumber.datatable.DataTable dataTable) {
       
    }
    
}
//    @When("the user names the account \"Ann's checking account\"")
//    public void the_user_names_the_account_ann_s_checking_account(String accountName) {
//        WebElement accountNameTxt = driver.findElement(By.id("name"));
//        accountNameTxt.sendKeys(accountName);
//    }
//    @When("the user makes the initial deposit ${double}")
//    public void the_user_makes_the_initial_deposit_$(Double openingBalance) {
//        WebElement openingBalanceTxtBox = driver.findElement(By.id("openingBalance"));
//        openingBalanceTxtBox.sendKeys(String.valueOf(openingBalance));
//
//    }
//    @When("the user clicks on submit")
//    public void the_user_clicks_on_submit() {
//        WebElement submit = driver.findElement(By.id("newCheckingSubmit"));
//        submit.click();
//    }
//    @Then("the user should see the green \"Successfully created new Standard Checking account named Ann's checking account\"message")
//    public void the_user_should_see_the_green_successfully_created_new_standard_checking_account_named_ann_s_checking_account_message() {
//
//    }
//    @Then("the user should see newly added account card")
//    public void the_user_should_see_newly_added_account_card(io.cucumber.datatable.DataTable dataTable) {
//
//    }
//    @Then("the user should see the following transaction")
//    public void the_user_should_see_the_following_transaction(io.cucumber.datatable.DataTable dataTable) {
//
//    }
//}

