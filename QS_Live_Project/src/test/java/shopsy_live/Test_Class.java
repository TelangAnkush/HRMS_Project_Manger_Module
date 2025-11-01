package shopsy_live;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Test_Class 
{
	WebDriver driver;
	@BeforeClass
	void launchBrowser()
	{
		WebDriverManager.chromedriver().setup();
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.shopsy.in/");

	}
	@Test
	void testActions() throws InterruptedException, IOException
	{
		AddToCart atc = new  AddToCart(driver);

		atc.searchProduct("Jeans for men");
		atc.autoSuggetions("jeans for men straight fit");
	    atc.filters("1500");
	    atc.productSelection();
	    atc.AddtoCart();
	    atc.size();
	   // atc.continueShopping();
	  //  atc.quantityInCart();
	  //  atc.removeFromCart();
	    
	    FullPageScreenshot.screenshotCode(driver, "SS1");
		
	    driver.close();

	}

}
