package Reports.ExtentReports;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chromium.ChromiumDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportDemo<WebDriver> {
	ExtentReports extent;
	@BeforeTest
	public void config()
	{
		//ExtentReports and ExtentSparkReporter
		String path = System.getProperty("user.dir")+"\\reports\\index.html" ;
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester", "Madhu");
	}
	
	@Test
	public void initialDemo() {
		
		ExtentTest test =extent.createTest("Initial Demo");
		WebDriver driver = new WebDriver();
		driver.get("https://rahulshettyacademy.com");
		System.out.println(driver.getTitle());
		driver.close();
//		test.fail("Result do not match");
		extent.flush();
	}
}
