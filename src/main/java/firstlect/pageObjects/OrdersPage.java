package firstlect.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import firstlectAbstractComponents.AbstractComponents;

public class OrdersPage extends AbstractComponents {

    WebDriver driver;
    
    @FindBy(xpath="//tr//td[2]")
    List<WebElement> orderItems;

    
    public OrdersPage(WebDriver driver)
    {
    	super(driver); 
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
    
 


	public boolean checkProductInOrders(String productName) {
		Boolean match= orderItems.stream().anyMatch(pr->pr.getText().equalsIgnoreCase(productName));
		return match;
    }
	
    
    
    
}
