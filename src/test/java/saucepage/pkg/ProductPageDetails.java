package saucepage.pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPageDetails {
	WebDriver driver;
	
	@FindBy(name ="add-to-cart-sauce-labs-backpack")
	WebElement addtocart1;
	
	@FindBy(name ="add-to-cart-sauce-labs-bike-light")
	WebElement addtocart2;
	
	@FindBy(xpath="/html/body/div/div/div/header/div[1]/div[3]/a")
	WebElement carticon;
	
	@FindBy(name="remove-sauce-labs-backpack")
	WebElement remove;
	
	@FindBy(name = "checkout")
	WebElement checkout;
	
	
	
	public ProductPageDetails(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void itemclick() {
		
		addtocart1.click();	
	}
	public void itemclick2() {
		addtocart2.click();
	}
	public void clickCart() {
		carticon.click();
	}
	public void removeItem() {
		remove.click();
	}
	public void clickCheckout() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		checkout.click();
	}
	
}
