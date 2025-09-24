package firstlect.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import firstlectAbstractComponents.AbstractComponents;

public class CartPage extends AbstractComponents {

    WebDriver driver;
    
    @FindBy(css=".cart h3")
    List<WebElement> cartItems;
    @FindBy(css=".totalRow button")
    WebElement checkoutEle;
    
    public CartPage(WebDriver driver)
    {
    	super(driver); 
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
    
    
    public Boolean getProductDisplay(String productName) {
    	
    	Boolean match= cartItems.stream().anyMatch(pr->pr.getText().equalsIgnoreCase(productName));
		return match;
    }
    //driver.findElement(By.cssSelector(".totalRow button")).click();
    public void checkout() {
    	checkoutEle.click();
    }
    
}
