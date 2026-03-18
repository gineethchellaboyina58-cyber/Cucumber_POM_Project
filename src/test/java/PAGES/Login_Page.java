package PAGES;

import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import net.bytebuddy.asm.Advice.This;

public class Login_Page {
	WebDriver driver;
	
	@FindBy(xpath="//input[@id='username']") WebElement username;
	@FindBy(xpath="//input[@id='password']") WebElement password;
	@FindBy(xpath = "//button[@id='btnsubmit']") WebElement loginBtn;
	@FindBy(xpath = "//button[@id='btnreset']") WebElement resetBtn;
	
	public Login_Page(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	public void Login(String user ,String pwd) {
		username.clear();
		username.sendKeys(user);
		password.clear();
		password.sendKeys(pwd);
		loginBtn.click();
		 
	
		
	}

}
