package zomato;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BaseClass 
{
	WebDriver driver;
	
	public BaseClass(WebDriver driver)
	{
		this.driver = driver;	
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//*[@class='sc-dBfaGr dyyfrm']")
	WebElement txt_search;
	
	@FindBy(xpath="//*[text()='Veg Burger - Delivery']")
	WebElement autosuggetion;
	
	@FindBy(xpath="//*[@src='https://b.zmtcdn.com/data/dish_photos/504/f77d58f60feb70de1780217a88f40504.jpg?output-format=webp']")
	WebElement CrazyCheezy;
	
	@FindBy(xpath="//*[text()='Book a table']")
	WebElement booktable;
	
	@FindBy(xpath="//*[@class='sc-18n4g8v-0 iOZQyZ']//*[text()='Today']")
	WebElement todaydropdown;
	
	@FindBy(xpath="//*[@class='sc-qnejpk-0 dRaSsk']//*[@id='id-1.159-2025-08-15']")
	WebElement tommorrow;
	
	@FindBy(xpath="//*[@class='sc-18n4g8v-0 iOZQyZ']//*[@aria-activedescendant='id-7.173-selected']")
	WebElement Guest;
	
	@FindBy(xpath="//*[@class='sc-qnejpk-0 dRaSsk']//*[@id='id-0.726-3']")
	WebElement Guest3;


	public void setSearch(String product)
	{
		txt_search.sendKeys(product);
		txt_search.click();
	}
	
	public void ClickAutosuggetions()
	{
		autosuggetion.click();
	}
	public void ClickCrazyCheezy()
	{
		CrazyCheezy.click();
	}
	public void TableBooking() 
	{
		booktable.click();
	}
	public void TodayDropdown() 
	{
		todaydropdown.click();
	}
	public void SelectTommorrow() 
	{
		tommorrow.click();
	}
	public void SelectGuest() 
	{
		Guest.click();
	}
	public void SelectGuest3() 
	{
		Guest3.click();
	}
	
	public void screenshot() throws IOException
	{
		TakesScreenshot takeScShot = (TakesScreenshot) driver;
		String path = System.getProperty("user.dir")+"\\Screenshots\\+ABC.png";
		File source = takeScShot.getScreenshotAs(OutputType.FILE);
		File destination = new File(path);
		FileHandler.copy(source, destination);

			
			
	}

	

}
