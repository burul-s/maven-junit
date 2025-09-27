package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import models.EmployeeList;

import java.util.List;

public class EmployeeListStepDefs {
    private List<EmployeeList> employees;

    @Given("a list of employee details with the following information:")
    public void a_list_of_employee_details_with_the_following_information(List<EmployeeList> list) {
        employees = list;
        for (EmployeeList lists : list) {
            System.out.println("Employee ID: " + lists.getEmployeeID());
            System.out.println("First name: " + lists.getFirstName());
            System.out.println("Last Name: " + lists.getLastName());
            System.out.println("Department: " + lists.getDepartment());
            System.out.println("Position: " + lists.getPosition());
            System.out.println("Salary: " + lists.getSalary());
            System.out.println("----------Break Line----------");
        }
        for (EmployeeList emp : employees) {
            if (emp.getLastName().toLowerCase().contains("s")) {
                System.out.println("Employess with S");
                System.out.println("Employee ID: " + emp.getEmployeeID());
                System.out.println("Name: " + emp.getFirstName() + " " + emp.getLastName());
                System.out.println("Department: " + emp.getDepartment());
                System.out.println("Position: " + emp.getPosition());
                System.out.println("Salary: $" + emp.getSalary());
                System.out.println("-----------------------------");
            }
        }

    }

    @When("the user adds a new employee with the following details:")
    public void the_user_adds_a_new_employee_with_the_following_details(List<EmployeeList> newEmplList) {
        employees.addAll(newEmplList);

    }

    @When("the user updates the salary of an existing employee with Employee ID {int} to ${double}.")
    public void the_user_updates_the_salary_of_an_existing_employee_with_employee_id_to_$(Integer int1, Double double1) {

    }

    @When("the user removes the employee with Employee ID {int} from the records.")
    public void the_user_removes_the_employee_with_employee_id_from_the_records(Integer int1) {

    }

    @Then("the user should be able to view and confirm the updated employee details:")
    public void the_user_should_be_able_to_view_and_confirm_the_updated_employee_details(io.cucumber.datatable.DataTable dataTable) {

        double maxSalary = employees.get(0).getSalary();
        double minSalary = employees.get(0).getSalary();

        String maxSalaryName = employees.get(0).getFirstName() + " " + employees.get(0).getLastName();
        String minSalaryName = employees.get(0).getFirstName() + " " + employees.get(0).getLastName();

        for (int i = 1; i < employees.size(); i++) {
            EmployeeList emp = employees.get(i);
            double salary = emp.getSalary();

            if (salary > maxSalary) {
                maxSalary = salary;
                maxSalaryName = emp.getFirstName() + " " + emp.getLastName();
            }

            if (salary < minSalary) {
                minSalary = salary;
                minSalaryName = emp.getFirstName() + " " + emp.getLastName();
            }
        }

        System.out.println("🔺 Max Salary: $" + maxSalary + " (Employee: " + maxSalaryName + ")");
        System.out.println("🔻 Min Salary: $" + minSalary + " (Employee: " + minSalaryName + ")");
    }


}
