package firstlect.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import firstlect.TestComponents.BaseTest;
import firstlect.pageObjects.CartPage;
import firstlect.pageObjects.CheckOutPage;
import firstlect.pageObjects.ConfirmationPage;
import firstlect.pageObjects.LandingPage;
import firstlect.pageObjects.ProductCatalouge;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions extends BaseTest{
    public LandingPage landingpage;
    public ProductCatalouge productCatalouge;
    public ConfirmationPage confirmationPage;
    
	@Given("I landed on ECommerce Website")
	
	public void I_landed_on_ECommerce_Website() throws IOException {
		landingpage=launchAppliation();
	}
	
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_with_usernam_password(String username,String password) {
	landingpage.loginApplication(username, password);
	}
	
	@When ("^I add product (.+) to Cart$")
	public void I_add_product_to_Cart(String productName) {
		productCatalouge = new ProductCatalouge(driver);
		List<WebElement> products = productCatalouge.getProductList();
		productCatalouge.addDesiredProduct(productName);
	}
	
	@And ("^Checkout product (.+) and submit the order$")
	public void Checkout_and_submit_the_order(String productName) throws InterruptedException {
		productCatalouge.goToCart();
		CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.getProductDisplay(productName);
		Assert.assertTrue(match);
		cartPage.checkout();
		CheckOutPage checkoutPage = new CheckOutPage(driver);
		checkoutPage.selectCountry("india");
		 confirmationPage = checkoutPage.submitOrder();
	}
	
     @Then("{string} message is displayed on ConfirmationPage")
    public void message_displayed_confrimation(String string) {
    	String confirmMsg = confirmationPage.getConfrimationMessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));

    	
    }
	
     @Then ("{string} message is displayed")
     public void errormessage_is_displayed(String string) {
 		Assert.assertEquals(string, landingpage.getErrorMessage());

     }
	
	
}
