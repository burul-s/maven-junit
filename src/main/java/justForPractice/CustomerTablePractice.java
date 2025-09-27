package justForPractice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


import java.util.ArrayList;
import java.util.List;

public class CustomerTablePractice {
    static class Customer {
        private String firstName;
        private String lastName;
        private String postCode;
        private String accountNumber;

        public Customer(String firstName, String lastName, String postCode, String accountNumber) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.postCode = postCode;
            this.accountNumber = accountNumber;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getPostCode() {
            return postCode;
        }

        public String getAccountNumber() {
            return accountNumber;
        }

        @Override
        public String toString() {
            return firstName + " " + lastName + " | PostCode: " + postCode + " | Account: " + accountNumber;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Navigate to page
        driver.get("https://www.globalsqa.com/angularJs-protractor/BankingProject/#/manager/list");
        Thread.sleep(2000); // Wait for table to load

        // Grab customer table rows
        List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table table-bordered table-striped']//tbody/tr"));

        List<Customer> customers = new ArrayList<>();

        // Create first 4 Customer objects
        for (int i = 0; i < 4 && i < rows.size(); i++) {
            List<WebElement> cells = rows.get(i).findElements(By.tagName("td"));
            String firstName = cells.get(0).getText();
            String lastName = cells.get(1).getText();
            String postCode = cells.get(2).getText();
            String accountNumber = cells.get(3).getText();

            customers.add(new Customer(firstName, lastName, postCode, accountNumber));
        }

        // Print all 4 customers
        System.out.println("All 4 Customers:");
        for (Customer c : customers) {
            System.out.println(c);
        }

        // Print those with odd-ending account numbers
        System.out.println("\nCustomers with odd-ending account numbers:");
        printOddAccountCustomers(customers);

        driver.quit();
    }

    // Method to check and print customers with odd-ending account numbers
    public static void printOddAccountCustomers(List<Customer> customerList) {
        for (Customer c : customerList) {
            String acc = c.getAccountNumber();
            if (acc != null && !acc.isEmpty()) {
                char lastDigit = acc.charAt(acc.length() - 1);
                if (Character.isDigit(lastDigit) && ((lastDigit - '0') % 2 != 0)) {
                    System.out.println(c.getFirstName() + " " + c.getLastName() + " has an odd account number: " + acc);
                }
            }
        }
    }
}

