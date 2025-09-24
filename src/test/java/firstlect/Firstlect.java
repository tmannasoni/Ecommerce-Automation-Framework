package firstlect;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import firstlect.pageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Firstlect {

	public static void main(String[] args) {
		String productName="ZARA COAT 3";
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		LandingPage landingpage=new LandingPage(driver);
		//driver is sent as an argument to the landingpage class by creating an object
		
		driver.findElement(By.id("userEmail")).sendKeys("tee@yopmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Test@123");
		driver.findElement(By.id("login")).click();
		
		List <WebElement> products=driver.findElements(By.cssSelector(".offset-md-0"));
		
		WebElement prod=products.stream().filter(p->p.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		prod.findElement(By.xpath("//div[@class='card-body']//button[2]")).click();
		
         WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(3));
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-bottom-right")));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-container")));
         
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[routerlink*='cart']")));
        driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
         
         
         List<WebElement> cartItems=driver.findElements(By.cssSelector(".cart h3"));
         Boolean match= cartItems.stream().anyMatch(pr->pr.getText().equalsIgnoreCase(productName));
         Assert.assertTrue(match);
        //match returns true, 
        // if we wan to filter first and then work on the filetered object then use, filter, if we just want to matchthen we can use anyMatch
        driver.findElement(By.cssSelector(".totalRow button")).click();
        
        Actions a=new Actions(driver);
        a.sendKeys(driver.findElement(By.xpath("//input[@placeholder='Select Country']")),"India").build().perform();
        
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
        
        driver.findElement(By.xpath("//section[contains(@class, 'ta-results')]//button[2]")).click();
        
        driver.findElement(By.cssSelector(".action__submit")).click();
        
        String confrimation=driver.findElement(By.cssSelector(".hero-primary")).getText();
        Assert.assertTrue(confrimation.equalsIgnoreCase("Thankyou for the order."));
        
        
        
        
	}

}
