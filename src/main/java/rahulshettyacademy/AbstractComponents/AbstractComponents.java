package rahulshettyacademy.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.OrderPage;

public class AbstractComponents {
	private WebDriver driver;
	@FindBy(xpath ="//button[contains(@routerlink,'cart')]")
	WebElement btn_cart;
	@FindBy(xpath ="//button[contains(@routerlink,'myorders')]")
	WebElement btn_orders;
	public By spinner=By.cssSelector("ngx-spinner-overlay");
	public AbstractComponents(WebDriver driver2) {
		this.driver=driver2;
	}
	public CartPage goToCartPage() {
		waitForElementToDisappear(spinner);
		btn_cart.click();
		return new CartPage(driver);
	}
	public OrderPage goToOrderPage() {
		waitForElementToDisappear(spinner);
		btn_orders.click();
		return new OrderPage(driver);
	}
	public void waitForElementToAppear(By FindByLoc) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(FindByLoc));
	}
	public void waitForWebElementToAppear(WebElement WebEle) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(WebEle));
	}
	public void waitForElementToDisappear(By FindByLoc) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(FindByLoc));
	}
}
