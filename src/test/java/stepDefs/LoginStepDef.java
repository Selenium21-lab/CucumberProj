package stepDefs;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {
	WebDriver driver;
	
	@Given("User is on login page")
	public void user_is_on_login_page() {
		 Map<String, Object> prefs = new HashMap<String, Object>();
		 //Disable the "save password" pop-up
		 prefs.put("credentials_enabled_service", false);
		 prefs.put("profile.password_managed_enabled", false);
		 //Disable the change your password pop-up related to data breach
		 prefs.put("profile.password_manager_leak_detection", false);
		 //Create ChromeOptions object
		 ChromeOptions options = new ChromeOptions();
		 options.setExperimentalOption("prefs", prefs);
		 driver = new ChromeDriver(options);
	  	 driver.manage().window().maximize();
	  	 driver.get("https://www.saucedemo.com/");
	    	}
//	@When("User enters Credentials")
//	public void user_enters_credentials() {
//
//		 WebElement uName = driver.findElement(By.id("user-name"));
//		 uName.sendKeys("standard_user");
//			// inpUser.sendKeys("standard_user");
//		 WebElement pwd= driver.findElement(By.name("password"));
//		 pwd.sendKeys("secret_sauce");
//		driver.findElement(By.id("login-button")).click();
//			    
//	}
	
	@When("User enters {string} and {string}")
	public void user_enters_and(String strUser, String strPwd) {
		 WebElement uName = driver.findElement(By.id("user-name"));
		 uName.sendKeys(strUser);
			// inpUser.sendKeys("standard_user");
		 WebElement pwd= driver.findElement(By.name("password"));
		 pwd.sendKeys(strPwd);
		driver.findElement(By.id("login-button")).click();
	}
	
	
	@Then("Should display list page")
	public void should_display_list_page() {
		WebElement header = driver.findElement(By.cssSelector("span.title"));
		Assert.assertTrue(header.isDisplayed());
	}

	
//	@When("User enters invalid Credentials")
//	public void user_enters_invalid_credentials() {
//
//		 WebElement uName = driver.findElement(By.id("user-name"));
//		 uName.sendKeys("standard_user1");
//			// inpUser.sendKeys("standard_user");
//		 WebElement pwd= driver.findElement(By.name("password"));
//		 pwd.sendKeys("secret_sauce1");
//		driver.findElement(By.id("login-button")).click();
//			    
//	}
	@Then("Should display error message")
	public void should_display_error_message() {
		WebElement errMsg = driver.findElement(By.cssSelector("div.error-message-container.error"));
		Assert.assertTrue(errMsg.isDisplayed());
	}
	
	
//	@When("User add Item")
//	public void user_add_item() {
//	    
//		WebElement item1 = driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
//		item1.click();
//	}
	
	//Using Datatable as Lists
//	@Given("User enters Credentials")
//	public void user_enters_credentials(DataTable dataTable) {
//		List<List<String>> users= dataTable.asLists();
//		String strUser = users.get(0).get(0);
//		String strPwd = users.get(0).get(1);
//		WebElement uName = driver.findElement(By.id("user-name"));
//		 uName.sendKeys(strUser);
//		 WebElement pwd= driver.findElement(By.name("password"));
//		 pwd.sendKeys(strPwd);
//		driver.findElement(By.id("login-button")).click();
//	  	}
	//Using Datatable as Map
		@Given("User enters Credentials")
		public void user_enters_credentials(DataTable dataTable) {
			List<Map<String,String>> users= dataTable.asMaps();
			String strUser = users.get(0).get("username");
			String strPwd = users.get(0).get("password");
			WebElement uName = driver.findElement(By.id("user-name"));
			 uName.sendKeys(strUser);
			 WebElement pwd= driver.findElement(By.name("password"));
			 pwd.sendKeys(strPwd);
			driver.findElement(By.id("login-button")).click();
		  	}
		
	@When("User add Item")
	public void user_add_item(DataTable dataTable) {
//		List<List<String>> users= dataTable.asLists();
//		String itemName = users.get(0).get(0);
		List<Map<String,String>> users= dataTable.asMaps();
		String itemName = users.get(0).get("itemname");
		String itemPath = "//div[contains(text(),'"+itemName+"')]";
		WebElement itemEle = driver.findElement(By.xpath(itemPath));
		itemEle.click();
		WebElement item1 = driver.findElement(By.id("add-to-cart"));
		item1.click();
	}
	
	  @Then("Item should be added to cart page") public void
	  item_should_be_added_to_cart_page() {
	  driver.findElement(By.cssSelector("a.shopping_cart_link")).click();;
	  WebElement checkCart = driver.findElement(By.cssSelector("div.cart_item"));
	  Assert.assertTrue(checkCart.isDisplayed()); }
	  //Assert.assertFalse(checkCart.isDisplayed()); }
	  
	  @After
	  public void attachScreen(Scenario scenario) {
		  if(scenario.isFailed()) {
			  TakesScreenshot screen = (TakesScreenshot) driver;
			  byte[] img = screen.getScreenshotAs(OutputType.BYTES);
			  scenario.attach(img, "image/png", "FailedScenarioImage");
		  }
	  }
	 
}
