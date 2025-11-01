package Urban_Ladder;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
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
	
	@FindBy(xpath="//*[@id='search']")
	WebElement txt_search;
	
	@FindBy(xpath="//*[@class='search-icon icofont-search']")
	WebElement search_icon;
	
	public void setSearch(String product)
	{
		txt_search.sendKeys(product);
	}
	
	public void ClickIcon()
	{
		search_icon.click();
	}
}
