package firstlect;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;

import firstlect.TestComponents.BaseTest;
import firstlect.data.UserDetails;
import firstlect.pageObjects.CartPage;
import firstlect.pageObjects.CheckOutPage;
import firstlect.pageObjects.ConfirmationPage;
import firstlect.pageObjects.LandingPage;
import firstlect.pageObjects.OrdersPage;
import firstlect.pageObjects.ProductCatalouge;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Firstlect2 extends BaseTest {
	// String productName="ZARA COAT 3";
	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void Firstlect1(UserDetails input) throws IOException, InterruptedException {

		// WebDriverManager.chromedriver().setup();
		// WebDriver driver=new ChromeDriver();
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.get("https://rahulshettyacademy.com/client/#/auth/login");

//1st
		// LandingPage landingpage=new LandingPage(driver);
		// driver is sent as an argument to the landpage class by creating an object
		// landingpage.goTo();
		landingpage.loginApplication(input.email, input.password);

//2nd
		ProductCatalouge productCatalouge = new ProductCatalouge(driver);
		List<WebElement> products = productCatalouge.getProductList();

//3rd
		productCatalouge.addDesiredProduct(input.product);
//4th
		productCatalouge.goToCart();
//5th
		CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.getProductDisplay(input.product);
		Assert.assertTrue(match);
		cartPage.checkout();
//6th		
		CheckOutPage checkoutPage = new CheckOutPage(driver);
		checkoutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkoutPage.submitOrder();
		String confirmMsg = confirmationPage.getConfrimationMessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dependsOnMethods = { "Firstlect1" }, dataProvider = "getData")
	public void OrderHistoryTest(UserDetails input) throws InterruptedException {
		landingpage.loginApplication(input.email, input.password);
		ProductCatalouge productCatalouge = new ProductCatalouge((driver));
		OrdersPage ordersPage = productCatalouge.goToOrderHistory();
		Assert.assertTrue(ordersPage.checkProductInOrders(input.product));

	}

	public String getScreenshot(String testCaseNAmewheretestfailed) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseNAmewheretestfailed + ".png");
		FileUtils.copyFile(source, file); // we have to stor that ss from source to destination and the desctination is
											// not taken in string format here so we have to crate a file object above
											// step
		return System.getProperty("user.dir") + "//reports//" + testCaseNAmewheretestfailed + ".png";
		// this method takes ss and return the location where ss is stored in our local
		// system
	}
	// @DataProvider
	// public Object[][]getData(){
	// return new Object[][] {{"tee@yopmail.com","Test@123","IPHONE 13
	// PRO"},{"tee1@yopmail.com","Test@123","iphone 13 pro"}};
	// }

	@DataProvider
	public Object[][] getData() throws IOException {
		/*
		 * HashMap<String,String>map=new HashMap<String,String>(); map.put("email",
		 * "tee@yopmail.com"); map.put("password", "Test@123"); map.put("product",
		 * "IPHONE 13 PRO");
		 * 
		 * HashMap<String,String>map1=new HashMap<String,String>();
		 * map1.put("email","tee1@yopmail.com"); map1.put("password", "Test@123");
		 * map1.put("product", "ZARA COAT 3");
		 * 
		 * return new Object[][] {{map},{map1}};
		 */
		// Correct the file path concatenation
		String filePath = System.getProperty("user.dir") + "\\src\\test\\java\\firstlect\\data\\PurchaseOrder.json";

		// Load JSON data into a List<HashMap<String, String>> using the proper encoding
		List<UserDetails> data = getJsonDataToUserDetails(filePath, StandardCharsets.UTF_8);
		Object[][] returnData = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			returnData[i][0] = data.get(i);
		}
		// Return a 2D Object array for test cases, assuming two HashMap entries are
		// required
		return returnData;

	}

	public List<UserDetails> getJsonDataToUserDetails(String filePath, Charset charset) throws IOException {
		// Read the entire JSON file into a String
		String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)), charset);

		// Convert JSON string to List<UserDetails>
		ObjectMapper mapper = new ObjectMapper();
		return mapper.readValue(jsonContent, new TypeReference<List<UserDetails>>() {
		});
	}
}
