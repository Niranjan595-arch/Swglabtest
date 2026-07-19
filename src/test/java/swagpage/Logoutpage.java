package swagpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class Logoutpage {
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"react-burger-menu-btn\"]")WebElement menu;
	@FindBy(xpath="//*[@id=\"logout_sidebar_link\"]")WebElement logout;

	
	
	public void menu() {
		menu.click();
	}
	
	public void logt() {
	    WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(
	        ExpectedConditions.elementToBeClickable(logout));

	    logout.click();
	}
	
	
	public Logoutpage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	

}
