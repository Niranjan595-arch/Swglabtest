package swagpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Selectpage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")WebElement addcart1;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-bike-light\"]")WebElement addcart2;

	
	
	public void selctone() throws Exception  {
		addcart1.click();

	    Thread.sleep(2000);
		addcart2.click();
	    Thread.sleep(3000);

	}
	
	
	
	
	public Selectpage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	

}
