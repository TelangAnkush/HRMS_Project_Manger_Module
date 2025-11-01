package GrowAI;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CSS_Selector 
{
	WebDriver driver ;

	@Test
	public void test()
	{
	WebDriverManager.chromedriver().setup();
    new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://ultimateqa.com/simple-html-elements-for-automation");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
    driver.findElement(By.cssSelector("a#idExample")).click();
	
	}
	
	public void All_CSS()
	{
		//1. By ID
		//#id
		driver.findElement(By.cssSelector("#username"));

		//2. By Class
		//.className
		driver.findElement(By.cssSelector(".login-button"));

		//3. By Tag Name
		//tagName
		driver.findElement(By.cssSelector("input"));

		//4. By Attribute
		//tagName[attribute='value']
		driver.findElement(By.cssSelector("input[type='text']"));

		//5. Multiple Attributes
		//tagName[attribute1='value'][attribute2='value']
		driver.findElement(By.cssSelector("input[type='text'][name='username']"));

		//6. Contains (substring match)
		//tagName[attribute*='partialValue']
		driver.findElement(By.cssSelector("input[name*='user']"));

		//7. Starts With
	    //tagName[attribute^='startingText']
		driver.findElement(By.cssSelector("input[name^='user']"));

		//8. Ends With
		//tagName[attribute$='endingText']
		driver.findElement(By.cssSelector("input[name$='name']"));

		//9. Child Selectors
		//parent > child
		driver.findElement(By.cssSelector("form > input"));
		//Any Descendant   
		//parent child
		driver.findElement(By.cssSelector("div input"));

		//10. Nth Child / Position Based
		//parent tagName:nth-child(n)
		driver.findElement(By.cssSelector("ul li:nth-child(2)"));

		//11. First & Last Child
		//parent tagName:first-child
		//parent tagName:last-child
		driver.findElement(By.cssSelector("ul li:first-child"));
		driver.findElement(By.cssSelector("ul li:last-child"));

		//12. Nth-of-type
		//parent tagName:nth-of-type(n)
		driver.findElement(By.cssSelector("table tr:nth-of-type(3)"));

		//13. Group Selector (multiple elements)
		//selector1, selector2
		List<WebElement> elements = driver.findElements(By.cssSelector("input[type='text'], input[type='password']"));

	


		//15. Sibling Selectors
		//Adjacent Sibling (immediately next)
		//element1 + element2
		driver.findElement(By.cssSelector("label + input"));


		//General Sibling (all following siblings)
		//element1 ~ element2
		driver.findElement(By.cssSelector("h2 ~ p"));

		//✅ Full Example (Java – Selenium)
		WebDriver driver = new ChromeDriver();
		driver.get("https://example.com");

		// By ID
		WebElement el1 = driver.findElement(By.cssSelector("#username"));

		// By Class
		WebElement el2 = driver.findElement(By.cssSelector(".login-btn"));

		// By Attribute
		WebElement el3 = driver.findElement(By.cssSelector("input[name='email']"));

		// Contains
		WebElement el4 = driver.findElement(By.cssSelector("input[name*='user']"));

		// Starts with
		WebElement el5 = driver.findElement(By.cssSelector("input[name^='pass']"));

		// Ends with
		WebElement el6 = driver.findElement(By.cssSelector("input[name$='word']"));

		// Nth-child
		WebElement el7 = driver.findElement(By.cssSelector("ul li:nth-child(3)"));

		// Not selector
		WebElement el8 = driver.findElement(By.cssSelector("input:not([type='hidden'])"));

	}
}
