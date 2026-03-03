package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;
//import rahulshettyacademy.SleniumFrameworkDesign.CheckOutpage;

public class OrderPage extends AbstractComponents {
	WebDriver driver;

	public OrderPage(WebDriver driver2) {
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css ="tr td:nth-child(3)")
	List<WebElement> orderProduts;
	By btn_addToCartBy=By.cssSelector(".card-body button:last-of-type");
	By toast_Message=By.cssSelector(".toast-message");

	public Boolean verifyOrderProducts(String prodName) {
		//driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]")).click();
		Boolean match = orderProduts.stream().anyMatch(item -> item.getText().equalsIgnoreCase(prodName));
		return match;

}
	}

