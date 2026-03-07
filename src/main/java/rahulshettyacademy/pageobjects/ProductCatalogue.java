package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class ProductCatalogue extends AbstractComponents {
	WebDriver driver;

	public ProductCatalogue(WebDriver driver2) {
		super(driver2);
		this.driver = driver2;
		PageFactory.initElements(driver, this);
	}

	@FindBy(className ="mb-3")
	List<WebElement> products;
	By productsBy = By.className("mb-3");
	By btn_addToCartBy=By.cssSelector(".card-body button:last-of-type");
	//By spinner=By.cssSelector("ngx-spinner-overlay");
	By toast_Message=By.cssSelector(".toast-message");
	public List<WebElement> getProductsList() {
		waitForElementToDisappear(spinner);
		waitForElementToAppear(productsBy);
		return products;
	}

	public WebElement getProdName(String prodName) {
		WebElement prod = getProductsList().stream()
				.filter(product -> product.findElement(By.cssSelector("b")).getText().equals(prodName)).findFirst()
				.orElse(null);
		System.out.println(prodName);
		return prod;

	}
	public void addProdductToCart(String prodName) {
		waitForElementToDisappear(spinner);
		getProdName(prodName).findElement(btn_addToCartBy).click();
		waitForElementToAppear(toast_Message);
		
	}
}
