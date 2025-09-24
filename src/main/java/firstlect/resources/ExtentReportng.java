package firstlect.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportng {
	
	public static ExtentReports getReportobject() {
	        String path = System.getProperty("user.dir") + "\\reports\\index.html";
	       ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	        reporter.config().setReportName("Web Automation");
	        reporter.config().setDocumentTitle("Test Results");
	       
	        ExtentReports extent=new ExtentReports();
	        extent = new ExtentReports();
	        extent.attachReporter(reporter);
	        extent.setSystemInfo("Tester", "tam");
	        //to create an entry, we use creattest method
	        return extent;
	    //we create object of extentreport by attaching reporter which has all the meta deta, tthe extent further creates the report
	}

}
