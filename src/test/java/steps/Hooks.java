package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

public class Hooks {
    @Before(order = 3)
    public void setUp(){
        System.out.println("Setting up in Cucumber before hooks");
    }

    @Before(order = 1, value = "@ui")
    public void setUp2(){
        System.out.println("Setting up in Cucumber before hooks");
    }

    @Before(order = 2)
    public void setUpWebDriver(){
        //Code to set up a web driver
        System.out.println("Code to set up a web driver");
    }

    @After
    public void cleanUp(){
        System.out.println("Clean Up in Cucumber");
    }

    @BeforeAll
    public static void globalSetUp(){
        System.out.println("It should only run once before the entire suite");
    }
}
