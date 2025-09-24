package firstlect.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import firstlectAbstractComponents.AbstractComponents;

public class ConfirmationPage extends AbstractComponents {
	WebDriver driver;
	
	@FindBy(css=".hero-primary")
	WebElement confrimationMessage;
	
	 public ConfirmationPage(WebDriver driver)
	    {
	    	super(driver); 
	    	this.driver=driver;
	    	PageFactory.initElements(driver, this);
	    }

	

	public String getConfrimationMessage() {
		return confrimationMessage.getText();
	}
	
	
	

}
