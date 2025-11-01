package shopsy_live;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FullPageScreenshot 
{
	 WebDriver driver;
	 
	public static void screenshotCode(WebDriver driver,String filename) throws IOException
	{
		
		TakesScreenshot takeScShot = (TakesScreenshot) driver;
		String path = System.getProperty("user.dir")+"\\Screenshots\\"+filename+".png";
		File source = takeScShot.getScreenshotAs(OutputType.FILE);
		File destination = new File(path);
		FileHandler.copy(source, destination);

	}
	
	
	public static void main(String[] args) throws InterruptedException, IOException 
	{
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();
		
		Thread.sleep(2000);
		
		driver.manage().window().maximize();
		
		driver.get("https://practice.expandtesting.com/scrollbars");
		
		FullPageScreenshot.screenshotCode(driver, "FullPageSS");
		
		System.out.println("Congratulations!... Screenshot Has been captured Successfully...");
		
	}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
