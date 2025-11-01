package PayTm;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PayTm_PageClass 
{
	WebDriver driver;
	
	public PayTm_PageClass(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="//*[text()='Ticket Booking']")
	private WebElement txt_TickitBooking;
	
	@FindBy(xpath="//*[text()='Flight Tickets']")
	private WebElement txt_flightBooking;
	
	@FindBy(css = "#from")
	private WebElement txt_FromCity;
	
	@FindBy(css = "#destCode")
	private WebElement txt_ToCity;
	
	public void tickitBooking()
	{
		txt_TickitBooking.click();
	}
	
	public void flightBooking()
	{
		txt_flightBooking.click();
	}
	
	public void fromCity(String from)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(txt_FromCity)).click();
		txt_FromCity.sendKeys(from);
	}
	
	public void toCity(String to) 
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(txt_ToCity)).click();
		txt_ToCity.sendKeys(to);
	}
	
}
