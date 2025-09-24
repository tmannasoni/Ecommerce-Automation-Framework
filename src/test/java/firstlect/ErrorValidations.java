package firstlect;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import firstlect.TestComponents.Retry; 
import firstlect.TestComponents.BaseTest;
import firstlect.pageObjects.CartPage;
import firstlect.pageObjects.ProductCatalouge;

public class ErrorValidations extends BaseTest {

	@Test (groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	// Uses Retry.class to handle test retries on failure
	// Retry implements IRetryAnalyzer and defines retry logic
	// TestNG calls retry() after a failure; returns true to retry, false to stop

	public void LoginError() throws IOException, InterruptedException{
		String productName="ZARA COAT 3";
		landingpage.loginApplication("tee@yopmail.com", "Test@1234");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());

	}
	@Test
	public void ProductError() throws IOException, InterruptedException{
		String productName="ZARA COAT 3";
		landingpage.loginApplication("tee@yopmail.com", "Test@123");
		
//2nd
		ProductCatalouge productCatalouge=new ProductCatalouge(driver);
		List<WebElement>products= productCatalouge.getProductList();
	
//3rd
		productCatalouge.addDesiredProduct(productName);
//4th
		productCatalouge.goToCart();
//5th
		CartPage cartPage=new CartPage(driver);
		Boolean match=cartPage.getProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
	
	}


}
