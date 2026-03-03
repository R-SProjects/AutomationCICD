package rahulshettyacademy.pageobjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class CheckOutpage extends AbstractComponents{

	private WebDriver driver;

	public CheckOutpage(WebDriver driver2) {
		super(driver2);
		this.driver=driver2;
		PageFactory.initElements(driver, this);

	}
	@FindBy(xpath ="//input[@placeholder='Select Country']")
	WebElement txt_country;
	@FindBy(css =(".ta-results span "))
	List<WebElement> countryList;
	@FindBy(css =(".action__submit "))
	WebElement btn_submit;
	public void selectCountry(String countSel) {
		String c = String.valueOf(countSel.charAt(4));
		txt_country.sendKeys(countSel.split(c)[0]);
		countryList.stream().filter(country -> country.getText().equalsIgnoreCase(countSel))
				.collect(Collectors.toList()).get(0).click();
	}
	
	public ConfirmationPage submitOrder() {
		btn_submit.click();
		return new  ConfirmationPage(driver);
	}
}
