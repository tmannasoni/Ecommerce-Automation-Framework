package firstlect.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;


import firstlectAbstractComponents.AbstractComponents;

public class CheckOutPage extends AbstractComponents {

    WebDriver driver;
    @FindBy(css=".action__submit")
    WebElement submit;
    @FindBy(xpath="//input[@placeholder='Select Country']")
    WebElement country;
    @FindBy(xpath="//section[contains(@class, 'ta-results')]//button[2]")
    WebElement selectcountry;
    
    By results=By.cssSelector(".ta-results");
    
    public CheckOutPage(WebDriver driver)
    {
    	super(driver); 
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }

    public void selectCountry(String countryName)
    {
    	Actions a=new Actions(driver);
        a.sendKeys(country,"India").build().perform();
        waitFordElementToAppear(results);
        selectcountry.click();
    }
    
    public ConfirmationPage submitOrder() {
    	submit.click();
    	//return new ConfirmationPage(driver); //
    	ConfirmationPage confrimationpage=new ConfirmationPage(driver);
    	return confrimationpage;
    }

	
   
    
    
}
