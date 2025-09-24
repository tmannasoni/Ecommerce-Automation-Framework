package firstlect.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import firstlectAbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{

    WebDriver driver;
    
    //before anything, constructor is the first one to get executed
    public LandingPage(WebDriver driver)
    {
    	super(driver);  //from child we are sending driver to parent, but in parent there is nothing to catch that variable so have to create constructor
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    	//driver life we got from our firstlect is in this block only, but to make its scope in complete clss, we assign it to our local driver using this.driver 
    }
	
	//PageFactory- WebElement userEmail= driver.findElement(by.id("userEmail"));
	//above can be written as using findby, this annotaion knows about driver when we initialise initElement method which helps to pass on driver 
    
    @FindBy(id="userEmail")
    WebElement userEmail;	
	
    @FindBy(id="userPassword")
    WebElement passowrd;	
	
    @FindBy(id="login")
    WebElement submit;	
	//
    @FindBy(xpath="//div[@aria-label='Incorrect email or password.']")
    WebElement errorMessage;	
    
    By toastMessage= By.xpath("//div[@aria-label='Incorrect email or password.']");
    
	public void loginApplication(String email, String password) {
		userEmail.sendKeys(email); 
		passowrd.sendKeys(password);
		submit.click();
		
	}
	public String getErrorMessage() {
		waitFordElementToAppear(toastMessage);
		String errorMsg=errorMessage.getText();
		return errorMsg;
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	

}
