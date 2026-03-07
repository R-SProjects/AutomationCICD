package rahulshettyacademy.Tests;
//This is to test the successfull running of CI CD 
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutpage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest{
	public String productname = "ADIDAS ORIGINAL";
@Test(dataProvider= "getData",groups="PurchaseOrder")
	public void SubmitOrder(HashMap<String, String> input) throws IOException {
		ProductCatalogue prodCatalogue = landingPage.loginApplication(input.get("email"), input.get("pass"));
		prodCatalogue.addProdductToCart(input.get("productname"));
		CartPage cartpage = prodCatalogue.goToCartPage();
		Boolean match = cartpage.verifyCartProducts(input.get("productname"));
		Assert.assertTrue(match);
		CheckOutpage checkoutpage = cartpage.goToCheckout();
		String countSel = "Malawi";
		checkoutpage.selectCountry(countSel);
		ConfirmationPage confirmationpage = checkoutpage.submitOrder();
		String confirmMsg = confirmationpage.getConfirmationmessage();
		Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
		

	}
@Test(dependsOnMethods= {"SubmitOrder"})
public void OrderPageValidation() throws IOException {
	ProductCatalogue prodCatalogue = landingPage.loginApplication("abc@gmail.com", "Roopa@123");
	OrderPage orderpage = prodCatalogue.goToOrderPage();
	Boolean match = orderpage.verifyOrderProducts(productname);
	Assert.assertTrue(match);
	System.out.println("Order validation is good");

}

@DataProvider
public Object[][] getData() throws IOException {
//	HashMap<String, String> map=new HashMap<String,String>();
//	map.put("email", "abc@gmail.com");
//	map.put("pass", "Roopa@123");
//	map.put("productname","ADIDAS ORIGINAL" );
//	HashMap<Object, Object> map1=new HashMap<Object,Object>();
//	map1.put("email", "efg@gmail.com");
//	map1.put("pass", "Roopa@123");
//	map1.put("productname","ZARA COAT 3" );
	List<HashMap<String, String>> jsonhashmap=getJsonData(System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\Data\\PurchaseOrder.json");
	return  new Object[][] {{jsonhashmap.get(0)},{jsonhashmap.get(1)}};
}
}
