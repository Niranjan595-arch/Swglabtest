package swagpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addanothercartpage {

    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"add-to-cart-sauce-labs-fleece-jacket\"]")
    WebElement addcart3;

    @FindBy(xpath = "//*[@id=\"item_5_title_link\"]/div")
    WebElement navetocart;

    @FindBy(xpath = "//*[@id=\"remove\"]")
    WebElement removecart;

    @FindBy(xpath = "//*[@id=\"back-to-products\"]")
    WebElement backhome;

    public void addct() throws Exception {
        addcart3.click();
        Thread.sleep(3000);
    }

    public void navcart() throws Exception {
        navetocart.click();
        Thread.sleep(3000);
    }

    public void remvcrt() throws Exception {
        removecart.click();
        Thread.sleep(3000);
    }

    public void backthome() throws Exception {
        backhome.click();
        Thread.sleep(3000);
    }

    public Addanothercartpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}