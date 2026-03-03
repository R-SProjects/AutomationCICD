package rahulshettyacademy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{
	WebDriver driver;
	public LandingPage(WebDriver driver2) {
		super(driver2);
		this.driver=driver2;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement username;
	@FindBy(id="userPassword")
	WebElement password;
	@FindBy(css="input[type='submit']")
	WebElement btn_login;
	@FindBy(css=".toast-message")
	WebElement lp_ErrorMsg;
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/");
	}
	public ProductCatalogue loginApplication(String user,String pass) {
		
		username.sendKeys(user);
		password.sendKeys(pass);
		btn_login.click();
		return new  ProductCatalogue(driver);
	}
	public String getLoginErrorMessage() {
		waitForWebElementToAppear(lp_ErrorMsg);
		return lp_ErrorMsg.getText();
	}

}
