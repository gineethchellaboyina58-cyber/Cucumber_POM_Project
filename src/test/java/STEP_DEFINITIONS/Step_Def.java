package STEP_DEFINITIONS;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import PAGES.Customer_Page;
import PAGES.Login_Page;
import PAGES.StockItems_Page;
import PAGES.Supplier_Page;
import io.cucumber.java.en.Given;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_Def {
	WebDriver driver=Hooks.driver;
	Login_Page LP = new Login_Page(driver);
	StockItems_Page sp = new StockItems_Page(driver);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); 
	Supplier_Page sup = new Supplier_Page(driver);
	Customer_Page cup = new Customer_Page(driver);
	

@Given("AS i user in Login Page")
public void as_i_user_in_login_page() throws Throwable {
    driver.get("http://webapp.qedgetech.com/");
    Thread.sleep(1000);
}
	@When("I enter Username {string} and Password {string}")
	public void i_enter_username_and_password(String user, String pwd) {
	    LP.Login(user, pwd);
	}
	@Then("Dashboard page should be Displayed")
	public void dashboard_page_should_be_displayed() {
	   String Actual=driver.findElement(By.xpath("(//a[text()='Dashboard'])[2]")).getText().toLowerCase();
	   String Expected = "Dashboard";
	   if(Actual.equalsIgnoreCase(Expected)) {
		   System.out.println("Dashboard page is dispalyed");
	   }
	}
	
	@When("user navigate to stock item page")
	public void user_navigate_to_stock_item_page() throws Throwable {
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable( driver.findElement(By.xpath("//a[text()='Stock Items ']"))));
	    driver.findElement(By.xpath("//a[text()='Stock Items ']")).click();
	    
	    //wait.until(ExpectedConditions.elementToBeSelected(driver.findElement(By.xpath("(//span[@data-caption='Add'])[1]"))));
	    Thread.sleep(2000);
	    driver.findElement(By.xpath("(//span[@data-caption='Add'])[1]")).click();
	    
	   
	}
	@When("enter all the stock items with {string},{string},{string},{string}")
	public void enter_all_the_stock_items_with(String stockname, String pprice, String sprice, String note) throws Throwable {
		Thread.sleep(2000);
		sp.stockitems(stockname, pprice, sprice, note);
	   
	}
	@Then("verify all the items added successfully")
	public void verify_all_the_items_added_successfully() throws Throwable {
		//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[@id='btnAction']"))));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[@id='btnAction']")).click();

		//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[text()='OK!']"))));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='OK!']")).click();

		String actual=driver.findElement(By.xpath("//div[text()='Add succeeded']")).getText();
		String expected = "Add succeeded";
		if(actual.toLowerCase().equalsIgnoreCase(expected)) {
			System.out.println("Stock Items should be Added successfully");
		}

	}
	
	@When("user navigate to the supplier page")
	public void user_navigate_to_the_supplier_page() throws Throwable {
	    driver.findElement(By.xpath("//li[@id='mi_a_suppliers']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("(//a[@data-caption='Add'])[1]")).click();
	}
	@When("fill all the supplier details with {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void fill_all_the_supplier_details_with(String sname, String address, String city, String country, String contactperson,
			String phnum, String email, String mobnum, String note) throws Throwable{
		
	    sup.Add_Supplier(sname, address, city, country, contactperson, phnum, email, mobnum, note);
	    
	}
	@Then("verify all the supplier details added successfully")
	public void verify_all_the_supplier_details_added_successfully() throws Throwable {
		

		//wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//button[text()='OK!']"))));
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='OK!']")).click();

		String actual=driver.findElement(By.xpath("//div[text()='Add succeeded']")).getText();
		String expected = "Add succeeded";
		if(actual.toLowerCase().equalsIgnoreCase(expected)) {
			System.out.println("Stock Items should be Added successfully");
		}
	    
	}
	
	@When("user navigate to the customer page")
	public void user_navigate_to_the_customer_page() throws Throwable {
		driver.findElement(By.xpath("//li[@id='mi_a_customers']")).click();
	    Thread.sleep(1000);
	    driver.findElement(By.xpath("(//a[@data-caption='Add'])[1]")).click();
	    
	}
	@When("fill all the customer details with {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}, {string}")
	public void fill_all_the_customer_details_with(String cname, String address, String city, String country, String cperson,
			String phnum, String email, String mblnum, String note)
	{
		
	    cup.Add_Customer(cname, address, city, country, cperson, phnum, email, mblnum, note);
	}
	@Then("verify all the customer details added successfully")
	public void verify_all_the_customer_details_added_successfully() throws Throwable {
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='OK!']")).click();

		String actual=driver.findElement(By.xpath("//div[text()='Add succeeded']")).getText();
		String expected = "Add succeeded";
		if(actual.toLowerCase().equalsIgnoreCase(expected)) {
			System.out.println("Stock Items should be Added successfully");
		}
	    
	}
	@When("close browser")
	public void close_browser() {
	   driver.quit();
	}
	

}
