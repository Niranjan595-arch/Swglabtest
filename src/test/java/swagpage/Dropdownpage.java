package swagpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Dropdownpage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement dropdwn;
	@FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-bolt-t-shirt\"]")WebElement addcart;

	
public void selctd() {
	
	Select s=new Select(dropdwn);
	s.selectByIndex(2);

}

public void addcart() throws Exception {
	
	addcart.click();
	Thread.sleep(3000);
}
	

public Dropdownpage(WebDriver driver) {
	
	this.driver=driver;
	PageFactory.initElements(driver, this);
	
}
	

}
