package zomato;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest 
{
	
		WebDriver driver;
		
		@BeforeClass
		void setUp()
		{
			WebDriverManager.chromedriver().setup();
		    driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
			driver.manage().window().maximize();
			driver.get("https://www.zomato.com/pune/restaurants?category=1");
		}
		
		@Test
		void testLogin() throws IOException
		{
			BaseClass base  = new BaseClass(driver);
			Data_Driven_Reading ok = new Data_Driven_Reading();
	        base.setSearch(ok.readData(0,0));
			base.ClickAutosuggetions();
			base.ClickCrazyCheezy();
			base.TableBooking();
			base.TodayDropdown();
			base.SelectTommorrow();
			base.screenshot();
			base.SelectGuest();
			base.SelectGuest3();

	    }
		
		@AfterClass
		void tearDown()
		{
			
			//driver.quit();
		}
		
}
