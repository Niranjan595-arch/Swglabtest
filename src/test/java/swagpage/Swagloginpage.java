package swagpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swagloginpage {

	WebDriver driver;
	
	

	
	@FindBy(id="user-name")WebElement username;
	@FindBy(id="password")WebElement password;
	@FindBy(id="login-button")WebElement btn;
	
	
	public void loginopen(String us,String ps) {
		
		username.sendKeys(us);
		password.sendKeys(ps);
		
	}
	
	

	public void loginclick() throws Exception  {
		
		btn.click();
	    Thread.sleep(4000);

		
	}
	
	public Swagloginpage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}


	
	
	
	
}
