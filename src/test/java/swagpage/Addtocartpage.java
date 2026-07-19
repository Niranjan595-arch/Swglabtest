package swagpage;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addtocartpage {

    WebDriver driver;

    @FindBy(xpath = "//*[@id='shopping_cart_container']/a")
    WebElement cartentry;

    @FindBy(xpath = "//*[@id='checkout']")
    WebElement checkout;

    @FindBy(xpath = "//*[@id='first-name']")
    WebElement firstname;

    @FindBy(xpath = "//*[@id='last-name']")
    WebElement secondnmae;

    @FindBy(xpath = "//*[@id='postal-code']")
    WebElement zipcode;

    @FindBy(xpath = "//*[@id='continue']")
    WebElement continuebtn;

    @FindBy(xpath = "//*[@id='finish']")
    WebElement finish;

    @FindBy(xpath = "//*[@id='generate-pdf-order']")
    WebElement pdfgenerat;

    @FindBy(xpath = "//*[@id='back-to-products']")
    WebElement backhome;

    public void addone() {
        cartentry.click();
    }

    public void addsecond() {
        checkout.click();
    }

    public void frstname() {
        firstname.sendKeys("niranjan");
    }

    public void scndname() {
        secondnmae.sendKeys("v");
    }

    public void zipnme() {
        zipcode.sendKeys("123456");
    }

    public void btn() {
        continuebtn.click();
    }

    public void finishbtn() {
        finish.click();
    }

    public void pfdgnrt() throws Exception {
        pdfgenerat.click();

        Thread.sleep(3000);

        Robot robot = new Robot();
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
    }

    public void homecoming() throws Exception {
        Thread.sleep(2000);
        backhome.click();
    }

    public Addtocartpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
}