package firstlectAbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import firstlect.pageObjects.OrdersPage;

public class AbstractComponents {
//parent which will have all the reusable code
	WebDriver driver;
	public AbstractComponents(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	By cartButton=By.cssSelector("[routerlink*='cart']");
	
	@FindBy(css="[routerlink*='cart']")
	WebElement cartButtonhere;
	@FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
	WebElement orderButtonhere;
	
	public void waitFordElementToAppear(By findBy) {
		
		 WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(3));
         wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
        //By.cssSelector(".toast-bottom-right")) is a by location and has returntype by, but driver.....is webElement
	}
	
	public void goToCart() throws InterruptedException {
		Thread.sleep(3000);
		waitFordElementToAppear(cartButton);
		cartButtonhere.click();
	}
	
	//
	public OrdersPage goToOrderHistory() throws InterruptedException {
		Thread.sleep(3000);
		orderButtonhere.click();
		OrdersPage orderPage=new OrdersPage(driver);
		return orderPage;
	}
	
	
	
	
}
