package Utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestListener;
import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {
	
	public ExtentSparkReporter SparkReporter ;
	public ExtentReports extent;
	public ExtentTest test;
	
	String repName;
	
	public void onStart(ITestContext testContext)
	{
		/*
		SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss");
		Date dt=new Date();
		String currentdatetimestamp=df.format(dt);
		*/
		
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		repName="Test-Report-" + timeStamp + ".html";
		SparkReporter = new ExtentSparkReporter(".\\Reports\\"+repName);

		SparkReporter.config().setDocumentTitle("Demo web shop automation report");
		SparkReporter.config().setReportName("Demo functional report");
		SparkReporter.config().setTheme(Theme.DARK);
		extent =new ExtentReports();
		extent.attachReporter(SparkReporter);
		extent.setSystemInfo("Application", "demo shop");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "customer");
		extent.setSystemInfo("username", System.getProperty("user.name"));
		extent.setSystemInfo("Environment","QA");
		
		String os =testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("operating system", os);
		
		String browser= testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser", browser);
		
		List<String> includedGroups=testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Groups",includedGroups.toString());
		}
		
	}
	
	public void onTestSuccess(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName()+" got sucessfull excuted");
	}
	
	
	public void onTestFailure(ITestResult result)
	{
		
		test=extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		
		test.log(Status.FAIL, result.getName()+" got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		
		String imgPath=new BaseClass().captureScreenshot(result.getName());
		test.addScreenCaptureFromPath(imgPath);
		
	}
	
			
	public void onTestSkipped(ITestResult result)
	{
		test=extent.createTest(result.getTestClass().getName()) ;
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.SKIP, result.getName()+"got skipped");
		test.log(Status.INFO, result.getThrowable().getMessage());
	}
		
	@Override
	public void onFinish(ITestContext context) {

	    extent.flush();

	    String pathOfExtentReport = System.getProperty("user.dir")
	            + "\\Reports\\" + repName;

	    File extentReport = new File(pathOfExtentReport);

	    try {
	        if (extentReport.exists()) {
	            Desktop.getDesktop().browse(extentReport.toURI());
	        } else {
	            System.out.println("Report file not found: " + pathOfExtentReport);
	        }
	    }
	    catch (IOException e) {
	        e.printStackTrace();
	    }
	}
		
	}


