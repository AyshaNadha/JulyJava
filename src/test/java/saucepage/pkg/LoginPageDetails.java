package saucepage.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageDetails {
	WebDriver driver;
	@FindBy(id = "user-name")
	WebElement username;
	
	@FindBy(id = "password")
	WebElement password;
	
	@FindBy(name ="login-button")
	WebElement login;
	
	
	public LoginPageDetails(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	public void inputValues(String UN, String PSWRD) throws InterruptedException {
		username.clear();
		username.sendKeys(UN);
		Thread.sleep(1000);
		password.clear();
		password.sendKeys(PSWRD);
	}
	
	public void loginBtn() {
		login.click();
	}

}
