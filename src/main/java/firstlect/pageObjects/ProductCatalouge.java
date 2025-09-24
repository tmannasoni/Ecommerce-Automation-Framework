package firstlect.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import firstlectAbstractComponents.AbstractComponents;

public class ProductCatalouge extends AbstractComponents {

    WebDriver driver;
    
    //before anything, constructor is the first one to get executed
    public ProductCatalouge(WebDriver driver)
    {
    	super(driver); //every child has to send super
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    	//driver life we got from our firstlect is in this block only, but to make its scope in complete class, we assign it to our local driver using this.driver 
    }
	
	//List <WebElement> products=driver.findElements(By.cssSelector(".offset-md-0"));
    @FindBy(css="div.mb-3")
    List<WebElement> products;	
    By productList=By.cssSelector(".mb-3");
    By addToCart=By.xpath(".//div[@class='card-body']//button[2]");
    By toastMessage=By.cssSelector(".toast-bottom-right");
	
    public List<WebElement> getProductList() {
    	
    	waitFordElementToAppear(productList);
    	return products;
    }
    
   //WebElement prod=products.stream().filter(p->p.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
    
    public WebElement getDesiredProduct(String productName) {
    	WebElement prod=products.stream().filter(p->p.findElement(By.cssSelector("b")).getText().trim().equalsIgnoreCase(productName.trim())).findFirst().orElse(null);
    	return prod;
    }
	
	//prod.findElement(By.xpath("//div[@class='card-body']//button[2]")).click();
    public void addDesiredProduct(String productName) {
    	WebElement prod=getDesiredProduct( productName);
    	  if (prod == null) {
    	        throw new RuntimeException("Product not found on the page: " + productName);
    	    }
    	prod.findElement(addToCart).click();
    	waitFordElementToAppear(toastMessage);
    }

}
