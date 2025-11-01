package shopsy_live;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class AddToCart 
{
	WebDriver driver;
	
	public AddToCart(WebDriver driver)
	{
		this.driver = driver;
	}
	
	By txt_searchproduct = By.xpath("//input[@placeholder='Search for Products, Brands and More']");
    By txt_AutoSuggestions = By.xpath("//*[@class='sc-3d850155-6 bFXtnz']");
    By txt_filters = By.xpath("//select[1]");
    By txt_productSelection = By.xpath("//*[text()='THE BEAR HOUSE Straight Fit Men White Jeans']");
	By txt_addToCart = By.xpath("//*[text()='Add to cart']");
    By txt_size = By.xpath("//*[text()='38']");
    By txt_continueShopping = By.xpath("//*[text()='CONTINUE']");
    By txt_Quantityincart = By.xpath("//*[@class='css-146c3p1 r-op4f77 r-1vgyyaa r-1b43r93 r-1rsjblm']");
    By txt_removefromcart = By.xpath("//*[text()='Remove ']");
    
    void searchProduct(String product)
	{
		driver.findElement(txt_searchproduct).sendKeys(product);
	}
    
    void autoSuggetions(String autosuggestion) throws InterruptedException
    {
		try
		{
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	    List<WebElement> allSuggestions = driver.findElements(txt_AutoSuggestions);
	    
	    for(WebElement suggestion:allSuggestions)
	    {
	 	   	String actualtext = suggestion.getText();
	    	if(actualtext.equalsIgnoreCase(autosuggestion))
	    	{
				Thread.sleep(2000);
	    		suggestion.click();
	    		break;
	    	}
	    }
    }
    
    void filters(String prices) throws InterruptedException
    {
    	Select se = new Select(driver.findElement(txt_filters));
    	se.selectByVisibleText(prices);
    	Thread.sleep(2000);
    	JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, 400)");
		Thread.sleep(5000);
    }
    
    void discount()
    {
        Actions act = new Actions(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		act.scrollByAmount(0, 1000).perform();
    }
    
    void productSelection()
    {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("window.scrollBy(0,1000)");
    	driver.findElement(txt_productSelection).click();
    }
    
    
    void AddtoCart()
    {
    	driver.findElement(txt_addToCart).click();
    }

    void size()
    {
    	driver.findElement(txt_size).click();;
    }
    
    void continueShopping()
    {
    	driver.findElement(txt_continueShopping).click();
    }
    
    void quantityInCart()
    {
    	WebElement quantity = driver.findElement(txt_Quantityincart);
    	String NoOfitemsIncart = quantity.getText();
    	Assert.assertEquals(NoOfitemsIncart, 1);
    	System.out.println(NoOfitemsIncart);

    	
    }
    void removeFromCart()
    {
    	driver.findElement(txt_removefromcart).click();
    }
    
	
}
