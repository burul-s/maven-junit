package steps;

import io.cucumber.java.DataTableType;
import models.*;

import java.util.Map;

public class DataTableTransformer {
    @DataTableType
    public Order orderEntry(Map<String, String> entry){
        int orderId = Integer.parseInt(entry.get("orderID"));
        String product = entry.get("product");
        int quantity = Integer.parseInt(entry.get("quantity"));
        return new Order(orderId, product, quantity);

    }

    @DataTableType
    public HotelManagementRating hotelManagement (Map<String, String> entry){
        String hotelName = entry.get("hotelName");
        String location = entry.get("location");
        int starRating = Integer.parseInt(entry.get("starRating"));
        String roomTypes = entry.get("roomTypes");
        double avgGuestRating = Double.parseDouble(entry.get("avgGuestRating"));
        return new HotelManagementRating(hotelName, location, starRating, roomTypes, avgGuestRating);


    }

    @DataTableType
    public Email emailAutomationSettings (Map<String, String> entry) {

    String emailType = entry.get("Email Type");
    String description = entry.get("Description");
    String scheduleFrequency = entry.get("Schedule Frequency");
    String sendTime = entry.get("Send Time");
    return   new Email(emailType, description, scheduleFrequency, sendTime + "");

    }

    @DataTableType
    public EmployeeList employeeListEntry(Map<String, String> entry){
        int employeeID = Integer.parseInt(entry.get("Employee ID").trim());
        String firstName = entry.get("First Name");
        String lastName = entry.get("Last Name");
        String department = entry.get("Department");
        String position = entry.get("Position");
        String salaryStr = entry.get("Salary");
        double salary = Double.parseDouble(salaryStr.replace("$", "").replace(",", "").trim());

        return new EmployeeList(employeeID, firstName, lastName, department, position, salary);
    }

    @DataTableType
    public Claim claimEntry(Map<String, String> entry){
     String claimId = entry.get("claimId");
     double amount = Double.parseDouble(entry.get("amount"));
     String date = entry.get("date");
     String description = entry.get("description");
     String supportingDocuments = entry.get("supportingDocuments");
     return new Claim(claimId, amount, date, description, supportingDocuments);

    }



    @DataTableType
    public Optimize processEntry(Map<String , String> entry){

         int orderId = Integer.parseInt(entry.get("Order ID"));
         String name = entry.get("Name");
         String shippingAddress = entry.get("Shipping Address");
         String billingAddress = entry.get("Billing Address");
         String productName = entry.get("Product Name");
         int quantity = Integer.parseInt(entry.get("Quantity"));
         double unitPrice = Double.parseDouble(entry.get("Unit Price"));
         double subtotal = Double.parseDouble(entry.get("Subtotal"));
         int taxRate = Integer.parseInt(entry.get("Tax Rate"));
         double taxAmount = Double.parseDouble(entry.get("Tax Amount"));
         double totalPrice = Double.parseDouble(entry.get("Total Price"));
         double totalAmount = Double.parseDouble(entry.get("Total Amount"));
         return new Optimize(orderId, name, shippingAddress, billingAddress, productName, quantity, unitPrice, subtotal, taxRate, taxAmount, totalPrice, totalAmount);
    }



    @DataTableType
    public ShoeOrder shoeOrder(Map<String , String> entry){
        return  new ShoeOrder(
                Integer.parseInt(entry.get("Order ID")),
                entry.get("Customer Name"),
                entry.get("Shipping Address"),
                entry.get("Billing Address"),
                entry.get("Shoe Model"),
                Integer.parseInt(entry.get("Quantity")),
                        Double.parseDouble(entry.get("Unit Price")),
                        Double.parseDouble(entry.get("Subtotal")),
                Integer.parseInt(entry.get("Tax Rate")),
                Double.parseDouble(entry.get("Tax Amount")),
                Double.parseDouble(entry.get("Total Amount")));

    }
}
