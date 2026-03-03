package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class ConfirmationPage extends AbstractComponents {

	private WebDriver driver;

	public ConfirmationPage(WebDriver driver2) {
		// TODO Auto-generated constructor stub
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = (".hero-primary"))
	WebElement confirmMsg;

	public String getConfirmationmessage() {
		return confirmMsg.getText();
	}
}
