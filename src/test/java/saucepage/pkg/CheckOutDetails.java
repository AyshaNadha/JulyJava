package saucepage.pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckOutDetails {
	WebDriver driver;
	@FindBy(id = "first-name")
	WebElement firstname;
	@FindBy(id = "last-name")
	WebElement lastname;
	@FindBy(id = "postal-code")
	WebElement zip;
	@FindBy(name ="continue")
	WebElement conti;
	@FindBy(name ="finish")
	WebElement finish;
	
	public CheckOutDetails(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void inputCheckout(String FN,String LN,String ZI ) {
		System.out.println("testing Github");
		firstname.sendKeys(FN);
		lastname.sendKeys(LN);
		zip.sendKeys(ZI);
		
	}
	public void clickContinue() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		conti.click();
		
	}
	public void clickFinish() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		finish.click();
	}
}
