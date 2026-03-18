package PAGES;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Customer_Page {
	 WebDriver driver;
//	    @FindBy(xpath = "//li[@id='mi_a_customers']") WebElement clickCustomers;
//	    @FindBy(xpath = "(//a[@data-original-title='Add'])[1]") WebElement clickAddBtn;
//	    @FindBy(xpath= "//input[@name='x_Customer_Number']") WebElement customerNumber;
	 
        @FindBy(xpath= "//input[@name='x_Customer_Name']") WebElement customername;
	    @FindBy(xpath= "//textarea[@name='x_Address']") WebElement customerAddress;
	    @FindBy(xpath= "//input[@name='x_City']") WebElement customerCity;
	    @FindBy(xpath= "//input[@name='x_Country']") WebElement customerCountry;
	    @FindBy(xpath= "//input[@name='x_Contact_Person']") WebElement customerContactPerson;
	    @FindBy(xpath= "//input[@name='x_Phone_Number']") WebElement customerPhoneNumber;
	    @FindBy(xpath= "//input[@name='x__Email']") WebElement customerEmail;
	    @FindBy(xpath= "//input[@name='x_Mobile_Number']") WebElement customerMobileNumber;
	    @FindBy(xpath= "//input[@name='x_Notes']") WebElement customerNotes;
	    @FindBy(xpath= "//button[@name='btnAction']") WebElement customerAddbtn;
	    
	   
	    public Customer_Page(WebDriver driver) {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	    }
	    //write boolean method for supplier
	    public void Add_Customer(String customerName,String Address,String City,
	    String Country,String cperson,String Pnumber,String email,String mNumber,String Notes){
	       
	        this.customername.sendKeys(customerName);
	        this.customerAddress.sendKeys(Address);
	        this.customerCity.sendKeys(City);
	        this.customerCountry.sendKeys(Country);
	        this.customerContactPerson.sendKeys(cperson);
	        this.customerPhoneNumber.sendKeys(Pnumber);
	        this.customerEmail.sendKeys(email);
	        this.customerMobileNumber.sendKeys(mNumber);
	        this.customerNotes.sendKeys(Notes);
	        this.customerAddbtn.sendKeys(Keys.ENTER);
	       
	    }

}
