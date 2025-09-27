package steps;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SmartphonesList {

    private List<Map<String, String>> smartphones = new ArrayList<>();

    @Given("a list of smartphones with their characteristics:")
    public void a_list_of_smartphones_with_their_characteristics(DataTable dataTable) {
        // Convert the DataTable to List<Map<String, String>>
        smartphones = dataTable.asMaps(String.class, String.class);

        // Print all smartphones for verification
        for (Map<String, String> smartphone : smartphones) {
            System.out.println(smartphone);
        }
    }

    @When("the user compares the smartphones based on the following characteristics:")
    public void the_user_compares_smartphones_based_on_characteristics(DataTable dataTable) {
        // Convert characteristics list from DataTable
        List<Map<String, String>> characteristicsTable = dataTable.asMaps(String.class, String.class);
        List<String> comparisonCharacteristics = new ArrayList<>();
        for (Map<String, String> row : characteristicsTable) {
            for (String value : row.values()) {
                comparisonCharacteristics.add(value);
            }
        }

        System.out.println("Comparison characteristics: " + comparisonCharacteristics);

        // Print the values of each characteristic for each smartphone
        for (Map<String, String> smartphone : smartphones) {
            for (String characteristic : comparisonCharacteristics) {
                System.out.println(characteristic + ": " + smartphone.get(characteristic));
            }
        }
    }

    @Then("the user should be able to make comparisons between the smartphones and determine which smartphone has:")
    public void the_user_should_be_able_to_make_comparisons_between_the_smartphones_and_determine_which_smartphone_has(DataTable dataTable) {
        List<Map<String, String>> comparisonCriteriaTable = dataTable.asMaps(String.class, String.class);

        for (Map<String, String> row : comparisonCriteriaTable) {
            for (String comparison : row.values()) {
                switch (comparison) {
                    case "The latest operating system":
                        // For simplicity, consider "iOS" as latest OS here
                        Map<String, String> latestOSPhone = null;
                        for (Map<String, String> phone : smartphones) {
                            if ("iOS".equalsIgnoreCase(phone.get("Operating System"))) {
                                latestOSPhone = phone;
                                break;
                            }
                        }
                        System.out.println("Smartphone with the latest operating system:");
                        printSmartphoneDetails(latestOSPhone);
                        break;

                    case "The largest display size":
                        double maxDisplay = 0.0;
                        Map<String, String> maxDisplayPhone = null;
                        for (Map<String, String> phone : smartphones) {
                            double display = parseDouble(phone.get("Display Size (inches)"));
                            if (display > maxDisplay) {
                                maxDisplay = display;
                                maxDisplayPhone = phone;
                            }
                        }
                        System.out.println("Smartphone with the largest display size:");
                        printSmartphoneDetails(maxDisplayPhone);
                        break;

                    case "The most RAM":
                        int maxRam = 0;
                        Map<String, String> maxRamPhone = null;
                        for (Map<String, String> phone : smartphones) {
                            int ram = parseInt(phone.get("RAM (GB)"));
                            if (ram > maxRam) {
                                maxRam = ram;
                                maxRamPhone = phone;
                            }
                        }
                        System.out.println("Smartphone with the most RAM:");
                        printSmartphoneDetails(maxRamPhone);
                        break;

                    case "The highest storage capacity":
                        int maxStorage = 0;
                        Map<String, String> maxStoragePhone = null;
                        for (Map<String, String> phone : smartphones) {
                            int storage = parseInt(phone.get("Storage (GB)"));
                            if (storage > maxStorage) {
                                maxStorage = storage;
                                maxStoragePhone = phone;
                            }
                        }
                        System.out.println("Smartphone with the highest storage capacity:");
                        printSmartphoneDetails(maxStoragePhone);
                        break;

                    case "The lowest price":
                        int minPrice = Integer.MAX_VALUE;
                        Map<String, String> minPricePhone = null;
                        for (Map<String, String> phone : smartphones) {
                            int price = parseInt(phone.get("Price ($)"));
                            if (price < minPrice) {
                                minPrice = price;
                                minPricePhone = phone;
                            }
                        }
                        System.out.println("Smartphone with the lowest price:");
                        printSmartphoneDetails(minPricePhone);
                        break;

                    default:
                        System.out.println("Unknown comparison criterion: " + comparison);
                }
            }
        }
    }

    private void printSmartphoneDetails(Map<String, String> phone) {
        if (phone == null) {
            System.out.println("No smartphone matched the criterion.");
            return;
        }
        for (Map.Entry<String, String> entry : phone.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
        System.out.println(); // Add a blank line for better readability
    }

    private double parseDouble(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private int parseInt(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
