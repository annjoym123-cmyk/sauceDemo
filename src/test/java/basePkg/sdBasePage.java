package basePkg;

import java.lang.reflect.Method;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
//import pagePkg.MyKeralaHome;
//import pagePkg.MyKeralaLogin;


import pagePkg.cartpage;
import pagePkg.loginPage;
import pagePkg.sdCheckOut;
import pagePkg.sdHomePage;
import utilityPkg.configReader;

public class sdBasePage {
	public static WebDriver driver;
	public loginPage login;//creating the object in base class
	public sdHomePage home;
	public cartpage cart;
	public sdCheckOut checkout;
	
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;


@BeforeTest
public void setUp()
{
	reporter=new ExtentSparkReporter("./Reports/myreport1.html");
	reporter.config().setDocumentTitle("AutomationReport");
	reporter.config().setReportName("functional test");
	reporter.config().setTheme(Theme.DARK);
	extent=new ExtentReports();
	extent.attachReporter(reporter);
	extent.setSystemInfo("hostname", "localhost");
	extent.setSystemInfo("OS", "Windows 11");
	extent.setSystemInfo("testername", "Ann");
	extent.setSystemInfo("Browser name", "chrome");

	driver=new ChromeDriver();
	driver.get(configReader.getProperty("url"));
}

@BeforeMethod //it will execute before each @test
public void beforemethod(Method mthd)
{
	login=new loginPage(driver);
	home=new sdHomePage(driver);
	cart=new cartpage(driver); 
	checkout=new sdCheckOut(driver);
	test=extent.createTest(mthd.getName());//getting the extent repport
}

@AfterTest
public void teardown()
{
	extent.flush();
}

@AfterMethod
public void browserclose(ITestResult result)
{
	if(result.getStatus()==ITestResult.FAILURE)
	{
		test.log(Status.FAIL,"test case failed is "+result.getName());
		test.log(Status.FAIL,"test case failed is "+result.getThrowable());
	}
	else if(result.getStatus()==ITestResult.SKIP)
	{
		test.log(Status.SKIP,"test case skipped is "+result.getName());
	}
	else if(result.getStatus()==ITestResult.SUCCESS)
	{
		test.log(Status.PASS,"test case passed is "+result.getName());
	}
}

}