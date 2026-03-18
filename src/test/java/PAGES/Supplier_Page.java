package PAGES;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Supplier_Page {
	WebDriver driver;
   
    @FindBy(xpath= "//input[@name='x_Supplier_Name']") WebElement suppliername;
    @FindBy(xpath= "//textarea[@name='x_Address']") WebElement supplierAddress;
    @FindBy(xpath= "//input[@name='x_City']") WebElement supplierCity;
    @FindBy(xpath= "//input[@name='x_Country']") WebElement supplierCountry;
    @FindBy(xpath= "//input[@name='x_Contact_Person']") WebElement supplierContactPerson;
    @FindBy(xpath= "//input[@name='x_Phone_Number']") WebElement supplierPhoneNumber;
    @FindBy(xpath= "//input[@id='x__Email']") WebElement supplierEmail;
    @FindBy(xpath= "//input[@name='x_Mobile_Number']") WebElement supplierMobileNumber;
    @FindBy(xpath= "//textarea[@name='x_Notes']") WebElement supplierNotes;
    @FindBy(xpath= "//button[@name='btnAction']") WebElement supplierAddbtn;
    
//    @FindBy(xpath = "//button[text()='OK!']") WebElement clickConfirmBtn;
//    @FindBy(xpath = "//button[contains(@class,'ajs-button') and normalize-space()='OK']") WebElement clickAlertOk;
//    @FindBy(xpath = "//button[@data-caption='Search Panel']") WebElement clickSearchPanel;
   
    public Supplier_Page(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void Add_Supplier(String supplierName,String Address,String City,String Country,
    		String cperson,String Pnumber,String email,String mNumber,String Notes)
    {
       
        
        this.suppliername.sendKeys(supplierName);
        this.supplierAddress.sendKeys(Address);
        this.supplierCity.sendKeys(City);
        this.supplierCountry.sendKeys(Country);
        this.supplierContactPerson.sendKeys(cperson);
        this.supplierPhoneNumber.sendKeys(Pnumber);
        this.supplierEmail.sendKeys(email);
        this.supplierMobileNumber.sendKeys(mNumber);
        this.supplierNotes.sendKeys(Notes);
        this.supplierAddbtn.sendKeys(Keys.ENTER);
        
    }

}
