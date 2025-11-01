package PayTm;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PayTMTestClass 
{
	WebDriver driver;
	
	@BeforeClass
	public void initializeBrowser()
	{
		WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.paytm.com/");
		
	}
	
	@Test
	public void actions() throws IOException
	{
		PayTm_PageClass pageclass = new PayTm_PageClass(driver);
		Excel_DataDriven excel_datadriven = new Excel_DataDriven();
		pageclass.tickitBooking();
		pageclass.flightBooking();
		pageclass.fromCity(excel_datadriven.Excel_Reader(2, 1));
		pageclass.toCity(excel_datadriven.Excel_Reader(3, 1));
		
		
		
		
		
	}
	
	@AfterClass
	public void CloseBrowser() 
	{
		
		
	}

}
