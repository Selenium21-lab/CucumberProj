package stepDefs;

import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class CRMStepDef {
	
	//BeforeAllScenarios --> BeforeEachScneario --> BeforeEachStep (similarly for after)
	
	@BeforeAll
	public static void setup()	{
		System.out.println("Before any scenarios.........."); 	}
	
	//Ordering the hooks
	@Before(value="@SmokeTest",order=1) public void readSmokeTestFile() {
	  System.out.println("Initialize Smoke Property File.........."); }
	  
	  @Before (value="@SmokeTest",order=2) public void initBrowChrome() {
	  System.out.println("Initialize Smoke Test in Chrome.........."); }
	  
	  @Before (value="@SmokeTest",order=3) public void initSmokeDB() {
	  System.out.println("Initialize Smoke DB.........."); }
	  
	  @Before(value="@RegressionTest",order=1) public void readRegTestFile() {
		  System.out.println("Initialize Regression Property File.........."); }
		  
		@Before (value="@RegressionTest",order=2) public void initBrowEdge() {
		System.out.println("Initialize Regression Test in Chrome.........."); }
			  
		@Before (value="@RegressionTest",order=3) public void initRegDB() {
		System.out.println("Initialize Regression DB.........."); }
	 
	
	//Tagged hooks
	/*
	 * @Before("@SmokeTest") public void initBrowserChrome() {
	 * System.out.println("Initialize Chrome.........."); }
	 * 
	 * @Before("@SmokeTest and @RegressionTest") public void initBrowserEdge() {
	 * System.out.println("Initialize Edge.........."); }
	 * 
	 * @Before("@RegressionTest") public void initBrowserFirefox() {
	 * System.out.println("Initialize Firefox.........."); }
	 */
	 
	
	@Given("User is logged in")
	public void user_is_logged_in() {
	    System.out.println("User logged in successfully");	}
	
	@When("User create a new Tasks")
	public void user_create_a_new_tasks() {
	    System.out.println("User creates a new task");	}
	@When("User view Tasks details")
	public void user_view_tasks_details() {
	    System.out.println("User view task details");	}
	@When("User delete a Tasks")
	public void user_delete_a_tasks() {
		System.out.println("User delete a tasks");	}
	
	@When("User create a new Contact")
	public void user_create_a_new_contact() {
	    System.out.println("User create a new contact");	}
	@When("User view Contact details")
	public void user_view_contact_details() {
	    System.out.println("User view contact details");	}
	@When("User delete a Contact")
	public void user_delete_a_contact() {
	    System.out.println("User delete a contact");	}
	
	
}
