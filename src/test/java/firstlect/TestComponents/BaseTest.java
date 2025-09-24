package firstlect.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import firstlect.pageObjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingpage;
   
	public WebDriver initializeDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(
				"C:\\workspace_testNG\\SeleniumFrameworkDesign\\src\\main\\java\\firstlect\\resources\\GlobalData.properties");
		prop.load(fis); // i added System.getProperty("user.dir") later, the reason being this will help
						// to get the systems path if this code is run at some other system
		// properties class comes in util package and we just created an object for that
		// . load method loads globaldata.peroperty file here then this mehtod will
		// automatically parse the property file and extract the key value pair
		// 16 .load is expecting the file in inputstream object and java has class which
		// converts file to input stream object
		String browserName =System.getProperty("browser")!=null ? System.getProperty("browser") : prop.getProperty("browser");
//		String browserName = prop.getProperty("browser");
		//to read browser directly from cmd terminal
		// Use ternary operator to decide browser name:
		// Syntax: condition ? value_if_true : value_if_false
		// If 'browser' is passed via CMD using -Dbrowser=..., use it
		// Otherwise, use the browser from global.properties file
		if (browserName.contains("chrome")) {
			ChromeOptions options=new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if(browserName.contains("headless")) {
				options.addArguments("headless");
			}
			driver = new ChromeDriver(options);

		} else if (browserName.equalsIgnoreCase("firefox")) {
			// firefox
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchAppliation() throws IOException {

		driver = initializeDriver();
	    landingpage = new LandingPage(driver); 
		// driver is sent as an argument to the landpage class by creating an object
		landingpage.goTo();
		return landingpage;

	}

	public List<HashMap<String, String>> getJsonDataToHashMap(String filePath) throws IOException {

		String jsonContent = FileUtils.readFileToString(new File(filePath));
//		 reads json file converts to string
		// jsonContent has string format
		// now we will convert string to hashmap using jackson databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
					// this data is a list will have two hashmaps
				});
		return data;

	}

	public String getScreenshot(String testCaseNAmewheretestfailed, WebDriver driver) throws IOException {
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
	 @AfterMethod(alwaysRun=true)
	 public void tearDown() {
	 driver.close();
	 }

}
