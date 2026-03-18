package PAGES;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class StockItems_Page {
	WebDriver driver;
	@FindBy(xpath = "//select[@id='x_Category']") WebElement category;
	@FindBy(xpath = "//select[@id='x_Supplier_Number']") WebElement supplierNum;
	@FindBy(xpath = "//input[@id='x_Stock_Name']") WebElement stockName;
	@FindBy(xpath = "//select[@id='x_Unit_Of_Measurement']") WebElement unitMeasure;
	@FindBy(xpath = "//input[@id='x_Purchasing_Price']") WebElement PPrice;
	@FindBy(xpath = "//input[@id='x_Selling_Price']") WebElement SPrice;
	@FindBy(xpath = "//input[@id='x_Notes']") WebElement notes;
	@FindBy(xpath = "//button[@id='btnAction']") WebElement Addbtn;
	
	public StockItems_Page(WebDriver  driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void stockitems(String stockname,String pprice,String sprice,String note) {
		new Select(category).selectByIndex(1);
		new Select(supplierNum).selectByIndex(1);
		stockName.sendKeys(stockname);
		new Select(unitMeasure).selectByIndex(1);
		PPrice.sendKeys(pprice);
		SPrice.sendKeys(sprice);
		notes.sendKeys(note);
		Addbtn.click();
	}

}
