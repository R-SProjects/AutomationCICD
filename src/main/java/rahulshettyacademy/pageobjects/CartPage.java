package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;
//import rahulshettyacademy.SleniumFrameworkDesign.CheckOutpage;

public class CartPage extends AbstractComponents {
	WebDriver driver;

	public CartPage(WebDriver driver2) {
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css =".cartSection h3")
	List<WebElement> cartProduts;
	@FindBy(xpath ="//button[text()='Checkout']")
	WebElement btn_checkout;
	By productsBy = By.className("mb-3");
	By btn_addToCartBy=By.cssSelector(".card-body button:last-of-type");
	By toast_Message=By.cssSelector(".toast-message");

	public Boolean verifyCartProducts(String prodName) {
		//driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]")).click();
		Boolean match = cartProduts.stream().anyMatch(item -> item.getText().equalsIgnoreCase(prodName));
		return match;

}
	public CheckOutpage goToCheckout() {
		
		btn_checkout.click();
		return new CheckOutpage(driver);
}
	}

