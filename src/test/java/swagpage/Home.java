package swagpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Home {
	WebDriver driver;
	
	@Test
	
	public String hoopen() {
		String atualurl=driver.getCurrentUrl();
		return atualurl ;
		
		
	}
	
	public String tite() {
		
		String title=driver.getTitle();
		 return title;
		
	}
	
	
	
	
	
	
	
	
	
	
	public Home(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	

}
