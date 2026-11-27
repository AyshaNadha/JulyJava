package saucetest;

import org.testng.annotations.Test;

import sauceenv.EnvDetails;
import saucepage.pkg.CheckOutDetails;
import saucepage.pkg.LoginPageDetails;
import saucepage.pkg.ProductPageDetails;

public class TestDetails extends EnvDetails {
	@Test
	public void loginValues() throws InterruptedException {
		LoginPageDetails ob = new LoginPageDetails(driver);
		ob.inputValues("standard_user", "secret_sauce");
		Thread.sleep(2000);
		ob.loginBtn();
		
		ProductPageDetails ob1 = new ProductPageDetails(driver);
		ob1.itemclick();
		ob1.itemclick2();
		
		ob1.clickCart();
		ob1.removeItem();
		Thread.sleep(1000);
		//Alert al = driver.switchTo().alert();
		ob1.clickCheckout();
		
		CheckOutDetails ob2 = new CheckOutDetails(driver);
		ob2.inputCheckout("aysha", "nadha", "123");
		
		ob2.clickContinue();
		ob2.clickFinish();
		

	}

}
